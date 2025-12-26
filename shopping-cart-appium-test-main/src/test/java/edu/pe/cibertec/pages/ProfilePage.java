package edu.pe.cibertec.pages;


import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ProfilePage {

    private AppiumDriver driver;

    private By menuButton = By.id("com.shoppingcart:id/menuProfile");
    private By logoutButton = By.id("com.shoppingcart:id/btnLogout");

    public ProfilePage(AppiumDriver driver) {
        this.driver = driver;
    }

    public void openMenu() {
        driver.findElement(menuButton).click();
    }

    public void logout() {
        driver.findElement(logoutButton).click();
    }

    public boolean isLoginScreenDisplayed() {
        return driver.getPageSource().contains("Login");
    }
}