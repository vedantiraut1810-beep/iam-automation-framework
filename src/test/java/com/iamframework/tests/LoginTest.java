package com.iamframework.tests;

import com.iamframework.base.BaseTest;
import com.iamframework.config.ConfigReader;
import org.testng.annotations.Test;
import com.iamframework.pages.LoginPage;


public class LoginTest extends BaseTest{

    @Test
    public void verifySuccessfullLogin(){
    
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.getProperty("username"),ConfigReader.getProperty("password"));
    }


}


