
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question2;

// LoginTest simulates a real test class
// It uses TestConfig to get configuration
// Notice - LoginTest never creates object of TestConfig
// It directly calls TestConfig.getBaseUrl() - static method call
public class LoginTest {
    
    public void runTest() {
        System.out.println("=== Running Login Test ===");

        // accessing static method directly using class name
        // no object of TestConfig created - this is the point
        String apiUrl = TestConfig.getBaseUrl();
        String fullUrl = TestConfig.getFullApiUrl();
        String browser = TestConfig.getBrowser();
        int timeout = TestConfig.getDefaultTimeout();

        System.out.println("Using API URL  : " + apiUrl);
        System.out.println("Using Full URL : " + fullUrl);
        System.out.println("Using Browser  : " + browser);
        System.out.println("Using Timeout  : " + timeout + " seconds");

        // simulate REST Assured call (not actual REST Assured - just simulation)
        System.out.println("Sending POST request to : "
                + fullUrl + "/login");
        System.out.println("Login test completed!");
    }
}
