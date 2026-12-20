package demo.fw;

import java.io.InputStream;
import java.util.Properties;

/** Reads config.properties; a system property or environment variable overrides each key. */
public final class Config {
    private static final Properties P = new Properties();
    static {
        try (InputStream in = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in != null) P.load(in);
        } catch (Exception e) { throw new RuntimeException(e); }
    }
    private Config() {}

    public static String get(String key) {
        String sys = System.getProperty(key);
        if (sys != null) return sys;
        String env = System.getenv(key.replaceAll("([a-z])([A-Z])", "$1_$2").toUpperCase());
        return env != null ? env : P.getProperty(key);
    }
}
