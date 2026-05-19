package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DelegationPageObject {

	private WebDriver driver;
	private WebDriverWait wait;
	private org.openqa.selenium.interactions.Actions actions;
	JavascriptExecutor js;

	public DelegationPageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		actions = new Actions(driver);
		js = (JavascriptExecutor) driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
    // Dropdown options (generic for react-select)
    By addButton = By.xpath("//div[id='EPMDelegation-div19']");

    // Delegator & Delegatee (React Select inputs)
    By delegatorInput = By.id("react-select-10-input");
    By delegateeInput = By.id("react-select-11-input");

    // Dates
    By startDateInput = By.id("DatePicker5458-label");
    By endDateInput = By.id("DatePicker5463-label");

    // Status
    By activeRadio = By.id("ChoiceGroup5468-Active");
    By inactiveRadio = By.id("ChoiceGroup5468-Inactive");

    // Reason
    By reasonTextArea = By.id("EPMDelegation-textfield2");

    // Save Button
    By saveButton = By.id("EPMDelegation-primarybutton2");

    // Dropdown options (generic for react-select)
    By dropdownOptions = By.xpath("//div[contains(@class,'Select__option')]");


    // ===========================
    // Action Methods
    // ===========================

    // Select Delegator
    public void selectDelegator(String name) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(delegatorInput));
        input.click();
        input.sendKeys(name);

        wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownOptions));
        driver.findElement(By.xpath("//div[contains(@class,'Select__option') and text()='" + name + "']")).click();
    }

    // Select Delegatee
    public void selectDelegatee(String name) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(delegateeInput));
        input.click();
        input.sendKeys(name);

        wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownOptions));
        driver.findElement(By.xpath("//div[contains(@class,'Select__option') and text()='" + name + "']")).click();
    }

    // Click Start Date
    public void clickStartDate() {
        wait.until(ExpectedConditions.elementToBeClickable(startDateInput)).click();
    }

    // Enter Start Date
    public void enterStartDate(String date) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(startDateInput));
        element.click();
        element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
        element.sendKeys(date);
        driver.findElement(By.tagName("body")).click();
    }

    // Click End Date
    public void clickEndDate() {
        wait.until(ExpectedConditions.elementToBeClickable(endDateInput)).click();
    }

    // Enter End Date
    public void enterEndDate(String date) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(endDateInput));
        element.click();
        element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
        element.sendKeys(date);
        driver.findElement(By.tagName("body")).click();
    }

    // Select Status
    public void selectStatus(boolean isActive) {
        if (isActive) {
            wait.until(ExpectedConditions.elementToBeClickable(activeRadio)).click();
        } else {
            wait.until(ExpectedConditions.elementToBeClickable(inactiveRadio)).click();
        }
    }

    // Enter Reason
    public void enterReason(String reason) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(reasonTextArea));
        element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
        element.sendKeys(reason);
    }

    // Click Save
    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

	public void clickAddButton() {
		// TODO Auto-generated method stub
		 wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
	}
	
	
	
}







