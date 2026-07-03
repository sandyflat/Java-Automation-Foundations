
/*
Create a class Browser with a method launch(). Create two subclasses 
ChromeBrowser and FirefoxBrowser that override launch() with their own message. 
(Practice for inheritance — relates to WebDriver concept)
*/
package com.sandyflat.javaautomationfoundations.OOPs.Basic.Question2;

// Parent class - General Browser
// This is like WebDriver in Selenium
public class Browser {
    
    // This method will be overridden by its child class
    public void launch(){
        System.out.println("Launching a browser.....");
    }

}
