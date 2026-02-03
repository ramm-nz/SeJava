package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Model for Product Details Page
 */
public class ProductDetailsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By productName = By.className("inventory_details_name");
    private By productDescription = By.className("inventory_details_desc");
    private By productPrice = By.className("inventory_details_price");
    private By addToCartButton = By.cssSelector("[id^='add-to-cart']");
    private By removeButton = By.cssSelector("[id^='remove']");
    private By backButton = By.id("back-to-products");

    // Constructor
    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Get product name
     */
    public String getProductName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).getText();
    }

    /**
     * Get product description
     */
    public String getProductDescription() {
        return driver.findElement(productDescription).getText();
    }

    /**
     * Get product price
     */
    public String getProductPrice() {
        return driver.findElement(productPrice).getText();
    }

    /**
     * Add product to cart
     */
    public ProductDetailsPage addToCart() {
        driver.findElement(addToCartButton).click();
        return this;
    }

    /**
     * Remove product from cart
     */
    public ProductDetailsPage removeFromCart() {
        driver.findElement(removeButton).click();
        return this;
    }

    /**
     * Click back to products
     */
    public ProductsPage clickBack() {
        driver.findElement(backButton).click();
        return new ProductsPage(driver);
    }

    /**
     * Check if remove button is displayed
     */
    public boolean isRemoveButtonDisplayed() {
        try {
            return driver.findElement(removeButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
