package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UserPageObject {

	private WebDriver driver;
	private WebDriverWait wait;
	private Actions actions;

	public UserPageObject(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		actions = new Actions(driver);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // Updated to use Duration
	}

	@FindBy(xpath = "//button[contains(@name,'Inactive')]")
	private WebElement inactiveTab;

	@FindBy(xpath = "//button[contains(@name,'Active')]")
	private WebElement activeTab;

	public void clickInactiveTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(inactiveTab))).click();

	}

	public void clickActiveTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(activeTab))).click();

	}

	@FindBy(xpath = "//button[@name='EpmUsersSyncM365CmdBarButton']")
	private WebElement fullSyncFromM365Button;

	@FindBy(xpath = "//button[@name='EmpUsersProcessingOrSyncCmdBarButton']")
	private WebElement syncFrom365Button;

	@FindBy(xpath = "//button[@name='EpmUsersDownloadTemplateCmdBarButton_Two']")
	private WebElement exportButton;

	@FindBy(xpath = "//button[@name='EpmUsersCompactOrNormalViewButton']")
	private WebElement compactViewButton;

	@FindBy(xpath = "//button[@name='UserAlertWarningButton']")
	private WebElement userAlertWarningButton;

	@FindBy(xpath = "//div[@id='MainUsersCommandBarContainer']//div[@role='menubar']")
	private WebElement AdduserButton;

	public void clickAdduserButton() {
		wait.until(ExpectedConditions.elementToBeClickable(AdduserButton)).click();
	}

	// WebElements for the provided HTML code

	// Name input field
	@FindBy(css = "input.cp-search-input[placeholder='Enter a name or email adresses..']")
	private WebElement nameInputField;

	@FindBy(xpath = "//input[@name='userName']")
	private WebElement getnameInputField;

	// Job Title dropdown
	@FindBy(id = "EPMAddUsers-select1")
	private WebElement jobTitleDropdown;

	@FindBy(xpath = "//div[@id='EPMAddUsers-div10']//div[contains(@class,'singleValue')]")
	private WebElement getjobTitle;

	@FindBy(xpath = "//div[@id='EPMAddUsers-div14']//div[contains(@class,'singleValue')]")
	private WebElement getLocation;

	@FindBy(xpath = "//div[@id='EPMAddUsers-div12']//div[contains(@class,'singleValue')]")
	private WebElement getDepartment;

	@FindBy(xpath = "//div[@id='EPMAddUsers-div24']//span[contains(@id,'roleDropdown-option')]")
	private WebElement getRole;

	// Department dropdown
	@FindBy(id = "EPMAddUsers-select2")
	private WebElement departmentDropdown;

	// Location dropdown
	@FindBy(id = "EPMAddUsers-select3")
	private WebElement locationDropdown;
	
	
	
	@FindBy(id = "EPMAddUsers-select1")
	private WebElement JobTitleDropdown;
	
	
	
	
	
	
	

	// Company input field
	@FindBy(id = "EPMAddUsers-textfield3")
	private WebElement companyInputField;

	// Date of Joining field
	@FindBy(xpath = "//div[@id='EPMAddUsers-datepicker2-label']")
	private WebElement dateOfJoiningField;

	// User(s) Email ID field (disabled)
	@FindBy(id = "EPMAddUsers-textfield4")
	private WebElement userEmailField;

	// Employee ID input field
	@FindBy(id = "EPMAddUsers-textfield5")
	private WebElement employeeIdInputField;

	// Manager input field
	@FindBy(xpath = "//div[@id='EPMAddUsers-div23']//input")
	private WebElement managerInputField;

	// Role dropdown
	@FindBy(id = "roleDropdown-option")
	private WebElement roleDropdown;

	// Date of Birth dropdowns
	@FindBy(id = "Dropdown1105")
	private WebElement dayDropdown;
	@FindBy(id = "Dropdown1106")
	private WebElement monthDropdown;
	@FindBy(id = "yearDropdown")
	private WebElement yearDropdown;

	// Gender dropdown
	@FindBy(id = "genderDropdown-option")
	private WebElement genderDropdown;

	// Employee Type dropdown
	@FindBy(id = "employeeTypeDropdown-option")
	private WebElement employeeTypeDropdown;

	// User Status dropdown
	@FindBy(id = "userStatusDropdown-option")
	private WebElement userStatusDropdown;

	@FindBy(id = "EPMAddUsers-textfield6")
	private WebElement baseSalary;

	// External Manager Name input field
	@FindBy(css = "input.cp-search-input[placeholder='Enter a name or email adresses..']")
	private WebElement externalManagerNameInputField;

	// Weightage input field
	@FindBy(id = "EPMAddUsers-textfield7")
	private WebElement weightageInputField;

	// Add External Manager button
	@FindBy(name = "addExternalmanageButton")
	private WebElement addExternalManagerButton;

	// Save button
	@FindBy(name = "EpmUsersPostDataSaveButton_Two")
	private WebElement saveButton;

	// Save & Add More button
	@FindBy(name = "saveAndAddMorePostUsersDataButton")
	private WebElement saveAndAddMoreButton;

	@FindBy(xpath = "//input[@id='InlineSearch-username']")
	private WebElement nameColumnSearch;

	@FindBy(id = "InlineSearch-department")
	private WebElement departmentColumnSearch;

	@FindBy(id = "InlineSearch-location")
	private WebElement locationColumnSearch;

	@FindBy(id = "InlineSearch-dateofjoin2")
	private WebElement dateOfJoiningColumnSearch;

	@FindBy(id = "InlineSearch-managerEmailID")
	private WebElement managerNameColumnSearch;

	@FindBy(id = "InlineSearch-role")
	private WebElement roleColumnSearch;

	@FindBy(id = "InlineSearch-usertype")
	private WebElement userTypeColumnSearch;

	@FindBy(id = "InlineSearch-Modified")
	private WebElement modifiedColumnSearch;

	@FindBy(xpath = "//button[@id='EPMUsers-Primarybutton3']")
	private WebElement updateButton;

	public void clickUpdateButton() {
		wait.until(ExpectedConditions.elementToBeClickable(updateButton)).click();
	}

	public void clickFullSyncFromM365Button() {
		wait.until(ExpectedConditions.elementToBeClickable(fullSyncFromM365Button)).click();
	}

	public void clickSyncFrom365Button() {
		wait.until(ExpectedConditions.elementToBeClickable(syncFrom365Button)).click();
	}

	public void clickExportButton() {
		wait.until(ExpectedConditions.elementToBeClickable(exportButton)).click();
	}

	public void clickCompactViewButton() {
		wait.until(ExpectedConditions.elementToBeClickable(compactViewButton)).click();
	}

	public void clickUserAlertWarningButton() {
		wait.until(ExpectedConditions.elementToBeClickable(userAlertWarningButton)).click();
	}

	// Click methods for the WebElements

	public void enterName(String name) {
		wait.until(ExpectedConditions.visibilityOf(nameInputField)).sendKeys(name);
	}

