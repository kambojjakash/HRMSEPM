package com.cubiclogics.pageobjects;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RequestsPageObject {

	WebDriver driver;
	WebDriverWait wait;

	public RequestsPageObject(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		PageFactory.initElements(driver, this);
	}

	// Locate the "Appraisal Cycle" button using a unique ID
	@FindBy(xpath = "//button[@name='Appraisal Cycle']")
	private WebElement appraisalCycleButton;

	// Locate the "Manager Request" button using a unique ID
	@FindBy(xpath = "//button[@name='Manager Request']")
	private WebElement managerRequestButton;

	// Locate the "KPI" button using a unique ID
	@FindBy(xpath = "//button[@name='KPI']")
	private WebElement kpiButton;

	// Constructor to initialize WebElements and WebDriverWait

	// Method to click on "Appraisal Cycle" with explicit wait
	public void clickAppraisalCycleButton() {
		// Wait until the "Appraisal Cycle" button is clickable
		wait.until(ExpectedConditions.elementToBeClickable(appraisalCycleButton));
		appraisalCycleButton.click();
	}

	// Method to click on "Manager Request" with explicit wait
	public void clickManagerRequestButton() {
		// Wait until the "Manager Request" button is clickable
		wait.until(ExpectedConditions.elementToBeClickable(managerRequestButton));
		managerRequestButton.click();
	}

	// Method to click on "KPI" with explicit wait
	public void clickKpiButton() {
		// Wait until the "KPI" button is clickable
		wait.until(ExpectedConditions.elementToBeClickable(kpiButton));
		kpiButton.click();
	}

	private By appraisalCycleSearch = By.id("ReviewCycle"); // Locator for the Manager field
	private By employeeNameSearch = By.id("UserName"); // Locator for the Employee Name field

	// Method to enter text into the Manager search field
	public void enterappraisalCycleSearch(String managerName) {
		WebElement managerInput = driver.findElement(appraisalCycleSearch);
		// Wait until the element is clickable
		wait.until(ExpectedConditions.elementToBeClickable(appraisalCycleSearch));
		managerInput.clear(); // Clear any existing text
		managerInput.sendKeys(managerName); // Enter the provided manager name
	}

	// Method to enter text into the Employee Name search field
	public void enterEmployeeNameText(String employeeName) {
		WebElement employeeNameInput = driver.findElement(employeeNameSearch);
		// Wait until the element is clickable
		wait.until(ExpectedConditions.elementToBeClickable(employeeNameSearch));
		employeeNameInput.clear(); // Clear any existing text
		employeeNameInput.sendKeys(employeeName); // Enter the provided employee name
	}

	private By extendButton = By.id("HRExecutiveView-PrimaryButton0"); // Locator for Extend button
	private By rejectButton = By.id("HRExecutiveView-PrimaryButton1"); // L

	public void clickExtendButton() {
		
		WebElement extendBtn =		wait.until(ExpectedConditions.visibilityOfElementLocated(extendButton)); // Wait until the Extend button is clickable
		extendBtn.click(); // Click the Extend button
		System.out.println("Extend button clicked.");
	}

	// Method to click the "Reject" button
	public void clickRejectButton() {
		WebElement rejectBtn = driver.findElement(rejectButton);
		wait.until(ExpectedConditions.elementToBeClickable(rejectBtn)); // Wait until the Reject button is clickable
		rejectBtn.click(); // Click the Reject button
		System.out.println("Reject button clicked.");
	}

}