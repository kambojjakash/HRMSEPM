package com.cubiclogics.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.cubiclogics.utility.Utils;

import java.time.Duration;

public class PIPPageObject {

	WebDriver driver;
	WebDriverWait wait;
	Utils utils;

	// Constructor
	public PIPPageObject(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		utils = new Utils(driver);

	}

	// ======= WebElements using @FindBy =======

	// Employee Name input field
	@FindBy(xpath = "//input[@placeholder='Enter Names or Email addresses']")
	private WebElement employeeNameField;

	// Reason input field (Performance Improvement Plan)
	@FindBy(xpath = "//div[@id='AddEditEmployeePIPDiv4']//div[contains(@class,'ql-editor')]")
	private WebElement reasonField;

	// Start Date field
	@FindBy(xpath = "//div[@id='Employee-Datepicker1']")
	private WebElement startDateField;

	// End Date field
	@FindBy(xpath = "//div[@id='Employee-Datepicker2']")
	private WebElement endDateField;

	// Planned Activities textarea
	@FindBy(xpath = "//div[@id='AddEditEmployeePIPDiv11']//div[contains(@class,'ql-editor')]")
	private WebElement plannedActivitiesField;

	// Add Task button
	@FindBy(id = "Employee-Iconbutton2")
	private WebElement addTaskButton;

	// Save button
	@FindBy(id = "InProgressUpdatePostDataButton")
	private WebElement saveButton;

	// ======= Action Methods =======

	// Method to enter employee name
	public void enterEmployeeName(String name) {
		wait.until(ExpectedConditions.visibilityOf(employeeNameField));
		employeeNameField.clear();
		employeeNameField.sendKeys(name);
	}

	// Method to enter reason
	public void enterReason(String reason) {
		wait.until(ExpectedConditions.visibilityOf(reasonField));
		reasonField.clear();
		reasonField.sendKeys(reason);
	}

	// Method to enter start date
	public void clickStartDate() {
		wait.until(ExpectedConditions.elementToBeClickable(startDateField));
		startDateField.click();

	}

	// Method to enter end date
	public void clickEndDate() {
		wait.until(ExpectedConditions.elementToBeClickable(endDateField));
		endDateField.click();
	}

	// Method to enter planned activities
	public void enterPlannedActivities(String activities) {
		wait.until(ExpectedConditions.visibilityOf(plannedActivitiesField));
		plannedActivitiesField.clear();
		plannedActivitiesField.sendKeys(activities);
	}

	// Method to click the "Add Task" button
	public void clickAddTask() {
		wait.until(ExpectedConditions.elementToBeClickable(addTaskButton));
		addTaskButton.click();
	}

	// Method to click the "Save" button
	public void clickSave() {
		wait.until(ExpectedConditions.elementToBeClickable(saveButton));
		saveButton.click();
	}

	// ======= WebElements using XPath and contains =======

	// Find the 'In-Progress' tab button using XPath contains method
	@FindBy(xpath = "//button[contains(@data-content, 'In-Progress')]")
	private WebElement inProgressTabButton;

	// Find the 'Completed' tab button using XPath contains method
	@FindBy(xpath = "//button[contains(@data-content, 'Completed')]")
	private WebElement completedTabButton;

	// Find the 'PIP' tab button using XPath contains method
	@FindBy(xpath = "//button[contains(@data-content, 'PIP')]")
	private WebElement pipTabButton;

	// Find the 'Another Tab' using XPath contains method (example)
	@FindBy(xpath = "//button[contains(@data-content, 'Another Tab')]")
	private WebElement anotherTabButton;

	// ======= Action Methods with Explicit Wait =======

	// Click the 'In-Progress' tab button
	public void clickInProgressTab() {
		wait.until(ExpectedConditions.elementToBeClickable(inProgressTabButton)).click();
	}

	// Click the 'Completed' tab button
	public void clickCompletedTab() {
		wait.until(ExpectedConditions.elementToBeClickable(completedTabButton)).click();
	}

	// Click the 'PIP' tab button
	public void clickPipTab() {
		wait.until(ExpectedConditions.elementToBeClickable(pipTabButton)).click();
	}

	// Click the 'Another Tab' (example tab) button
	public void clickAnotherTab() {
		wait.until(ExpectedConditions.elementToBeClickable(anotherTabButton)).click();
	}

	//////////////////// get Methods ////////////////

	// Unique locators for each field in the form
	private By employeeName = By.xpath("//div[contains(@class, 'cp-selected-name')]");
	private By reasonTextArea = By.xpath("//div[@id='Employee-Reactquill1']//p");
	private By getstartDateField = By.xpath("//div[@id='Employee-Datepicker1-label']");
	private By getendDateField = By.xpath("//div[@id='Employee-Datepicker2-label']");
	private By taskDescription1 = By.xpath("//input[@id='AddEditEmployeePIPTaskDescriptionTextField_0']");
	private By taskStartDate1 = By.xpath("//div[@id='Employee-Datepicker3-label']");
	private By taskDescription2 = By.xpath("//input[@id='AddEditEmployeePIPTaskDescriptionTextField_1']");
	private By taskStartDate2 = By.xpath("//div[@id='Employee-Datepicker3-label'][2]");
	private By taskDescription3 = By.xpath("//input[@id='AddEditEmployeePIPTaskDescriptionTextField_2']");
	private By taskStartDate3 = By.xpath("//div[@id='Employee-Datepicker3-label'][3]");

