package com.iamframework.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.iamframework.driver.DriverFactory;
import com.iamframework.utils.ScreenShotUtils;

import org.testng.ITestContext;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.iamframework.reports.ExtentManager;

public class TestListener implements ITestListener {

    private static ExtentReports extent = ExtentManager.getInstance();
    private static ExtentTest test;

    @Override
    public void onTestStart(ITestResult result){
        System.out.println("Test started: "+ result.getName());
        test = ExtentManager.createTest(result.getName());


    }

    @Override
    public void onTestSuccess(ITestResult result){
        System.out.println("Test passed:"+ result.getName());
        test.pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

    System.out.println("Test Failed : " + result.getName());
    test.fail(result.getThrowable());

    ScreenShotUtils screenshotUtils =
            new ScreenShotUtils(DriverFactory.getDriver());

    try {

        String path = screenshotUtils.takeScreenshot(result.getName());
        test.addScreenCaptureFromPath(path);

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
        System.out.println("Flushing Report...");
        extent.flush();
        System.out.println("Execution Completed");
    }

}
