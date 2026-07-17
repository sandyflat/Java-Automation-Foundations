
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question3;

// BaseTest is the TEMPLATE
// It defines the complete structure of how every test runs
// Concrete methods = common steps shared by all tests
// Abstract method = the specific test steps each test writes itself
//
// In real TestNG framework:
// @BeforeMethod  = setup()
// @AfterMethod   = teardown()
// @Test          = runTest()
public abstract class BaseTest {
    
    // ── SHARED FIELDS ────────────────────────────────────────────
    // every test class gets these fields automatically
    // through inheritance - no need to declare in each test class

    // simulating WebDriver - in real Selenium this would be
    // protected WebDriver driver;
    protected String driver; // using String to simulate without Selenium

    protected String browserName;
    protected String testName;
    protected String environment;
    protected long testStartTime;
    protected long testEndTime;
    protected boolean testPassed;
    protected String screenshotPath;

    // constructor - sets common defaults
    public BaseTest(String testName, String browserName) {
        this.testName      = testName;
        this.browserName   = browserName;
        this.environment   = "staging"; // default environment
        this.testPassed    = false;
        this.screenshotPath = "";
    }

    // ── CONCRETE METHOD 1 - setup() ─────────────────────────────
    // COMMON to ALL tests - written once here - all tests get it free
    // In real TestNG this has @BeforeMethod annotation
    // Runs automatically BEFORE every test method
    public void setup() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║           TEST SETUP                 ║");
        System.out.println("╚══════════════════════════════════════╝");

        testStartTime = System.currentTimeMillis();

        System.out.println("Test Name    : " + testName);
        System.out.println("Browser      : " + browserName);
        System.out.println("Environment  : " + environment);
        System.out.println("Start Time   : " + testStartTime);

        // step 1 - initialize WebDriver
        initializeDriver();

        // step 2 - maximize browser window
        maximize();

        // step 3 - set implicit wait
        setImplicitWait(10);

        // step 4 - clear cookies
        clearCookies();

