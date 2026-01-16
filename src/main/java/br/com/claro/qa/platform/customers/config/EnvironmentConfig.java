package br.com.claro.qa.platform.customers.config;

import java.util.Properties;

public class EnvironmentConfig {

    private static final Properties props = new Properties();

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
}
