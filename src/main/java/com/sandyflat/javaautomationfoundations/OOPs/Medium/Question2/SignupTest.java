
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question2;

// SignupTest also uses TestConfig
// Both LoginTest and SignupTest share the SAME config
// through static fields - no duplication
public class SignupTest {
    
    public void runTest() {
        System.out.println("=== Running Signup Test ===");

        // same static call - same config - same URL
        String fullUrl = TestConfig.getFullApiUrl();
        String uiUrl = TestConfig.getUiBaseUrl();

        System.out.println("Using Full URL : " + fullUrl);
        System.out.println("Using UI URL   : " + uiUrl);

        // simulate REST Assured call
        System.out.println("Sending POST request to : "
                + fullUrl + "/signup");
        System.out.println("Signup test completed!");
    }
}
