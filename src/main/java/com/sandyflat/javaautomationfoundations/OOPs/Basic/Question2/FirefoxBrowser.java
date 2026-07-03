
package com.sandyflat.javaautomationfoundations.OOPs.Basic.Question2;

// Child class 2 - FirefoxBrowser
// This is like FirefoxDriver in Selenium
public class FirefoxBrowser extends Browser{
    
    @Override
    public void launch(){
        System.out.println("Launching Firefox browser..");
        System.out.println("Firefox is ready for testing.");
    }

}
