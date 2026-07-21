package com.iamframework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class BasePage {

    protected WebDriver driver;

    public BasePage(WebDriver driver){
        this.driver=driver;
    }

    public void type(By locator, String text){
        driver.findElement(locator).sendKeys(text);
    }

    public void click(By locator){
        driver.findElement(locator).click();
    }

    public String getText(By locator){
        return driver.findElement(locator).getText();
    }

}
