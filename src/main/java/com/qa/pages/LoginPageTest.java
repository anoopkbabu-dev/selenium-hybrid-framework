package com.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import com.qa.base.BasePage;

public class LoginPageTest extends BasePage 
{
   
    // Constructor
    public LoginPageTest(WebDriver driver) 
    {
        super(driver);
    }

    // Page elements (using PageFactory)
    @FindBy(id = "username")
    private WebElement usernameInput;
    @FindBy(id = "password")
    private WebElement passwordInput;
    @FindBy(css = "button[type='submit']")
    private WebElement loginBtn;


    // Operation
    public void enterUsername(String username) 
    {
    	waitForElementToBeVisible(usernameInput);
        usernameInput.sendKeys(username);
    }

    public void enterPassword(String password) 
    {
        waitForElementToBeVisible(passwordInput);
        passwordInput.sendKeys(password);
    }

    public void clickLogin() 
    {
    	waitForElementToBeVisible(loginBtn);
        loginBtn.click();
    }

    
    public String getLoginPageTitle() 
    {
        return driver.getTitle(); // <--- Must return String
    }
    
    

}
