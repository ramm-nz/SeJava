package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class for Login functionality
 */
public class LoginTest extends BaseTest {

    // @Test(priority = 1, description = "Verify successful login with valid credentials")
    // public void testSuccessfulLogin() {
    //     LoginPage loginPage = pageFactory.getLoginPage();
        
    //     String username = properties.getProperty("standard.user");
    //     String password = properties.getProperty("password");
        
    //     ProductsPage productsPage = loginPage.login(username, password);
        
    //     Assert.assertTrue(productsPage.isProductsPageDisplayed(), 
    //         "Products page should be displayed after successful login");
    //     Assert.assertEquals(productsPage.getPageTitle(), "Products", 
    //         "Page title should be 'Products'");
    // }

    // @Test(priority = 2, description = "Verify login fails with invalid username")
    // public void testLoginWithInvalidUsername() {
    //     LoginPage loginPage = pageFactory.getLoginPage();
        
    //     loginPage.enterUsername("invalid_user");
    //     loginPage.enterPassword(properties.getProperty("password"));
    //     loginPage.clickLogin();
        
    //     Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
    //         "Error message should be displayed");
    //     Assert.assertTrue(loginPage.getErrorMessage().contains("Epic sadface"), 
    //         "Error message should contain 'Epic sadface'");
    // }

    // @Test(priority = 3, description = "Verify login fails with invalid password")
    // public void testLoginWithInvalidPassword() {
    //     LoginPage loginPage = pageFactory.getLoginPage();
        
    //     loginPage.enterUsername(properties.getProperty("standard.user"));
    //     loginPage.enterPassword("invalid_password");
    //     loginPage.clickLogin();
        
    //     Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
    //         "Error message should be displayed");
    //     Assert.assertTrue(loginPage.getErrorMessage().contains("Epic sadface"), 
    //         "Error message should contain 'Epic sadface'");
    // }

    // @Test(priority = 4, description = "Verify login fails with empty credentials")
    // public void testLoginWithEmptyCredentials() {
    //     LoginPage loginPage = pageFactory.getLoginPage();
        
    //     loginPage.clickLogin();
        
    //     Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
    //         "Error message should be displayed");
    //     Assert.assertTrue(loginPage.getErrorMessage().contains("Username is required"), 
    //         "Error message should indicate username is required");
    // }

    // @Test(priority = 5, description = "Verify login fails for locked out user")
    // public void testLockedOutUser() {
    //     LoginPage loginPage = pageFactory.getLoginPage();
        
    //     String username = properties.getProperty("locked.user");
    //     String password = properties.getProperty("password");
        
    //     loginPage.login(username, password);
        
    //     Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
    //         "Error message should be displayed");
    //     Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"), 
    //         "Error message should indicate user is locked out");
    // }
}
