package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LocationsPageObject {

	private WebDriver driver;
	private WebDriverWait wait;
	private Actions actions;

	public LocationsPageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		actions = new Actions(driver);
		PageFactory.initElements(driver, this);
	}

	// ===================== WebElements =====================

	// Location input
	@FindBy(name = "addLocationInput")
	private WebElement locationInput;

	@FindBy(name = "editLocationInput")
	private WebElement locationInputEditPage;

	// Active toggle
	@FindBy(xpath = "//div[@id='Locations-stack2']//button")
	private WebElement activeToggle;

	@FindBy(xpath = "//button[@id='Locations-toggle1']")
	private WebElement editPageActiveToggle;

	// Save button
	@FindBy(name = "saveAddLocationButton")
	private WebElement saveButton;

	// Save & Add More button
	@FindBy(name = "saveAndAddMoreButton")
	private WebElement saveAndAddMoreButton;

	// ===================== Action Methods =====================

	public void enterLocationName(String locationName) {
		WebElement el = wait.until(ExpectedConditions.visibilityOf(locationInput));
		el.clear();
		el.sendKeys(locationName);
	}

	public void clickActiveToggle() {
		wait.until(ExpectedConditions.elementToBeClickable(activeToggle)).click();
	}

	public void clickSaveButton() {
		wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
	}

	public void clickSaveAndAddMoreButton() {
		wait.until(ExpectedConditions.elementToBeClickable(saveAndAddMoreButton)).click();
	}

	// ===================== Get Value / State Methods =====================

	public String getLocationName() {
		return wait.until(ExpectedConditions.visibilityOf(locationInput)).getAttribute("value");
	}

	public boolean isActiveToggleEnabled() {
//        return wait.until(ExpectedConditions.visibilityOf(activeToggle))
//                   .getAttribute("aria-checked")
//                   .equals("true");

		return activeToggle.getAttribute("aria-checked").equals("true");

	}

	public boolean isActiveToggleEnabledEditPage() {
//      return wait.until(ExpectedConditions.visibilityOf(activeToggle))
//                 .getAttribute("aria-checked")
//                 .equals("true");

		return editPageActiveToggle.getAttribute("aria-checked").equals("true");

	}

	// Add Location button
	@FindBy(xpath = "//button[contains(@class,'ms-CommandBarItem-link')]//span[text()='Location']")
	private WebElement addLocationButton;

	// Sync from M365 button
	@FindBy(id = "SyncDepartM365")
	private WebElement syncFromM365Button;

	// Sync info icon
	@FindBy(name = "syncInfoButton")
	private WebElement syncInfoButton;

	// Delete multiple locations button
	@FindBy(name = "deleteMultipleButton")
	private WebElement deleteMultipleButton;

	// Delete info icon
	@FindBy(name = "deleteInfoButton")
	private WebElement deleteInfoButton;

	// Search icon
	@FindBy(xpath = "//i[@data-icon-name='Search']")
	private WebElement searchIcon;

	// Compact view button
	@FindBy(name = "compactViewButton")
	private WebElement compactViewButton;

	// ===================== Click Methods =====================

	public void clickAddLocation() {
		wait.until(ExpectedConditions.elementToBeClickable(addLocationButton)).click();
	}

	public void clickSyncFromM365() {
		wait.until(ExpectedConditions.elementToBeClickable(syncFromM365Button)).click();
	}

	public void clickSyncInfoIcon() {
		wait.until(ExpectedConditions.elementToBeClickable(syncInfoButton)).click();
	}

	public void clickDeleteMultiple() {
		wait.until(ExpectedConditions.elementToBeClickable(deleteMultipleButton)).click();
	}

	public void clickDeleteInfoIcon() {
		wait.until(ExpectedConditions.elementToBeClickable(deleteInfoButton)).click();
	}

	public void clickSearchIcon() {
		wait.until(ExpectedConditions.elementToBeClickable(searchIcon)).click();
	}

	public void clickCompactView() {
		wait.until(ExpectedConditions.elementToBeClickable(compactViewButton)).click();
	}

	// Name column search box
	@FindBy(xpath = "//div[@data-item-key='column1']//input[@name='filterNameColumn']")
	private WebElement nameColumnSearchInput;

	// ===================== Enter Text Methods =====================

	public void enterNameColumnSearch(String name) {
		wait.until(ExpectedConditions.visibilityOf(nameColumnSearchInput));
		nameColumnSearchInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		nameColumnSearchInput.sendKeys(name);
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

	public void enterLocationNameEditPage(String locationInput2) {

		wait.until(ExpectedConditions.visibilityOf(locationInputEditPage));

//		actions.click(locationInputEditPage).pause(Duration.ofSeconds(1))
//				.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE)).build().perform();
		locationInputEditPage.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		
		try {
			Thread.sleep(2000);
			locationInputEditPage.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		} catch (Exception e) {

		}

		locationInputEditPage.sendKeys(locationInput2);

	}

	@FindBy(id = "Locations-primarybutton2")
	private WebElement updateButton;

	public void clickUpdateButton() {
		wait.until(ExpectedConditions.visibilityOf(updateButton));
		updateButton.click();

	}

}
