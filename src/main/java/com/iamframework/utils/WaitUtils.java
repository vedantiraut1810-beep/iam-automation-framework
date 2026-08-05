package com.iamframework.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;

import com.iamframework.config.ConfigReader;

public class WaitUtils {
    private WebDriver driver;
    public WaitUtils(WebDriver driver){
        this.driver=driver;
    }
    public void waitForVisibility(By locator){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("explicitWait"))));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}
