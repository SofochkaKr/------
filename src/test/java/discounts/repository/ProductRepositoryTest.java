package discounts.repository;

import discounts.entity.Product;
import discounts.exception.DataAccessException;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульные тесты для {@link ProductRepository}.
 *
 * @author Кричфалуши С.В.
 */
class ProductRepositoryTest {

    private final ProductRepository repository = new ProductRepository();

    @Test
    void testFindAllReturnsList() throws DataAccessException {
        List<Product> all = repository.findAll();
        assertNotNull(all);
        assertFalse(all.isEmpty(),
            "Список не должен быть пуст после наполнения тестовыми данными");
    }

    @Test
    void testFindByIdReturnsEntity() throws DataAccessException {
        Product first = repository.findAll().get(0);
        Optional<Product> found = repository.findById(first.getId());
        assertTrue(found.isPresent());
        assertEquals(first.getId(), found.get().getId());
    }

    @Test
    void testFindByIdReturnsEmptyForMissing() throws DataAccessException {
        assertTrue(repository.findById(-1L).isEmpty());
    }
}
