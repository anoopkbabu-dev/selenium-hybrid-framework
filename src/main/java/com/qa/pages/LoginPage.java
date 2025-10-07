package com.qa.pages;

import org.openqa.selenium.WebDriver;

import com.qa.base.CommonMethods;
import com.qa.utils.ConfigReader;
import com.qa.utils.LocatorsReader;
import com.qa.utils.TestdataReader;

public class LoginPage extends CommonMethods
{

    public LoginPage(WebDriver driver, LocatorsReader loc, TestdataReader td, ConfigReader cp) 
    {
        super(driver, loc, td, cp);
    }
    
	public void clickEmail()
	{   logger.info("Starting login attempt.");
		clickWebElement("emailXpath");
		logger.info("Clicked Email field");
	}
	public void clearEmail()
	{   logger.info("Before Clearing email field attempt.");
		clearData("emailXpath");
		logger.info("Cleared Email field");
	}

	public void enterEmail()
	{
		clearEmail();
		logger.info("Before Entering data in email field attempt.");
		enterData("emailXpath","testData1");
		logger.info("Entered Email");
	}
	
	public void clickLogin()
	{
		logger.info("Before click on Login Btn attempt.");
		clickButton("loginButtonXpathh");
		logger.info("Clicked login button");
	}
	
	
}
