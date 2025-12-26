package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.DriverFactory;
import edu.pe.cibertec.pages.CatalogPage;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.After;
import org.junit.Before;
import org.junit.jupiter.api.Assertions;

public class CatalogSteps {

    private AppiumDriver driver;
    private CatalogPage catalogPage;

    @Before
    public void setUp() {
        driver = DriverFactory.getDriver();
        catalogPage = new CatalogPage(driver);
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    @When("navega al catalogo de productos")
    public void navegarCatalogo() {
        // navegación previa si aplica
    }

    @Then("deberia ver la lista de productos disponibles")
    public void validarListaProductos() {
        Assertions.assertTrue(
                catalogPage.isProductListDisplayed(),
                "La lista de productos no se muestra"
        );
    }

    @When("busca el producto {string}")
    public void buscarProducto(String producto) {
        catalogPage.searchProduct(producto);
    }

    @Then("deberia ver productos que contengan {string}")
    public void validarBusqueda(String texto) {
        Assertions.assertTrue(
                catalogPage.productsContainText(texto),
                "Los productos no coinciden con la búsqueda"
        );
    }

    @When("filtra productos por categoria {string}")
    public void filtrarCategoria(String categoria) {
        catalogPage.filterByCategory(categoria);
    }

    @Then("deberia ver solo productos de la categoria {string}")
    public void validarCategoria(String categoria) {
        Assertions.assertTrue(
                catalogPage.productsContainText(categoria),
                "Los productos no corresponden a la categoría seleccionada"
        );
    }
}