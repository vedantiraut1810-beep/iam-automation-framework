package com.iamframework.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.iamframework.driver.DriverFactory;
import com.iamframework.utils.ScreenShotUtils;

import org.testng.ITestContext;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result){
        System.out.println("Test started: "+ result.getName());

    }

    @Override
    public void onTestSuccess(ITestResult result){
        System.out.println("Test passed:"+ result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {

    System.out.println("Test Failed : " + result.getName());

    ScreenShotUtils screenshotUtils =
            new ScreenShotUtils(DriverFactory.getDriver());

    try {

        String path = screenshotUtils.takeScreenshot(result.getName());

        System.out.println("Screenshot saved at : " + path);

    } catch (Exception e) {
        System.out.println("Unable to capture screenshot.");

        e.printStackTrace();

    }
}


    @Override
    public void onTestSkipped(ITestResult result){
        System.out.println("Test skipped:"+ result.getName());
    }

    @Override
    public void onFinish(ITestContext context){
        System.out.println("Execution Completed");
    }

}
