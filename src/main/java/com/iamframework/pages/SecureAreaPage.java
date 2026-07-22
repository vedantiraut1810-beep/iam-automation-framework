package com.iamframework.pages;

import org.openqa.selenium.WebDriver;

import com.iamframework.base.BasePage;

import org.openqa.selenium.By;

public class SecureAreaPage extends BasePage{

      private By successMessage = By.id("flash");
      private By logoutButton = By.cssSelector("a[href='/logout']");

    public SecureAreaPage(WebDriver driver){
        super(driver);
    }

    public String getSuccessMessage(){
       return getText(successMessage);
    }

   

    public void logout(){
        click(logoutButton);

    }


}
