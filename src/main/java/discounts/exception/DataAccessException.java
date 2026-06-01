package discounts.exception;

/**
 * Исключение слоя доступа к данным.
 * Оборачивает технические исключения (SQLException) в проверяемое исключение домена.
 *
 * @author Кричфалуши С.В.
 */
public class DataAccessException extends Exception {

    private static final long serialVersionUID = 1L;

    public DataAccessException(String message) { super(message); }
    public DataAccessException(Throwable cause) { super(cause); }
    public DataAccessException(String message, Throwable cause) { super(message, cause); }
}
