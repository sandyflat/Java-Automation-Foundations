
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question2;

// Simulates a Login Test class
// Gets WebDriverManager singleton and uses it
// Notice - NEVER creates new WebDriverManager()
// Always uses WebDriverManager.getInstance()
public class LoginTestSingleton {
    
    public void runTest() {
        System.out.println("=== Login Test Starting ===");

        // get the singleton instance - not new WebDriverManager()
        // getInstance() returns same instance always
        WebDriverManager driver = WebDriverManager.getInstance();

        // use the driver
        driver.get("https://myapp.com/login");
        driver.takeScreenshot("login_page");
        System.out.println("Login test - using instance : "
                + System.identityHashCode(driver));

        System.out.println("=== Login Test Completed ===");
    }

}
