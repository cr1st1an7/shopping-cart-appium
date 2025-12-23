package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public ProfilePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openUserMenu() {
        WebElement profileTab = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.TextView[@text='Perfil']")
                )
        );
        profileTab.click();
    }

    public void clickLogout() {
        WebElement logoutButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.TextView[@text='Cerrar sesión']")
                )
        );
        logoutButton.click();
    }

    public boolean isUserDataDisplayed() {
        try {
            WebElement email = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.className("android.widget.TextView")
                    )
            );
            return email.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}