
package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class CheckoutPage {

    private AppiumDriver driver;

    private By checkoutButton = By.id("com.shoppingcart:id/btnCheckout");
    private By successMessage = By.id("com.shoppingcart:id/txtSuccess");
    private By emptyCartMessage = By.id("com.shoppingcart:id/txtEmptyCart");

    public CheckoutPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public void proceedCheckout() {
        driver.findElement(checkoutButton).click();
    }

    public boolean isSuccessMessageVisible() {
        return driver.findElement(successMessage).isDisplayed();
    }

    public boolean isEmptyCartMessageVisible() {
        return driver.findElement(emptyCartMessage).isDisplayed();
    }
}