        System.out.println("Setup completed successfully!");
        System.out.println("---");
    }

    // ── CONCRETE METHOD 2 - teardown() ──────────────────────────
    // COMMON to ALL tests - written once here
    // In real TestNG this has @AfterMethod annotation
    // Runs automatically AFTER every test method
    public void teardown() {
        System.out.println("---");
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║           TEST TEARDOWN              ║");
        System.out.println("╚══════════════════════════════════════╝");

        testEndTime = System.currentTimeMillis();
        long duration = testEndTime - testStartTime;

        // take screenshot if test failed
        if (!testPassed) {
            takeScreenshot(testName + "_FAILED");
        }

        // log test result
        logTestResult(duration);

        // close browser
        closeDriver();

        System.out.println("Teardown completed!");
        System.out.println("╔══════════════════════════════════════╗");
        if (testPassed) {
            System.out.println("║   ✓ TEST PASSED : " + testName);
        } else {
            System.out.println("║   ✗ TEST FAILED : " + testName);
        }
        System.out.println("║   Duration : " + duration + "ms");
        System.out.println("╚══════════════════════════════════════╝");
    }

    // ── ABSTRACT METHOD - runTest() ──────────────────────────────
    // THIS IS THE ONLY METHOD each child test must implement
    // Every test has different steps so it is abstract
    // LoginTest will enter credentials and click login
    // SignupTest will fill signup form and submit
    // ProductTest will search and add to cart
    // Each writes their own version
    public abstract void runTest();

    // ── TEMPLATE METHOD - executeTest() ─────────────────────────
    // This is THE TEMPLATE - the overall sequence
    // Nobody should override this - it is the fixed skeleton
    // Calls setup() → runTest() → teardown() in ORDER
    // This guarantees every test always:
    //   1. sets up properly before running
    //   2. runs the actual test
    //   3. cleans up after running
    //   even if runTest() throws exception - teardown always runs
    //
    // In real TestNG - @BeforeMethod, @Test, @AfterMethod
    // annotations handle this ordering automatically
    // But the concept is same
    public final void executeTest() {
        // final keyword - child classes CANNOT override this
        // template must stay fixed - only runTest() changes
        try {
            setup();          // step 1 - always same
            runTest();        // step 2 - different per test
            testPassed = true; // if runTest() completed without error
        } catch (Exception e) {
            testPassed = false;
            System.out.println("Test FAILED with exception : "
                    + e.getMessage());
        } finally {
            teardown();       // step 3 - always same, always runs
        }
    }

    // ── SHARED UTILITY METHODS ───────────────────────────────────
    // all test classes get these methods for free
    // no need to write them in each test class

    // simulating driver initialization
    // real Selenium: driver = new ChromeDriver() or FirefoxDriver()
    protected void initializeDriver() {
        this.driver = browserName + "_driver_session_"
                + (int)(Math.random() * 9000 + 1000);
        System.out.println("Driver initialized : " + driver);
        // real Selenium:
        // if (browserName.equals("chrome")) {
        //     driver = new ChromeDriver();
        // }
    }

    // simulating maximize
    // real Selenium: driver.manage().window().maximize()
    protected void maximize() {
        System.out.println("Browser window maximized.");
    }

    // simulating implicit wait
    // real Selenium:
    // driver.manage().timeouts()
    //       .implicitlyWait(Duration.ofSeconds(seconds))
    protected void setImplicitWait(int seconds) {
        System.out.println("Implicit wait set to : " + seconds + " seconds");
    }

    // simulating clear cookies
    // real Selenium: driver.manage().deleteAllCookies()
    protected void clearCookies() {
        System.out.println("All cookies cleared.");
    }

    // simulating navigate to URL
    // real Selenium: driver.get(url)
    protected void navigateTo(String url) {
        System.out.println("Navigating to : " + url);
        // real Selenium: driver.get(url);
    }

    // simulating finding and clicking an element
    // real Selenium: driver.findElement(By.id(id)).click()
    protected void clickElement(String elementId) {
        System.out.println("Clicking element with id : [" + elementId + "]");
        // real Selenium:
        // driver.findElement(By.id(elementId)).click();
    }

    // simulating typing text into a field
    // real Selenium: driver.findElement(By.id(id)).sendKeys(text)
    protected void typeText(String elementId, String text) {
        System.out.println("Typing [" + text
                + "] into element : [" + elementId + "]");
        // real Selenium:
        // driver.findElement(By.id(elementId)).sendKeys(text);
    }

    // simulating getting text from element
    // real Selenium: driver.findElement(By.id(id)).getText()
    protected String getElementText(String elementId) {
        String simulatedText = "Text from " + elementId;
        System.out.println("Getting text from [" + elementId
                + "] : " + simulatedText);
        // real Selenium:
        // return driver.findElement(By.id(elementId)).getText();
        return simulatedText;
    }

    // simulating assertion - verifies expected equals actual
    // real framework: Assert.assertEquals(actual, expected)
    protected void assertEquals(String actual,
                                 String expected,
                                 String message) {
        if (actual.equals(expected)) {
            System.out.println("✓ ASSERTION PASSED : " + message);
            System.out.println("  Expected : " + expected);
            System.out.println("  Actual   : " + actual);
        } else {
            System.out.println("✗ ASSERTION FAILED : " + message);
            System.out.println("  Expected : " + expected);
            System.out.println("  Actual   : " + actual);
            throw new RuntimeException("Assertion failed : " + message);
        }
    }

    // simulating screenshot
    // real Selenium: ((TakesScreenshot)driver)
    //                .getScreenshotAs(OutputType.FILE)
    protected void takeScreenshot(String fileName) {
        screenshotPath = "screenshots/" + fileName + ".png";
        System.out.println("Screenshot taken : " + screenshotPath);
    }

    // simulating wait for element
    // real Selenium: WebDriverWait + ExpectedConditions
    protected void waitForElement(String elementId, int seconds) {
        System.out.println("Waiting up to " + seconds
                + "s for element : [" + elementId + "]");
        // real Selenium:
        // WebDriverWait wait = new WebDriverWait(driver,
        //                         Duration.ofSeconds(seconds));
        // wait.until(ExpectedConditions
        //            .visibilityOfElementLocated(By.id(elementId)));
    }

    // log test result at end
    private void logTestResult(long duration) {
        System.out.println("Logging test result...");
        System.out.println("Test     : " + testName);
        System.out.println("Result   : " + (testPassed ? "PASSED" : "FAILED"));
        System.out.println("Duration : " + duration + "ms");
        System.out.println("Browser  : " + browserName);
        System.out.println("Env      : " + environment);
        if (!screenshotPath.isEmpty()) {
            System.out.println("Screenshot : " + screenshotPath);
        }
    }

    // simulate closing driver
    // real Selenium: driver.quit()
    private void closeDriver() {
        System.out.println("Closing browser : " + driver);
        driver = null;
        // real Selenium: driver.quit();
    }

}
