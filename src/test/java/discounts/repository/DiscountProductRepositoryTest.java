package discounts.repository;

import discounts.entity.DiscountProduct;
import discounts.exception.DataAccessException;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульные тесты для {@link DiscountProductRepository}.
 *
 * @author Кричфалуши С.В.
 */
class DiscountProductRepositoryTest {

    private final DiscountProductRepository repository = new DiscountProductRepository();

    @Test
    void testFindAllReturnsList() throws DataAccessException {
        List<DiscountProduct> all = repository.findAll();
        assertNotNull(all);
        assertFalse(all.isEmpty(),
            "Список не должен быть пуст после наполнения тестовыми данными");
    }

    @Test
    void testFindByIdReturnsEntity() throws DataAccessException {
        DiscountProduct first = repository.findAll().get(0);
        Optional<DiscountProduct> found = repository.findById(first.getId());
        assertTrue(found.isPresent());
        assertEquals(first.getId(), found.get().getId());
    }

    @Test
    void testFindByIdReturnsEmptyForMissing() throws DataAccessException {
        assertTrue(repository.findById(-1L).isEmpty());
    }
}
