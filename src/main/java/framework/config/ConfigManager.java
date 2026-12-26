package framework.config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

    private static final ConfigManager INSTANCE = new ConfigManager();

    private final Properties properties = new Properties();

    private ConfigManager() {
        try (InputStream input = ConfigManager.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            properties.load(input);

        } catch (Exception e) {
            throw new RuntimeException("Could not load configuration", e);
        }
    }

    public static ConfigManager getInstance() {
        return INSTANCE;
    }

    public String get(String key, String envVariable) {
        String envValue = System.getenv(envVariable);

        if (envValue != null && !envValue.isBlank()) {
            return envValue;
        }

        return properties.getProperty(key);
    }

    public String getBaseUrl() {
        return get("base.url", "BASE_URL");
    }

    public String getUsername() {
        return get("username", "USERNAME");
    }

    public String getPassword() {
        return get("password", "PASSWORD");
    }
}