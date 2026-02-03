package com.saucedemo.base;

import com.saucedemo.factory.PageFactory;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

/**
 * Base Test class that handles WebDriver initialization and configuration
 */
public class BaseTest {
    protected WebDriver driver;
    protected Properties properties;
    protected PageFactory pageFactory;

    @BeforeMethod
    public void setUp() {
        // Load configuration properties
        properties = loadProperties();
        
        // Initialize WebDriver
        driver = initializeDriver(properties.getProperty("browser", "chrome"));
        
        // Configure timeouts
        int implicitWait = Integer.parseInt(properties.getProperty("implicit.wait", "10"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        
        // Maximize window
        driver.manage().window().maximize();
        
        // Navigate to application URL
        driver.get(properties.getProperty("app.url"));
        
        // Initialize Page Factory
        pageFactory = new PageFactory(driver);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Initialize WebDriver based on browser type
     */
    private WebDriver initializeDriver(String browser) {
        WebDriver driver;
        boolean headless = Boolean.parseBoolean(properties.getProperty("headless", "false"));

        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                if (headless) {
                    chromeOptions.addArguments("--headless");
                }
                chromeOptions.addArguments("--disable-notifications");
                chromeOptions.addArguments("--disable-popup-blocking");
                driver = new ChromeDriver(chromeOptions);
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;

            default:
                throw new IllegalArgumentException("Browser not supported: " + browser);
        }

        return driver;
    }

    /**
     * Load properties from config file
     */
    private Properties loadProperties() {
        Properties props = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            props.load(fis);
            fis.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load configuration properties");
        }
        return props;
    }

    public WebDriver getDriver() {
        return driver;
    }
}
