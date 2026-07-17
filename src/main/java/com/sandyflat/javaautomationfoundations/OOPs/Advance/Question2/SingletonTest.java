/*
Create a class WebDriverManager using the Singleton pattern so that only one 
instance of the driver object can exist in the whole program.
*/
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question2;

public class SingletonTest {
    
    public static void main(String[] args) {
        
        // ──────────────────────────────────────────
        // PROOF 1 - getInstance() always returns same object
        // Get instance 3 times - all should be same object
        // System.identityHashCode() returns unique ID of object
        // If IDs are same - same object. If different - different objects
        // ──────────────────────────────────────────
        System.out.println("=== Proof 1 - Same Instance Always ===");

        WebDriverManager manager1 = WebDriverManager.getInstance();
        System.out.println("Instance 1 ID : "
                + System.identityHashCode(manager1));

        WebDriverManager manager2 = WebDriverManager.getInstance();
        System.out.println("Instance 2 ID : "
                + System.identityHashCode(manager2));

        WebDriverManager manager3 = WebDriverManager.getInstance();
        System.out.println("Instance 3 ID : "
                + System.identityHashCode(manager3));

        // check if all are same object using == operator
        // == on objects checks if they point to same memory location
        System.out.println("---");
        System.out.println("manager1 == manager2 : " + (manager1 == manager2));
        System.out.println("manager2 == manager3 : " + (manager2 == manager3));
        System.out.println("manager1 == manager3 : " + (manager1 == manager3));
        System.out.println("All same instance    : "
                + (manager1 == manager2 && manager2 == manager3));

        System.out.println("---");

        // ──────────────────────────────────────────
        // PROOF 2 - Initialize browser using singleton
        // init Chrome on manager1 - manager2 and manager3 also see it
        // because they are ALL the same object
        // ──────────────────────────────────────────
        System.out.println("=== Proof 2 - Shared State ===");

        // initialize Chrome using manager1
        manager1.initChrome();
        System.out.println("---");

        // check browser using manager2 - same state because same object
        System.out.println("Checking via manager2 :");
        System.out.println("Browser : " + manager2.getBrowserName());
        System.out.println("Active  : " + manager2.isDriverActive());
        System.out.println("Session : " + manager2.getSessionId());

        System.out.println("---");

        // check browser using manager3 - same state
        System.out.println("Checking via manager3 :");
        System.out.println("Browser : " + manager3.getBrowserName());
        System.out.println("Active  : " + manager3.isDriverActive());
        System.out.println("Session : " + manager3.getSessionId());

        System.out.println("---");

        // ──────────────────────────────────────────
        // PROOF 3 - Navigate and all references see same URL
        // ──────────────────────────────────────────
        System.out.println("=== Proof 3 - Navigation is shared ===");

        // navigate using manager1
        manager1.get("https://myapp.com/login");
        System.out.println("---");

        // check URL using manager2 - sees same URL
        System.out.println("URL seen by manager2 :");
        manager2.getCurrentUrl(); // same URL
        System.out.println("---");

        // navigate again using manager2
        manager2.get("https://myapp.com/home");
        System.out.println("---");

        // check title using manager3 - sees updated title
        System.out.println("Title seen by manager3 :");
        manager3.getTitle(); // updated title

        System.out.println("---");

        // ──────────────────────────────────────────
        // PROOF 4 - Two test classes get same instance
        // This is the most realistic proof
        // LoginTest and HomeTest both get same driver
        // ──────────────────────────────────────────
        System.out.println("=== Proof 4 - Multiple test classes same driver ===");

        // initialize driver once before tests
        WebDriverManager.getInstance().initBrowser("chrome");
        WebDriverManager.getInstance().maximize();
        System.out.println("---");

        // run Login test - gets singleton
        LoginTestSingleton loginTest = new LoginTestSingleton();
        loginTest.runTest();
        System.out.println("---");

        // run Home test - gets SAME singleton
        HomeTestSingleton homeTest = new HomeTestSingleton();
        homeTest.runTest();
        System.out.println("---");

        // ──────────────────────────────────────────
        // PROOF 5 - Print full status
        // ──────────────────────────────────────────
        System.out.println("=== Proof 5 - Final Driver Status ===");
        WebDriverManager.getInstance().printStatus();

        System.out.println("---");

        // ──────────────────────────────────────────
        // PROOF 6 - Quit and verify state changes
        // ──────────────────────────────────────────
        System.out.println("=== Proof 6 - Quit Driver ===");
        manager1.quit(); // quit using manager1
        System.out.println("---");

        // check using manager2 - also sees driver is closed
        System.out.println("After quit - checking via manager2 :");
        System.out.println("Active : " + manager2.isDriverActive());
        // false - because they are same object

        System.out.println("---");

        // ──────────────────────────────────────────
        // CANNOT DO THIS - private constructor
        // This line would give COMPILATION ERROR
        // ──────────────────────────────────────────
        // WebDriverManager wdm = new WebDriverManager(); // ERROR!
        // private constructor prevents this
        // only getInstance() works

        System.out.println("=== Summary ===");
        System.out.println("1. getInstance() called 3 times - same object returned");
        System.out.println("2. new WebDriverManager() - NOT POSSIBLE (private constructor)");
        System.out.println("3. State change via one reference affects all references");
        System.out.println("4. All test classes share same driver instance");
        System.out.println("5. This prevents multiple browser windows accidentally");
    }

}
