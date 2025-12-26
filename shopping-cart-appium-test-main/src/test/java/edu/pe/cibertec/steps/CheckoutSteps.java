package edu.pe.cibertec.steps;


import edu.pe.cibertec.config.DriverFactory;
import edu.pe.cibertec.pages.CheckoutPage;
import edu.pe.cibertec.pages.ShippingPage;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.*;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class CheckoutSteps {

    private AppiumDriver driver;
    private CheckoutPage checkoutPage;
    private ShippingPage shippingPage;

    @Before
    public void setUp() {
        driver = DriverFactory.getDriver();
        checkoutPage = new CheckoutPage(driver);
        shippingPage = new ShippingPage(driver);
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    @When("procede al checkout")
    public void procedeCheckout() {
        checkoutPage.proceedCheckout();
    }

    @When("ingresa los datos de envio")
    public void ingresaDatosEnvio() {
        shippingPage.enterAddress("Av. Principal 123");
    }

    @When("confirma la compra")
    public void confirmaCompra() {
        shippingPage.confirmPurchase();
    }

    @Then("deberia ver el mensaje de compra exitosa")
    public void validaCompraExitosa() {
        Assertions.assertTrue(
                checkoutPage.isSuccessMessageVisible(),
                "No se mostró el mensaje de compra exitosa"
        );
    }
}