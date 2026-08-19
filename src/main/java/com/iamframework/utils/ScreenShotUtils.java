package com.iamframework.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenShotUtils {

    private WebDriver driver;

    public ScreenShotUtils(WebDriver driver) {
        this.driver = driver;
    }

    public String takeScreenshot(String testName) throws IOException {

        TakesScreenshot ts = (TakesScreenshot) driver;

        File sourceFile = ts.getScreenshotAs(OutputType.FILE);

        String timestamp =
                new SimpleDateFormat("yyyyMMdd_HHmmss")
                        .format(new Date());

        String fileName = testName + "_" + timestamp + ".png";

        Path destination =
                Paths.get("screenshots", fileName);

        Files.createDirectories(destination.getParent());

        Files.copy(
                sourceFile.toPath(),
                destination,
                StandardCopyOption.REPLACE_EXISTING
        );

        return destination.toString();
    }
}