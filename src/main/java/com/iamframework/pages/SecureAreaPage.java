package com.iamframework.pages;

import org.openqa.selenium.WebDriver;

import com.iamframework.base.BasePage;

import org.openqa.selenium.By;

public class SecureAreaPage extends BasePage{

    public SecureAreaPage(WebDriver driver){
        super(driver);
    }

    public String getSuccessMessage(){
       return getText(By.id("flash"));
    }

    public String logoutButtonLocator="a[href='/logout']";

    public void clickLogoutButton(){
        driver.findElement(By.cssSelector(logoutButtonLocator)).click();

    }


}
