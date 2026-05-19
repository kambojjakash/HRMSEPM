package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JobTitlesPageObject {

	private WebDriver driver;
	private WebDriverWait wait;
	JavascriptExecutor js;
	Actions actions;

	public JobTitlesPageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
		js = (JavascriptExecutor) driver;
		actions = new Actions(driver);
	}

	// ===================== WebElements =====================

	// Title input (using name attribute)
	@FindBy(xpath = "//input[@id='JObTitle-textfield2']")
	private WebElement titleInput;

	// Active toggle (using name attribute)
	@FindBy(id = "JObTitle-toggle1")
	private WebElement activeToggle;

	@FindBy(id = "JObTitle-toggle2")
	private WebElement editActiveToggle;

	// Save button
	@FindBy(name = "saveAddTitleButton")
	private WebElement saveButton;

	@FindBy(xpath = "//button[@name = 'updateTitleButton']")
	private WebElement updateButton;

	// Save & Add More button
	@FindBy(name = "saveAndAddMoreButton")
	private WebElement saveAndAddMoreButton;

	// ===================== Action Methods =====================

	public void enterTitle(String title) {
		WebElement el = wait.until(ExpectedConditions.visibilityOf(titleInput));
		el.clear();
		el.sendKeys(title);
	}

	public void clickActiveToggle() {
		wait.until(ExpectedConditions.elementToBeClickable(activeToggle)).click();
	}

	public void clickSave() {
		wait.until(ExpectedConditions.elementToBeClickable(saveButton));
		actions.moveToElement(saveButton).click(saveButton).build().perform();
	}

	public void clickUpdate() {
		wait.until(ExpectedConditions.elementToBeClickable(updateButton));
		actions.moveToElement(updateButton).click(updateButton).build().perform();
	}

	public void clickSaveAndAddMore() {
		wait.until(ExpectedConditions.elementToBeClickable(saveAndAddMoreButton)).click();
	}

	// ===================== Get Value / State Methods =====================

	public String getTitleValue() {
		return wait.until(ExpectedConditions.visibilityOf(titleInput)).getAttribute("value");
	}

	public boolean isActiveToggleEnabled() {
		return wait.until(ExpectedConditions.visibilityOf(activeToggle)).getAttribute("aria-checked").equals("true");
	}

	public boolean isActiveToggleEnabledEditPage() {
		return wait.until(ExpectedConditions.visibilityOf(editActiveToggle)).getAttribute("aria-checked")
				.equals("true");
	}

	// Add Title button
	@FindBy(xpath = "//button[@role='menuitem']//span[text()='Title']")
	private WebElement addTitleButton;

	// Sync from M365 button
	@FindBy(name = "syncFromM365Button")
	private WebElement syncFromM365Button;

	// Sync info icon
	@FindBy(name = "syncInfoButton")
	private WebElement syncInfoButton;

	// Delete multiple titles button
	@FindBy(name = "deleteMultipleButton")
	private WebElement deleteMultipleButton;

	// Delete info icon
	@FindBy(name = "deleteInfoButton")
	private WebElement deleteInfoButton;

	// Compact view button
	@FindBy(name = "compactViewButton")
	private WebElement compactViewButton;

	// ===================== Click Methods =====================

	public void clickAddTitle() {
		wait.until(ExpectedConditions.elementToBeClickable(addTitleButton)).click();
	}

	public void clickSyncFromM365() {
		wait.until(ExpectedConditions.elementToBeClickable(syncFromM365Button)).click();
	}

	public void clickSyncInfoIcon() {
		wait.until(ExpectedConditions.elementToBeClickable(syncInfoButton)).click();
	}

	public void clickDeleteMultipleTitles() {
		wait.until(ExpectedConditions.elementToBeClickable(deleteMultipleButton)).click();
	}

	public void clickDeleteInfoIcon() {
		wait.until(ExpectedConditions.elementToBeClickable(deleteInfoButton)).click();
	}

	public void clickCompactView() {
		wait.until(ExpectedConditions.elementToBeClickable(compactViewButton)).click();
	}

	// Name column search box
	@FindBy(xpath = "//input[@id='JObTitle-textfield1']")
	private WebElement nameColumnSearchInput;

	// Active column search box
	@FindBy(id = "TextField2986")
	private WebElement activeColumnSearchInput;

	// ===================== Enter Text Methods =====================

	public void enterNameColumnSearch(String name) {
		WebElement el = wait.until(ExpectedConditions.visibilityOf(nameColumnSearchInput));
		el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		el.sendKeys(name);
	}

	public void enterActiveColumnSearch(String activeValue) {
		WebElement el = wait.until(ExpectedConditions.visibilityOf(activeColumnSearchInput));
		el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		el.sendKeys(activeValue);
	}

	// Title input (using name attribute)
	@FindBy(xpath = "//input[@id='JObTitle-textfield4']")
	private WebElement titleEditInput;

	public void enterEditTitle(String titleInput2) {
		WebElement el = wait.until(ExpectedConditions.visibilityOf(titleEditInput));
		el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		try {
			Thread.sleep(2000);
			el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		} catch (Exception e) {

		}

		el.sendKeys(titleInput2);

	}
}
