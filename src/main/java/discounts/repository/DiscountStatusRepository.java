package discounts.repository;

import discounts.entity.DiscountStatus;
import discounts.exception.DataAccessException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Репозиторий сущности DiscountStatus (статусы скидок).
 * Реализует операции чтения/записи через JDBC + PostgreSQL.
 *
 * @author Кричфалуши С.В.
 */
public class DiscountStatusRepository implements Repository<DiscountStatus> {

    private static final String SQL_FIND_ALL   = "SELECT discount_status_id, discount_status_name FROM discount_status ORDER BY discount_status_id DESC";
    private static final String SQL_FIND_BY_ID = "SELECT discount_status_id, discount_status_name FROM discount_status WHERE discount_status_id = ?";
    private static final String SQL_SAVE       = "INSERT INTO discount_status (discount_status_name) VALUES (?)";
    private static final String SQL_UPDATE     = "UPDATE discount_status SET discount_status_name = ? WHERE discount_status_id = ?";
    private static final String SQL_DELETE     = "DELETE FROM discount_status WHERE discount_status_id = ?";


    @Override
    public List<DiscountStatus> findAll() throws DataAccessException {
        List<DiscountStatus> list = new ArrayList<>();
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                DiscountStatus e = map(rs);
                list.add(e);
            }
            return list;
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось получить список (Статусы скидок)", ex);
        }
    }

    @Override
    public Optional<DiscountStatus> findById(Long id) throws DataAccessException {
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_FIND_BY_ID)) {
            st.setLong(1, id);
            try (ResultSet rs = st.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                DiscountStatus e = map(rs);
                return Optional.of(e);
            }
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось получить запись DiscountStatus id=" + id, ex);
        }
    }

    @Override
    public Long save(DiscountStatus entity) throws DataAccessException {
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_SAVE,
                 new String[]{"discount_status_id"})) {
            st.setString(1, entity.getDiscountStatusName());
            st.executeUpdate();
            try (ResultSet keys = st.getGeneratedKeys()) {
                if (keys.next()) {
                    Long id = keys.getLong("discount_status_id");
                    entity.setId(id);
                    return id;
                }
            }
            return null;
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось сохранить DiscountStatus", ex);
        }
    }

    @Override
    public void update(DiscountStatus entity) throws DataAccessException {
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_UPDATE)) {
            st.setString(1, entity.getDiscountStatusName());
            st.setLong(2, entity.getId());
            st.executeUpdate();
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось обновить DiscountStatus", ex);
        }
    }

    @Override
    public void delete(Long id) throws DataAccessException {
        try (Connection con = PostgresDataSource.getConnection();
             PreparedStatement st = con.prepareStatement(SQL_DELETE)) {
            st.setLong(1, id);
            st.executeUpdate();
        } catch (SQLException ex) {
            throw new DataAccessException("Не удалось удалить DiscountStatus id=" + id, ex);
        }
    }

    private DiscountStatus map(ResultSet rs) throws SQLException {
        DiscountStatus e = new DiscountStatus();
        Long v_id = rs.getLong("discount_status_id"); if (rs.wasNull()) e.setId(null); else e.setId(v_id);
        e.setDiscountStatusName(rs.getString("discount_status_name"));
        return e;
    }

}
