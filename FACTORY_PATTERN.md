# Factory Pattern Implementation

## Overview

The Factory Pattern has been implemented to centralize page object creation and eliminate direct instantiation throughout the test code.

## Architecture

```
┌─────────────────────────────────────────┐
│           BaseTest                      │
│  - driver: WebDriver                    │
│  - pageFactory: PageFactory             │
│  + setUp()                              │
│  + tearDown()                           │
└─────────────┬───────────────────────────┘
              │ initializes
              ▼
┌─────────────────────────────────────────┐
│         PageFactory                     │
│  - driver: WebDriver                    │
│  + getLoginPage(): LoginPage            │
│  + getProductsPage(): ProductsPage      │
│  + getCartPage(): CartPage              │
│  + getCheckoutPage(): CheckoutPage      │
│  + getProductDetailsPage(): ...         │
└─────────────┬───────────────────────────┘
              │ creates
              ▼
┌─────────────────────────────────────────┐
│       Page Objects                      │
│  - LoginPage                            │
│  - ProductsPage                         │
│  - CartPage                             │
│  - CheckoutPage                         │
│  - ProductDetailsPage                   │
└─────────────────────────────────────────┘
```

## Before vs After

### ❌ Before (Direct Instantiation)

```java
public class LoginTest extends BaseTest {
    @Test
    public void testLogin() {
        // Direct instantiation - repeated 'new' and 'driver' everywhere
        LoginPage loginPage = new LoginPage(driver);
        ProductsPage productsPage = loginPage.login("user", "pass");
        
        Assert.assertTrue(productsPage.isProductsPageDisplayed());
    }
}
```

**Problems:**
- Repeated `new` keyword throughout tests
- Must pass `driver` to every page object
- Harder to maintain if constructor changes
- Less readable test code

### ✅ After (Factory Pattern)

```java
public class LoginTest extends BaseTest {
    @Test
    public void testLogin() {
        // Factory creates page objects - clean and consistent
        LoginPage loginPage = pageFactory.getLoginPage();
        ProductsPage productsPage = loginPage.login("user", "pass");
        
        Assert.assertTrue(productsPage.isProductsPageDisplayed());
    }
}
```

**Benefits:**
- ✅ No `new` keyword in tests
- ✅ No need to pass `driver` repeatedly
- ✅ Single point of change for page object creation
- ✅ More readable and maintainable
- ✅ Consistent object creation across all tests

## Implementation Details

### 1. PageFactory Class

Located at: `src/main/java/com/saucedemo/factory/PageFactory.java`

```java
public class PageFactory {
    private WebDriver driver;

    public PageFactory(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage getLoginPage() {
        return new LoginPage(driver);
    }

    public ProductsPage getProductsPage() {
        return new ProductsPage(driver);
    }
    
    // ... other page getters
}
```

### 2. BaseTest Integration

Located at: `src/test/java/com/saucedemo/base/BaseTest.java`

```java
public class BaseTest {
    protected WebDriver driver;
    protected PageFactory pageFactory;  // Factory available to all tests

    @BeforeMethod
    public void setUp() {
        // ... driver initialization
        
        // Initialize Page Factory
        pageFactory = new PageFactory(driver);
    }
}
```

### 3. Test Class Usage

All test classes automatically have access to `pageFactory`:

```java
public class LoginTest extends BaseTest {
    @Test
    public void testSuccessfulLogin() {
        LoginPage loginPage = pageFactory.getLoginPage();
        // ... rest of test
    }
}

public class ProductTest extends BaseTest {
    @BeforeMethod
    public void loginToApplication() {
        LoginPage loginPage = pageFactory.getLoginPage();
        productsPage = loginPage.login(username, password);
    }
}
```

## Complete Example: Before & After

### Before Implementation

```java
@Test(priority = 1, description = "Verify successful checkout")
public void testSuccessfulCheckout() {
    // Multiple 'new' statements with driver parameter
    LoginPage loginPage = new LoginPage(driver);
    ProductsPage productsPage = loginPage.login("user", "pass");
    
    productsPage.addProductToCart("backpack");
    CartPage cartPage = productsPage.clickShoppingCart();
    
    CheckoutPage checkoutPage = cartPage.clickCheckout();
    checkoutPage.enterCheckoutInformation("John", "Doe", "12345");
    checkoutPage.clickContinue();
    checkoutPage.clickFinish();
    
    Assert.assertTrue(checkoutPage.isCheckoutComplete());
}
```

### After Implementation

```java
@Test(priority = 1, description = "Verify successful checkout")
public void testSuccessfulCheckout() {
    // Clean, factory-based instantiation
    LoginPage loginPage = pageFactory.getLoginPage();
    ProductsPage productsPage = loginPage.login("user", "pass");
    
    productsPage.addProductToCart("backpack");
    CartPage cartPage = productsPage.clickShoppingCart();
    
    CheckoutPage checkoutPage = cartPage.clickCheckout();
    checkoutPage.enterCheckoutInformation("John", "Doe", "12345");
    checkoutPage.clickContinue();
    checkoutPage.clickFinish();
    
    Assert.assertTrue(checkoutPage.isCheckoutComplete());
}
```

## Key Advantages

### 1. **Maintainability**
If page object constructors need to change (e.g., add a new parameter), you only update the factory:

```java
// Easy to update in one place
public LoginPage getLoginPage() {
    return new LoginPage(driver, config);  // Added config parameter
}
```

### 2. **Testability**
Factory can be mocked or extended for testing:

```java
public class TestPageFactory extends PageFactory {
    @Override
    public LoginPage getLoginPage() {
        return new MockLoginPage(driver);  // Use mock for testing
    }
}
```

### 3. **Readability**
Tests focus on behavior, not object creation:

```java
// Clear intent - getting a page to interact with
LoginPage loginPage = pageFactory.getLoginPage();

// vs unclear intent with direct instantiation
LoginPage loginPage = new LoginPage(driver);
```

### 4. **Consistency**
All page objects created the same way across entire test suite.

## Usage Guidelines

1. **Always use factory in tests**: Never use `new PageName(driver)` in test classes
2. **Factory in BaseTest**: The factory is initialized once in `BaseTest.setUp()`
3. **Available to all tests**: Any class extending `BaseTest` has access to `pageFactory`
4. **No changes to page classes**: Page classes remain unchanged, they still use `driver` in constructors

## Files Modified

- ✅ Created: `src/main/java/com/saucedemo/factory/PageFactory.java`
- ✅ Updated: `src/test/java/com/saucedemo/base/BaseTest.java`
- ✅ Updated: `src/test/java/com/saucedemo/tests/LoginTest.java`
- ✅ Updated: `src/test/java/com/saucedemo/tests/ProductTest.java`
- ✅ Updated: `src/test/java/com/saucedemo/tests/CartTest.java`
- ✅ Updated: `src/test/java/com/saucedemo/tests/CheckoutTest.java`
- ✅ Updated: `README.md`

## Summary

The Factory Pattern implementation provides:
- 🎯 **Single Responsibility**: Factory handles all page object creation
- 🔧 **Easy Maintenance**: Changes in one place affect all tests
- 📖 **Better Readability**: Cleaner, more focused test code
- 🏗️ **Scalability**: Easy to add new page objects
- ✨ **Professional Design**: Industry-standard design pattern

This is a **production-ready** implementation following **best practices** for test automation frameworks.
