package com.cubiclogics.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CompetencySkillsPageObject {

	private WebDriver driver;
	private WebDriverWait wait;
	Actions actions;

	public CompetencySkillsPageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		Actions actions = new Actions(driver);
		PageFactory.initElements(driver, this);

	}

	// =====================================================
	// TEXTAREA – COMPETENCY & SKILLS
	// =====================================================

	@FindBy(name = "objectivesInput")
	private WebElement competencySkillsTextarea;

	public void enterCompetencySkills(String value) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(competencySkillsTextarea)));
		competencySkillsTextarea.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		competencySkillsTextarea.sendKeys(value);
	}

	public String getCompetencySkillsValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(competencySkillsTextarea)))
				.getAttribute("value");
	}

	// =====================================================
	// TARGET UNIT – RADIO BUTTONS
	// =====================================================

	// For absoluteNumberRadio
	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, 'AbsoluteNumber')]")
	private WebElement absoluteNumberRadio;

	// For averagePercentageRadio
	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, 'AveragePercentage')]")
	private WebElement averagePercentageRadio;

	// For textRadio
	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, 'Text')]")
	private WebElement textRadio;

	// For targetUnitRadios (List of radio buttons, assuming they have the same name
	// "targetUnitChoice")
	@FindBy(xpath = "//input[@name='targetUnitChoice']")
	private List<WebElement> targetUnitRadios;

	public void clickAbsoluteNumber() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(absoluteNumberRadio))).click();
	}

	public void clickAveragePercentage() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(averagePercentageRadio)))
				.click();
	}

	public void clickTextTargetUnit() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(textRadio))).click();
	}

	public String getSelectedTargetUnit() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfAllElements(targetUnitRadios)));
		return targetUnitRadios.stream().filter(WebElement::isSelected)
				.map(e -> e.findElement(By.xpath("following-sibling::label/span")).getText()).findFirst().orElse("");
	}

	// =====================================================
	// TARGET INPUT
	// =====================================================

	@FindBy(name = "targetInput")
	public WebElement targetInput;

	public void enterTarget(String value) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(targetInput)));
		targetInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		targetInput.sendKeys(value);
	}

	public String getTargetValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(targetInput)))
				.getAttribute("value");
	}

	// =====================================================
	// DURATION – RADIO BUTTONS
	// =====================================================

	// For frequencyRadio
	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, 'Frequency')]")
	private WebElement frequencyRadio;

	// For customDateRadio
	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup3') and contains(@id, 'CustomDate')]")
	private WebElement customDateRadio;

	// For durationRadios (List of radio buttons with the same name
	// "durationChoice")
	@FindBy(xpath = "//input[@name='durationChoice']")
	private List<WebElement> durationRadios;

	@FindBy(xpath = "//div[@id='EPMAddObjQouestionbank-div16']//div[contains(@class,'customreactlight')]")
	private WebElement frequencyDropDown;

	public void clickFrequency() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(frequencyDropDown))).click();
		actions.moveToElement(frequencyDropDown).click(frequencyDropDown).build().perform();

	}

	@FindBy(xpath = "//div[@id='EPMAddObjQouestionbank-div10']//div[contains(@class,'select__multi-value__label')]")
	public WebElement getcategoryDropDown;

	public String getcategoryDropDownValue() {
		return getcategoryDropDown.getText();

	}

	public void clickCustomDate() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(customDateRadio))).click();
	}

	public String getSelectedDuration() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfAllElements(durationRadios)));
		return durationRadios.stream().filter(WebElement::isSelected)
				.map(e -> e.findElement(By.xpath("following-sibling::label/span")).getText()).findFirst().orElse("");
	}

	// =====================================================
	// WEIGHTAGE
	// =====================================================

	@FindBy(name = "weightageInput")
	public WebElement weightageInput;

	public void enterWeightage(String value) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(weightageInput)));
		weightageInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		weightageInput.sendKeys(value);
	}

	public String getWeightageValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(weightageInput)))
				.getAttribute("value");
	}

	// =====================================================
	// SAVE BUTTONS
	// =====================================================

	@FindBy(id = "save")
	private WebElement saveButton;

	@FindBy(id = "saveAndAdd")
	private WebElement saveAndAddMoreButton;

	public void clickSave() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveButton))).click();
	}

	public void clickSaveAndAddMore() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveAndAddMoreButton))).click();
	}

	// =====================================================
	// SEARCH BOX
	// =====================================================

	@FindBy(xpath = "//div[@id='EPMObjectivesQuestionsBack-div22']//input[contains(@id,'SearchBox')]")
	private WebElement searchBox;

	public void enterSearchText(String text) {
		wait.until(ExpectedConditions.visibilityOf(searchBox));
		searchBox.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		searchBox.sendKeys(text);
	}
	// =====================================================
	// DUE DATE / FREQUENCY DROPDOWN INPUT
	// =====================================================

	@FindBy(xpath = "//input[@id='react-select-6-input']")
	private WebElement dueDateFrequencyDropdown;

	public void clickDueDateFrequencyDropdown() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(dueDateFrequencyDropdown)))
				.click();
	}

	// =====================================================
	// CATEGORY DROPDOWN INPUT
	// =====================================================

	@FindBy(xpath = "//div[@id='EPMAddObjQouestionbank-div10']//div[contains(@class,'select__input-container')]")
	public WebElement categoryDropdown;

	public void clickCategoryDropdown() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(categoryDropdown))).click();
	}

	@FindBy(xpath = "//div[@data-item-key='column5']")
	public WebElement categoryColumn;

	// =====================================================
	// DELETE BUTTON
	// =====================================================

	@FindBy(xpath = "//div[@id='EPMObjectivesQuestionsBack-dlt-div26']")
	private WebElement deleteButton;

	public void clickDelete() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(deleteButton))).click();
	}

	// =====================================================
	// CLEAR FILTERS BUTTON
	// =====================================================

	@FindBy(xpath = "//button[@aria-label='clear_fitlers']")
	private WebElement clearFiltersButton;

	public void clickClearFilters() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(clearFiltersButton))).click();
	}

	// =====================================================
	// SAVE FILTERS BUTTON
	// =====================================================

	@FindBy(xpath = "//button[@aria-label='save_filter']")
	private WebElement saveFiltersButton;

	public void clickSaveFilters() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveFiltersButton))).click();
	}

	// =====================================================
	// COMPACT VIEW BUTTON
	// =====================================================

	@FindBy(xpath = "//button[@aria-label='Compact View']")
	private WebElement compactViewButton;

	public void clickCompactView() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(compactViewButton))).click();
	}

	// =====================================================
	// MODIFY COLUMNS BUTTON
	// =====================================================

	@FindBy(xpath = "//button[@name='IconButton715']")
	private WebElement modifyColumnsButton;

	public void clickModifyColumns() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(modifyColumnsButton))).click();
	}

	// =====================================================
	// EXPORT BUTTON
	// =====================================================

	@FindBy(xpath = "//button[@title='Export']")
	private WebElement exportButton;

	public void clickExport() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(exportButton))).click();
	}

	@FindBy(xpath = "//div[@id='EPMObjectivesQuestionsBack-commandbar1']")
	private WebElement addSkillDropdownButton;

	public void clickAddSkillDropdown() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(addSkillDropdownButton)))
				.click();
	}

	@FindBy(xpath = "//button[@role='menuitem']//span[contains(text(),'Add Competency')]")
	private WebElement addSkillMenuItem;

	public void clickAddSkills() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(addSkillMenuItem))).click();
	}

	@FindBy(xpath = "//button[@role='menuitem']//span[contains(text(),'Bulk Competency')]")
	private WebElement addBulkSkillMenuItem;

	public void clickAddBulkSkills() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(addBulkSkillMenuItem))).click();
	}

	@FindBy(xpath = "//div[@data-item-key='column8']")
	public WebElement weightColumn;

	@FindBy(xpath = "//div[@data-item-key='column4']")
	public WebElement targetColumn;

	@FindBy(xpath = "//button[@id='EPMBulkAddObjectiveQuestions-PrimaryButton1']")
	public WebElement UploadButton;

	public void uploadButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(UploadButton))).click();

	}

	@FindBy(xpath = "//div[@id='EPMObjectiveQuestonBank-divpage1']//span[contains(@id,'column1-name')]")
	private WebElement goalColumnLabel;

	public String getCompetencyColumnLabelText() {
		wait.until(ExpectedConditions.visibilityOf(goalColumnLabel));
		return goalColumnLabel.getText();
	}

	@FindBy(xpath = "(//div[@role='heading'])[2]")
	private WebElement pageHeaderText;

	public String getpageHeaderText() {
		wait.until(ExpectedConditions.visibilityOf(pageHeaderText));
		return pageHeaderText.getText();
	}

	@FindBy(xpath = "//div[@id='EPMObjectivesQuestionsBack-div33']//button")
	private WebElement updateButton;

	public void clickUpdateButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(updateButton))).click();

	}

	@FindBy(xpath = "(//div[@id='EPMAddObjQouestionbank-div16']//input)[1]")
	private WebElement frequencySelectInput;

	public void selectFrequency(String frequency) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(frequencySelectInput)));
		frequencySelectInput.sendKeys(frequency);
		frequencySelectInput.sendKeys(Keys.ENTER);
	}

	@FindBy(xpath = "//div[@id='EPMAddObjQouestionbank-div16']//div[contains(@class,'singleValue')]")
	private WebElement getFrequencySelectDropdown;

	public String getFrequency() {
		// TODO Auto-generated method stub
		return getFrequencySelectDropdown.getText();
	}

	@FindBy(xpath = "//div[@id='EPMAddObjQouestionbank-div9']//div[contains(@class,'select__clear-indicator')]")
	private WebElement clearCategory;

	public void clearCategoryDropDown() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(clearCategory))).click();

	}

}
