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

import com.cubiclogics.utility.Utils;

public class GlobalTemplatesPageObject {

	private WebDriver driver;
	private WebDriverWait wait;
	Actions actions;
	Utils utils;

	public GlobalTemplatesPageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		this.actions = new Actions(driver);
		this.utils = new Utils(driver);
		PageFactory.initElements(driver, this);
	}

	/* -------------------- WebElements -------------------- */

	// Add Template button
	@FindBy(id = "EPMRoleTemplates-commandbarbutton7")
	private WebElement addTemplateButton;

	// Bulk Add button
	@FindBy(id = "EPMRoleTemplates-commandbarbutton8")
	private WebElement bulkAddButton;

	// Search textbox
	@FindBy(xpath = "//input[@id='EPMRoleTemplates-searchbox2']")
	private WebElement searchTextBox;

	// Compact View button
	@FindBy(id = "EPMRoleTemplates-icon5")
	private WebElement compactViewButton;

	/* -------------------- Click Methods -------------------- */

	public void clickAddTemplate() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(addTemplateButton)));
		addTemplateButton.click();
	}

	public void clickBulkAdd() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(bulkAddButton)));
		bulkAddButton.click();
	}

	public void clickCompactView() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(compactViewButton)));
		compactViewButton.click();
	}

	/* -------------------- Enter Text Method -------------------- */

	public void enterSearchText(String searchValue) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(searchTextBox)));
		searchTextBox.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		searchTextBox.sendKeys(searchValue);
	}

	/* ======================= Text Fields ======================= */

	@FindBy(id = "EPMAddRoleTemplate-textfield2")
	private WebElement templateNameInput;

	@FindBy(id = "EPMAddRoleTemplate-textfield1")
	private WebElement descriptionInput;

	@FindBy(id = "EPMRoleTemplates-textfield5")
	private WebElement weightageInput;

	public void enterTemplateName(String name) {
		templateNameInput.clear();
		templateNameInput.sendKeys(name);
	}

	public void enterDescription(String description) {
		descriptionInput.clear();
		descriptionInput.sendKeys(description);
	}

	public void enterWeightage(String value) {
		weightageInput.clear();
		weightageInput.sendKeys(value);
	}

	public String getTemplateNameValue() {
		return templateNameInput.getAttribute("value");
	}

	public String getDescriptionValue() {
		return descriptionInput.getAttribute("value");
	}

	public String getWeightageValue() {
		return weightageInput.getAttribute("value");
	}

	/* ======================= React Dropdown Inputs ======================= */

	/*
	 * ======================= React Select Inputs (XPath) =======================
	 */

	@FindBy(xpath = "//div[@id='EPMAddRoleTemplate-select1']")
	private WebElement cloneTemplateInput;

	@FindBy(xpath = "//div[@id='EPMAddRoleTemplate-select2']")
	public WebElement jobTitleInput;

	@FindBy(xpath = "//div[@id='EPMAddRoleTemplate-select3']")
	public WebElement companyInput;

	@FindBy(xpath = "//div[@id='EPMAddRoleTemplate-select4']")
	public WebElement departmentInput;

	@FindBy(xpath = "//div[@id='EPMAddRoleTemplate-select5']")
	public WebElement locationInput;

	public void selectCloneTemplate(String value) {
		actions.click(cloneTemplateInput).sendKeys(value).sendKeys("\n").build().perform();
	}

	public void selectJobTitle(String value) {
		actions.click(jobTitleInput).sendKeys(value).sendKeys("\n").build().perform();
	}

	public void selectCompany(String value) {
		actions.click(companyInput).sendKeys(value).sendKeys("\n").build().perform();
	}

	public void selectDepartment(String value) {
		actions.click(departmentInput).sendKeys(value).sendKeys("\n").build().perform();
	}

	public void selectLocation(String value) {
		actions.click(locationInput).sendKeys(value).sendKeys("\n").build().perform();
	}

	/* ======================= Buttons ======================= */

//	@FindBy(id = "EPMRoleTemplates-commandbarbutton1")
//	private WebElement addKRAButton;

	@FindBy(name = "SavePrimaryButton12")
	private WebElement saveButton;

