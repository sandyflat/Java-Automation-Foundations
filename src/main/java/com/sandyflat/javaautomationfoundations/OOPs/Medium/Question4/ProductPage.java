
package com.sandyflat.javaautomationfoundations.OOPs.Medium.Question4;

// ProductPage - one more child to show the pattern scales easily
// In real project you keep adding page classes like this
// Each new page class just extends Page and overrides getPageTitle()
// All common methods (openPage, takeScreenshot, refreshPage) come FREE
public class ProductPage extends Page{

    private String productNameId;
    private String addToCartButtonId;
    private String priceId;

    public ProductPage(String browserName) {
        super("https://www.myapp.com/products", browserName);
        this.productNameId = "productName";
        this.addToCartButtonId = "addToCartBtn";
        this.priceId = "productPrice";
    }

    // OVERRIDING getPageTitle()
    @Override
    public String getPageTitle() {
        return "Products - MyApp";
    }

    // ProductPage specific methods
    public void addToCart(String productName) {
        System.out.println("Adding " + productName + " to cart...");
        System.out.println("Clicking add to cart button : " + addToCartButtonId);
        // real Selenium:
        // driver.findElement(By.id(addToCartButtonId)).click();
    }

    public String getProductPrice() {
        String price = "$99.99"; // simulated
        System.out.println("Product price : " + price);
        // real Selenium:
        // return driver.findElement(By.id(priceId)).getText();
        return price;
    }

    @Override
    public boolean isPageLoaded() {
        System.out.println("Verifying Product page is loaded...");
        System.out.println("Product page is loaded and ready!");
        return true;
    }
}
