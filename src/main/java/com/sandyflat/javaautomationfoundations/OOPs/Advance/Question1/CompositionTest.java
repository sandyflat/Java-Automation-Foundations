/*
Design a small class structure for a Selenium-like framework: an interface 
Element with methods click() and getText(). Create classes Button and Link 
implementing this interface. Then create a class Page that has a list of 
Element objects and a method to click all of them (practice composition + 
polymorphism together).
*/
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question1;

public class CompositionTest {
    
    public static void main(String[] args) {
        
        // ──────────────────────────────────────────
        // STEP 1 - Create individual elements
        // Button, Link, InputField all implement Element
        // ──────────────────────────────────────────
        System.out.println("=== Step 1 - Creating Elements ===");

        // creating Buttons
        Button loginBtn = new Button("Login", "loginBtn",
                true, true, "submit");
        Button cancelBtn = new Button("Cancel", "cancelBtn",
                true, true, "button");
        Button disabledBtn = new Button("Disabled Button", "disabledBtn",
                true, false, "button"); // disabled button

        // creating Links
        Link forgotPasswordLink = new Link(
                "Forgot Password",
                "https://myapp.com/forgot",
                "forgotLink");
        Link signupLink = new Link(
                "Sign Up",
                "https://myapp.com/signup",
                "signupLink",
                true, true, true); // opens new tab

        // creating InputFields
        InputField usernameField = new InputField("Enter Username", "usernameField");
        InputField passwordField = new InputField("Enter Password", "passwordField");

        System.out.println("All elements created successfully!");
        System.out.println("---");

        // ──────────────────────────────────────────
        // STEP 2 - Use elements individually
        // Testing each element on its own
        // ──────────────────────────────────────────
        System.out.println("=== Step 2 - Using Elements Individually ===");

        // Button specific actions
        loginBtn.click();
        System.out.println("---");
        loginBtn.submit();
        System.out.println("---");

        // Link specific actions
        forgotPasswordLink.click();
        forgotPasswordLink.getHref();
        System.out.println("---");

        // InputField specific actions
        usernameField.typeText("sandip@test.com");
        passwordField.typeText("password123");
        System.out.println("---");

        // ──────────────────────────────────────────
        // STEP 3 - Create WebPage and add elements
        // THIS IS COMPOSITION - Page HAS-A list of Elements
        // ──────────────────────────────────────────
        System.out.println("=== Step 3 - Creating WebPage (Composition) ===");

        // create the login page
        WebPage loginWebPage = new WebPage(
                "Login Page",
                "https://myapp.com/login");

        // add elements to the page - composition in action
        // Page now CONTAINS these elements
        loginWebPage.addElement(usernameField);
        loginWebPage.addElement(passwordField);
        loginWebPage.addElement(loginBtn);
        loginWebPage.addElement(cancelBtn);
        loginWebPage.addElement(disabledBtn);
        loginWebPage.addElement(forgotPasswordLink);
        loginWebPage.addElement(signupLink);

        System.out.println("Total elements on page : "
                + loginWebPage.getElementCount());
        System.out.println("---");

        // ──────────────────────────────────────────
        // STEP 4 - Print element status
        // See all elements, their type, visible/enabled status
        // ──────────────────────────────────────────
        System.out.println("=== Step 4 - Element Status ===");
        loginWebPage.printElementStatus();
        System.out.println("---");

        // ──────────────────────────────────────────
        // STEP 5 - Print all element texts
        // Polymorphism - each element's getText() called
        // ──────────────────────────────────────────
        System.out.println("=== Step 5 - All Element Texts ===");
        loginWebPage.printAllElementTexts();
        System.out.println("---");

        // ──────────────────────────────────────────
        // STEP 6 - CLICK ALL ELEMENTS
        // THIS IS THE KEY PART ASKED IN THE QUESTION
        // Composition + Polymorphism working together
        // Page loops through its list of Elements
        // Each element's OWN click() is called automatically
        // Button.click() → "Clicking Button..."
        // Link.click()   → "Clicking Link... Navigating to URL..."
        // InputField.click() → "Clicking InputField..."
        // ──────────────────────────────────────────
        System.out.println("=== Step 6 - Click ALL Elements ===");
        loginWebPage.clickAllElements();
        System.out.println("---");

        // ──────────────────────────────────────────
        // STEP 7 - Click only ENABLED elements
        // Skips disabled button automatically
        // ──────────────────────────────────────────
        System.out.println("=== Step 7 - Click Only Enabled Elements ===");
        loginWebPage.clickAllEnabledElements();
        System.out.println("---");

        // ──────────────────────────────────────────
        // STEP 8 - Find and click element by text
        // Simulates findElement(By.linkText("...")).click()
        // ──────────────────────────────────────────
        System.out.println("=== Step 8 - Click Element by Text ===");
        loginWebPage.clickElementByText("Login");
        System.out.println("---");
        loginWebPage.clickElementByText("Forgot Password");
        System.out.println("---");
        loginWebPage.clickElementByText("NonExistentElement");
        System.out.println("---");

        // ──────────────────────────────────────────
        // STEP 9 - Highlight all elements
        // Uses default method from Element interface
        // ──────────────────────────────────────────
        System.out.println("=== Step 9 - Highlight All Elements ===");
        loginWebPage.highlightAllElements();
        System.out.println("---");

        // ──────────────────────────────────────────
        // STEP 10 - Polymorphism with Element reference
        // Same as Animal animal = new Dog()
        // Element reference holding Button or Link object
        // ──────────────────────────────────────────
        System.out.println("=== Step 10 - Element Reference (Polymorphism) ===");

        // Element reference - can hold any implementing class
        Element element1 = new Button("Submit", "submitBtn");
        Element element2 = new Link("Home",
                "https://myapp.com/home", "homeLink");
        Element element3 = new InputField("Search", "searchField");

        // calling click() on Element reference
        // Java automatically calls the right click() at runtime
        element1.click(); // calls Button's click()
        System.out.println("---");
        element2.click(); // calls Link's click()
        System.out.println("---");
        element3.click(); // calls InputField's click()
        System.out.println("---");

        // ──────────────────────────────────────────
        // STEP 11 - Method accepting Element type
        // Works for Button, Link, InputField - any Element
        // ──────────────────────────────────────────
        System.out.println("=== Step 11 - Method with Element parameter ===");

        inspectElement(new Button("Delete", "deleteBtn"));
        inspectElement(new Link("Contact Us",
                "https://myapp.com/contact", "contactLink"));
        inspectElement(new InputField("Email Address", "emailField"));
    }

    // utility method accepting Element interface type
    // works for ANY element - Button, Link, InputField
    // or any future element class that implements Element
    // This pattern is used everywhere in real Selenium frameworks
    public static void inspectElement(Element element) {
        System.out.println("Inspecting element...");
        System.out.println("Type      : "
                + element.getClass().getSimpleName());
        System.out.println("Text      : " + element.getText());
        System.out.println("Displayed : " + element.isDisplayed());
        System.out.println("Enabled   : " + element.isEnabled());
        element.highlight(); // default method from interface
        System.out.println("---");
    }

}
