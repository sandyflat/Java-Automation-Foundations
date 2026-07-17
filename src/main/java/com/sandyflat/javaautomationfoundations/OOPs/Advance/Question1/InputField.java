
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question1;

// InputField represents a text input element on web page
// Like <input type="text" id="username">
// Adding this to show the pattern is easily extendable
// Any new element type just needs to implement Element interface
public class InputField implements Element{
    
    private String placeholder;   // placeholder text
    private String fieldId;       // HTML id
    private String currentValue;  // current text in field
    private boolean isDisplayed;
    private boolean isEnabled;

    public InputField(String placeholder, String fieldId) {
        this.placeholder = placeholder;
        this.fieldId = fieldId;
        this.currentValue = "";
        this.isDisplayed = true;
        this.isEnabled = true;
    }

    // InputField click - just focuses on the field
    @Override
    public void click() {
        System.out.println("Clicking InputField : [" + placeholder + "]");
        System.out.println("Input field is now focused.");
        // real Selenium: driver.findElement(By.id(fieldId)).click();
    }

    // InputField getText - returns current value typed in field
    @Override
    public String getText() {
        return currentValue.isEmpty() ? placeholder : currentValue;
    }

    @Override
    public boolean isDisplayed() {
        return isDisplayed;
    }

    @Override
    public boolean isEnabled() {
        return isEnabled;
    }

    // InputField specific method - type text into field
    // simulates sendKeys() in Selenium
    public void typeText(String text) {
        this.currentValue = text;
        System.out.println("Typing [" + text
                + "] into field [" + placeholder + "]");
        System.out.println("Field ID : " + fieldId);
        // real Selenium:
        // driver.findElement(By.id(fieldId)).sendKeys(text);
    }

    // InputField specific method - clear the field
    public void clear() {
        System.out.println("Clearing field : [" + placeholder + "]");
        this.currentValue = "";
        // real Selenium: driver.findElement(By.id(fieldId)).clear();
    }

}
