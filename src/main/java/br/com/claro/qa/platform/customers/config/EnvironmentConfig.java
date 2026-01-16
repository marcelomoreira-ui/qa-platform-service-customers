package br.com.claro.qa.platform.customers.config;

import java.util.Properties;

public class EnvironmentConfig {

    private static final Properties props = new Properties();

    public enum Environment {
        MOCK,
        HML,
        DEV
    }

    static {
        try {
            props.load(EnvironmentConfig.class
                    .getClassLoader()
                    .getResourceAsStream("application.properties"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String baseUrl() {
        String env = props.getProperty("env");
        return props.getProperty("base.url." + env);
    }

    public static Environment getEnvironment() {
        String env = props.getProperty("env");
        return Environment.valueOf(env.toUpperCase());
    }

    public static boolean isMock() {
        return getEnvironment() == Environment.MOCK;
    }
}
