
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question1;

// Button represents a button element on a web page
// Like <button>Submit</button> or <input type="button" value="Login">
// In real Selenium you find this with:
// WebElement btn = driver.findElement(By.id("submitBtn"));
public class Button implements Element{
    
    // Button specific fields
    private String buttonText;    // text displayed on button
    private String buttonId;      // HTML id attribute
    private boolean isDisplayed;  // is button visible on page
    private boolean isEnabled;    // is button clickable
    private String buttonType;    // submit, reset, button

    // constructor
    public Button(String buttonText,
                  String buttonId,
                  boolean isDisplayed,
                  boolean isEnabled,
                  String buttonType) {
        this.buttonText = buttonText;
        this.buttonId = buttonId;
        this.isDisplayed = isDisplayed;
        this.isEnabled = isEnabled;
        this.buttonType = buttonType;
    }

    // simplified constructor for quick creation
    public Button(String buttonText, String buttonId) {
        this.buttonText = buttonText;
        this.buttonId = buttonId;
        this.isDisplayed = true;  // default visible
        this.isEnabled = true;    // default enabled
        this.buttonType = "button";
    }

    // ── IMPLEMENTING Element INTERFACE METHODS ──────────────

    // Button's own click behavior
    // simulates driver.findElement(By.id(buttonId)).click()
    @Override
    public void click() {
        if (!isDisplayed) {
            System.out.println("Cannot click Button [" + buttonText
                    + "] - Element is NOT displayed!");
            return;
        }
        if (!isEnabled) {
            System.out.println("Cannot click Button [" + buttonText
                    + "] - Element is NOT enabled!");
            return;
        }
        System.out.println("Clicking Button   : [" + buttonText + "]");
        System.out.println("Button ID         : " + buttonId);
        System.out.println("Button Type       : " + buttonType);
        System.out.println("Button [" + buttonText + "] clicked successfully!");
        // real Selenium: driver.findElement(By.id(buttonId)).click();
    }

    // Button's getText - returns button label text
    // real Selenium: driver.findElement(By.id(buttonId)).getText()
    @Override
    public String getText() {
        return buttonText;
    }

    @Override
    public boolean isDisplayed() {
        return isDisplayed;
    }

    @Override
    public boolean isEnabled() {
        return isEnabled;
    }

    // ── BUTTON SPECIFIC METHODS ──────────────────────────────

    // Button has its own extra method - get button type
    public String getButtonType() {
        return buttonType;
    }

    // Button specific method - submit a form
    public void submit() {
        System.out.println("Submitting form using button : [" + buttonText + "]");
        click();
        // real Selenium: driver.findElement(By.id(buttonId)).submit();
    }

}
