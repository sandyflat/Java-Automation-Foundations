/*
Create a class Browser with a method launch(). Create two subclasses 
ChromeBrowser and FirefoxBrowser that override launch() with their own message. 
(Practice for inheritance — relates to WebDriver concept)
*/
package com.sandyflat.javaautomationfoundations.OOPs.Basic.Question2;

public class BrowserTest {
    
    public static void main(String[] args){
        
        // Normal way - child class reference
        ChromeBrowser chromeBrowser = new ChromeBrowser();
        chromeBrowser.launch();
        
        System.out.println("----------");
        
        FirefoxBrowser firefoxBrowser = new FirefoxBrowser();
        firefoxBrowser.launch();
        
        System.out.println("------------");
        
        // THIS IS THE IMPORTANT PART - relates directly to Selenium
        // Parent class reference holding child class object
        // This is EXACTLY how Selenium does it
        // WebDriver driver = new ChromeDriver(); works same way
        
        Browser browser1 = new ChromeBrowser();
        browser1.launch();
        
        System.out.println("------------");
        
        Browser browser2 = new FirefoxBrowser();
        browser2.launch();
        
        System.out.println("-------------");
        
        // MOST IMPORTANT - this is how real Selenium frameworks work
        // You can switch browser just by changing one line
        // Everything else in your code stays same
        
        String browserName = "chrome"; // Imagine this comes from config file
        
        Browser driver = getBrowser(browserName);
        driver.launch();  
        
    }
        // This method returns different browser based on config
        // This is exactly Factory Pattern used in Selenium frameworks
        // You will learn Factory Pattern later - but see how it connects here
    
    public static Browser getBrowser(String browserName){
        if(browserName.equals("chrome")){
            return new ChromeBrowser();
        }else if(browserName.equals("firefox")){
            return new FirefoxBrowser();
        }else {
            return new Browser();
        }
    }
    

}
