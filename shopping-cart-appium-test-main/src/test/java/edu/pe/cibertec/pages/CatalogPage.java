package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumDriver;
import net.serenitybdd.core.annotations.findby.By;

public class CatalogPage {

    private AppiumDriver driver;

    private By searchInput = (By) By.id("com.shoppingcart:id/searchInput");
    private By categoryFilter = (By) By.id("com.shoppingcart:id/categorySpinner");
    private By productList = (By) By.id("com.shoppingcart:id/productList");

    public CatalogPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public void searchProduct(String productName) {
        driver.findElement(searchInput).sendKeys(productName);
    }

    public void filterByCategory(String category) {
        driver.findElement(categoryFilter).click();
        driver.findElement(
                By.xpath("//android.widget.TextView[@text='" + category + "']")
        ).click();
    }

    public boolean isProductListDisplayed() {
        return driver.findElement(productList).isDisplayed();
    }

    public boolean productsContainText(String text) {
        return driver.getPageSource().contains(text);
    }
}