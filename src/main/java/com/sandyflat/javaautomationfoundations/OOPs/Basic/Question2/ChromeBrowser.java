
package com.sandyflat.javaautomationfoundations.OOPs.Basic.Question2;

// Child class 1 - ChromeBrowser
// This is like ChromeDriver in Selenium
// extends keyword means ChromeBrowser IS-A Browser (inheritance)
public class ChromeBrowser extends Browser{

    // @Override means we are replacing parent's launch() with our own version
    @Override
    public void launch(){
        System.out.println("Launching Chrome browser.....");
        System.out.println("ChromeBrowser is ready for testing");
    }
}
