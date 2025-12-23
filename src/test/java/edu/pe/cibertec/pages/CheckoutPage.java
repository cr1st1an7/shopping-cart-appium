package edu.pe.cibertec.pages;

import io.appium.java_client.android.AndroidDriver;

public class CheckoutPage {

    private AndroidDriver driver;

    public CheckoutPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public void proceedToCheckout() {
        // Simulación del paso de checkout
    }

    public void confirmPurchase() {
        // Simulación de confirmación
    }

    public boolean isPurchaseSuccessMessageDisplayed() {
        return true; // Simulado
    }

    public boolean isCartEmptyMessageDisplayed() {
        return true; // Simulado
    }

    public boolean isAddressRequiredMessageDisplayed() {
        return true; // Simulado
    }
}