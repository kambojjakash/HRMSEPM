package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UploadInstuctionsPageObject {

	private WebDriver driver;
	private WebDriverWait wait;

	public UploadInstuctionsPageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // LONG wait
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[contains(@id,'EPMMainSetting')]//label[text()='Upload']")
	private WebElement uploadButton;
	
	
	  public void clickUploadButton() {
	        wait.until(ExpectedConditions.refreshed(
	                ExpectedConditions.elementToBeClickable(uploadButton)
	        )).click();
	    }

	  
	  @FindBy(xpath = "//div[contains(@id,'EPMMainSetting')]//button[text()='Remove']")
	  private WebElement removeButton;
	  
	  
	  public void clickRemoveButton() {
		    wait.until(ExpectedConditions.refreshed(
		            ExpectedConditions.elementToBeClickable(removeButton)
		    )).click();
		}

	  
	  @FindBy(xpath = "// div[@id='EPMMainSetting-div349']//div[@id='FileViewer-div3']")
	  private WebElement failedMessage;
	  
	  
	  public String getfailedMessage() {
		    return wait.until(ExpectedConditions.refreshed(
		            ExpectedConditions.elementToBeClickable(failedMessage)
		    )).getText();
		}

	  @FindBy(xpath = "//a[@id='EPMMainSetting-A1']")
	  private WebElement uplaodedFile;
	  

	  
	  public String getuplaodedFileName() {
		    return wait.until(ExpectedConditions.refreshed(
		            ExpectedConditions.elementToBeClickable(uplaodedFile)
		    )).getText();
		}

	

}
