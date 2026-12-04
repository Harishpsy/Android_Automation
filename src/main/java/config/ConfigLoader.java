package config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;
import java.util.logging.Logger;

/**
 * Loads configuration from {@code config.properties} on the classpath (with a
 * filesystem fallback) and allows any key to be overridden via {@code -D<key>=<value>}.
 */
public final class ConfigLoader {

    private static final Logger LOGGER = Logger.getLogger(ConfigLoader.class.getName());
    private static final String CONFIG_FILE = "config.properties";
    private static final Path FALLBACK_PATH = Paths.get("src", "test", "resources", CONFIG_FILE);
    private static final Properties PROPERTIES = loadProperties();

    private ConfigLoader() {
    }

    private static Properties loadProperties() {
        Properties props = new Properties();
        try (InputStream is = ConfigLoader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (is != null) {
                props.load(is);
                return props;
            }
        } catch (IOException e) {
            LOGGER.warning("Failed to load " + CONFIG_FILE + " from classpath: " + e.getMessage());
        }

        if (Files.isRegularFile(FALLBACK_PATH)) {
            try (InputStream is = Files.newInputStream(FALLBACK_PATH)) {
                props.load(is);
            } catch (IOException e) {
                LOGGER.warning("Failed to load " + FALLBACK_PATH + ": " + e.getMessage());
            }
        }
        return props;
    }

    public static String get(String key) {
        return get(key, null);
    }

    public static String get(String key, String defaultValue) {
        String sysVal = System.getProperty(key);
        if (sysVal != null && !sysVal.trim().isEmpty()) {
            return sysVal.trim();
        }
        String fileVal = PROPERTIES.getProperty(key);
        if (fileVal != null && !fileVal.trim().isEmpty()) {
            return fileVal.trim();
        }
        return defaultValue;
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String value = get(key, null);
        return value != null ? Boolean.parseBoolean(value) : defaultValue;
    }

    public static int getInt(String key, int defaultValue) {
        String value = get(key, null);
        if (value == null) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            LOGGER.warning("Invalid integer for config key '" + key + "': " + value + "; using " + defaultValue);
            return defaultValue;
        }
    }
}
