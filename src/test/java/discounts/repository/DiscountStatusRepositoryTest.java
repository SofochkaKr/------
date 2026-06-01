package discounts.repository;

import discounts.entity.DiscountStatus;
import discounts.exception.DataAccessException;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульные тесты для {@link DiscountStatusRepository}.
 *
 * @author Кричфалуши С.В.
 */
class DiscountStatusRepositoryTest {

    private final DiscountStatusRepository repository = new DiscountStatusRepository();

    @Test
    void testFindAllReturnsList() throws DataAccessException {
        List<DiscountStatus> all = repository.findAll();
        assertNotNull(all);
        assertFalse(all.isEmpty(),
            "Список не должен быть пуст после наполнения тестовыми данными");
    }

    @Test
    void testFindByIdReturnsEntity() throws DataAccessException {
        DiscountStatus first = repository.findAll().get(0);
        Optional<DiscountStatus> found = repository.findById(first.getId());
        assertTrue(found.isPresent());
        assertEquals(first.getId(), found.get().getId());
    }

    @Test
    void testFindByIdReturnsEmptyForMissing() throws DataAccessException {
        assertTrue(repository.findById(-1L).isEmpty());
    }
}
