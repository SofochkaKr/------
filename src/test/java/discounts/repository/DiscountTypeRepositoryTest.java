package discounts.repository;

import discounts.entity.DiscountType;
import discounts.exception.DataAccessException;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульные тесты для {@link DiscountTypeRepository}.
 *
 * @author Кричфалуши С.В.
 */
class DiscountTypeRepositoryTest {

    private final DiscountTypeRepository repository = new DiscountTypeRepository();

    @Test
    void testFindAllReturnsList() throws DataAccessException {
        List<DiscountType> all = repository.findAll();
        assertNotNull(all);
        assertFalse(all.isEmpty(),
            "Список не должен быть пуст после наполнения тестовыми данными");
    }

    @Test
    void testFindByIdReturnsEntity() throws DataAccessException {
        DiscountType first = repository.findAll().get(0);
        Optional<DiscountType> found = repository.findById(first.getId());
        assertTrue(found.isPresent());
        assertEquals(first.getId(), found.get().getId());
    }

    @Test
    void testFindByIdReturnsEmptyForMissing() throws DataAccessException {
        assertTrue(repository.findById(-1L).isEmpty());
    }
}
