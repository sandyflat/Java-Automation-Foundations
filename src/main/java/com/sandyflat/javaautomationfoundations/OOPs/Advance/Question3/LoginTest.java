
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question3;

// LoginTest extends BaseTest
// Gets setup() teardown() and all utility methods FREE
// Only needs to implement runTest() with login specific steps
//
// In real TestNG framework this class would have:
// @Test annotation on runTest()
// and BaseTest would have @BeforeMethod on setup()
// and @AfterMethod on teardown()
public class LoginTest extends BaseTest{
    
    // LoginTest specific fields
    private String username;
    private String password;
    private String loginUrl;
    private String expectedDashboardTitle;

    // constructor
    public LoginTest(String username,
                     String password,
                     String browserName) {
        // calling BaseTest constructor with test name and browser
        super("LoginTest", browserName);
        this.username = username;
        this.password = password;
        this.loginUrl = "https://myapp.com/login";
        this.expectedDashboardTitle = "Dashboard - MyApp";
    }

    // implementing the ABSTRACT method from BaseTest
    // this is LoginTest's OWN specific test steps
    // only these steps are unique to login - everything else is inherited
    @Override
    public void runTest() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║         RUNNING LOGIN TEST           ║");
        System.out.println("╚══════════════════════════════════════╝");

        // step 1 - navigate to login page
        // using inherited navigateTo() from BaseTest
        navigateTo(loginUrl);

        // step 2 - wait for login form to load
        // using inherited waitForElement() from BaseTest
        waitForElement("loginForm", 10);

        // step 3 - enter username
        // using inherited typeText() from BaseTest
        typeText("usernameField", username);

        // step 4 - enter password
        typeText("passwordField", password);

        // step 5 - click login button
        // using inherited clickElement() from BaseTest
        clickElement("loginButton");

        // step 6 - wait for dashboard to load
        waitForElement("dashboardTitle", 10);

        // step 7 - verify dashboard title
        // using inherited assertEquals() from BaseTest
        String actualTitle = getElementText("dashboardTitle");
        assertEquals(actualTitle,
                     expectedDashboardTitle,
                     "Verify dashboard title after login");

        // step 8 - verify user is logged in
        String welcomeText = getElementText("welcomeMessage");
        System.out.println("Login successful - welcome message : "
                + welcomeText);

        // step 9 - take screenshot of successful login
        takeScreenshot("login_success");

        System.out.println("Login test steps completed!");
    }

}
