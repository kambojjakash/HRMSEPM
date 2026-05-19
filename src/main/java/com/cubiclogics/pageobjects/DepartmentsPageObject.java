package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DepartmentsPageObject {

	private WebDriver driver;
	private WebDriverWait wait;

	public DepartmentsPageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}

	// ===================== WebElements =====================

	// Department name input (USING name ATTRIBUTE)
	@FindBy(name = "addDepartmentNameInput")
	private WebElement departmentNameInput;

	@FindBy(name = "editDepartmentNameInput")
	private WebElement editDepartmentNameInput;

	// Active toggle
	@FindBy(id = "addDepartmentActiveToggle")
	private WebElement activeToggle;
	
	@FindBy(id = "editDepartmentActiveToggle")
	private WebElement activeToggleEditPage;


	// Save button
	@FindBy(name = "saveDepartmentButton")
	private WebElement saveButton;

	// Save & Add More button
	@FindBy(name = "saveAndAddMoreButton")
	private WebElement saveAndAddMoreButton;

	// ===================== Action / Click Methods =====================

	public void enterDepartmentName(String departmentName) {
		WebElement el = wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(departmentNameInput)));
		el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));

		try {
			Thread.sleep(2000);
			el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		} catch (Exception e) {

		}

		el.sendKeys(departmentName);
	}

	public void enterEditDepartmentName(String departmentName) {
		WebElement el = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(editDepartmentNameInput)));
		el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		try {
			Thread.sleep(2000);
			el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		} catch (Exception e) {

		}
		el.sendKeys(departmentName);
	}

	public void clickActiveToggle() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(activeToggle))).click();
	}

	public void clickSaveButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveButton))).click();
	}

	public void clickSaveAndAddMoreButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveAndAddMoreButton))).click();
	}

	// ===================== Get Value / Data Methods =====================

	public String getDepartmentNameValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(departmentNameInput)))
				.getAttribute("value");
	}

	public boolean isActiveToggleEnabled() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(activeToggle)))
				.getAttribute("aria-checked").equals("true");
	}

	
	public boolean isActiveToggleEnabledEditPage() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(activeToggleEditPage)))
				.getAttribute("aria-checked").equals("true");
	}
	// Add Department button
	@FindBy(xpath = "//button[.//span[text()='Department']]")
	private WebElement addDepartmentButton;

	// Full Sync From M365 button
	@FindBy(name = "syncDepartmentButton")
	private WebElement fullSyncButton;

	// Full Sync info icon
	@FindBy(name = "syncInfoButton")
	private WebElement fullSyncInfoButton;

	// Delete Department button
	@FindBy(name = "deleteSelectedDepartmentButton")
	private WebElement deleteDepartmentButton;

	// Delete info icon
	@FindBy(name = "deleteInfoButton")
	private WebElement deleteInfoButton;

	// Search icon
	@FindBy(id = "showSearchButton")
	private WebElement searchButton;

	@FindBy(xpath = "//button[@name='updateDepartmentButton']")
	private WebElement updateButton;

	public void updateAddDepartment() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(updateButton))).click();
	}

	// Compact view toggle
	@FindBy(name = "toggleCompactViewButton")
	private WebElement compactViewToggleButton;

	// ===================== Click / Action Methods =====================

	public void clickAddDepartment() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(addDepartmentButton))).click();
	}

	public void clickFullSyncFromM365() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(fullSyncButton))).click();
	}

	public void clickFullSyncInfoIcon() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(fullSyncInfoButton))).click();
	}

	public void clickDeleteDepartment() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(deleteDepartmentButton)))
				.click();
	}

	public void clickDeleteInfoIcon() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(deleteInfoButton))).click();
	}

	public void clickSearchIcon() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(searchButton))).click();
	}

	public void clickCompactViewToggle() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(compactViewToggleButton)))
				.click();
	}

	// Name column search box
	@FindBy(name = "filtercolumn")
	private WebElement nameColumnSearchBox;

	// ===================== Action Methods =====================

	public void enterNameInSearchBox(String departmentName) {
		WebElement el = wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(nameColumnSearchBox)));
		el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		el.sendKeys(departmentName);
	}

	@FindBy(xpath = "//div[@data-automation-key='column2']//i")
	private WebElement activeCheckMark;

	public boolean isActiveCheckMarkDisplayed() {
		try {
			if (activeCheckMark.getAttribute("aria-label").equals("true")) {
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			return false;
		}
	}

}