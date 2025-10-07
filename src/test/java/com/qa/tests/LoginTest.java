package com.qa.tests;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.qa.base.MasterPage;
import com.qa.pages.LoginPage;
import com.qa.utils.LocatorsReader;
import com.qa.utils.TestdataReader;

public class LoginTest extends MasterPage 
{    
    private LocatorsReader loc;
    private TestdataReader td;
    private LoginPage login; 
    
    @BeforeMethod
    public void setupPage()
    {
        // Initialize the Utility Readers
        this.loc = new LocatorsReader();
        this.td = new TestdataReader();
        this.login = new LoginPage(driver, loc, td, cp);
    }
    
    @Test
    public void loginTest() 
    {
    	
    	login.clickEmail();
    	login.enterEmail();
    	login.clickLogin();

    }
    
    @AfterMethod
    public void takeScreenshot(ITestResult result)
    {
    	LoginPage login = new LoginPage(driver, loc, td, cp);
    	login.captureScreenshot(result);
    }
    
}
