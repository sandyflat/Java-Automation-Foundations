
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question4;

// LoginPage extends Page - LoginPage IS-A Page
// LoginPage represents the Login screen of a web application
// In real Selenium POM - this class would have:
//   - WebElement locators (By.id, By.xpath etc)
//   - Methods like enterUsername(), enterPassword(), clickLoginButton()
// For now we simulate the concept without actual Selenium code
public class LoginPage extends Page{

    // LoginPage specific fields
    private String usernameFieldId;
    private String passwordFieldId;
    private String loginButtonId;

    // constructor - calls parent constructor using super()
    public LoginPage(String browserName) {
        // passes the specific login page URL to parent constructor
        super("https://www.myapp.com/login", browserName);

        // LoginPage specific element locators
        // in real Selenium these would be used with driver.findElement(By.id(...))
        this.usernameFieldId = "username";
        this.passwordFieldId = "password";
        this.loginButtonId = "loginBtn";
    }
    
    // OVERRIDING getPageTitle() with LoginPage specific title
    // this is the key part - each page returns its own specific title
    @Override
    public String getPageTitle() {
        return "Login - MyApp";
    }

    // LoginPage specific method - only login page has this
    // simulating entering username in real Selenium
    public void enterUsername(String username) {
        System.out.println("Entering username : " + username
                + " in field with id : " + usernameFieldId);
        // real Selenium code would be:
        // driver.findElement(By.id(usernameFieldId)).sendKeys(username);
    }

    // LoginPage specific method - only login page has this
    public void enterPassword(String password) {
        System.out.println("Entering password in field with id : "
                + passwordFieldId);
        // real Selenium code:
        // driver.findElement(By.id(passwordFieldId)).sendKeys(password);
    }

    // LoginPage specific method - only login page has this
    public void clickLoginButton() {
        System.out.println("Clicking login button with id : " + loginButtonId);
        // real Selenium code:
        // driver.findElement(By.id(loginButtonId)).click();
    }

    // LoginPage specific method - perform complete login in one method
    // this is how real POM methods look - one action method
    public void login(String username, String password) {
        System.out.println("=== Performing Login ===");
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        System.out.println("Login action completed for user : " + username);
    }

    // override isPageLoaded with LoginPage specific verification
    @Override
    public boolean isPageLoaded() {
        System.out.println("Verifying Login page is loaded...");
        System.out.println("Checking login form elements exist...");
        System.out.println("Login page is loaded and ready!");
        return true;
        // real Selenium:
        // return driver.findElement(By.id(usernameFieldId)).isDisplayed();
    }
}