	// Method to get Employee Name
	public String getEmployeeName() {
		WebElement employeeElement = wait.until(ExpectedConditions.visibilityOfElementLocated(employeeName));
		return employeeElement.getText().trim();
	}

	// Method to get the Reason for PIP
	public String getReason() {
		WebElement reasonElement = wait.until(ExpectedConditions.visibilityOfElementLocated(reasonTextArea));
		return reasonElement.getText().trim();
	}

	// Method to get the Start Date
	public String getStartDate() {
		WebElement startDateElement = wait.until(ExpectedConditions.visibilityOfElementLocated(getstartDateField));
		return startDateElement.getText().trim();
	}

	// Method to get the End Date
	public String getEndDate() {
		WebElement endDateElement = wait.until(ExpectedConditions.visibilityOfElementLocated(getendDateField));
		return endDateElement.getText().trim();
	}

	// Method to get Task 1 Description
	public String getTaskDescription1() {
		WebElement taskDesc1 = wait.until(ExpectedConditions.visibilityOfElementLocated(taskDescription1));
		return taskDesc1.getAttribute("value").trim();
	}

	// Method to get Task 1 Start Date
	public String getTaskStartDate1() {
		WebElement taskStartDate1Element = wait.until(ExpectedConditions.visibilityOfElementLocated(taskStartDate1));
		return taskStartDate1Element.getText().trim();
	}

	// Method to get Task 2 Description
	public String getTaskDescription2() {
		WebElement taskDesc2 = wait.until(ExpectedConditions.visibilityOfElementLocated(taskDescription2));
		return taskDesc2.getAttribute("value").trim();
	}

	// Method to get Task 2 Start Date
	public String getTaskStartDate2() {
		WebElement taskStartDate2Element = wait.until(ExpectedConditions.visibilityOfElementLocated(taskStartDate2));
		return taskStartDate2Element.getText().trim();
	}

	// Method to get Task 3 Description
	public String getTaskDescription3() {
		WebElement taskDesc3 = wait.until(ExpectedConditions.visibilityOfElementLocated(taskDescription3));
		return taskDesc3.getAttribute("value").trim();
	}

	// Method to get Task 3 Start Date
	public String getTaskStartDate3() {
		WebElement taskStartDate3Element = wait.until(ExpectedConditions.visibilityOfElementLocated(taskStartDate3));
		return taskStartDate3Element.getText().trim();
	}

	@FindBy(xpath = "//button[@id='InProgressOpenAddPanelCmdBarButton']")
	private WebElement addButton;

	// ======= Action Methods with Explicit Wait =======

	// Click the 'In-Progress' tab button
	public void clickAdd() {
		wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
	}

	// ======= Action Methods with Explicit Wait =======

	// Click the 'In-Progress' tab button
	public void makeDecision() {
		By locator = By.xpath("//button[@id='Make Decision']");
		WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator)); // Corrected method to wait
																							// for a single element
		el.click(); // Perform the click on the element
	}

	public void enterDetailsAndAdd(int times) throws InterruptedException {
		for (int i = 0; i <= (times-1); i++) {
			// Enter task description (assuming task description field id is
			// 'AddEditEmployeePIPTaskDescriptionTextField_0')
			WebElement taskDescription = driver.findElement(By.id("AddEditEmployeePIPTaskDescriptionTextField_" + i));
			taskDescription.clear();
			taskDescription.sendKeys("Task" + (i + 1));

			// Click on the start date field (assuming start date picker id is
			// 'AddEditEmployeePIPTaskStartDatePicker_0')
			WebElement startDateField = driver.findElement(By.id("AddEditEmployeePIPTaskStartDatePicker_" + i));
			wait.until(ExpectedConditions.elementToBeClickable(startDateField)).click();

			// Select start date (assuming you want to set a fixed date, replace with
			try {
				Thread.sleep(1000); // Adjust sleep time if needed
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			utils.selectDate(utils.getCurrentDate()); // Replace with dynamic date if needed

			// Click on the end date field (assuming end date picker id is
			// 'Employee-Datepicker3')
			WebElement endDateField = driver.findElement(By.id("Employee-Datepicker3"));
			wait.until(ExpectedConditions.elementToBeClickable(endDateField)).click();
			
			// Select end date (assuming you want to set a fixed date, replace with dynamic
			// date if needed)

			try {
				Thread.sleep(1000); // Adjust sleep time if needed
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			utils.selectDate(utils.generateRandomFutureDate(10)); // Replace with dynamic date if needed

			// Click on the 'Add Task' button (assuming the button id is
			// 'Employee-Iconbutton2')
			WebElement addButton = driver.findElement(By.id("Employee-Iconbutton2"));
			wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();

			// Optionally, wait for a moment to ensure the task is added
			try {
				Thread.sleep(1000); // Adjust sleep time if needed
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

}
