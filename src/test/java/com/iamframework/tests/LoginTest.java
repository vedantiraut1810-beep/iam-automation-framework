package com.iamframework.tests;

import com.iamframework.base.BaseTest;
import com.iamframework.config.ConfigReader;
import org.testng.annotations.Test;
import com.iamframework.pages.LoginPage;
import com.iamframework.pages.SecureAreaPage;
import org.testng.Assert;


public class LoginTest extends BaseTest{

    @Test
    public void verifySuccessfullLogin(){
    
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.getProperty("username"),ConfigReader.getProperty("password"));

        SecureAreaPage secureAreaPage = new SecureAreaPage(driver);

        String actualMessage = secureAreaPage.getSuccessMessage();
        Assert.assertTrue(actualMessage.contains("You logged into a secure area!"));

        


    }


}


