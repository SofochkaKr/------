package discounts.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Чтение конфигурационного файла config/config.properties из classpath.
 *
 * @author Кричфалуши С.В.
 */
public final class AppProperties {

    public static final String CONFIG_FILE = "config/config.properties";

    private static final Properties STORE = new Properties();

    static {
        try (InputStream in = AppProperties.class.getClassLoader()
                .getResourceAsStream(CONFIG_FILE)) {
            if (in == null) {
                throw new IOException("Configuration resource not found: " + CONFIG_FILE);
            }
            STORE.load(in);
        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private AppProperties() { }

    public static String get(String key) {
        return STORE.getProperty(key);
    }
}
