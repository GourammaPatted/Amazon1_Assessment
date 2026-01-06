package com.amazon.tests;

import com.amazon.pages.HomePage;
import com.amazon.pages.ProductPage;
import com.amazon.utils.ScreenshotUtil;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AmazonTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void automateAmazonSearch() {
        HomePage home = new HomePage(driver);
        ProductPage product = new ProductPage(driver);

        home.openAmazon();
        home.searchProduct("laptop");
        product.clickFirstProduct();

        Assert.assertTrue(product.isProductPageLoaded(),
                "Product page did not load properly");

        ScreenshotUtil.takeScreenshot(driver, "Product_Details_Page");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
