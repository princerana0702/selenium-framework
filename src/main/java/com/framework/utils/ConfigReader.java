package com.framework.utils;

import java.io.InputStream;
import java.util.Properties;

/**
 * config.properties padhta hai.
 * Command line se override kar sakte ho: mvn test -Dbrowser=firefox -Dheadless=true
 */
public class ConfigReader {

    private static final Properties props = new Properties();

    static {
        try (InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) {
                throw new RuntimeException("config.properties nahi mili (src/test/resources me rakho)");
            }
            props.load(in);
        } catch (Exception e) {
            throw new RuntimeException("Config load nahi hui: " + e.getMessage(), e);
        }
    }

    public static String get(String key) {
        // System property (-Dkey=value) ko priority milegi
        String value = System.getProperty(key);
        if (value == null || value.isBlank()) {
            value = props.getProperty(key);
        }
        return value;
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }
}
