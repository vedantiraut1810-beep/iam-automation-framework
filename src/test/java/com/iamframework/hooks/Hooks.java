package com.iamframework.hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;

import org.openqa.selenium.WebDriver;
import com.iamframework.driver.DriverFactory;
import com.iamframework.config.ConfigReader;

public class Hooks {
    private WebDriver driver;

    @Before
    public void setUp(){
        driver = DriverFactory.getDriver();
        driver.get(ConfigReader.getProperty("baseUrl"));

    }

    @After
    public void tearDown(){
        DriverFactory.quitDriver();
    }

}
