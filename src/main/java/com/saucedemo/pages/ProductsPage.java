package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Model for Products Page
 */
public class ProductsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By pageTitle = By.className("title");
    private By productItems = By.className("inventory_item");
    private By shoppingCartBadge = By.className("shopping_cart_badge");
    private By shoppingCartLink = By.className("shopping_cart_link");
    private By sortDropdown = By.className("product_sort_container");
    private By hamburgerMenu = By.id("react-burger-menu-btn");
    private By logoutLink = By.id("logout_sidebar_link");

    // Constructor
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Get page title text
     */
    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    /**
     * Check if products page is displayed
     */
    public boolean isProductsPageDisplayed() {
        try {
            return driver.findElement(pageTitle).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get count of products
     */
    public int getProductCount() {
        return driver.findElements(productItems).size();
    }

    /**
     * Add product to cart by name
     */
    public ProductsPage addProductToCart(String productName) {
        String addToCartButtonId = "add-to-cart-" + productName.toLowerCase().replace(" ", "-");
        driver.findElement(By.id(addToCartButtonId)).click();
        return this;
    }

    /**
     * Remove product from cart by name
     */
    public ProductsPage removeProductFromCart(String productName) {
        String removeButtonId = "remove-" + productName.toLowerCase().replace(" ", "-");
        driver.findElement(By.id(removeButtonId)).click();
        return this;
    }

    /**
     * Get shopping cart badge count
     */
    public String getCartBadgeCount() {
        try {
            return driver.findElement(shoppingCartBadge).getText();
        } catch (Exception e) {
            return "0";
        }
    }

    /**
     * Click shopping cart
     */
    public CartPage clickShoppingCart() {
        driver.findElement(shoppingCartLink).click();
        return new CartPage(driver);
    }

    /**
     * Sort products
     */
    public ProductsPage sortProducts(String sortOption) {
        Select select = new Select(driver.findElement(sortDropdown));
        select.selectByVisibleText(sortOption);
        return this;
    }

    /**
     * Get first product name
     */
    public String getFirstProductName() {
        return driver.findElements(By.className("inventory_item_name")).get(0).getText();
    }

    /**
     * Click on product by name
     */
    public ProductDetailsPage clickProduct(String productName) {
        String xpath = String.format("//div[@class='inventory_item_name' and text()='%s']", productName);
        driver.findElement(By.xpath(xpath)).click();
        return new ProductDetailsPage(driver);
    }

    /**
     * Logout from application
     */
    public void logout() {
        driver.findElement(hamburgerMenu).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }
}