//	public void clickAddKRAButton() {
//		addKRAButton.click();
//	}

	public void clickSaveButton() {
		saveButton.click();
	}

	/* ======================= Selected Dropdown Values ======================= */

	@FindBy(css = "#EPMAddRoleTemplate-select1 .select__single-value")
	private WebElement cloneTemplateSelectedValue;

	@FindBy(css = "#EPMAddRoleTemplate-select2 .select__multi-value__label")
	private WebElement jobTitleSelectedValue;

	@FindBy(css = "#EPMAddRoleTemplate-select3 .select__single-value")
	private WebElement companySelectedValue;

	@FindBy(css = "#EPMAddRoleTemplate-select4 .select__single-value")
	private WebElement departmentSelectedValue;

	@FindBy(css = "#EPMAddRoleTemplate-select5 .select__single-value")
	private WebElement locationSelectedValue;

	public String getSelectedCloneTemplate() {
		return cloneTemplateSelectedValue.getText().trim();
	}

	public String getSelectedJobTitle() {
		return jobTitleSelectedValue.getText().trim();
	}

	public String getSelectedCompany() {
		return companySelectedValue.getText().trim();
	}

	public String getSelectedDepartment() {
		return departmentSelectedValue.getText().trim();
	}

	public String getSelectedLocation() {
		return locationSelectedValue.getText().trim();
	}

	// ===================== Pivot Tabs =====================

	// KRA(s) Tab
	@FindBy(xpath = "//div[@id='EPMRoleTemplates-div116']//button[contains(@name,'KRA')]")
	public WebElement kraTabButton;

	// Goals Tab
	@FindBy(xpath = "//div[@id='EPMRoleTemplates-div116']//button[contains(@name,'Goal')]")
	public WebElement goalsTabButton;

	// Competency & Skills Tab
	@FindBy(xpath = "//button[contains(@name,'Competency') and contains(@id,'Pivot')]")
	public WebElement competencySkillsTabButton;

	// Overflow / More Button
	@FindBy(xpath = "//button[contains(@class,'ms-Pivot-overflowMenuButton')]")
	private WebElement pivotOverflowButton;
	
	
	public By competencySkillsTabButton2 = By.xpath("//div[@id='EPMRoleTemplates-div116']//button[contains(@name,'Competency')]");
	
//	public By kraTabButton = By.xpath("//span[text()='KRA']");
//	public By goalsTabButton = By.xpath("//span[text()='Goals']");
//	public By competencySkillsTabButton = By.xpath("//span[text()='Competency & Skills']");
	
	
	
	
	

	public void clickKRATab() {
	WebElement el=	wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(kraTabButton)));
	el.click();
	}

	public void clickGoalsTab() {
		WebElement el=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(goalsTabButton)));
		el.click();
	}

	public void clickCompetencySkillsTab() {
		WebElement el	=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(competencySkillsTabButton)));
				el.click();
	}

	public void clickPivotOverflowMenu() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(pivotOverflowButton))).click();
	}

	public String getKRATabText() {
		  WebElement el=wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(kraTabButton)));
		  return el.getText().trim();
	}

	public String getGoalsTabText() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(goalsTabButton))).getText()
				.trim();
	}

	public String getCompetencySkillsTabText() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(competencySkillsTabButton)))
				.getText().trim();
	}

	// Overflow / More Button
	@FindBy(xpath = "//div[@id='EPMRoleTemplates-div115']//button[contains(@id,'PMRoleTemplates-commandbarbutton')]")
	private WebElement addButton;

	public void clickAddButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(addButton))).click();
	}

	@FindBy(xpath = "//button[@name='SavePrimaryButton13']")
	private WebElement saveQuestionButton;

	public void clickSaveQuestionButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveQuestionButton))).click();
	}

	@FindBy(xpath = "//input[@id='EPMRoleTemplates-textfield5']")
	public WebElement KRAweightageInput;

	@FindBy(xpath = "//input[@id='EPMRoleTemplates-textfield7']")
	public WebElement GoalweightageInput;

	@FindBy(xpath = "//input[@id='EPMRoleTemplates-textfield9']")
	public WebElement SkillweightageInput;
	
	
	
	
	

	public void enterKRAWeightageInput(String weightageValue) {
		// Wait until the weightage input is enabled and ready for interaction
		wait.until(ExpectedConditions.elementToBeClickable(KRAweightageInput));

		// Clear the input field and enter the new weightage value
		KRAweightageInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		KRAweightageInput.sendKeys(weightageValue);
	}

	public void enterGoalWeightageInput(String weightageValue) {
		// Wait until the weightage input is enabled and ready for interaction
		wait.until(ExpectedConditions.elementToBeClickable(GoalweightageInput));

		// Clear the input field and enter the new weightage value
		GoalweightageInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		GoalweightageInput.sendKeys(weightageValue);
	}

	public void enterCompetencyWeightageInput(String weightageValue) {
		// Wait until the weightage input is enabled and ready for interaction
		wait.until(ExpectedConditions.elementToBeClickable(SkillweightageInput));

		// Clear the input field and enter the new weightage value
		SkillweightageInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		SkillweightageInput.sendKeys(weightageValue);
	}
	
	
	
	
	
