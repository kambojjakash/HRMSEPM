package com.cubiclogics.utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenShots {

	public static String takeScreenshot(WebDriver driver, String testName, Object[] parameters) {

	    String paramString = Arrays.toString(parameters).replaceAll("[\\[\\] ,]", "_");

	    String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());

	    String screenshotName = testName + "_" + paramString + "_" + timeStamp + ".png";

	    String screenshotPath = ExtentManager.reportFolder + "/screenshots/" + screenshotName;

	    File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

	    try {
	        FileUtils.copyFile(srcFile, new File(screenshotPath));
	    } catch (IOException e) {
	        e.printStackTrace();
	    }

	    return screenshotPath;
	}
}
