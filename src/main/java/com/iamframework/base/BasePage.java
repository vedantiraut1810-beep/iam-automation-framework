package com.iamframework.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import com.iamframework.utils.WaitUtils;

public class BasePage {

    protected WebDriver driver;
    protected WaitUtils waitUtils;

    public BasePage(WebDriver driver){
        this.driver=driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void type(By locator, String text){
        waitUtils.waitForVisibility(locator);
        driver.findElement(locator).clear();
        driver.findElement(locator).sendKeys(text);
    }

    public void click(By locator){
        waitUtils.waitForVisibility(locator);
        driver.findElement(locator).click();
    }

    public String getText(By locator){
        waitUtils.waitForVisibility(locator);
        driver.findElement(locator).clear();
        return driver.findElement(locator).getText();
    }

}
