package freshmart.utils;

import java.io.InputStream;
import java.util.Properties;

/**
 * Reads test configuration from {@code src/test/resources/config.properties}.
 *
 * <p>Values are loaded once (lazily) and cached. Individual properties can be
 * overridden at runtime via system properties, e.g. {@code -Dbrowser=firefox}.</p>
 */
public final class ConfigReader {

    private static final String CONFIG_FILE = "config.properties";
    private static Properties properties;

    private ConfigReader() {
        // utility class — no instances
    }

    /** Loads (once) and returns the backing {@link Properties}. */
    private static synchronized Properties load() {
        if (properties == null) {
            properties = new Properties();
            try (InputStream in = ConfigReader.class
                    .getClassLoader()
                    .getResourceAsStream(CONFIG_FILE)) {
                if (in == null) {
                    throw new IllegalStateException(CONFIG_FILE + " not found on the classpath.");
                }
                properties.load(in);
            } catch (Exception e) {
                throw new RuntimeException("Failed to load " + CONFIG_FILE, e);
            }
        }
        return properties;
    }

    /**
     * Returns the value for {@code key}. A matching system property
     * ({@code -Dkey=value}) takes precedence over the file value.
     *
     * @param key property name
     * @return the property value, or {@code null} if not present
     */
    public static String get(String key) {
        String override = System.getProperty(key);
        if (override != null && !override.isBlank()) {
            return override;
        }
        return load().getProperty(key);
    }

    /**
     * Returns the value for {@code key}, or {@code defaultValue} if absent.
     */
    public static String get(String key, String defaultValue) {
        String value = get(key);
        return (value == null || value.isBlank()) ? defaultValue : value;
    }

    /** Convenience accessor for the application base URL. */
    public static String getBaseUrl() {
        return get("baseUrl", "http://localhost:3000");
    }

    /** Convenience accessor for the configured browser name. */
    public static String getBrowser() {
        return get("browser", "chrome");
    }

    /** Whether the browser should run headless. */
    public static boolean isHeadless() {
        return Boolean.parseBoolean(get("headless", "false"));
    }

    /** Returns an integer property, falling back to {@code defaultValue} on error. */
    public static int getInt(String key, int defaultValue) {
        try {
            return Integer.parseInt(get(key, String.valueOf(defaultValue)));
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}
