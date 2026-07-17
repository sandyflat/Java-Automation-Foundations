/*
Create a class hierarchy: Page (parent) → LoginPage, HomePage (children), 
where each child overrides a method getPageTitle(). Then create a method that 
accepts a Page type object and calls getPageTitle() on it (practice polymorphism 
with method overriding — directly relates to Page Object Model concept).
*/
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question4;

public class PageObjectModelTest {
    
    public static void main(String[] args) {
        
        // ──────────────────────────────────────────
        // WAY 1 - Using child class references directly
        // Normal straightforward way
        // ──────────────────────────────────────────
        System.out.println("=== Way 1 - Child class reference ===");

        LoginPage loginPage = new LoginPage("Chrome");
        System.out.println("Title : " + loginPage.getPageTitle());
        loginPage.openPage();
        loginPage.isPageLoaded();
        loginPage.login("sandip@test.com", "password123");
        loginPage.takeScreenshot();

        System.out.println("---");

        HomePage homePage = new HomePage("Chrome");
        System.out.println("Title : " + homePage.getPageTitle());
        homePage.openPage();
        homePage.isPageLoaded();
        homePage.getWelcomeMessage();
        homePage.searchProduct("Laptop");
        homePage.takeScreenshot();

        System.out.println("---");
        
        // ──────────────────────────────────────────
        // WAY 2 - Using parent class reference (Polymorphism)
        // KEY CONCEPT - same as WebDriver driver = new ChromeDriver()
        // ──────────────────────────────────────────
        System.out.println("=== Way 2 - Parent class reference (Polymorphism) ===");

        Page page1 = new LoginPage("Firefox");
        System.out.println("Title : " + page1.getPageTitle()); // LoginPage title
        page1.openPage();     // shared method from Page
        page1.takeScreenshot(); // shared method from Page

        System.out.println("---");

        Page page2 = new HomePage("Firefox");
        System.out.println("Title : " + page2.getPageTitle()); // HomePage title
        page2.openPage();     // shared method from Page
        page2.takeScreenshot(); // shared method from Page

        System.out.println("---");
        
        // ──────────────────────────────────────────
        // WAY 3 - THE KEY METHOD
        // Method that accepts Page type and calls getPageTitle()
        // This is directly asked in the question
        // This is how real framework utility methods work
        // ──────────────────────────────────────────
        System.out.println("=== Way 3 - Method accepting Page type ===");

        // passing different page objects to same method
        // method does not care which specific page it is
        // it just calls getPageTitle() and polymorphism does the rest
        verifyPageTitle(new LoginPage("Chrome"), "Login - MyApp");
        verifyPageTitle(new HomePage("Chrome"), "Home - MyApp");
        verifyPageTitle(new ProductPage("Chrome"), "Products - MyApp");

        System.out.println("---");

        // ──────────────────────────────────────────
        // WAY 4 - Array of Page type
        // Simulates navigating through multiple pages in a test flow
        // ──────────────────────────────────────────
        System.out.println("=== Way 4 - Array of Page type ===");

        Page[] testFlow = new Page[3];
        testFlow[0] = new LoginPage("Chrome");
        testFlow[1] = new HomePage("Chrome");
        testFlow[2] = new ProductPage("Chrome");

        // simulate a complete test flow
        // open each page one by one and verify
        System.out.println("Starting test flow...");
        for (Page page : testFlow) {
            System.out.println("Opening : " + page.getPageTitle());
            page.openPage();
            page.isPageLoaded();
            page.takeScreenshot();
            System.out.println("Completed : " + page.getPageTitle());
            System.out.println("---");
        }

        System.out.println("---");

        // ──────────────────────────────────────────
        // WAY 5 - Showing how REAL POM test would look
        // This simulates a complete login to home flow
        // This is exactly how your Selenium tests will look
        // ──────────────────────────────────────────
        System.out.println("=== Way 5 - Simulated Real POM Test Flow ===");
        simulateRealTest();
    }

    // ── MOST IMPORTANT METHOD ───────────────────────────────────
    // This method accepts Page type parameter
    // Works for LoginPage, HomePage, ProductPage - any Page child
    // This is directly what the question asks to practice
    // In real Selenium framework you write utility methods like this
    public static void verifyPageTitle(Page page, String expectedTitle) {
        System.out.println("Verifying page title...");
        String actualTitle = page.getPageTitle(); // polymorphism here
        System.out.println("Expected Title : " + expectedTitle);
        System.out.println("Actual Title   : " + actualTitle);

        if (actualTitle.equals(expectedTitle)) {
            System.out.println("✓ Title verification PASSED");
        } else {
            System.out.println("✗ Title verification FAILED");
        }
    }

    // simulates how a real Selenium test would look using POM
    public static void simulateRealTest() {
        System.out.println("Test : Login and navigate to Home");
        System.out.println("Browser : Chrome");
        System.out.println("---");

        // Step 1 - open login page
        LoginPage loginPage = new LoginPage("Chrome");
        loginPage.openPage();
        loginPage.isPageLoaded();

        // Step 2 - perform login
        loginPage.login("sandip@test.com", "password123");

        // Step 3 - verify we are on home page
        HomePage homePage = new HomePage("Chrome");
        homePage.isPageLoaded();
        homePage.getWelcomeMessage();

        // Step 4 - search for a product
        homePage.searchProduct("Laptop");

        // Step 5 - go to product page
        ProductPage productPage = new ProductPage("Chrome");
        productPage.isPageLoaded();
        productPage.getProductPrice();
        productPage.addToCart("Laptop");

        // Step 6 - take screenshot for report
        productPage.takeScreenshot();

        System.out.println("Test completed successfully!");

        // verify all page titles using our verifyPageTitle method
        System.out.println("---");
        System.out.println("Verifying all page titles...");
        verifyPageTitle(loginPage, "Login - MyApp");
        verifyPageTitle(homePage, "Home - MyApp");
        verifyPageTitle(productPage, "Products - MyApp");
    }

}
