package com.saucedemo.factory;

import com.saucedemo.pages.*;
import org.openqa.selenium.WebDriver;

/**
 * Factory class for creating page objects
 * This eliminates the need for direct page object instantiation with 'new'
 */
public class PageFactory {
    private WebDriver driver;

    public PageFactory(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Get LoginPage instance
     */
    public LoginPage getLoginPage() {
        return new LoginPage(driver);
    }

    /**
     * Get ProductsPage instance
     */
    public ProductsPage getProductsPage() {
        return new ProductsPage(driver);
    }

    /**
     * Get ProductDetailsPage instance
     */
    public ProductDetailsPage getProductDetailsPage() {
        return new ProductDetailsPage(driver);
    }

    /**
     * Get CartPage instance
     */
    public CartPage getCartPage() {
        return new CartPage(driver);
    }

    /**
     * Get CheckoutPage instance
     */
    public CheckoutPage getCheckoutPage() {
        return new CheckoutPage(driver);
    }
}
