package com.iamframework.utils;

import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;

public class ScreenShotUtils {

    private WebDriver driver;

    public ScreenShotUtils(WebDriver driver){
        this.driver=driver;
    }

    public String takeScreenshot(String fileName) throws IOException{
        TakesScreenshot ts = (TakesScreenshot) driver;
        File sourceFile = ts.getScreenshotAs(OutputType.FILE);

        Path destination = Paths.get("screenshots", fileName + ".png");

        Files.createDirectories(destination.getParent());
        Files.copy(sourceFile.toPath(), destination);

        return destination.toString();

    }


}
