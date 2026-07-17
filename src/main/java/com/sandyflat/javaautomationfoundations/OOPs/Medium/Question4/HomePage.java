
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question4;

// HomePage extends Page - HomePage IS-A Page
// HomePage represents the Home screen after successful login
// In real Selenium POM - this class would have:
//   - WebElement locators for home page elements
//   - Methods like clickMenu(), searchProduct(), clickLogout() etc
public class HomePage extends Page{
    
    // HomePage specific fields
    private String searchBarId;
    private String menuButtonId;
    private String logoutButtonId;
    private String welcomeMessageId;
    
    // constructor
    public HomePage(String browserName) {
        super("https://www.myapp.com/home", browserName);
        this.searchBarId = "searchBar";
        this.menuButtonId = "menuBtn";
        this.logoutButtonId = "logoutBtn";
        this.welcomeMessageId = "welcomeMsg";
    }
    
    // OVERRIDING getPageTitle() with HomePage specific title
    @Override
    public String getPageTitle() {
        return "Home - MyApp";
    }

    // HomePage specific method - search for a product
    public void searchProduct(String productName) {
        System.out.println("Searching for product : " + productName
                + " using search bar id : " + searchBarId);
        // real Selenium:
        // driver.findElement(By.id(searchBarId)).sendKeys(productName);
        // driver.findElement(By.id(searchBarId)).sendKeys(Keys.ENTER);
    }

    // HomePage specific method - click on menu
    public void clickMenu() {
        System.out.println("Clicking menu button with id : " + menuButtonId);
        // real Selenium:
        // driver.findElement(By.id(menuButtonId)).click();
    }

    // HomePage specific method - logout
    public void clickLogout() {
        System.out.println("Clicking logout button with id : " + logoutButtonId);
        // real Selenium:
        // driver.findElement(By.id(logoutButtonId)).click();
    }

    // HomePage specific method - get welcome message text
    public String getWelcomeMessage() {
        String message = "Welcome back, User!"; // simulated
        System.out.println("Welcome message found : " + message);
        // real Selenium:
        // return driver.findElement(By.id(welcomeMessageId)).getText();
        return message;
    }

    // override isPageLoaded with HomePage specific verification
    @Override
    public boolean isPageLoaded() {
        System.out.println("Verifying Home page is loaded...");
        System.out.println("Checking welcome message exists...");
        System.out.println("Home page is loaded and ready!");
        return true;
        // real Selenium:
        // return driver.findElement(By.id(welcomeMessageId)).isDisplayed();
    }

}
