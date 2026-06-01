package discounts.repository;

import discounts.exception.DataAccessException;

import java.util.List;
import java.util.Optional;

/**
 * Универсальный контракт репозитория сущности доменной модели.
 * Реализует базовый набор CRUD-операций.
 *
 * @param <T> тип сущности
 * @author Кричфалуши С.В.
 */
public interface Repository<T> {

    /** Получение полного списка записей. */
    List<T> findAll() throws DataAccessException;

    /** Поиск записи по идентификатору. */
    Optional<T> findById(Long id) throws DataAccessException;

    /** Сохранение новой записи; возвращает сгенерированный id. */
    Long save(T entity) throws DataAccessException;

    /** Обновление существующей записи. */
    void update(T entity) throws DataAccessException;

    /** Удаление записи по идентификатору. */
    void delete(Long id) throws DataAccessException;
}
