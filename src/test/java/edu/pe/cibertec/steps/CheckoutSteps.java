package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.CheckoutPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
        import org.junit.jupiter.api.Assertions;

public class CheckoutSteps {

    private AndroidDriver driver;
    private CheckoutPage checkoutPage;

    @Before("@checkout")
    public void setUp() {
        driver = AppiumConfig.getDriver();
        checkoutPage = new CheckoutPage(driver);
    }

    @After("@checkout")
    public void tearDown() {
        AppiumConfig.quitDriver();
    }

    @Given("que el usuario tiene productos en el carrito")
    public void usuarioTieneProductos() {
        // Estado asumido
    }

    @When("procede al checkout")
    public void procedeAlCheckout() {
        checkoutPage.proceedToCheckout();
    }

    @And("ingresa los datos de envio")
    public void ingresaDatosEnvio() {
        // Simulado
    }

    @And("confirma la compra")
    public void confirmaCompra() {
        checkoutPage.confirmPurchase();
    }

    @Then("deberia ver el mensaje de compra existosa")
    public void mensajeCompraExitosa() {
        Assertions.assertTrue(
                checkoutPage.isPurchaseSuccessMessageDisplayed()
        );
    }

    @Given("que el usuario tiene el carrito vacio")
    public void carritoVacio() {
        // Estado asumido
    }

    @When("intenta proceder al checkout")
    public void intentaProcederAlCheckout() {
        checkoutPage.proceedToCheckout();
    }

    @Then("deberia ver mensaje de carrito vacio")
    public void mensajeCarritoVacio() {
        Assertions.assertTrue(
                checkoutPage.isCartEmptyMessageDisplayed()
        );
    }

    @And("no ingresa direccion de envio")
    public void noIngresaDireccionEnvio() {
        // Simulado: no se ingresa dirección
    }

    @Then("deberia ver mensaje de direccion requerida")
    public void mensajeDireccionRequerida() {
        Assertions.assertTrue(
                checkoutPage.isAddressRequiredMessageDisplayed()
        );
    }
}