package framework.config;

public final class TestConfig {
    private static final String DEFAULT_BASE_URL = "http://jupiter.cloud.planittesting.com";

    private TestConfig() {
    }

    public static String getBaseUrl() {
        return System.getProperty("baseUrl", DEFAULT_BASE_URL);
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(System.getProperty("headless", "true"));
    }
}

