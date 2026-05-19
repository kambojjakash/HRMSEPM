package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class KPICyclePageObject {

	private WebDriver driver;
	private WebDriverWait wait;
	Actions actions;

	public KPICyclePageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
		actions = new Actions(driver);
	}

	// ===================== WebElements =====================

	// Name
	@FindBy(id = "EPMKpiAppraisal-Text0")
	private WebElement kpiCycleNameInput;

	// Duration dropdown
	@FindBy(xpath = "//div[@id='EPMKpiAppraisal-div24']//span[contains(@id,'Dropdown')]")
	private WebElement kpiCycleDurationDropdown;

	// Date pickers (read-only divs)
	@FindBy(xpath = "//div[@id='EPMKpiAppraisal-div28']//div[contains(@id,'DatePicker')]")
	private WebElement cycleStartDate;

	@FindBy(xpath = "//div[@id='EPMKpiAppraisal-div31']//div[contains(@id,'DatePicker')]")
	private WebElement cycleEndDate;

	@FindBy(xpath = "//div[@id='EPMKpiAppraisal-div35']//div[contains(@id,'DatePicker')]")
	private WebElement reviewStartDate;

	// Numeric fields
	@FindBy(id = "EPMKpiAppraisal-Text1")
	private WebElement finalizeKPIDaysInput;

	@FindBy(id = "EPMKpiAppraisal-Text3")
	private WebElement addKPIDaysInput;

	@FindBy(id = "EPMKpiAppraisal-Text4")
	private WebElement addManagerKPIDaysInput;

	// Save button
	@FindBy(xpath = "//button[contains(@class,'saveButton')]")
	private WebElement saveButton;

	// Close panel button
	@FindBy(xpath = "//button[@aria-label='Close']")
	private WebElement closeButton;

	// ===================== Click / Action Methods =====================

	public void enterKPICycleName(String name) {
		WebElement el = wait.until(ExpectedConditions.visibilityOf(kpiCycleNameInput));
		el.clear();
		el.sendKeys(name);
	}

	public void clickCycleDurationDropdown() {
		wait.until(ExpectedConditions.elementToBeClickable(kpiCycleDurationDropdown));
		
		actions.moveToElement(kpiCycleDurationDropdown).click(kpiCycleDurationDropdown).build().perform();
	}

	public void clickCycleStartDate() {
		wait.until(ExpectedConditions.elementToBeClickable(cycleStartDate)).click();
	}

	public void clickCycleEndDate() {
		wait.until(ExpectedConditions.elementToBeClickable(cycleEndDate)).click();
	}

	public void clickReviewStartDate() {
		wait.until(ExpectedConditions.elementToBeClickable(reviewStartDate)).click();
	}

	public void enterFinalizeKPIDays(int days) {
		WebElement el = wait.until(ExpectedConditions.visibilityOf(finalizeKPIDaysInput));
		el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		
		el.sendKeys(String.valueOf(days));
	}

	public void enterAddKPIDays(int days) {
		WebElement el = wait.until(ExpectedConditions.visibilityOf(addKPIDaysInput));
		el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		el.sendKeys(String.valueOf(days));
	}

	public void enterAddManagerKPIDays(int days) {
		WebElement el = wait.until(ExpectedConditions.visibilityOf(addManagerKPIDaysInput));
		el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		el.sendKeys(String.valueOf(days));
	}

	public void clickSave() {
		wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
	}

	public void clickClose() {
		wait.until(ExpectedConditions.elementToBeClickable(closeButton)).click();
	}

	// ===================== Get Value / Get Data Methods =====================
	// ---- Text / Number fields ----

	@FindBy(xpath = "//div[@id='EpmEmployeeSelection']//button[@role='menuitem']")
	private WebElement addUserMenuButton;

	@FindBy(xpath = "//span[text()='Add User']")
	private WebElement addUserMenuOption;

	@FindBy(xpath = "//div[@id='employeeSelectionPanel']//button[@name='saveEmployeeButton']")
	private WebElement selectedUsersSaveButton;

	@FindBy(xpath = "//div[@id='employeeSelectionPanel']//span[contains(@id,'column1-name')]//div")
	private WebElement selectHeaderCircleIcon;

	@FindBy(xpath = "//div[@id='EPMKpiAppraisal-div6']")
	private WebElement addUserButton;

	public void clickAddKPICycleButton() {
		wait.until(ExpectedConditions.elementToBeClickable(addUserButton)).click();
	}
	
	

	public void clickAddUserMenuButton() {
		wait.until(ExpectedConditions.elementToBeClickable(addUserMenuButton)).click();
	}

	public void clickAddUserOption() {
		// TODO Auto-generated method stub
		wait.until(ExpectedConditions.elementToBeClickable(addUserMenuOption)).click();

	}

	public void clickSelectedUsersSaveButton() {
		// TODO Auto-generated method stub
		wait.until(ExpectedConditions.elementToBeClickable(selectedUsersSaveButton)).click();

	}

	public void clickSelectHeaderCircleIcon() {
		// TODO Auto-generated method stub
	//	wait.until(ExpectedConditions.visibilityOf(selectHeaderCircleIcon));
	//	actions.moveToElement(selectHeaderCircleIcon).click(selectHeaderCircleIcon).build().perform();
		selectHeaderCircleIcon.click();
	}
	
	
	
	
	
	

	
	@FindBy(id = "NameoftheKPI")
	private WebElement searchInput;
	
	
	public void enterSearchText(String text) {
		// WebElement input = wait.until(ExpectedConditions.visibilityOf(searchInput));
		searchInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		searchInput.sendKeys(text);
	}
	
	
	
	
	

	@FindBy(xpath = "//div[@id='EPMKPIEEmployeeSelection-div9']//input[@placeholder='Name of the Employee']")
	private WebElement employeeNameSearchInput;

	public void enterEmployeeNameSearch(String employeeName) {
		wait.until(ExpectedConditions.visibilityOf(employeeNameSearchInput));
		employeeNameSearchInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		employeeNameSearchInput.sendKeys(employeeName);
	}
	
	
	
	
	
	// ==============================
	// WebElements (By locators)
	// ==============================

	private By getKPICycleName = By.id("EPMKpiAppraisal-Text7");

	private By getKPICycleDuration = By.xpath("//div[@id='EPMKpiAppraisal-div56']//span[contains(@id,'Dropdown')]");

	private By getCycleStartDateValue = By.xpath("//div[@id='EPMKpiAppraisal-div60']//div[contains(@id,'DatePicker')]");

	private By getCycleEndDateValue = By.xpath("//div[@id='EPMKpiAppraisal-div63']//div[contains(@id,'DatePicker')]");

	private By getReviewStartDateValue = By.xpath("//div[@id='EPMKpiAppraisal-div67']//div[contains(@id,'DatePicker')]");

	private By getFinalizeKPIDays = By.id("EPMKpiAppraisal-Text8");

	private By getAddKPIDays = By.id("EPMKpiAppraisal-Text10");

	private By getAddManagerKPIDays = By.id("EPMKpiAppraisal-Text11");
	
	
	public String getKPICycleName() {
	    return waitForElement(getKPICycleName).getAttribute("value").trim();
	}

	public String getKPICycleDuration() {
	    return waitForElement(getKPICycleDuration).getText().trim();
	}

	public String getCycleStartDateValue() {
	    return waitForElement(getCycleStartDateValue).getText().trim();
	}

	public String getCycleEndDateValue() {
	    return waitForElement(getCycleEndDateValue).getText().trim();
	}

	public String getReviewStartDateValue() {
	    return waitForElement(getReviewStartDateValue).getText().trim();
	}

	public String getFinalizeKPIDays() {
	    return waitForElement(getFinalizeKPIDays).getAttribute("value").trim();
	}

	public String getAddKPIDays() {
	    return waitForElement(getAddKPIDays).getAttribute("value").trim();
	}

	public String getAddManagerKPIDays() {
	    return waitForElement(getAddManagerKPIDays).getAttribute("value").trim();
	}

	
	
	private WebElement waitForElement(By locator) {
	    
	    
	return    wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOfElementLocated(locator)));
	}
	
	
	
	// Cycle Start Date
	private By addedGetCycleStartDate = By.xpath("//div[@id='EPMKpiAppraisal-div28']//div[contains(@id,'DatePicker')]");

	// Cycle End Date
	private By addedGetCycleEndDate = By.xpath("//div[@id='EPMKpiAppraisal-div31']//div[contains(@id,'DatePicker')]");

	// Review Start Date (Start Date)
	private By addedGetReviewStartDate = By.xpath("//div[@id='EPMKpiAppraisal-div35']//div[contains(@id,'DatePicker')]");
	
	
	
	public String addedGetCycleStartDate() {
	    return wait.until(ExpectedConditions.visibilityOfElementLocated(addedGetCycleStartDate))
	               .getText()
	               .trim();
	}

	public String addedGetCycleEndDate() {
	    return wait.until(ExpectedConditions.visibilityOfElementLocated(addedGetCycleEndDate))
	               .getText()
	               .trim();
	}

	public String addedGetReviewStartDate() {
	    return wait.until(ExpectedConditions.visibilityOfElementLocated(addedGetReviewStartDate))
	               .getText()
	               .trim();
	}
	

}
