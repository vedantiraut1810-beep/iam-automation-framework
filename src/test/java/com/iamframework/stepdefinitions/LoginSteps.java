package com.iamframework.stepdefinitions;

import org.testng.Assert;
import com.iamframework.config.ConfigReader;
import com.iamframework.driver.DriverFactory;
import com.iamframework.pages.LoginPage;
import com.iamframework.pages.SecureAreaPage;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class LoginSteps {
    LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
    SecureAreaPage secureAreaPage = new SecureAreaPage(DriverFactory.getDriver());
    @Given("User launches the application")
    public void user_launches_the_application(){
        System.out.println("Application Launched");
    }

    @When("User enters valid username and password")
    public void user_enters_valid_username_and_password(){
        loginPage.enterUsername(
            ConfigReader.getProperty("username"));
        loginPage.enterPassword(
            ConfigReader.getProperty("password")
        );
        System.out.println("User enters valid username and password");
    }

    @When("User clicks Login button")
    public void user_clicks_on_login_button(){
        loginPage.clickLoginButton();
        System.out.println("User clicks on login button");
    }

    @Then("User should be logged in successfully")
    public void user_should_be_logged_in_successfully(){
        Assert.assertTrue(
            secureAreaPage.getSuccessMessage().contains("You logged into a secure area!")
        );
    }

   

}
