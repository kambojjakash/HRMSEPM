package com.cubiclogics.pageobjects;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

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

public class FeedbackTemplatePageObject {

	WebDriver driver;
	WebDriverWait wait;
	Actions actions;

	public FeedbackTemplatePageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		this.actions = new Actions(driver);
		PageFactory.initElements(driver, this);
	}

	// ===============================
	// Add Template Button (Unique: name)
	// ===============================
	@FindBy(name = "addRoleTemplateButton")
	private WebElement addTemplateButton;

	// ===============================
	// Search Textbox (Unique: id)
	// ===============================
	@FindBy(id = "tempalateList-seachbox1")
	private WebElement templateSearchBox;

	// ===============================
	// Normal View Toggle Button (Unique: id)
	// ===============================
	@FindBy(id = "tempalateList-iconbutton1")
	private WebElement normalViewButton;

	// ===============================
	// Export Button (Unique: id)
	// ===============================
	@FindBy(id = "tempalateList-iconbutton2")
	private WebElement exportButton;

	// ===============================
	// -------- METHODS -------------
	// ===============================

	// Click Add Template
	public void clickAddTemplateButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(addTemplateButton)));
		addTemplateButton.click();
	}

	// Enter text in Search box
	public void enterTemplateSearchText(String searchText) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(templateSearchBox)));
		templateSearchBox.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
		templateSearchBox.sendKeys(searchText);
	}

	// Click Normal View toggle
	public void clickNormalViewButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(normalViewButton)));
		normalViewButton.click();
	}

	// Click Export button
	public void clickExportButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(exportButton)));
		exportButton.click();
	}

	// =========================
	// PANEL HEADER
	// =========================
	@FindBy(id = "Panel584-headerText")
	private WebElement feedbackTemplateHeader;

	// =========================
	// CLOSE BUTTON
	// =========================
	@FindBy(css = "button.ms-Panel-closeButton")
	private WebElement closeButton;

	// =========================
	// TEMPLATE NAME
	// =========================
	@FindBy(name = "templateNameInput")
	private WebElement templateNameInput;

	// =========================
	// CLONE TEMPLATE (React Select)
	// =========================
	@FindBy(id = "react-select-4-input")
	private WebElement cloneTemplateDropdownInput;

	// =========================
	// ASSIGN TEMPLATE TO (React Select)
	// =========================
	@FindBy(id = "react-select-5-input")
	private WebElement assignTemplateDropdownInput;

	// =========================
	// SET AS DEFAULT CHECKBOX
	// =========================
	@FindBy(xpath = "//div[@id='Feedbactemplate-div13']//label[contains(@class,'ms-Checkbox-label')]")
	private WebElement setAsDefaultCheckbox;

	// =========================
	// ADD CATEGORY BUTTON
	// =========================
	@FindBy(xpath = "//button[@id='Feedbactemplate-commadbarbutoon1']")
	private WebElement addQuestionButton;

	// =========================
	// SAVE BUTTON
	// =========================
	@FindBy(name = "saveTemplateButton")
	private WebElement saveButton;
	
	
	@FindBy(name = "updatetemplateButton")
	private WebElement updateButton;
	
	

	// =========================
	// PAGINATION DROPDOWN
	// =========================
	@FindBy(id = "EpmHRExecutiveViewForPaginationDropDown")
	private WebElement showEntriesDropdown;

	// =========================
	// TOTAL PAGE COUNT TEXT
	// =========================
	@FindBy(id = "paginationDetaillist-span1")
	private WebElement totalPageCountText;

	// =====================================================
	// ------------------ METHODS --------------------------
	// =====================================================

	// Verify panel is opened
	public boolean isFeedbackTemplatePanelDisplayed() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(feedbackTemplateHeader)));
		return feedbackTemplateHeader.isDisplayed();
	}

	// Enter Template Name
	public void enterTemplateName(String templateName) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(templateNameInput)));
		templateNameInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
		templateNameInput.sendKeys(templateName);
	}

	// Select Clone Template (React Dropdown)
	public void selectCloneTemplate(String templateName) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(cloneTemplateDropdownInput)));

		actions.moveToElement(cloneTemplateDropdownInput).click().sendKeys(templateName).pause(Duration.ofMillis(500))
				.sendKeys(Keys.ENTER).build().perform();
	}

	// Select Assign Template To (React Dropdown)
	public void selectAssignTemplateTo(String assignValue) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(assignTemplateDropdownInput)));

		actions.moveToElement(assignTemplateDropdownInput).click().sendKeys(assignValue).pause(Duration.ofMillis(500))
				.sendKeys(Keys.ENTER).build().perform();
	}

	// Set as Default Template
	public void setAsDefaultTemplate(boolean enable) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(setAsDefaultCheckbox)));

		if (setAsDefaultCheckbox.isSelected() != enable) {
			setAsDefaultCheckbox.click();
		}
	}

	// Category dropdown input
	@FindBy(xpath = "//div[@id='Feedbactemplate-div21']//div[contains(@class,'Select__value-container')]")
	private WebElement categoryInput;

	// Question dropdown input
	@FindBy(xpath = "//div[@id='Feedbactemplate-div23']//div[contains(@class,'Select__control')]")
	private WebElement questionInput;

	// Add Button
	@FindBy(id = "Feedbactemplate-commadbarbutoon2")
	private WebElement addButton;

	// Category dropdown options
	@FindBy(xpath = "//div[contains(@class,'Select__menu')]//div[contains(@class,'Select__option')]")
	private List<WebElement> dropdownOptions;

	public void addFourCategoryQuestionCombinations() throws InterruptedException {

		int totalSelected = 0;
		int categoryIndex = 0;

		while (totalSelected < 4) {

			// 1️⃣ Open Category dropdown
			categoryInput.click();
			Thread.sleep(1000);

			List<WebElement> categories = driver.findElements(
					By.xpath("//div[contains(@class,'Select__menu')]//div[contains(@class,'Select__option')]"));

			if (categories.size() == 0) {
				System.out.println("No category options available");
				return;
			}

			if (categoryIndex >= categories.size()) {
				System.out.println("No more categories left");
				break;
			}

			WebElement selectedCategory = categories.get(categoryIndex);
			String categoryText = selectedCategory.getText().trim();
			selectedCategory.click();
			Thread.sleep(1200);

			// 2️⃣ Now select questions from this category
			while (totalSelected < 4) {

				// Open Question dropdown every time
				questionInput.click();
				Thread.sleep(1000);

				List<WebElement> questions = driver.findElements(
						By.xpath("//div[contains(@class,'Select__menu')]//div[contains(@class,'Select__option')]"));

				if (questions.size() == 0) {
					System.out.println("No questions for category: " + categoryText);
					break;
				}

				// Always select FIRST visible option
				WebElement firstOption = questions.get(0);

				try {
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", firstOption);
					Thread.sleep(300);
					firstOption.click();
				} catch (Exception e) {
					((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstOption);
				}

				Thread.sleep(800);

				totalSelected++;

				System.out.println("Selected from Category: " + categoryText + " | Total Selected = " + totalSelected);

				if (totalSelected == 4)
					break;
			}

			// 3️⃣ Click Add button (fresh locate)
			List<WebElement> addBtns = driver.findElements(By.id("Feedbactemplate-commadbarbutoon2"));

			if (addBtns.size() > 0) {
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", addBtns.get(0));
				Thread.sleep(1500);
			}

			if (totalSelected == 4)
				break;

			categoryIndex++;
		}

		System.out.println("Final Total Questions Selected: " + totalSelected);
	}

	// Click Add Category
	public void clickAddQuestionButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(addQuestionButton)));
		addQuestionButton.click();
	}

	// Click Save Button
	public void clickSaveTemplate() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveButton)));
		saveButton.click();
	}

	// Get Total Page Count Text (Example: "0 of 0")
	public String getTotalPageCount() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(totalPageCountText)));
		return totalPageCountText.getText().trim();
	}

	// Select Show Entries value (Fluent UI Dropdown)
	public void selectShowEntries(String value) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(showEntriesDropdown)));

		actions.moveToElement(showEntriesDropdown).click().pause(Duration.ofMillis(300)).sendKeys(value)
				.sendKeys(Keys.ENTER).build().perform();
	}

	// Close Panel
	public void closeFeedbackTemplatePanel() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(closeButton)));
		closeButton.click();

	}

	/*
	 * ========================================================= PANEL HEADER
	 * =========================================================
	 */

	@FindBy(xpath = "//div[@id='Panel1088-headerText']")
	private WebElement assignTemplateHeader;

	public String getAssignTemplateHeaderText() {
		wait.until(ExpectedConditions.visibilityOf(assignTemplateHeader));
		return assignTemplateHeader.getText();
	}

	/*
	 * ========================================================= CATEGORY DROPDOWN
	 * (React Select) =========================================================
	 */

	@FindBy(xpath = "//input[@id='react-select-6-input']")
	private WebElement categoryDropdownInput;

	public void selectCategoryFromDropdown(String category) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(categoryDropdownInput)));
		actions.click(categoryDropdownInput).sendKeys(category).pause(Duration.ofMillis(500)).sendKeys(Keys.ENTER)
				.build().perform();
	}

	public String getSelectedCategoryValue() {
		return categoryDropdownInput.getAttribute("value");
	}

	/*
	 * ========================================================= QUESTION DROPDOWN
	 * (Multi Select) =========================================================
	 */
