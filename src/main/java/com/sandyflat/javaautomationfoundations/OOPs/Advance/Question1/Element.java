package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question1;

// Element interface represents ANY element on a web page
// This is our simplified version of Selenium's WebElement interface
// Any class that implements Element MUST provide click() and getText()
// Button, Link, Checkbox, Dropdown, InputField - all are Elements
// All of them implement this interface
public interface Element {
    
    // every element must be clickable
    // Button clicks differently than Link clicks differently than Checkbox
    // but ALL of them must have click()
    void click();

    // every element must be able to return its text
    // Button text = "Submit", Link text = "Click Here" etc
    String getText();

    // every element must know if it is displayed on screen
    // simulates Selenium's WebElement.isDisplayed()
    boolean isDisplayed();

    // every element must know if it is enabled (clickable or not)
    // simulates Selenium's WebElement.isEnabled()
    boolean isEnabled();

    // default method - every element can highlight itself
    // useful for debugging - highlights element in browser
    // simulates a common utility in Selenium frameworks
    default void highlight() {
        System.out.println("Highlighting element : [" + getText() + "]");
        // in real Selenium this would use JavascriptExecutor to
        // add a yellow border around the element
        // ((JavascriptExecutor) driver).executeScript(
        //     "arguments[0].style.border='3px solid yellow'", element);
    }

    // default method - every element can wait and then click
    // simulates waitAndClick utility in real frameworks
    default void waitAndClick(int waitSeconds) {
        System.out.println("Waiting " + waitSeconds
                + " seconds before clicking [" + getText() + "]");
        click(); // calls the implementing class's click()
    }
    
}
