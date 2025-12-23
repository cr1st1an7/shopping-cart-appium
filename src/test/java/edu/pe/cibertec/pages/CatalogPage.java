package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CatalogPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public CatalogPage(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void searchProduct(String productName){
        WebElement searchField = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.className("android.widget.EditText")
                )
        );
        searchField.clear();
        searchField.sendKeys(productName);
    }

    public void openCategoryFilter(){
        WebElement filter = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.TextView[@text='Todos']")
                )
        );
        filter.click();
    }

    public void selectCategory(String category){
        WebElement option = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.TextView[@text='"+category+"']")
                )
        );
        option.click();
    }

    public List<WebElement> getProducts(){
        return driver.findElements(
                AppiumBy.className("android.widget.TextView")
        );
    }

    public List<WebElement> getProductCategories(){
        return driver.findElements(
                AppiumBy.xpath("//android.widget.TextView[contains(@text,'Electrónica')]")
        );
    }
}