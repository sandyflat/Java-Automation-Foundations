
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question2;

// TestConfig class stores all configuration needed for testing
// In real projects this class is used by ALL test classes
// No one creates object of this class - everything is static
public class TestConfig {
    
    // ── STATIC FIELDS ──────────────────────────────────────────

    // static field - base URL for API testing (REST Assured)
    // belongs to class, shared by all, no object needed
    private static String baseUrl = "https://api.example.com";
    
    // static field - base URL for UI testing (Selenium)
    private static String uiBaseUrl = "https://www.example.com";
    
    // static field - environment (dev, staging, production)
    private static String environment ="staging";
    
    // static field - default timeout for Selenium waits (in seconds)
    private static int defaultTimeout = 10;
    
    // static field - browser type for Selenium
    private static String browser = "chrome";
    
    // static field - API version
    private static String apiVersion = "v1";
    
    // static method to return base URL
    // no object needed to call this - TestConfig.getBaseUrl()
    public static String getBaseUrl(){
        return baseUrl;
    }
    
    // static method to return full API URL with version
    // example : https://api.example.com/v1
    public static String getFullApiUrl(){
        return baseUrl + "/" + apiVersion;
    }
    
    // static method to return UI base URL
    public static String getUiBaseUrl() {
        return uiBaseUrl;
    }

    // static method to return environment
    public static String getEnvironment() {
        return environment;
    }

    // static method to return timeout
    public static int getDefaultTimeout() {
        return defaultTimeout;
    }

    // static method to return browser type
    public static String getBrowser() {
        return browser;
    }
    
    // static method to set environment dynamically
    // useful when you want to switch environment from command line
    public static void setEnvironment(String env){
        environment = env;
        // update URLs based on environment 
        if (env.equals("production")) {
            baseUrl = "https://api.production.com";
            uiBaseUrl = "https://www.production.com";
        } else if (env.equals("staging")) {
            baseUrl = "https://api.staging.com";
            uiBaseUrl = "https://www.staging.com";
        } else if (env.equals("dev")) {
            baseUrl = "https://api.dev.com";
            uiBaseUrl = "https://www.dev.com";
        }
        System.out.println("Environment switched to : " + env);
        System.out.println("Base URL updated to : " + baseUrl);
    }
    
    // static method to print all config - useful for debugging
    public static void printAllConfig() {
        System.out.println("======= Test Configuration =======");
        System.out.println("Environment   : " + environment);
        System.out.println("API Base URL  : " + baseUrl);
        System.out.println("Full API URL  : " + getFullApiUrl());
        System.out.println("UI Base URL   : " + uiBaseUrl);
        System.out.println("Browser       : " + browser);
        System.out.println("Timeout       : " + defaultTimeout + " seconds");
        System.out.println("==================================");
    }
}
