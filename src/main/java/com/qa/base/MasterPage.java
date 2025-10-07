package com.qa.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver; // Corrected Import
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.qa.utils.ConfigReader;

public class MasterPage 
{
    // Best practice is to use 'protected' without 'static' 
    // if you plan to run tests in parallel, but we'll keep 'protected' for now.
	protected WebDriver driver; 
	protected ConfigReader cp;
		
	@BeforeMethod
	public void setUp()
	{
		cp = new ConfigReader();
		String browser = cp.getProperty("browser").toLowerCase(); // Use toLowerCase for safer comparison
		
		switch(browser) 
		{
		case "chrome":
			// System.setProperty is not required in modern Selenium (4.6+), 
            // but kept here for backward compatibility with your setup.
			System.setProperty(cp.getProperty("chromeWebDriver"), cp.getProperty("chromeDriverPath"));
			driver = new ChromeDriver();
			break; // <--- CRITICAL FIX: Missing 'break' statement
			
		case "firefox":
			System.setProperty(cp.getProperty("geckoWebDriver"), cp.getProperty("geckoDriverPath"));
			// <--- CRITICAL FIX: Must use FirefoxDriver
			driver = new FirefoxDriver(); 
			break; // <--- CRITICAL FIX: Missing 'break' statement
		
		case "edge":
			System.setProperty(cp.getProperty("edgeWebDriver"), cp.getProperty("edgeDriverPath"));
			driver = new EdgeDriver();
			break; // <--- CRITICAL FIX: Missing 'break' statement
			
		default:
			// If the browser property is missing or wrong, throw an exception
			throw new RuntimeException("Browser '" + browser + "' not supported or found in config.properties!");
		}
		
		// These lines must be outside the switch block
		driver.manage().window().maximize();
		driver.get(cp.getProperty("url_1"));
	}
	
	
	@AfterMethod
	public void tearDown()
	{
		if(driver != null)
            // Use driver.quit() to close all windows and end the WebDriver session,
            // which is safer than driver.close().
			driver.quit(); 
	}
}