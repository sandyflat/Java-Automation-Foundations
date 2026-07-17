
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question2;

// WebDriverManager class using SINGLETON PATTERN
// Only ONE instance of this class can exist in entire program
// This ensures only ONE browser session is active at a time
// In real Selenium frameworks this is one of the most important classes
public class WebDriverManager {
    
    // ── RULE 2 - Static field to hold single instance ───────────
    // static - belongs to class, not to any object
    // private - nobody outside can access this directly
    // null - not created yet (lazy initialization)
    // volatile - ensures thread safety in parallel execution
    //            (when multiple tests run simultaneously)
    //            volatile means every thread reads fresh value
    //            not a cached value from their own memory
    private static volatile WebDriverManager instance = null;

    // simulating WebDriver fields
    // in real Selenium these would be actual WebDriver objects
    private String browserName;
    private String browserVersion;
    private boolean isDriverActive;
    private int sessionId; // simulating unique session ID
    private String currentUrl;
    private String currentTitle;

    // ── RULE 1 - Private Constructor ────────────────────────────
    // private constructor - NOBODY can do new WebDriverManager()
    // from outside this class
    // this is the KEY to singleton - blocking direct instantiation
    private WebDriverManager() {
        System.out.println("WebDriverManager instance CREATED");
        System.out.println("(This message should appear only ONCE)");
        this.browserName = "not initialized";
        this.browserVersion = "not initialized";
        this.isDriverActive = false;
        this.sessionId = 0;
        this.currentUrl = "";
        this.currentTitle = "";
    }

    // ── RULE 3 - Public Static method to get instance ───────────
    // THIS IS THE ONLY WAY to get WebDriverManager object
    // synchronized keyword ensures thread safety
    // only ONE thread can enter this method at a time
    // prevents two threads creating two instances simultaneously
    // in parallel test execution
    public static synchronized WebDriverManager getInstance() {
        // double-checked locking pattern
        // outer check - avoids synchronization every time (performance)
        // inner check - ensures only one instance in multi-thread
        if (instance == null) {
            // synchronized block - only ONE thread enters at a time
            synchronized (WebDriverManager.class) {
                if (instance == null) { // inner check
                    instance = new WebDriverManager();
                }
            }
        }
        return instance; // always returns same instance
    }

    // ── DRIVER INITIALIZATION METHODS ───────────────────────────

    // initialize Chrome browser
    // in real Selenium:
    // driver = new ChromeDriver();
    // driver.manage().window().maximize();
    public void initChrome() {
        this.browserName = "Chrome";
        this.browserVersion = "120.0";
        this.isDriverActive = true;
        this.sessionId = generateSessionId();
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║  Chrome Driver Initialized!      ║");
        System.out.println("║  Browser  : " + browserName
                + "               ║");
        System.out.println("║  Version  : " + browserVersion
                + "           ║");
        System.out.println("║  Session  : " + sessionId
                + "            ║");
        System.out.println("╚══════════════════════════════════╝");
        // real Selenium code:
        // WebDriverManager.chromedriver().setup();
        // driver = new ChromeDriver();
        // driver.manage().window().maximize();
        // driver.manage().timeouts()
        //       .implicitlyWait(Duration.ofSeconds(10));
    }

    // initialize Firefox browser
    public void initFirefox() {
        this.browserName = "Firefox";
        this.browserVersion = "119.0";
        this.isDriverActive = true;
        this.sessionId = generateSessionId();
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║  Firefox Driver Initialized!     ║");
        System.out.println("║  Browser  : " + browserName
                + "              ║");
        System.out.println("║  Version  : " + browserVersion
                + "           ║");
        System.out.println("║  Session  : " + sessionId
                + "            ║");
        System.out.println("╚══════════════════════════════════╝");
        // real Selenium:
        // driver = new FirefoxDriver();
    }

    // initialize browser based on config
    // this is exactly how real frameworks work
    // browser type comes from config file or command line argument
    public void initBrowser(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                initChrome();
                break;
            case "firefox":
                initFirefox();
                break;
            default:
                System.out.println("Unknown browser : " + browser
                        + ". Defaulting to Chrome.");
                initChrome();
        }
    }

    // ── BROWSER ACTION METHODS ───────────────────────────────────
    // these simulate real Selenium WebDriver methods

    // navigate to URL
    // real Selenium: driver.get(url)
    public void get(String url) {
        if (!isDriverActive) {
            System.out.println("Driver not initialized! Call initBrowser() first.");
            return;
        }
        this.currentUrl = url;
        this.currentTitle = extractTitleFromUrl(url);
        System.out.println("Navigating to : " + url);
        System.out.println("Page Title    : " + currentTitle);
        // real Selenium: driver.get(url);
    }

    // get current URL
    // real Selenium: driver.getCurrentUrl()
    public String getCurrentUrl() {
        System.out.println("Current URL : " + currentUrl);
        return currentUrl;
    }

    // get page title
    // real Selenium: driver.getTitle()
    public String getTitle() {
        System.out.println("Page Title : " + currentTitle);
        return currentTitle;
    }

    // take screenshot
    // real Selenium: ((TakesScreenshot)driver)
    //                .getScreenshotAs(OutputType.FILE)
    public void takeScreenshot(String fileName) {
        System.out.println("Taking screenshot : " + fileName + ".png");
        System.out.println("Screenshot saved!");
    }

    // maximize window
    // real Selenium: driver.manage().window().maximize()
    public void maximize() {
        System.out.println("Browser window maximized.");
    }

    // quit and close browser
    // real Selenium: driver.quit()
    public void quit() {
        if (!isDriverActive) {
            System.out.println("Driver already closed or not initialized.");
            return;
        }
        System.out.println("Closing browser...");
        System.out.println("Session " + sessionId + " terminated.");
        this.isDriverActive = false;
        this.browserName = "not initialized";
        this.sessionId = 0;
        this.currentUrl = "";
        this.currentTitle = "";
        // real Selenium: driver.quit();
    }

    // ── STATUS METHODS ───────────────────────────────────────────

    public boolean isDriverActive() {
        return isDriverActive;
    }

    public String getBrowserName() {
        return browserName;
    }

    public int getSessionId() {
        return sessionId;
    }

    // print current driver status
    public void printStatus() {
        System.out.println("======= WebDriver Status =======");
        System.out.println("Instance ID  : "
                + System.identityHashCode(this));
        System.out.println("Browser      : " + browserName);
        System.out.println("Version      : " + browserVersion);
        System.out.println("Session ID   : " + sessionId);
        System.out.println("Active       : " + isDriverActive);
        System.out.println("Current URL  : " + currentUrl);
        System.out.println("================================");
    }

    // ── PRIVATE HELPER METHODS ───────────────────────────────────

    // generates a random session ID (simulating real session)
    private int generateSessionId() {
        return (int) (Math.random() * 90000) + 10000;
    }

    // extracts a page title from URL for simulation
    private String extractTitleFromUrl(String url) {
        if (url.contains("login")) return "Login - MyApp";
        if (url.contains("home")) return "Home - MyApp";
        if (url.contains("google")) return "Google";
        if (url.contains("github")) return "GitHub";
        return "Page - " + url;
    }

}
