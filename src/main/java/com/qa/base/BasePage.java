package com.qa.base;

import java.time.Duration; // New Import
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement; // New Import
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions; // New Import
import org.openqa.selenium.support.ui.WebDriverWait; // New Import

public class BasePage {
    protected WebDriver driver;

    // Constructor is correct
    public BasePage(WebDriver driver) 
    {
        this.driver = driver;
        PageFactory.initElements(driver, this); 
    }

    // --- NEW METHOD: Explicit Wait Utility ---
    protected void waitForElementToBeVisible(WebElement element) {
        // You can use a configurable timeout, but 10 seconds is standard
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
        wait.until(ExpectedConditions.visibilityOf(element));
    }
    // -----------------------------------------

    // Common methods for all pages
    public String getPageTitle() {
        return driver.getTitle();
    }
}