//	public By KRAweightageInput = By.id("EPMRoleTemplates-textfield5");
//
//	public By GoalweightageInput = By.id("EPMRoleTemplates-textfield7");
//
//	public By SkillweightageInput = By.id("EPMRoleTemplates-textfield9");
//	
//	
//	public void enterKRAWeightageInput(String weightageValue) {
//
//	    WebElement element = wait.until(
//	            ExpectedConditions.elementToBeClickable(KRAweightageInput)
//	    );
//
//	    element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
//	    element.sendKeys(weightageValue);
//	}
//	
//	
//	
//	public void enterGoalWeightageInput(String weightageValue) {
//
//	    WebElement element = wait.until(
//	            ExpectedConditions.elementToBeClickable(GoalweightageInput)
//	    );
//
//	    element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
//	    element.sendKeys(weightageValue);
//	}
//	
//	
//	public void enterCompetencyWeightageInput(String weightageValue) {
//
//	    WebElement element = wait.until(
//	            ExpectedConditions.elementToBeClickable(SkillweightageInput)
//	    );
//
//	    element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
//	    element.sendKeys(weightageValue);
//	}
	

	@FindBy(xpath = "//span[contains(@id,'header') and contains(@id,'Weightage-name')]")
	public WebElement weightageColumn;

	// Method to select the specified number of rows (from the top) and set the
	// weightage value
	public void selectRowsAndEnterWeightage(int numberOfRows, String weightageValue) {
		// Loop through each row index from 1 to the specified number of rows
		for (int i = 1; i <= numberOfRows; i++) {
			// Wait until the row is visible
			// //div[@id='EPMRoleTemplates-div122']//div[@role='row'][@aria-rowindex='2']
			WebElement row = driver.findElement(By
					.xpath("//div[@id='EPMRoleTemplates-div122']//div[@role='row'][@aria-rowindex='" + (i + 1) + "']"));

			wait.until(ExpectedConditions.visibilityOf(row));

			
				// Select the checkbox for the row
				WebElement checkbox = row.findElement(By.xpath(".//input[@type='checkbox']"));
				// checkbox.click(); // Select the row
				/// actions.click(checkbox);
				actions.moveToElement(checkbox).click(checkbox).build().perform();
				if (utils.displayCheck(weightageColumn)) {
				// Check if the Weightage column input exists for the current row
				WebElement weightageInput = row
						.findElement(By.xpath(".//input[contains(@id, 'EPMRoleTemplates-textfield10')]"));
				if (weightageInput != null) {
					// Wait for the Weightage input field to be visible
					wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(weightageInput)));

					// Clear any existing value and enter the new weightage value

					weightageInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
					weightageInput.sendKeys(weightageValue);
				}
			}
		}
	}

	
	
	
	// Goals Tab
		@FindBy(xpath = "//button[@id='EPMBnulkAddTemplates-primarybutton1']")
		public WebElement uploadButton;
	
	public void clickUploadButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(uploadButton))).click();
		
	}

}
