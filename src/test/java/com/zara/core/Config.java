package com.zara.core;

import java.io.InputStream;
import java.util.Properties;

public final class Config {
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream is = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is != null) PROPS.load(is);
        } catch (Exception e) {
            throw new RuntimeException("config.properties could not be loaded", e);
        }
    }

    public static String get(String key) {
        String sys = System.getProperty(key);
        if (sys != null && !sys.isBlank()) return sys;
        String env = System.getenv(key);
        if (env != null && !env.isBlank()) return env;
        return PROPS.getProperty(key);
    }

    public static int getInt(String key, int def) {
        String v = get(key);
        return (v == null || v.isBlank()) ? def : Integer.parseInt(v);
    }
}
