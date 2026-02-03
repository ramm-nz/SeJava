// package com.saucedemo.tests;

// import com.saucedemo.base.BaseTest;
// import com.saucedemo.pages.CartPage;
// import com.saucedemo.pages.LoginPage;
// import com.saucedemo.pages.ProductsPage;
// import org.testng.Assert;
// import org.testng.annotations.BeforeMethod;
// import org.testng.annotations.Test;

// import java.util.List;

// /**
//  * Test class for Shopping Cart functionality
//  */
// public class CartTest extends BaseTest {

//     private ProductsPage productsPage;
//     private CartPage cartPage;

//     @BeforeMethod
//     public void loginAndNavigateToCart() {
//         LoginPage loginPage = pageFactory.getLoginPage();
//         String username = properties.getProperty("standard.user");
//         String password = properties.getProperty("password");
//         productsPage = loginPage.login(username, password);
//     }

//     @Test(priority = 1, description = "Verify empty cart")
//     public void testEmptyCart() {
//         cartPage = productsPage.clickShoppingCart();
        
//         Assert.assertTrue(cartPage.isCartPageDisplayed(), 
//             "Cart page should be displayed");
//         Assert.assertEquals(cartPage.getPageTitle(), "Your Cart", 
//             "Page title should be 'Your Cart'");
//         Assert.assertTrue(cartPage.isCartEmpty(), 
//             "Cart should be empty initially");
//     }

//     @Test(priority = 2, description = "Verify cart displays added products")
//     public void testCartDisplaysAddedProducts() {
//         productsPage.addProductToCart("sauce-labs-backpack");
//         productsPage.addProductToCart("sauce-labs-bike-light");
        
//         cartPage = productsPage.clickShoppingCart();
        
//         Assert.assertEquals(cartPage.getCartItemsCount(), 2, 
//             "Cart should contain 2 items");
        
//         List<String> cartItems = cartPage.getCartItemNames();
//         Assert.assertTrue(cartItems.contains("Sauce Labs Backpack"), 
//             "Cart should contain Sauce Labs Backpack");
//         Assert.assertTrue(cartItems.contains("Sauce Labs Bike Light"), 
//             "Cart should contain Sauce Labs Bike Light");
//     }

//     @Test(priority = 3, description = "Verify item can be removed from cart")
//     public void testRemoveItemFromCart() {
//         productsPage.addProductToCart("sauce-labs-backpack");
//         productsPage.addProductToCart("sauce-labs-bike-light");
        
//         cartPage = productsPage.clickShoppingCart();
//         Assert.assertEquals(cartPage.getCartItemsCount(), 2, 
//             "Cart should contain 2 items initially");
        
//         cartPage.removeItemFromCart("sauce-labs-backpack");
        
//         Assert.assertEquals(cartPage.getCartItemsCount(), 1, 
//             "Cart should contain 1 item after removal");
        
//         List<String> cartItems = cartPage.getCartItemNames();
//         Assert.assertFalse(cartItems.contains("Sauce Labs Backpack"), 
//             "Cart should not contain removed item");
//     }

// }