//	public void selectJobTitle(String jobTitle) {
//		// wait.until(ExpectedConditions.visibilityOf(jobTitleDropdown)).sendKeys(jobTitle);
//
//		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(jobTitleDropdown)));
//
//		actions.moveToElement(jobTitleDropdown).click().sendKeys(jobTitleDropdown).pause(Duration.ofMillis(500))
//				.sendKeys(Keys.ENTER).build().perform();
//	}

	public void clickDepartment() {
		wait.until(ExpectedConditions.elementToBeClickable(departmentDropdown));
		actions.moveToElement(departmentDropdown).click(departmentDropdown).build().perform();
	}

	public void clickLocation() {
		wait.until(ExpectedConditions.visibilityOf(locationDropdown));
		actions.moveToElement(locationDropdown).click(locationDropdown).build().perform();
	}
	
	
	public void clickJobTitle() {
		wait.until(ExpectedConditions.visibilityOf(JobTitleDropdown));
		actions.moveToElement(JobTitleDropdown).click(JobTitleDropdown).build().perform();
	}

	public void enterCompany(String company) {
		wait.until(ExpectedConditions.visibilityOf(companyInputField));
		companyInputField.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		companyInputField.sendKeys(company);

	}

	public void selectDateOfJoining() {
		wait.until(ExpectedConditions.visibilityOf(dateOfJoiningField)).click();
	}

	public void enterEmployeeId(String employeeId) {
		wait.until(ExpectedConditions.visibilityOf(employeeIdInputField));
		employeeIdInputField.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		employeeIdInputField.sendKeys(employeeId);
	}

	public void enterManager(String manager) {
		wait.until(ExpectedConditions.visibilityOf(managerInputField));
		managerInputField.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		managerInputField.sendKeys(manager);

	}

	public void selectRole() {
		wait.until(ExpectedConditions.elementToBeClickable(roleDropdown));
		actions.moveToElement(roleDropdown).click(roleDropdown).build().perform();
		// Add logic to select the role from the dropdown
	}

	public void selectDateOfBirth(String day, String month, String year) {
		wait.until(ExpectedConditions.elementToBeClickable(dayDropdown)).click();
		// Add logic to select the day
		wait.until(ExpectedConditions.elementToBeClickable(monthDropdown)).click();
		// Add logic to select the month
		wait.until(ExpectedConditions.elementToBeClickable(yearDropdown)).click();
		// Add logic to select the year
	}

	public void selectGender() {
		wait.until(ExpectedConditions.elementToBeClickable(genderDropdown));
		actions.moveToElement(genderDropdown).click(genderDropdown).build().perform();

		// Add logic to select the gender
	}

	public void selectEmployeeType() {
		wait.until(ExpectedConditions.elementToBeClickable(employeeTypeDropdown));
		actions.moveToElement(employeeTypeDropdown).click(employeeTypeDropdown).build().perform();
		// Add logic to select the employee type
	}

	public void selectUserStatus() {
		wait.until(ExpectedConditions.elementToBeClickable(userStatusDropdown));
		actions.moveToElement(userStatusDropdown).click(userStatusDropdown).build().perform();
	}

	public void enterExternalManagerName(String externalManagerName) {
		wait.until(ExpectedConditions.visibilityOf(externalManagerNameInputField)).sendKeys(externalManagerName);
	}

	public void enterWeightage(String weightage) {
		wait.until(ExpectedConditions.visibilityOf(weightageInputField)).sendKeys(weightage);
	}

	public void clickAddExternalManager() {
		wait.until(ExpectedConditions.elementToBeClickable(addExternalManagerButton)).click();
	}

	public void clickSave() {
		wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
	}

	public void clickSaveAndAddMore() {
		wait.until(ExpectedConditions.elementToBeClickable(saveAndAddMoreButton)).click();
	}

	public void enterNameColumnSearch(String input) {
		wait.until(ExpectedConditions.visibilityOf(nameColumnSearch));
		nameColumnSearch.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));

		nameColumnSearch.sendKeys(input);
	}

	public void enterDepartmentColumnSearch(String input) {
		wait.until(ExpectedConditions.visibilityOf(departmentColumnSearch));
		departmentColumnSearch.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		departmentColumnSearch.sendKeys(input);

	}

	public void enterLocationColumnSearch(String input) {
		wait.until(ExpectedConditions.visibilityOf(locationColumnSearch));
		locationColumnSearch.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		locationColumnSearch.sendKeys(input);
	}

	public void enterDateOfJoiningColumnSearch(String input) {
		wait.until(ExpectedConditions.visibilityOf(dateOfJoiningColumnSearch));
		dateOfJoiningColumnSearch.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		dateOfJoiningColumnSearch.sendKeys(input);
	}

	public void enterManagerNameColumnSearch(String input) {
		wait.until(ExpectedConditions.visibilityOf(managerNameColumnSearch));
		managerNameColumnSearch.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		managerNameColumnSearch.sendKeys(input);
	}

	public void enterRoleColumnSearch(String input) {
		wait.until(ExpectedConditions.visibilityOf(roleColumnSearch));
		roleColumnSearch.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		roleColumnSearch.sendKeys(input);
	}

	public void enterUserTypeColumnSearch(String input) {
		wait.until(ExpectedConditions.visibilityOf(userTypeColumnSearch));
		userTypeColumnSearch.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		userTypeColumnSearch.sendKeys(input);
	}

	public void enterModifiedColumnSearch(String input) {
		wait.until(ExpectedConditions.visibilityOf(modifiedColumnSearch));
		modifiedColumnSearch.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		modifiedColumnSearch.sendKeys(input);
	}

