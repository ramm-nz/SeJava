package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Test class for Checkout functionality
 */
public class CheckoutTest extends BaseTest {

    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @BeforeMethod
    public void loginAndAddProductToCart() {
        LoginPage loginPage = pageFactory.getLoginPage();
        String username = properties.getProperty("standard.user");
        String password = properties.getProperty("password");
        productsPage = loginPage.login(username, password);
        
        // Add a product to cart
        productsPage.addProductToCart("sauce-labs-backpack");
        cartPage = productsPage.clickShoppingCart();
        checkoutPage = cartPage.clickCheckout();
    }

    @Test(priority = 1, description = "Verify successful checkout with valid information")
    public void testSuccessfulCheckout() {
        String firstName = properties.getProperty("checkout.firstname");
        String lastName = properties.getProperty("checkout.lastname");
        String zipCode = properties.getProperty("checkout.zipcode");
        
        checkoutPage.enterCheckoutInformation(firstName, lastName, zipCode);
        checkoutPage.clickContinue();
        
        Assert.assertEquals(checkoutPage.getPageTitle(), "Checkout: Overview", 
            "Should navigate to checkout overview page");
        
        // Verify pricing information is displayed
        Assert.assertFalse(checkoutPage.getSubtotal().isEmpty(), 
            "Subtotal should be displayed");
        Assert.assertFalse(checkoutPage.getTax().isEmpty(), 
            "Tax should be displayed");
        Assert.assertFalse(checkoutPage.getTotal().isEmpty(), 
            "Total should be displayed");
        
        checkoutPage.clickFinish();
        
        Assert.assertTrue(checkoutPage.isCheckoutComplete(), 
            "Checkout should be completed");
        Assert.assertEquals(checkoutPage.getCompleteHeader(), "Thank you for your order!", 
            "Checkout complete header should be displayed");
    }

    @Test(priority = 2, description = "Verify checkout fails with missing first name")
    public void testCheckoutWithMissingFirstName() {
        String lastName = properties.getProperty("checkout.lastname");
        String zipCode = properties.getProperty("checkout.zipcode");
        
        checkoutPage.enterCheckoutInformation("", lastName, zipCode);
        checkoutPage.clickContinue();
        
        Assert.assertTrue(checkoutPage.isErrorDisplayed(), 
            "Error should be displayed");
        Assert.assertTrue(checkoutPage.getErrorMessage().contains("First Name is required"), 
            "Error message should indicate first name is required");
    }

}
