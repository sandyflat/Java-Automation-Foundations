
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question2;

// Simulates a Home Test class
// Also gets WebDriverManager singleton
// Gets SAME instance as LoginTestSingleton - this is the proof
public class HomeTestSingleton {
    
    public void runTest() {
        System.out.println("=== Home Test Starting ===");

        // getting singleton instance
        WebDriverManager driver = WebDriverManager.getInstance();

        // use the driver
        driver.get("https://myapp.com/home");
        driver.takeScreenshot("home_page");
        System.out.println("Home test - using instance : "
                + System.identityHashCode(driver));

        System.out.println("=== Home Test Completed ===");
    }

}
