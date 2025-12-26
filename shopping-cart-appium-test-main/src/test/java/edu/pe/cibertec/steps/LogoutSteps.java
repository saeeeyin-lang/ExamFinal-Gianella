package edu.pe.cibertec.steps;


import edu.pe.cibertec.config.DriverFactory;
import edu.pe.cibertec.pages.ProfilePage;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.*;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class LogoutSteps {

    private AppiumDriver driver;
    private ProfilePage profilePage;

    @Before
    public void setUp() {
        driver = DriverFactory.getDriver();
        profilePage = new ProfilePage(driver);
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    @When("hace clic en el menu de usuario")
    public void abrirMenu() {
        profilePage.openMenu();
    }

    @When("hace clic en cerrar sesion")
    public void cerrarSesion() {
        profilePage.logout();
    }

    @Then("deberia regresar a la pantalla de login")
    public void validarLogout() {
        Assertions.assertTrue(
                profilePage.isLoginScreenDisplayed(),
                "No se regresó a la pantalla de login"
        );
    }
}