package com.iamframework;

import org.openqa.selenium.WebDriver;

import com.iamframework.driver.DriverFactory;
import com.iamframework.pages.LoginPage;
import com.iamframework.pages.SecureAreaPage;
import com.iamframework.config.ConfigReader;

public class LaunchBrowser {
    public static void main(String[] args) {
       WebDriver driver = DriverFactory.getDriver();
       driver.get(ConfigReader.getProperty("baseUrl"));
      
       

    LoginPage loginPage = new LoginPage(driver);
   

    loginPage.login(ConfigReader.getProperty("username"),ConfigReader.getProperty("password"));

    SecureAreaPage secureAreaPage = new SecureAreaPage(driver);
    String successMessage = secureAreaPage.getSuccessMessage();
    System.out.println("["+successMessage+"]");

    String expectedMessage = "You logged into a secure area!";
    if(successMessage.contains(expectedMessage)){
        System.out.println("Pass");
    }
    else{
        System.out.println("Fail");
    }
    secureAreaPage.logout();
    String logoutMessage= loginPage.getSuccessLogoutMessage();
    String expectedLogoutMessage = "You logged out of the secure area!";
    if(logoutMessage.contains(expectedLogoutMessage)){
        System.out.println("Pass");
    }
    else{
        System.out.println("Fail");
    }
      DriverFactory.quitDriver();
    
}

}



