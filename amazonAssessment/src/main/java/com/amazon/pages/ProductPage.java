package com.amazon.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    By addToCartButton = By.id("feature-bullets");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isProductPageLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartButton))
                .isDisplayed();
    }

    By firstProduct = By.cssSelector("div[data-component-type='s-search-result'] h2 span");


    public void clickFirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
    }

}
