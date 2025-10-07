package com.qa.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.qa.utils.ConfigReader;

public class BaseTest 
{
    protected WebDriver driver;
    protected ConfigReader config;

    @BeforeMethod
    public void setUp() 
    {
        config = new ConfigReader();
        String browser = config.getProperty("browser");

        if (browser.equalsIgnoreCase("chrome")) 
        {
            System.setProperty(config.getProperty("chromeWebDriver"), config.getProperty("chromeDriverPath"));
            driver = new ChromeDriver();
        }
        // Later you can extend for Firefox, Edge etc.

        driver.manage().window().maximize();
        driver.get(config.getProperty("url")); // open application URL from config
    }

    @AfterMethod
    public void tearDown() 
    {
        if (driver != null) 
        {
            driver.quit();
        }
    }
}
