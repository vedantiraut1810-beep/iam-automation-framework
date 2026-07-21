package com.iamframework.pages;

import org.openqa.selenium.WebDriver;

import com.iamframework.base.BasePage;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver){
        super(driver);
    }   

    private By username= By.id("username");
    private By password=By.id("password");
    private By loginButton = By.cssSelector("button[type='submit']");


    public void enterUsername(String usernameValue){
        type(username,usernameValue);
        System.out.println("Entering username: "+ usernameValue);
        
    }

    public void enterPassword(String passwordValue){
        type(password,passwordValue);
        System.out.println("Entering password:"+passwordValue);    
    }

    public void clickLoginButton(){
    click(loginButton);
        System.out.println("Clicking on Login Button");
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
