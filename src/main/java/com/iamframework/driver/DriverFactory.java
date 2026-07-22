package com.iamframework.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import com.iamframework.config.ConfigReader;

public class DriverFactory {

    private static WebDriver driver;

    public static WebDriver getDriver(){

        String browser = ConfigReader.getProperty("browser");

        if(driver==null){
            switch(browser){
                case "chrome": driver = new ChromeDriver();
                break;
                case "edge": driver = new EdgeDriver();
                break;
                case "firefox": driver = new FirefoxDriver();
                break;
                default : throw new IllegalArgumentException("Invalid browser name:"+browser);

            }
        }
        return driver;
    }

    public static void quitDriver(){
        if(driver!=null){
            driver.quit();
            driver=null;
        }
    }

}
