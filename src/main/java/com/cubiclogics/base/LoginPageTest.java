package com.cubiclogics.base;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.cubiclogics.pageobjects.*;
import com.cubiclogics.properties.ConfigProp;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginPageTest {

	LoginPageObjects loginpageobject;
	LoginPageObjects loginpageobject2;

	public void loginToApplication(WebDriver driver) throws IOException, InterruptedException {
		loginpageobject = new LoginPageObjects(driver);
		driver.get(ConfigProp.URL.getKey());

		loginpageobject.setEmailAddress(ConfigProp.AdminEmailId.getKey());
		Thread.sleep(1000);
		loginpageobject.clickNext();
		Thread.sleep(1000);
		loginpageobject.setPassword(ConfigProp.PASSWORD.getKey());
		Thread.sleep(1000);
		loginpageobject.clickSignIn();
		Thread.sleep(1000);
		loginpageobject.clickYesButton();
		GoToEPM(driver);
		
		try
		
		{Thread.sleep(5000);}
		
		catch (Exception e)
		{
			
		}
		System.out.println("Logined Sucessfully");

	}
	public void GoToEPM(WebDriver driver) {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    // Wait for main container
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.cssSelector("div.HCMParentBox")
	    ));

	    By timeOffLocator = By.xpath("//div[contains(@class,'appItem')]//span[normalize-space()='Performance']");
	    By threeDotsLocator = By.cssSelector("span[aria-haspopup='menu']");

	    int maxAttempts = 3;

	    // 🔥 STEP 1: Try direct click (3 times)
	    for (int attempt = 1; attempt <= maxAttempts; attempt++) {
	        try {
	            System.out.println("Direct click attempt: " + attempt);

	            WebElement el = wait.until(
	                    ExpectedConditions.elementToBeClickable(timeOffLocator)
	            );

	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", el);
	            el.click();

	            System.out.println("Clicked Performance Management directly");
	            return;

	        } catch (Exception e) {
	            System.out.println("Direct attempt failed: " + attempt);
	            try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
	        }
	    }

	    // 🔥 STEP 2: Try 3 dots menu (ONLY AFTER LOOP)
	    try {
	        System.out.println("Trying 3 dots menu after retries");

	        WebElement threeDots = wait.until(
	                ExpectedConditions.elementToBeClickable(threeDotsLocator)
	        );
	        threeDots.click();

	        WebElement menuItem = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//span[normalize-space()='Performance']")
	                )
	        );

	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", menuItem);
	        menuItem.click();

	        System.out.println("Clicked Performance Management from 3 dots menu");
	        return;

	    } catch (Exception e) {
	        System.out.println("3 dots fallback failed");
	    }

	    // ❌ FINAL fallback (JS click)
	    try {
	        WebElement el = driver.findElement(timeOffLocator);
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
	        System.out.println("Clicked using JS fallback");
	    } catch (Exception ex) {
	        throw new RuntimeException("Failed to click Performance Management after all attempts");
	    }
	}
		
	public void loginToApplication(WebDriver driver, String email, String password) throws IOException, InterruptedException {

		loginpageobject2 = new LoginPageObjects(driver);
		driver.get(ConfigProp.URL.getKey());

		loginpageobject2.setEmailAddress(email);
		Thread.sleep(1000);
		loginpageobject2.clickNext();
		Thread.sleep(1000);
		loginpageobject2.setPassword(password);
		Thread.sleep(1000);
		loginpageobject2.clickSignIn();
		Thread.sleep(1000);
		loginpageobject2.clickYesButton();
		GoToEPM(driver);
		WebDriverWait	wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
//		        By.xpath("//div[contains(@class,'CanvasZone')]")));
		
		try 
		{
			Thread.sleep(5000);
		}
		catch (Exception e)
		{
			
		}

		System.out.println("Logined Sucessfully");
	}


}
