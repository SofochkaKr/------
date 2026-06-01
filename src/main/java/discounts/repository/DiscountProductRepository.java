package discounts.repository;

import discounts.entity.DiscountProduct;
import discounts.entity.Product;
import discounts.entity.DiscountType;
import discounts.entity.DiscountStatus;
import discounts.exception.DataAccessException;

import java.time.LocalDate;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Репозиторий сущности DiscountProduct (скидочные акции).
 * Реализует операции чтения/записи через JDBC + PostgreSQL.
 *
 * @author Кричфалуши С.В.
 */
public class DiscountProductRepository implements Repository<DiscountProduct> {

    private static final String SQL_FIND_ALL   = "SELECT discount_product_id, product_id, discount_type_id, discount_status_id, start_date, finish_date FROM discount_product ORDER BY discount_product_id DESC";
    private static final String SQL_FIND_BY_ID = "SELECT discount_product_id, product_id, discount_type_id, discount_status_id, start_date, finish_date FROM discount_product WHERE discount_product_id = ?";
    private static final String SQL_SAVE       = "INSERT INTO discount_product (product_id, discount_type_id, discount_status_id, start_date, finish_date) VALUES (?, ?, ?, ?, ?)";
    private static final String SQL_UPDATE     = "UPDATE discount_product SET product_id = ?, discount_type_id = ?, discount_status_id = ?, start_date = ?, finish_date = ? WHERE discount_product_id = ?";
    private static final String SQL_DELETE     = "DELETE FROM discount_product WHERE discount_product_id = ?";

    private final ProductRepository productRepo = new ProductRepository();
    private final DiscountTypeRepository discountTypeRepo = new DiscountTypeRepository();
    private final DiscountStatusRepository discountStatusRepo = new DiscountStatusRepository();

    @Override
    public List<DiscountProduct> findAll() throws DataAccessException {
        List<DiscountProduct> list = new ArrayList<>();
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                DiscountProduct e = map(rs);
                resolveReferences(e);
                list.add(e);
            }
            return list;
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось получить список (Скидочные акции)", ex);
        }
    }

    @Override
    public Optional<DiscountProduct> findById(Long id) throws DataAccessException {
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_FIND_BY_ID)) {
            st.setLong(1, id);
            try (ResultSet rs = st.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                DiscountProduct e = map(rs);
                resolveReferences(e);
                return Optional.of(e);
            }
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось получить запись DiscountProduct id=" + id, ex);
        }
    }

    @Override
    public Long save(DiscountProduct entity) throws DataAccessException {
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_SAVE,
                 new String[]{"discount_product_id"})) {
            if (entity.getProductId() != null) st.setLong(1, entity.getProductId()); else st.setNull(1, java.sql.Types.BIGINT);
            if (entity.getDiscountTypeId() != null) st.setLong(2, entity.getDiscountTypeId()); else st.setNull(2, java.sql.Types.BIGINT);
            if (entity.getDiscountStatusId() != null) st.setLong(3, entity.getDiscountStatusId()); else st.setNull(3, java.sql.Types.BIGINT);
            st.setDate(4, entity.getStartDate() != null ? java.sql.Date.valueOf(entity.getStartDate()) : null);
            st.setDate(5, entity.getFinishDate() != null ? java.sql.Date.valueOf(entity.getFinishDate()) : null);
            st.executeUpdate();
            try (ResultSet keys = st.getGeneratedKeys()) {
                if (keys.next()) {
                    Long id = keys.getLong("discount_product_id");
                    entity.setId(id);
                    return id;
                }
            }
            return null;
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось сохранить DiscountProduct", ex);
        }
    }

    @Override
    public void update(DiscountProduct entity) throws DataAccessException {
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_UPDATE)) {
            if (entity.getProductId() != null) st.setLong(1, entity.getProductId()); else st.setNull(1, java.sql.Types.BIGINT);
            if (entity.getDiscountTypeId() != null) st.setLong(2, entity.getDiscountTypeId()); else st.setNull(2, java.sql.Types.BIGINT);
            if (entity.getDiscountStatusId() != null) st.setLong(3, entity.getDiscountStatusId()); else st.setNull(3, java.sql.Types.BIGINT);
            st.setDate(4, entity.getStartDate() != null ? java.sql.Date.valueOf(entity.getStartDate()) : null);
            st.setDate(5, entity.getFinishDate() != null ? java.sql.Date.valueOf(entity.getFinishDate()) : null);
            st.setLong(6, entity.getId());
            st.executeUpdate();
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось обновить DiscountProduct", ex);
        }
    }

    @Override
    public void delete(Long id) throws DataAccessException {
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_DELETE)) {
            st.setLong(1, id);
            st.executeUpdate();
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось удалить DiscountProduct id=" + id, ex);
        }
    }

    private DiscountProduct map(ResultSet rs) throws SQLException {
        DiscountProduct e = new DiscountProduct();
        Long v_id = rs.getLong("discount_product_id"); if (rs.wasNull()) e.setId(null); else e.setId(v_id);
        Long v_productId = rs.getLong("product_id"); if (rs.wasNull()) e.setProductId(null); else e.setProductId(v_productId);
        Long v_discountTypeId = rs.getLong("discount_type_id"); if (rs.wasNull()) e.setDiscountTypeId(null); else e.setDiscountTypeId(v_discountTypeId);
        Long v_discountStatusId = rs.getLong("discount_status_id"); if (rs.wasNull()) e.setDiscountStatusId(null); else e.setDiscountStatusId(v_discountStatusId);
        java.sql.Date d_startDate = rs.getDate("start_date"); e.setStartDate(d_startDate != null ? d_startDate.toLocalDate() : null);
        java.sql.Date d_finishDate = rs.getDate("finish_date"); e.setFinishDate(d_finishDate != null ? d_finishDate.toLocalDate() : null);
        return e;
    }

    private void resolveReferences(DiscountProduct e) throws DataAccessException {
        if (e.getProductId() != null) {
            productRepo.findById(e.getProductId()).ifPresent(e::setProduct);
        }
        if (e.getDiscountTypeId() != null) {
            discountTypeRepo.findById(e.getDiscountTypeId()).ifPresent(e::setDiscountType);
        }
        if (e.getDiscountStatusId() != null) {
            discountStatusRepo.findById(e.getDiscountStatusId()).ifPresent(e::setDiscountStatus);
        }
    }
}
