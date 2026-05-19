package com.cubiclogics.pageobjects;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class LoginPageObjects {

	WebDriver driver;
	WebDriverWait wait;
	Actions actions;

	public LoginPageObjects(WebDriver driver) throws IOException {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(60)); // Global wait
		actions = new Actions(driver);
	}

	// =================== WebElements ===================

//	@FindBy(id = "//input[@name='loginfmt']")
//	private WebElement loginemailbox;
//	
	
	
	@FindBy(id = "i0116")
	private WebElement loginemailbox;
	
	

	@FindBy(xpath = "//input[@id='idSIButton9']")
	private WebElement nextbutton;

	@FindBy(xpath = "//input[@name='passwd']")
	private WebElement loginpassbox;
	

	@FindBy(xpath = "//input[@type='submit']")
	private WebElement yesbutton;

	// =================== Actions with Waits ===================

	public void setEmailAddress(String emailid) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(loginemailbox)));
		loginemailbox.sendKeys(emailid);
	}

	public void clickSignIn() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.presenceOfElementLocated(By.id("idSIButton9")))).click();
	}
	
	public void clickNext() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(nextbutton))).click();
	}

	public void setPassword(String pass) {
		By passwordField = By.xpath("//input[@name='passwd']");
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(passwordField))).sendKeys(pass);
	}

	public void clickYesButton() {
		WebElement we = wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(yesbutton)));
		we.click();
	}

}