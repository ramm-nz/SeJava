# Selenium Java UI Automation - Sauce Demo

This project contains automated UI tests for the [Sauce Demo](https://www.saucedemo.com/) e-commerce website using Selenium WebDriver, Java, and TestNG.

## Project Structure

```
SeJava/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── saucedemo/
│   │               ├── factory/
│   │               │   └── PageFactory.java        # Factory for creating page objects
│   │               └── pages/
│   │                   ├── LoginPage.java          # Login page objects
│   │                   ├── ProductsPage.java       # Products page objects
│   │                   ├── ProductDetailsPage.java # Product details page objects
│   │                   ├── CartPage.java           # Cart page objects
│   │                   └── CheckoutPage.java       # Checkout page objects
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── saucedemo/
│       │           └── tests/
│       │               ├── LoginTest.java          # Login test cases
│       │               ├── ProductTest.java        # Product test cases
│       │               ├── CartTest.java           # Cart test cases
│       │               └── CheckoutTest.java       # Checkout test cases
│       └── resources/
│           └── config.properties                   # Configuration properties
├── pom.xml                                         # Maven dependencies
├── testng.xml                                      # TestNG suite configuration
└── README.md                                       # This file
```

## Features

- **Page Object Model (POM)** design pattern for better maintainability
- **Page Factory Pattern** for centralized page object creation
- **TestNG** for test execution and reporting
- **WebDriverManager** for automatic driver management
- **Configurable** browser and test data via properties file
- **Comprehensive test coverage** for:
  - Login functionality
  - Product browsing and filtering
  - Shopping cart operations
  - Checkout process
- **ExtentReports** ready for enhanced reporting

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Chrome/Firefox/Edge browser installed

## Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd SeJava
```

2. Install dependencies:
```bash
mvn clean install
```

## Configuration

Edit `src/test/resources/config.properties` to configure:

- **Browser**: chrome, firefox, or edge
- **Headless mode**: true or false
- **Test data**: usernames, passwords, checkout information
- **Timeouts**: implicit and explicit wait times

## Running Tests

### Run all tests:
```bash
mvn test
```

### Run specific test class:
```bash
mvn test -Dtest=LoginTest
```

### Run tests with custom TestNG suite:
```bash
mvn test -DsuiteXmlFile=testng.xml
```

### Run tests in headless mode:
Edit `config.properties` and set:
```properties
headless=true
```

## Test Cases

### LoginTest
- ✅ Successful login with valid credentials
- ✅ Login fails with invalid username
- ✅ Login fails with invalid password
- ✅ Login fails with empty credentials
- ✅ Locked out user cannot login

### ProductTest
- ✅ All products are displayed correctly
- ✅ Product can be added to cart
- ✅ Multiple products can be added to cart
- ✅ Product can be removed from cart
- ✅ Product sorting functionality works
- ✅ Product details page displays correctly
- ✅ Add to cart from product details page

### CartTest
- ✅ Empty cart displays correctly
- ✅ Cart displays added products
- ✅ Item can be removed from cart
- ✅ Continue shopping button works
- ✅ Checkout button navigation
- ✅ Cart persists across page navigation

### CheckoutTest
- ✅ Successful checkout with valid information
- ✅ Checkout validation for missing first name
- ✅ Checkout validation for missing last name
- ✅ Checkout validation for missing postal code
- ✅ Cancel checkout functionality
- ✅ Complete end-to-end checkout flow

## Test Users

Available test users (from config.properties):
- `standard_user` - Standard user with full access
- `locked_out_user` - Locked out user (for negative testing)
- `problem_user` - User with problematic behavior
- `performance_glitch_user` - User with performance issues

All users have the password: `secret_sauce`

## Reports

Test reports are generated in:
- `target/surefire-reports/` - TestNG HTML and XML reports
- `test-output/` - TestNG default reports

## Best Practices Implemented

1. **Page Object Model** - Separates page structure from test logic
2. **Factory Pattern** - Centralized page object creation through `PageFactory`
3. **Explicit Waits** - Uses WebDriverWait for reliable element interactions
4. **Configurable Tests** - Externalized configuration via properties file
5. **Method Chaining** - Fluent interface for cleaner test code
6. **Descriptive Assertions** - Clear assertion messages for better debugging
7. **Test Independence** - Each test can run independently
8. **Proper Cleanup** - WebDriver quits after each test

## Factory Pattern Usage

The framework uses a Factory pattern to create page objects, eliminating the need for direct instantiation:

```java
// Old way (without factory)
LoginPage loginPage = new LoginPage(driver);

// New way (with factory)
LoginPage loginPage = pageFactory.getLoginPage();
```

The `pageFactory` is automatically initialized in `BaseTest` and available to all test classes. This provides:
- **Centralized object creation** - Single point for all page instantiation
- **Cleaner test code** - No need to pass `driver` repeatedly
- **Easy maintenance** - Changes to page constructors only affect the factory
- **Consistency** - All page objects are created the same way

## Troubleshooting

### Browser driver issues:
WebDriverManager automatically downloads and manages browser drivers. If issues persist, try:
```bash
mvn clean install -U
```

### Tests timing out:
Increase wait times in `config.properties`:
```properties
implicit.wait=20
explicit.wait=30
```

### Port already in use:
If running in headless mode fails, ensure no other browser instances are running.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Ensure all tests pass
6. Submit a pull request

## License

This project is for educational purposes.

## Contact

For questions or issues, please create an issue in the repository.
