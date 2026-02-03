package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object Model for Cart Page
 */
public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By pageTitle = By.className("title");
    private By cartItems = By.className("cart_item");
    private By checkoutButton = By.id("checkout");
    private By continueShoppingButton = By.id("continue-shopping");
    private By removeButton = By.cssSelector("[id^='remove-']");

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Get page title
     */
    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    /**
     * Check if cart page is displayed
     */
    public boolean isCartPageDisplayed() {
        try {
            return driver.findElement(pageTitle).getText().equals("Your Cart");
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get cart items count
     */
    public int getCartItemsCount() {
        return driver.findElements(cartItems).size();
    }

    /**
     * Get cart item names
     */
    public List<String> getCartItemNames() {
        List<WebElement> itemNames = driver.findElements(By.className("inventory_item_name"));
        return itemNames.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    /**
     * Click checkout button
     */
    public CheckoutPage clickCheckout() {
        driver.findElement(checkoutButton).click();
        return new CheckoutPage(driver);
    }

    /**
     * Click continue shopping button
     */
    public ProductsPage clickContinueShopping() {
        driver.findElement(continueShoppingButton).click();
        return new ProductsPage(driver);
    }

    /**
     * Remove item from cart by product name
     */
    public CartPage removeItemFromCart(String productName) {
        String removeButtonId = "remove-" + productName.toLowerCase().replace(" ", "-");
        driver.findElement(By.id(removeButtonId)).click();
        return this;
    }

    /**
     * Check if cart is empty
     */
    public boolean isCartEmpty() {
        return driver.findElements(cartItems).isEmpty();
    }
}
