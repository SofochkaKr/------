package discounts.repository;

import discounts.entity.Product;
import discounts.exception.DataAccessException;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Репозиторий сущности Product (товары).
 * Реализует операции чтения/записи через JDBC + PostgreSQL.
 *
 * @author Кричфалуши С.В.
 */
public class ProductRepository implements Repository<Product> {

    private static final String SQL_FIND_ALL   = "SELECT product_id, name_product, trademark, \"count\", cost FROM product ORDER BY product_id DESC";
    private static final String SQL_FIND_BY_ID = "SELECT product_id, name_product, trademark, \"count\", cost FROM product WHERE product_id = ?";
    private static final String SQL_SAVE       = "INSERT INTO product (name_product, trademark, \"count\", cost) VALUES (?, ?, ?, ?)";
    private static final String SQL_UPDATE     = "UPDATE product SET name_product = ?, trademark = ?, \"count\" = ?, cost = ? WHERE product_id = ?";
    private static final String SQL_DELETE     = "DELETE FROM product WHERE product_id = ?";


    @Override
    public List<Product> findAll() throws DataAccessException {
        List<Product> list = new ArrayList<>();
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                Product e = map(rs);
                list.add(e);
            }
            return list;
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось получить список (Товары)", ex);
        }
    }

    @Override
    public Optional<Product> findById(Long id) throws DataAccessException {
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_FIND_BY_ID)) {
            st.setLong(1, id);
            try (ResultSet rs = st.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                Product e = map(rs);
                return Optional.of(e);
            }
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось получить запись Product id=" + id, ex);
        }
    }

    @Override
    public Long save(Product entity) throws DataAccessException {
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_SAVE,
                 new String[]{"product_id"})) {
            st.setString(1, entity.getNameProduct());
            st.setString(2, entity.getTrademark());
            if (entity.getCount() != null) st.setInt(3, entity.getCount()); else st.setNull(3, java.sql.Types.INTEGER);
            st.setBigDecimal(4, entity.getCost());
            st.executeUpdate();
            try (ResultSet keys = st.getGeneratedKeys()) {
                if (keys.next()) {
                    Long id = keys.getLong("product_id");
                    entity.setId(id);
                    return id;
                }
            }
            return null;
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось сохранить Product", ex);
        }
    }

    @Override
    public void update(Product entity) throws DataAccessException {
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_UPDATE)) {
            st.setString(1, entity.getNameProduct());
            st.setString(2, entity.getTrademark());
            if (entity.getCount() != null) st.setInt(3, entity.getCount()); else st.setNull(3, java.sql.Types.INTEGER);
            st.setBigDecimal(4, entity.getCost());
            st.setLong(5, entity.getId());
            st.executeUpdate();
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось обновить Product", ex);
        }
    }

    @Override
    public void delete(Long id) throws DataAccessException {
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_DELETE)) {
            st.setLong(1, id);
            st.executeUpdate();
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось удалить Product id=" + id, ex);
        }
    }

    private Product map(ResultSet rs) throws SQLException {
        Product e = new Product();
        Long v_id = rs.getLong("product_id"); if (rs.wasNull()) e.setId(null); else e.setId(v_id);
        e.setNameProduct(rs.getString("name_product"));
        e.setTrademark(rs.getString("trademark"));
        int i_count = rs.getInt("count"); if (rs.wasNull()) e.setCount(null); else e.setCount(i_count);
        e.setCost(rs.getBigDecimal("cost"));
        return e;
    }

}
