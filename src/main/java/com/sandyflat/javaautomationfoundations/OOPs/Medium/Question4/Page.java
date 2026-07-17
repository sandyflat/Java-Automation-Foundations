
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question4;

// Page is the PARENT class - represents any page in a web application
// In real Selenium framework this is called BasePage
// It contains common things that EVERY page has
// Every page has a title, URL, and some common actions
public class Page {
    
    // common fields every page has
    private String url;
    private String browserName;
    
    //Constructor
    public Page(String url, String browserName){
        this.url = url;
        this.browserName = browserName;
    }
    
    // getters
    public String getUrl(){
        return url;
    }
    
    public String getBrowserName(){
        return browserName;
    }
    
    // This method will be overridden by each child page class
    // Every page has a title but each page has DIFFERENT title
    // LoginPage title → "Login - MyApp"
    // HomePage title  → "Home - MyApp"
    // So each child must override this with their own title
    public String getPageTitle(){
        return "Generic Page Title";
    }
    
    // common method - every page can be opened in browser
    // this is SHARED by all pages - no need to override
    // in real Selenium this would do driver.get(url)
    public void openPage() {
        System.out.println("Opening page in " + browserName + "...");
        System.out.println("Navigating to URL : " + url);
        System.out.println("Page Title : " + getPageTitle());
        System.out.println("Page opened successfully!");
    }
    
    // common method - every page can take screenshot
    // shared by all child pages - in real Selenium this captures screenshot
    public void takeScreenshot() {
        System.out.println("Taking screenshot of : " + getPageTitle());
        System.out.println("Screenshot saved as : "
                + getPageTitle().replace(" ", "_") + ".png");
    }
    
     // common method - every page can be refreshed
    public void refreshPage() {
        System.out.println("Refreshing page : " + getPageTitle());
        System.out.println(getPageTitle() + " has been refreshed.");
    }

    // common method - verify page is loaded
    // child classes can override this for specific verification
    public boolean isPageLoaded() {
        System.out.println("Checking if " + getPageTitle() + " is loaded...");
        return true; // in real Selenium checks driver.getTitle() etc
    }
}
