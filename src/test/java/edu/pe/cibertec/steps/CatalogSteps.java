package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.CatalogPage;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CatalogSteps {

    private AndroidDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;
    private CatalogPage catalogPage;

    @Before("@catalogo")
    public void setUp(){
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        catalogPage = new CatalogPage(driver);
    }

    @After("@catalogo")
    public void tearDown(){
        AppiumConfig.quitDriver();
    }

    @Given("que el usuario esta en el catalogo")
    public void queElUsuarioEstaEnElCatalogo(){
        Assertions.assertTrue(
                homePage.isHomePageDisplayed(),
                "ERROR: El usuario no está en el catálogo"
        );
    }

    @When("navega al catalogo de productos")
    public void navegaAlCatalogoDeProductos(){
        Assertions.assertTrue(
                homePage.isHomePageDisplayed(),
                "ERROR: No se pudo navegar al catálogo"
        );
    }

    @When("busca el producto {string}")
    public void buscaElProducto(String producto){
        catalogPage.searchProduct(producto);
    }

    @When("filtra los productos por la categoria {string}")
    public void filtraLosProductosPorLaCategoria(String categoria){
        catalogPage.openCategoryFilter();
        catalogPage.selectCategory(categoria);
    }

    @Then("deberia ver la lista de productos disponibles")
    public void deberiaVerLaListaDeProductosDisponibles(){
        List<WebElement> products = catalogPage.getProducts();

        Assertions.assertFalse(
                products.isEmpty(),
                "ERROR: No hay productos visibles en el catálogo"
        );
    }

    @Then("deberia ver productos que contengan {string}")
    public void deberiaVerProductosQueContengan(String texto){
        List<WebElement> products = catalogPage.getProducts();

        Assertions.assertTrue(
                products.stream().anyMatch(p -> p.getText().contains(texto)),
                "ERROR: No se encontraron productos que contengan el texto buscado"
        );
    }

    @Then("deberia ver solo productos de la categoria {string}")
    public void deberiaVerSoloProductosDeLaCategoria(String categoria){
        List<WebElement> categories = catalogPage.getProductCategories();

        Assertions.assertFalse(
                categories.isEmpty(),
                "ERROR: No se encontraron productos de la categoría seleccionada"
        );
    }
}