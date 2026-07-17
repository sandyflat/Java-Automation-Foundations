
package com.sandyflat.javaautomationfoundations.OOPs.Advance.Question1;

// Link represents an anchor/hyperlink element on a web page
// Like <a href="https://example.com">Click Here</a>
// In real Selenium you find this with:
// WebElement link = driver.findElement(By.linkText("Click Here"));
public class Link implements Element{
    
    // Link specific fields
    private String linkText;      // visible text of link
    private String href;          // URL the link points to
    private String linkId;        // HTML id attribute
    private boolean isDisplayed;
    private boolean isEnabled;
    private boolean opensNewTab;  // does link open in new tab?

    // constructor
    public Link(String linkText,
                String href,
                String linkId,
                boolean isDisplayed,
                boolean isEnabled,
                boolean opensNewTab) {
        this.linkText = linkText;
        this.href = href;
        this.linkId = linkId;
        this.isDisplayed = isDisplayed;
        this.isEnabled = isEnabled;
        this.opensNewTab = opensNewTab;
    }

    // simplified constructor
    public Link(String linkText, String href, String linkId) {
        this.linkText = linkText;
        this.href = href;
        this.linkId = linkId;
        this.isDisplayed = true;
        this.isEnabled = true;
        this.opensNewTab = false;
    }

    // ── IMPLEMENTING Element INTERFACE METHODS ──────────────

    // Link's own click behavior - navigates to href
    // simulates driver.findElement(By.linkText(linkText)).click()
    @Override
    public void click() {
        if (!isDisplayed) {
            System.out.println("Cannot click Link [" + linkText
                    + "] - Element is NOT displayed!");
            return;
        }
        if (!isEnabled) {
            System.out.println("Cannot click Link [" + linkText
                    + "] - Element is NOT enabled!");
            return;
        }
        System.out.println("Clicking Link     : [" + linkText + "]");
        System.out.println("Link ID           : " + linkId);
        System.out.println("Navigating to URL : " + href);
        if (opensNewTab) {
            System.out.println("Link opens in a new tab!");
        }
        System.out.println("Link [" + linkText + "] clicked successfully!");
        // real Selenium: driver.findElement(By.linkText(linkText)).click()
    }

    // Link's getText - returns anchor text
    @Override
    public String getText() {
        return linkText;
    }

    @Override
    public boolean isDisplayed() {
        return isDisplayed;
    }

    @Override
    public boolean isEnabled() {
        return isEnabled;
    }

    // ── LINK SPECIFIC METHODS ────────────────────────────────

    // Link has its own method - get the URL it points to
    // simulates getAttribute("href") in Selenium
    public String getHref() {
        System.out.println("Getting href of link [" + linkText
                + "] : " + href);
        // real Selenium:
        // return driver.findElement(By.linkText(linkText))
        //              .getAttribute("href");
        return href;
    }

    // check if link opens in new tab
    public boolean isOpensNewTab() {
        return opensNewTab;
    }

}
