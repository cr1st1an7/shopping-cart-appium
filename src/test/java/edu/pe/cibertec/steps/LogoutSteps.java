package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import edu.pe.cibertec.pages.ProfilePage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;

public class LogoutSteps {

    private AndroidDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;
    private ProfilePage profilePage;

    @Before("@logout")
    public void setUp() {
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        profilePage = new ProfilePage(driver);
    }

    @After("@logout")
    public void tearDown() {
        AppiumConfig.quitDriver();
    }

    @Given("que el usuario esta logueado en la aplicacion")
    public void usuarioLogueado() {
        if (loginPage.isLoginDisplayed()) {
            loginPage.login("admin@test.com", "123456");
        }

        Assertions.assertTrue(
                homePage.isHomePageDisplayed(),
                "ERROR: El usuario no pudo iniciar sesión"
        );
    }

    @When("hace clic en el menu de usuario")
    public void clicMenuUsuario() {
        profilePage.openUserMenu();

        Assertions.assertTrue(
                profilePage.isUserDataDisplayed(),
                "ERROR: No se mostró el menú de perfil"
        );
    }

    @And("hace clic en cerrar sesion")
    public void clicCerrarSesion() {
        profilePage.clickLogout();
    }

    @Then("deberia regresar a la pantalla de login")
    public void regresarALogin() {
        Assertions.assertTrue(
                loginPage.isLoginDisplayed(),
                "ERROR: No regresó a la pantalla de login"
        );
    }
}