//	// Add User menu item
//	@FindBy(xpath = "//button[@role='menuitem']//span[text()='Add User']")
//	private WebElement addUserMenuItem;

	// Bulk Add menu item
	@FindBy(xpath = "//button[@role='menuitem']//span[text()='Bulk Add']")
	private WebElement bulkAddMenuItem;

	private By addUserMenuItem = By.xpath("//button[@role='menuitem']//span[text()='Add User']");

	public void clickAddUser() {
	    WebElement element = wait.until(
	            ExpectedConditions.elementToBeClickable(addUserMenuItem));

	    try {
	        element.click();
	    } catch (Exception e) {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	    }
	}

	// Click on Bulk Add
	public void clickBulkAdd() {
		wait.until(ExpectedConditions.elementToBeClickable(bulkAddMenuItem)).click();

	}

	@FindBy(css = "button.swal2-confirm")
	private WebElement okButton;

	// Cancel button
	@FindBy(css = "button.swal2-cancel")
	private WebElement cancelButton;

	// Click OK button
	public void clickOk() {
		wait.until(ExpectedConditions.elementToBeClickable(okButton)).click();

	}

	// Click Cancel button
	public void clickCancel() {
		wait.until(ExpectedConditions.elementToBeClickable(cancelButton)).click();

	}

	// Getter methods for the fields
	public WebElement getNameField() {
		return driver
				.findElement(By.cssSelector("input.cp-search-input[placeholder='Enter a name or email adresses..']"));
	}

	public WebElement getJobTitleField() {
		return driver.findElement(By.id("react-select-5-input"));
	}

	public WebElement getDepartmentField() {
		return driver.findElement(By.id("react-select-6-input"));
	}

	public WebElement getLocationField() {
		return driver.findElement(By.id("react-select-7-input"));
	}

	public WebElement getCompanyField() {
		return driver.findElement(By.id("TextField1112"));
	}

	public WebElement getDateOfJoiningField() {
		return driver.findElement(By.cssSelector("div.ms-DatePicker .ms-TextField-field"));
	}

	public WebElement getUserEmailField() {
		return driver.findElement(By.id("TextField1122"));
	}

	public WebElement getEmployeeIdField() {
		return driver.findElement(By.id("TextField1127"));
	}

	public WebElement getManagerField() {
		return driver
				.findElement(By.cssSelector("input.cp-search-input[placeholder='Enter a name or email adresses..']"));
	}

	public WebElement getRoleDropdown() {
		return driver.findElement(By.id("roleDropdown"));
	}

	public WebElement getDayDropdown() {
		return driver.findElement(By.id("Dropdown1134"));
	}

	public WebElement getMonthDropdown() {
		return driver.findElement(By.id("Dropdown1135"));
	}

	public WebElement getYearDropdown() {
		return driver.findElement(By.id("yearDropdown"));
	}

	public WebElement getGenderDropdown() {
		return driver.findElement(By.id("genderDropdown"));
	}

	public WebElement getEmployeeTypeDropdown() {
		return driver.findElement(By.id("employeeTypeDropdown"));
	}

	public WebElement getUserStatusDropdown() {
		return driver.findElement(By.id("userStatusDropdown"));
	}

	public WebElement getExternalManagerNameField() {
		return driver
				.findElement(By.cssSelector("input.cp-search-input[placeholder='Enter a name or email adresses..']"));
	}

	public WebElement getWeightageField() {
		return driver.findElement(By.id("TextField1136"));
	}

	public WebElement getSaveButton() {
		return driver.findElement(By.name("EpmUsersPostDataSaveButton_Two"));
	}

	public WebElement getSaveAndAddMoreButton() {
		return driver.findElement(By.name("saveAndAddMorePostUsersDataButton"));
	}

	// Getter methods for the fields

	public String getName() {
		return wait.until(ExpectedConditions.visibilityOf(getnameInputField)).getAttribute("value");
	}

	public String getJobTitle() {

		try {
			return wait.until(ExpectedConditions.visibilityOf(getjobTitle)).getText();

		}

		catch (Exception e) {
			return "";
		}
	}

	public String getDepartment() {

		try {
			return wait.until(ExpectedConditions.visibilityOf(getDepartment)).getText();
		}

		catch (Exception e) {
			return "";
		}
	}

	public String getLocation() {

		try {
			return wait.until(ExpectedConditions.visibilityOf(getLocation)).getText();
		}

		catch (Exception e) {
			return "";
		}

	}

	public String getCompany() {
		return wait.until(ExpectedConditions.visibilityOf(companyInputField)).getAttribute("value");
	}

	public String getDateOfJoining() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(dateOfJoiningField))).getText();
		// return dateOfJoiningField.getText();
	}

	public String getUserEmail() {
		return wait.until(ExpectedConditions.visibilityOf(userEmailField)).getAttribute("value");
	}

	public String getEmployeeId() {
		return wait.until(ExpectedConditions.visibilityOf(employeeIdInputField)).getAttribute("value");
	}

	public String getManager() {

		try {
			By Locator = By.xpath("//div[@id='EPMAddUsers-div23']//span[@class='cp-selected-name']");
			return wait.until(ExpectedConditions.visibilityOfElementLocated(Locator)).getText();

		} catch (Exception e) {
			return "";
		}

	}

	public String getRole() {
		return wait.until(ExpectedConditions.visibilityOf(roleDropdown)).getText();
	}

	public String getDateOfBirth() {
		String day = wait.until(ExpectedConditions.visibilityOf(dayDropdown)).getText();
		String month = wait.until(ExpectedConditions.visibilityOf(monthDropdown)).getText();
		String year = wait.until(ExpectedConditions.visibilityOf(yearDropdown)).getText();
		return day + " " + month + " " + year;
	}

	public String getGender() {
		return wait.until(ExpectedConditions.visibilityOf(genderDropdown)).getText();
	}

	public String getEmployeeType() {
		return wait.until(ExpectedConditions.visibilityOf(employeeTypeDropdown)).getText();
	}

	public String getUserStatus() {
		return wait.until(ExpectedConditions.visibilityOf(userStatusDropdown)).getText();
	}

	public String getExternalManagerName() {

		try {
			By Locator = By.xpath("//div[@id='EPMAddUsers-div41']//span[@class='cp-selected-name']");
			return wait.until(ExpectedConditions.visibilityOfElementLocated(Locator)).getText();

		} catch (Exception e) {
			return "";
		}

	}

	public String getWeightage() {
		return wait.until(ExpectedConditions.visibilityOf(weightageInputField)).getAttribute("value");
	}

	@FindBy(xpath = "//div[@id='CreateUserPanel']//button[@aria-label='Close']")
	private WebElement closeuserpage;

	public void clickCloseUserPage() {
		wait.until(ExpectedConditions.elementToBeClickable(closeuserpage)).click();
	}

	@FindBy(xpath = "//label[@id='MasterNavbar-label7']")
	public WebElement InactiveMessage;

	@FindBy(xpath = "//button[@id='EPMUsersbulkAdd-Primarybutton1']")
	public WebElement uploadButton;

	public void clickUpload() {
		wait.until(ExpectedConditions.elementToBeClickable(uploadButton)).click();

	}
}
