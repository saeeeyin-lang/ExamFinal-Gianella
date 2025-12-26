package edu.pe.cibertec.config;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class DriverFactory {

    private static AppiumDriver driver;

    public static AppiumDriver getDriver() {
        if (driver == null) {
            try {
                DesiredCapabilities caps = new DesiredCapabilities();

                caps.setCapability("platformName", "Android");
                caps.setCapability("platformVersion", "11"); // ajusta a tu emulador
                caps.setCapability("deviceName", "Android Emulator");
                caps.setCapability("automationName", "UiAutomator2");

                // APK instalado previamente
                caps.setCapability("appPackage", "com.shoppingcart");
                caps.setCapability("appActivity", ".MainActivity");

                driver = new AndroidDriver(
                        new URL("http://127.0.0.1:4723/wd/hub"),
                        caps
                );

            } catch (MalformedURLException e) {
                throw new RuntimeException("Error al crear el driver", e);
            }
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}