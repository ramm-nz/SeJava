package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Model for Checkout Page
 */
public class CheckoutPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators - Step 1: Your Information
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By postalCodeField = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By cancelButton = By.id("cancel");
    private By errorMessage = By.cssSelector("[data-test='error']");

    // Locators - Step 2: Overview
    private By pageTitle = By.className("title");
    private By finishButton = By.id("finish");
    private By subtotalLabel = By.className("summary_subtotal_label");
    private By taxLabel = By.className("summary_tax_label");
    private By totalLabel = By.className("summary_total_label");

    // Locators - Step 3: Complete
    private By completeHeader = By.className("complete-header");
    private By completeText = By.className("complete-text");
    private By backHomeButton = By.id("back-to-products");

    // Constructor
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Enter checkout information
     */
    public CheckoutPage enterCheckoutInformation(String firstName, String lastName, String postalCode) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(postalCodeField).sendKeys(postalCode);
        return this;
    }

    /**
     * Click continue button
     */
    public CheckoutPage clickContinue() {
        driver.findElement(continueButton).click();
        return this;
    }

    /**
     * Click cancel button
     */
    public CartPage clickCancel() {
        driver.findElement(cancelButton).click();
        return new CartPage(driver);
    }

    /**
     * Get error message
     */
    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
    }

    /**
     * Check if error is displayed
     */
    public boolean isErrorDisplayed() {
        try {
            return driver.findElement(errorMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get page title
     */
    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    /**
     * Get subtotal amount
     */
    public String getSubtotal() {
        return driver.findElement(subtotalLabel).getText();
    }

    /**
     * Get tax amount
     */
    public String getTax() {
        return driver.findElement(taxLabel).getText();
    }

    /**
     * Get total amount
     */
    public String getTotal() {
        return driver.findElement(totalLabel).getText();
    }

    /**
     * Click finish button
     */
    public CheckoutPage clickFinish() {
        driver.findElement(finishButton).click();
        return this;
    }

    /**
     * Get checkout complete header
     */
    public String getCompleteHeader() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(completeHeader)).getText();
    }

    /**
     * Get checkout complete text
     */
    public String getCompleteText() {
        return driver.findElement(completeText).getText();
    }

    /**
     * Check if checkout is complete
     */
    public boolean isCheckoutComplete() {
        try {
            return driver.findElement(completeHeader).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click back home button
     */
    public ProductsPage clickBackHome() {
        driver.findElement(backHomeButton).click();
        return new ProductsPage(driver);
    }
}
