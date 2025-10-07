package com.qa.base;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;

import com.qa.utils.ConfigReader;
import com.qa.utils.LocatorsReader;
import com.qa.utils.TestdataReader;



public class CommonMethods
{
    protected WebDriver driver;
    protected LocatorsReader loc;
    protected TestdataReader td;
    protected ConfigReader cp;
    
    // Logger
    protected static final Logger logger = Logger.getLogger(CommonMethods.class);

    public CommonMethods(WebDriver driver, LocatorsReader loc, TestdataReader td, ConfigReader cp) 
    {
        this.driver = driver;
        this.loc = loc; 
        this.td = td;
        this.cp = cp;
        
        // Initialize Logger
        PropertyConfigurator.configure(cp.getProperty("log4jpath"));
        logger.info("CommonMethods class initialized.");
    }

    // Wait until element is visible using xpath directly from properties
    public void handleExplicitWait_elementToBeVisible(String locatorKey)
    {
        String locatorValue = loc.getProperty(locatorKey); // get actual xpath
//        logger.info("Waiting for element: " + locatorKey + " (" + locatorValue + ") to be visible.");
        logger.info("Waiting for element: " + locatorKey + " to be visible.");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locatorValue)));

        logger.info("Element: " + locatorKey + " is visible.");
    }

    // Get element directly by xpath
    public WebElement getElement(String locatorKey)
    {
        String locatorValue = loc.getProperty(locatorKey); // get actual xpath
        handleExplicitWait_elementToBeVisible(locatorKey);
        return driver.findElement(By.xpath(locatorValue));
    }

    // Action methods
    public void clickWebElement(String locatorKey)
    {
        getElement(locatorKey).click();
    }
    
    public void clearData(String locatorKey)
    {
        getElement(locatorKey).clear();
    }

    public void enterData(String locatorKey, String testdataKey)
    {
        getElement(locatorKey).sendKeys(td.getProperty(testdataKey));
    }
    
    public void clickButton(String locatorKey)
    {
        getElement(locatorKey).click();
    }
    
    public void captureScreenshot(ITestResult result)
    {
    	if(ITestResult.FAILURE == result.getStatus())
    	{

    		try {
        		TakesScreenshot ts = (TakesScreenshot) driver;
        		File sourceFile = ts.getScreenshotAs(OutputType.FILE);
        		// 1. Define the desired human-readable, filename-safe format
                // Example: 2025-10-06_13-54-08
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
                
                // 2. Get the current date and time and format it
        	    String timestamp = LocalDateTime.now().format(formatter);
                
//                // 3. Optional: Clean up test name to prevent illegal file path characters
//                String cleanTestName = result.getName().replaceAll("[^a-zA-Z0-9_-]", "");
                
        	    // 4. Combine the test name and the formatted timestamp
        	    String screenshotName = result.getName() + "_" + timestamp + ".png";
//        	    String screenshotName = cleanTestName + "_" + timestamp + ".png";
        		File destFolder = new File("./screenshots/"+screenshotName);
				FileUtils.copyFile(sourceFile,destFolder);
				logger.info(result.getName()+" method() failed !!, screenshot captured");
			} 
    		catch (IOException e) 
    		{

				e.printStackTrace();
			}
    		
    		
    	}
    }
    
    
}
