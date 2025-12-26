package edu.pe.cibertec.pages;


import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ShippingPage {

    private AppiumDriver driver;

    private By addressInput = By.id("com.shoppingcart:id/addressInput");
    private By confirmButton = By.id("com.shoppingcart:id/btnConfirm");

    public ShippingPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public void enterAddress(String address) {
        driver.findElement(addressInput).sendKeys(address);
    }

    public void confirmPurchase() {
        driver.findElement(confirmButton).click();
    }
}