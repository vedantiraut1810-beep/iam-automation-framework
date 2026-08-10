package com.iamframework.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;
    private static ExtentTest test;

    public static ExtentReports getInstance() {

        if (extent == null) {

            String reportPath = System.getProperty("user.dir")
        + "/test-output/ExtentReport.html";

System.out.println("Report Path : " + reportPath);

ExtentSparkReporter spark =
        new ExtentSparkReporter(reportPath);
            extent = new ExtentReports();

            System.out.println("Extent Report Initialized");

            extent.attachReporter(spark);

            extent.setSystemInfo("Framework", "IAM Automation Framework");
            extent.setSystemInfo("Tester", "Vedanti");
            extent.setSystemInfo("Environment", "QA");
        }

        return extent;
    }

    public static ExtentTest createTest(String testName) {

        test = getInstance().createTest(testName);

        return test;
    }

    public static ExtentTest getTest() {

        return test;
    }
}