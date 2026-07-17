
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question1;

import java.util.ArrayList;
import java.util.List;

// WebPage class demonstrates COMPOSITION
// WebPage HAS-A list of Element objects
// WebPage contains multiple elements inside it
// This is exactly how Selenium's Page Object Model works
// A Page class holds WebElements as fields and operates on them
// We name it WebPage to avoid conflict with Page class from Q9
public class WebPage {
    
    // ── COMPOSITION ─────────────────────────────────────────────
    // WebPage HAS-A list of Elements (Buttons, Links, InputFields)
    // This is the composition - WebPage CONTAINS Element objects
    // List<Element> can hold Button, Link, InputField - polymorphism
    private List<Element> elements;

    // WebPage also HAS-A page title and URL
    private String pageTitle;
    private String pageUrl;

    // constructor
    public WebPage(String pageTitle, String pageUrl) {
        this.pageTitle = pageTitle;
        this.pageUrl = pageUrl;
        // initialize the list - empty at start
        this.elements = new ArrayList<>();
    }

    // ── ELEMENT MANAGEMENT METHODS ──────────────────────────────

    // add any Element (Button, Link, InputField) to the page
    // accepts Element interface type - works for any implementing class
    public void addElement(Element element) {
        elements.add(element);
        System.out.println("Added element [" + element.getText()
                + "] to page [" + pageTitle + "]");
    }

    // remove element from page by text
    public void removeElement(String elementText) {
        elements.removeIf(e -> e.getText().equals(elementText));
        System.out.println("Removed element [" + elementText
                + "] from page [" + pageTitle + "]");
    }

    // get total count of elements on page
    public int getElementCount() {
        return elements.size();
    }

    // ── CORE METHOD - Click All Elements ────────────────────────

    // THIS IS THE KEY METHOD ASKED IN THE QUESTION
    // clicks ALL elements on the page one by one
    // demonstrates COMPOSITION + POLYMORPHISM together
    // Page HAS-A list of Elements (composition)
    // Each element's own click() is called (polymorphism)
    // Button.click(), Link.click(), InputField.click() - each runs correctly
    public void clickAllElements() {
        System.out.println("=== Clicking ALL elements on page : "
                + pageTitle + " ===");
        System.out.println("Total elements found : " + elements.size());
        System.out.println("---");

        // loop through all elements - polymorphism in action
        // does not matter if Button, Link or InputField
        // each element's OWN click() method runs automatically
        for (int i = 0; i < elements.size(); i++) {
            Element element = elements.get(i);
            System.out.println("Element " + (i + 1) + " of "
                    + elements.size() + " :");
            element.click(); // polymorphism - right click() called
            System.out.println("---");
        }

        System.out.println("All elements clicked on page : " + pageTitle);
    }

    // ── OTHER PAGE ACTION METHODS ────────────────────────────────

    // click only elements that are displayed AND enabled
    // simulates safe clicking in real Selenium frameworks
    public void clickAllEnabledElements() {
        System.out.println("=== Clicking only ENABLED elements on : "
                + pageTitle + " ===");
        int clickedCount = 0;

        for (Element element : elements) {
            if (element.isDisplayed() && element.isEnabled()) {
                element.click(); // polymorphism
                clickedCount++;
                System.out.println("---");
            } else {
                System.out.println("Skipping disabled/hidden element : ["
                        + element.getText() + "]");
            }
        }

        System.out.println("Clicked " + clickedCount
                + " out of " + elements.size() + " elements");
    }

    // get text of ALL elements on page
    // simulates getting all text from a page in Selenium
    public void printAllElementTexts() {
        System.out.println("=== All element texts on page : "
                + pageTitle + " ===");

        for (int i = 0; i < elements.size(); i++) {
            System.out.println("Element " + (i + 1) + " : ["
                    + elements.get(i).getText() + "]");
            // polymorphism - each element returns its own getText()
            // Button returns button label
            // Link returns anchor text
            // InputField returns placeholder or typed value
        }
    }

    // highlight all elements on page
    // uses default method from Element interface
    public void highlightAllElements() {
        System.out.println("=== Highlighting all elements on : "
                + pageTitle + " ===");
        for (Element element : elements) {
            element.highlight(); // default method from Element interface
        }
    }

    // check all elements and print their status
    // useful for debugging - see which elements are visible/enabled
    public void printElementStatus() {
        System.out.println("=== Element Status on page : "
                + pageTitle + " ===");
        System.out.printf("%-5s %-20s %-15s %-12s %-12s%n",
                "No.", "Element Text", "Type",
                "Displayed?", "Enabled?");
        System.out.println("-".repeat(68));

        for (int i = 0; i < elements.size(); i++) {
            Element element = elements.get(i);
            System.out.printf("%-5s %-20s %-15s %-12s %-12s%n",
                    (i + 1),
                    element.getText(),
                    element.getClass().getSimpleName(),
                    element.isDisplayed() ? "YES" : "NO",
                    element.isEnabled() ? "YES" : "NO");
        }
    }

    // find element by text and click it
    // simulates driver.findElement(By.linkText("...")).click()
    public void clickElementByText(String text) {
        System.out.println("Finding and clicking element with text : ["
                + text + "]");
        boolean found = false;

        for (Element element : elements) {
            if (element.getText().equals(text)) {
                element.click(); // polymorphism
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Element with text [" + text
                    + "] NOT FOUND on page : " + pageTitle);
        }
    }

    // getters
    public String getPageTitle() {
        return pageTitle;
    }

    public String getPageUrl() {
        return pageUrl;
    }

    public List<Element> getElements() {
        return elements;
    }

}
