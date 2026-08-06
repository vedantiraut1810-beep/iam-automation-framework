package com.iamframework.pages;

import org.openqa.selenium.WebDriver;

import com.iamframework.base.BasePage;

import org.openqa.selenium.By;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver){
        super(driver);
    }   

    private static final Logger logger = LogManager.getLogger(LoginPage.class);

    private By username= By.id("username");
    private By password=By.id("password");
    private By loginButton = By.cssSelector("button[type='submit']");


    public void enterUsername(String usernameValue){
        type(username,usernameValue);
        logger.info("Entering username");
        
    }

    public void enterPassword(String passwordValue){
        type(password,passwordValue);
        logger.info("Entering password");    
    }

    public void clickLoginButton(){
    click(loginButton);
        logger.info("Clicking on Login Button");
    }

    public void login(String usernameValue, String passwordValue){
      
        enterUsername(usernameValue);
        enterPassword(passwordValue);
        clickLoginButton();

    }

    public String getSuccessLogoutMessage(){
        return getText(By.id("flash"));
    }

    
}
