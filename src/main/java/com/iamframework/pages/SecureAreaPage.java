package com.iamframework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class SecureAreaPage extends BasePage{


    public SecureAreaPage(WebDriver driver){
        super(driver);
    }

    public String getSuccessMessage(){
       return driver.findElement(By.id("flash")).getText();
    }

    public String logoutButtonLocator="a[href='/logout']";

    public void clickLogoutButton(){
        driver.findElement(By.cssSelector(logoutButtonLocator)).click();

    }


}
