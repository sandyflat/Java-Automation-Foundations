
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
    }

}
