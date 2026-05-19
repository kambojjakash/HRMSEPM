package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CategoryPageObject {

	private WebDriver driver;
	private WebDriverWait wait;

	public CategoryPageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}

	// ===================== WebElements =====================

	// Category input
	@FindBy(name = "categoryInput")
	private WebElement categoryInput;

	// Save button
	@FindBy(name = "savecategoryButton")
	private WebElement saveButton;

	// Save & Add More button
	@FindBy(name = "saveAndAddMoreButton")
	private WebElement saveAndAddMoreButton;

	// Close panel button
	@FindBy(xpath = "//button[@aria-label='Close']")
	private WebElement closeButton;

	// Panel header text
	@FindBy(id = "Panel364-headerText")
	private WebElement addCategoryHeader;

	// ===================== Action Methods =====================

	public void enterCategoryName(String categoryName) {
		WebElement el = wait.until(ExpectedConditions.visibilityOf(categoryInput));
		el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		el.sendKeys(categoryName);
	}

	public void clickSave() {
		wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
	}

	public void clickSaveAndAddMore() {
		wait.until(ExpectedConditions.elementToBeClickable(saveAndAddMoreButton)).click();
	}

	public void clickClose() {
		wait.until(ExpectedConditions.elementToBeClickable(closeButton)).click();
	}

	// ===================== Get / Validation Methods =====================

	public String getCategoryValue() {
		return wait.until(ExpectedConditions.visibilityOf(categoryInput)).getAttribute("value");
	}

	public String getHeaderText() {
		return wait.until(ExpectedConditions.visibilityOf(addCategoryHeader)).getText();
	}

	public boolean isSaveButtonEnabled() {
		return wait.until(ExpectedConditions.visibilityOf(saveButton)).isEnabled();
	}

	public boolean isSaveAndAddMoreButtonEnabled() {
		return wait.until(ExpectedConditions.visibilityOf(saveAndAddMoreButton)).isEnabled();
	}

	// Add Category button
	@FindBy(name = "addcategoryButton")
	private WebElement addCategoryButton;

	// Global search input
	@FindBy(name = "globalSearch")
	private WebElement globalSearchInput;

	// Compact / Toggle view button
	@FindBy(name = "toggleViewButton")
	private WebElement compactViewButton;

	// ===================== Click / Action Methods =====================

	public void clickAddCategory() {
		wait.until(ExpectedConditions.elementToBeClickable(addCategoryButton)).click();
	}

	public void enterGlobalSearchText(String searchText) {
		WebElement el = wait.until(ExpectedConditions.visibilityOf(globalSearchInput));
		el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		el.sendKeys(searchText);
	}

	public void clickCompactView() {
		wait.until(ExpectedConditions.elementToBeClickable(compactViewButton)).click();
	}

	// ===================== Get / Validation Methods =====================

	public String getGlobalSearchValue() {
		return wait.until(ExpectedConditions.visibilityOf(globalSearchInput)).getAttribute("value");
	}

	public boolean isAddCategoryButtonEnabled() {
		return wait.until(ExpectedConditions.visibilityOf(addCategoryButton)).isEnabled();
	}

	public boolean isCompactViewButtonEnabled() {
		return wait.until(ExpectedConditions.visibilityOf(compactViewButton)).isEnabled();
	}

	@FindBy(name = "updateCategoryButton")
	private WebElement updateButton;

	public void clickUpdate() {

		wait.until(ExpectedConditions.elementToBeClickable(updateButton)).click();

	}

	@FindBy(xpath = "//span[contains(@id,'column3-name')]")
	public WebElement KraDescriptionColumn;

	@FindBy(xpath = "//textarea[@id='EPMAddCategory-textfield2']")
	public WebElement KraDescriptionInput;

	public void EnterKraDescriptionInput(String text) {
		wait.until(ExpectedConditions.visibilityOf(KraDescriptionInput));

		KraDescriptionInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		KraDescriptionInput.sendKeys(text);
	}

}