//input[contains(@id,'react-select') and contains(@id,'input')]
	@FindBy(xpath = "//input[@id='react-select-7-input']")
	private WebElement questionDropdownInput;

	public void selectQuestionFromDropdown(String question) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(questionDropdownInput)));
		actions.click(questionDropdownInput).sendKeys(question).pause(Duration.ofMillis(500)).sendKeys(Keys.ENTER)
				.build().perform();
	}

	public String getSelectedQuestionValue() {
		return questionDropdownInput.getAttribute("value");
	}

	/*
	 * ========================================================= QUESTION COLUMN
	 * SEARCH (Details List)
	 * =========================================================
	 */

	@FindBy(xpath = "//div[contains(@aria-labelledby,'column2-name')]//input[@name='EPMDetailsListFilter']")
	private WebElement questionColumnSearchInput;

	public void enterTextInQuestionColumnSearch(String question) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(questionColumnSearchInput)));
		questionColumnSearchInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
		questionColumnSearchInput.sendKeys(question);
	}

	public String getQuestionColumnSearchValue() {
		return questionColumnSearchInput.getAttribute("value");
	}

	/*
	 * ========================================================= ADD TEMPLATE BUTTON
	 * =========================================================
	 */

	@FindBy(xpath = "//button[@name='addRoleTemplateButton']")
	private WebElement addTemplateButton2;

	public void clickAddTemplateButton2() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(addTemplateButton2)));
		addTemplateButton2.click();
	}

	/*
	 * ========================================================= GLOBAL SEARCH BOX
	 * =========================================================
	 */

	@FindBy(xpath = "//input[@id='tempalateList-seachbox1']")
	private WebElement globalSearchBox;

	public void enterTextInGlobalSearch(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(globalSearchBox)));
		globalSearchBox.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
		globalSearchBox.sendKeys(text);
	}

	/*
	 * ========================================================= SAVE BUTTON
	 * =========================================================
	 */

	@FindBy(xpath = "//button[@id='save' and @name='saveFeedbackButton']")
	private WebElement saveButton2;

	public void clickSaveButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveButton2)));
		saveButton2.click();
	}

	/*
	 * ========================================================= PERCENTAGE TEXT
	 * (100%) =========================================================
	 */

	@FindBy(xpath = "//b[@id='EPMAssignTemplate-b3']")
	private WebElement totalPercentageText;

	public String getTotalPercentageValue() {
		wait.until(ExpectedConditions.visibilityOf(totalPercentageText));
		return totalPercentageText.getText();
	}

	public void searchAllQuestions() throws InterruptedException {

		List<String> questions = getAllQuestionValues();

		for (String question : questions) {

			enterTextInQuestionColumnSearch(question);

			// Optional pause between searches
			Thread.sleep(2000);
		}
	}

	private By questionColumnCells = By.xpath("//div[@data-automation-key='column2']//div[@id='Feedbactemplate1']");

	public List<String> getAllQuestionValues() {

		List<String> questionList = new ArrayList<>();

		List<WebElement> elements = driver.findElements(questionColumnCells);

		for (WebElement el : elements) {
			String text = el.getText().trim();

			if (!text.isEmpty()) {
				questionList.add(text);
			}
		}

		System.out.println("Total Questions Found: " + questionList.size());

		return questionList;
	}

	public String getTemplateName() {

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(templateNameInput)));
		
		return templateNameInput.getAttribute("value");

	}

	private By defaultTemplateCheckbox = 
	        By.xpath("//span[text()='Set as Default Template']/ancestor::div[contains(@class,'ms-Checkbox')]//input");

	public boolean isDefaultTemplateSelected() {

	    WebElement checkbox = driver.findElement(defaultTemplateCheckbox);

	    return checkbox.isSelected();
	}

	public void clickUpdateTemplate() {
		
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(updateButton)));
	
		updateButton.click();
		
	}


}
