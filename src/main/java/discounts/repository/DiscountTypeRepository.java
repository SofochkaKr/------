package discounts.repository;

import discounts.entity.DiscountType;
import discounts.exception.DataAccessException;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Репозиторий сущности DiscountType (типы скидок).
 * Реализует операции чтения/записи через JDBC + PostgreSQL.
 *
 * @author Кричфалуши С.В.
 */
public class DiscountTypeRepository implements Repository<DiscountType> {

    private static final String SQL_FIND_ALL   = "SELECT discount_type_id, discount_type_name, discount_percent, description FROM discount_type ORDER BY discount_type_id DESC";
    private static final String SQL_FIND_BY_ID = "SELECT discount_type_id, discount_type_name, discount_percent, description FROM discount_type WHERE discount_type_id = ?";
    private static final String SQL_SAVE       = "INSERT INTO discount_type (discount_type_name, discount_percent, description) VALUES (?, ?, ?)";
    private static final String SQL_UPDATE     = "UPDATE discount_type SET discount_type_name = ?, discount_percent = ?, description = ? WHERE discount_type_id = ?";
    private static final String SQL_DELETE     = "DELETE FROM discount_type WHERE discount_type_id = ?";


    @Override
    public List<DiscountType> findAll() throws DataAccessException {
        List<DiscountType> list = new ArrayList<>();
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                DiscountType e = map(rs);
                list.add(e);
            }
            return list;
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось получить список (Типы скидок)", ex);
        }
    }

    @Override
    public Optional<DiscountType> findById(Long id) throws DataAccessException {
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_FIND_BY_ID)) {
            st.setLong(1, id);
            try (ResultSet rs = st.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                DiscountType e = map(rs);
                return Optional.of(e);
            }
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось получить запись DiscountType id=" + id, ex);
        }
    }

    @Override
    public Long save(DiscountType entity) throws DataAccessException {
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_SAVE,
                 new String[]{"discount_type_id"})) {
            st.setString(1, entity.getDiscountTypeName());
            st.setBigDecimal(2, entity.getDiscountPercent());
            st.setString(3, entity.getDescription());
            st.executeUpdate();
            try (ResultSet keys = st.getGeneratedKeys()) {
                if (keys.next()) {
                    Long id = keys.getLong("discount_type_id");
                    entity.setId(id);
                    return id;
                }
            }
            return null;
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось сохранить DiscountType", ex);
        }
    }

    @Override
    public void update(DiscountType entity) throws DataAccessException {
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_UPDATE)) {
            st.setString(1, entity.getDiscountTypeName());
            st.setBigDecimal(2, entity.getDiscountPercent());
            st.setString(3, entity.getDescription());
            st.setLong(4, entity.getId());
            st.executeUpdate();
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось обновить DiscountType", ex);
        }
    }

    @Override
    public void delete(Long id) throws DataAccessException {
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_DELETE)) {
            st.setLong(1, id);
            st.executeUpdate();
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось удалить DiscountType id=" + id, ex);
        }
    }

    private DiscountType map(ResultSet rs) throws SQLException {
        DiscountType e = new DiscountType();
        Long v_id = rs.getLong("discount_type_id"); if (rs.wasNull()) e.setId(null); else e.setId(v_id);
        e.setDiscountTypeName(rs.getString("discount_type_name"));
        e.setDiscountPercent(rs.getBigDecimal("discount_percent"));
        e.setDescription(rs.getString("description"));
        return e;
    }

}
