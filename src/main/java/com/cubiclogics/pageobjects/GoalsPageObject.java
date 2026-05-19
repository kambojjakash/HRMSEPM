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

public class GoalsPageObject {

	private WebDriver driver;
	private WebDriverWait wait;
	Actions actions;

	public GoalsPageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		PageFactory.initElements(driver, this);
		actions = new Actions(driver);
	}

	// ===================== WebElements =====================

	// Close panel
	@FindBy(xpath = "//button[@aria-label='Close']")
	private WebElement closeButton;

	// Goals textarea
	@FindBy(name = "goalNameInput")
	private WebElement goalsTextarea;

	// Target input
	@FindBy(xpath = "//input[@id='EPMOneOnOneTemplate-textfield2']")
	public WebElement targetInput;

	// Category react-select input
	@FindBy(xpath = "//div[@id='EPMOneOnOneTemplate-div11']//div[contains(@class,'Select__input-container')]")
	public WebElement categorySelectDropdown;

	@FindBy(xpath = "//div[@id='EPMOneOnOneTemplate-div11']//div[contains(@class,'Select__multi-value')]")
	public WebElement getCategorySelectDropdown;
	
	
	@FindBy(xpath = "//div[@id='EPMOneOnOneTemplate-div18']//div[contains(@class,'singleValue')]")
	private WebElement getFrequencySelectDropdown;
	
	
	
	
	
	

	// Frequency react-select input
	@FindBy(xpath = "(//div[@id='EPMOneOnOneTemplate-div18']//input)[1]")
	private WebElement frequencySelectInput;

	// Weightage input
	@FindBy(name = "weightageInput")
	public WebElement weightageInput;

	// Attachment button
	@FindBy(xpath = "//span[@id='AddGoalQuestion']//button")
	private WebElement attachmentButton;

	// Save buttons
	@FindBy(id = "save")
	private WebElement saveButton;
	

	@FindBy(id = "saveAndAdd")
	private WebElement saveAndAddMoreButton;

	@FindBy(xpath = "//div[@data-item-key='column5']")
	public WebElement categoryColumn;

	// ===================== Action Methods =====================

	public void enterGoals(String goalsText) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(goalsTextarea)));
		
		goalsTextarea.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		
		goalsTextarea.sendKeys(goalsText);
	}

	public void selectAbsoluteNumberTargetUnit() {
		// wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(absoluteNumberRadio))).click();
		wait.until(ExpectedConditions.visibilityOf(absoluteNumberRadio)).click();
	}

	public void selectAveragePercentageTargetUnit() {
		// wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(averagePercentageRadio))).click();
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(averagePercentageRadio))).click();

	}

	public void selectTextTargetUnit() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(textRadio))).click();
	}

	public void enterTarget(String targetValue) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(targetInput)));
		targetInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		targetInput.sendKeys(targetValue);
	}

	public void selectCategory() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(categorySelectDropdown)));
		actions.moveToElement(categorySelectDropdown).click().build().perform();
	}

	public String getCategorySelectDropdown() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(getCategorySelectDropdown)));
		return getCategorySelectDropdown.getText();

	}

	public void selectFrequencyDuration() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(frequencyRadio))).click();
	}

	public void selectCustomDateDuration() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(customDateRadio))).click();
	}

	public void selectFrequency(String frequency) {
		 wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(frequencySelectInput)));
		 frequencySelectInput.sendKeys(frequency);
		 frequencySelectInput.sendKeys(Keys.ENTER);
	}

	public void enterWeightage(String weightage) {
		WebElement el = wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(weightageInput)));
		el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		el.sendKeys(weightage);
	}

	public void clickAttachmentButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(attachmentButton))).click();
	}

	public void clickSave() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveButton))).click();
	}

	public void clickSaveAndAddMore() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveAndAddMoreButton))).click();
	}

	public void clickClose() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(closeButton))).click();
	}

	// ===================== Get / Validation Methods =====================

	public String getGoalsValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(goalsTextarea)))
				.getAttribute("value");
	}

	public String getTargetValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(targetInput)))
				.getAttribute("value");
	}

	public String getWeightageValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(weightageInput)))
				.getAttribute("value");
	}

	public boolean isSaveButtonEnabled() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(saveButton))).isEnabled();
	}

	// input[contains(@id,'CustomDate') and @type='radio']

	@FindBy(xpath = "//input[contains(@id,'AbsoluteNumber') and @type='radio']")
	private WebElement absoluteNumberRadio;

	// input[contains(@id,'Text') and @type='radio']
	// input[contains(@id, 'ChoiceGroup') and contains(@id, '-2')]

	@FindBy(xpath = "//input[contains(@id,'AveragePercentage')]")
	private WebElement averagePercentageRadio;

	@FindBy(xpath = "//input[contains(@id,'Text')]")
	private WebElement textRadio;

	// =============================== Duration – Radio Buttons
	// ===============================

	@FindBy(xpath = "//input[contains(@id,'Frequency') and @type='radio']")
	private WebElement frequencyRadio;

	@FindBy(xpath = "//input[contains(@id,'CustomDate') and @type='radio']")
	private WebElement customDateRadio;

	// =============================== CLICK METHODS – Target Unit
	// ===============================

	public void clickAbsoluteNumber() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(absoluteNumberRadio))).click();
	}

	public void clickAveragePercentage() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(averagePercentageRadio)))
				.click();
	}

	public void clickText() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(textRadio))).click();
	}

	// =============================== CLICK METHODS – Duration
	// ===============================

	public void clickFrequency() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(frequencyRadio))).click();
	}

	public void clickCustomDate() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(customDateRadio))).click();
	}

	// =============================== GET SELECTED METHODS – Target Unit
	// ===============================

	public String getSelectedTargetUnit() {

		// Check if the 'Absolute Number' radio button is selected
		if (absoluteNumberRadio.isSelected()) {
			return "Absolute Number";
		}

		// Check if the 'Average Percentage' radio button is selected
		if (averagePercentageRadio.isSelected()) {
			return "Average Percentage";
		}

		// Check if the 'Text' radio button is selected
		if (textRadio.isSelected()) {
			return "Text";
		}

		// Return empty if no radio button is selected
		return "";
	}

	// =============================== GET SELECTED METHODS – Duration
	// ===============================

	public String getSelectedDuration() {

		// Check if the 'Frequency' radio button is selected
		if (frequencyRadio.isSelected()) {
			return "Frequency";
		}

		// Check if the 'Custom Date' radio button is selected
		if (customDateRadio.isSelected()) {
			return "Custom Date";
		}

		// Return empty if no radio button is selected
		return "";
	}

	@FindBy(xpath = "//button[@role='menuitem']//span[contains(text(),'Add Goal')]")
	private WebElement addGoalsButton;

	public void clickAddGoals() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(addGoalsButton))).click();
	}

	// =============================== SEARCH BOX ===============================

	@FindBy(xpath = "//div[contains(@class,'addKradropdown1') and contains(@class,'ms-SearchBox')  ]//input")
	private WebElement goalsSearchBox;

	public void enterSearchText(String text) {
		WebElement element = wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(goalsSearchBox)));
		element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		element.sendKeys(text);
	}

	public String getSearchText() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(goalsSearchBox)))
				.getAttribute("value");
	}

	// =============================== DUE DATE / FREQUENCY DROPDOWN
	// ===============================

	@FindBy(xpath = "//div[@id='EPMOneOnOneTemplate-div18']")
	private WebElement dueDateFrequencyDropdown;

	@FindBy(xpath = "//div[@id='EPMOneOnOneTemplate-div18']//div[contains(@class,'singleValue')]")
	private WebElement getDueDateFrequencyDropdown;

	public void selectFrequency() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(dueDateFrequencyDropdown)));

		actions.moveToElement(dueDateFrequencyDropdown).click(dueDateFrequencyDropdown).build().perform();
	}

	// =============================== CATEGORY DROPDOWN
	// ===============================

	@FindBy(id = "react-select-3-input")
	private WebElement categoryDropdown;

	public void enterCategory(String category) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(categoryDropdown)))
				.sendKeys(category);
	}

	// =============================== DELETE SELECTED
	// ===============================

	@FindBy(css = "button[title='Delete']")
	private WebElement deleteButton;

	public void clickDelete() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(deleteButton))).click();
	}

	// =============================== CLEAR FILTERS ===============================

	@FindBy(css = "button[aria-label='clear_fitlers']")
	private WebElement clearFiltersButton;

	public void clickClearFilters() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(clearFiltersButton))).click();
	}

	// =============================== SAVE FILTERS ===============================

	@FindBy(css = "button[aria-label='save_filter']")
	private WebElement saveFiltersButton;

	public void clickSaveFilters() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveFiltersButton))).click();
	}

	// =============================== COMPACT VIEW ===============================

	@FindBy(css = "button[aria-label='Compact View']")
	private WebElement compactViewButton;

	public void clickCompactView() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(compactViewButton))).click();
	}

	// =============================== MODIFY COLUMNS
	// ===============================

	@FindBy(css = "button[aria-label='Settings']")
	private WebElement modifyColumnsButton;

	public void clickModifyColumns() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(modifyColumnsButton))).click();
	}

	// =============================== EXPORT ===============================

	@FindBy(css = "button[title='Export']")
	private WebElement exportButton;

	public void clickExport() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(exportButton))).click();
	}

	@FindBy(xpath = "//div[@id='EPMGoalQuestionsBack-commandbar1']//button")
	private WebElement addGoalDropdownButton;

	public void clickAddGoalDropdown() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(addGoalDropdownButton)))
				.click();
	}

	@FindBy(xpath = "//div[@data-item-key='column8']")
	public WebElement weightageColumn;

	@FindBy(xpath = "//div[@data-item-key='column4']")
	public WebElement targetColumn;

	@FindBy(xpath = "//span[contains(@id,'column1-name')]")
	private WebElement goalColumnLabel;

	public String getGoalColumnLabelText() {
		wait.until(ExpectedConditions.visibilityOf(goalColumnLabel));
		return goalColumnLabel.getText();
	}

	@FindBy(xpath = "//div[@id='EPMGoalQuestionsBack-commandbar1']//span[contains(@class,'ms-Button-label')]")
	private WebElement goalMenuButtonLabel;

	public String getGoalMenuButtonLabelText() {
		wait.until(ExpectedConditions.visibilityOf(goalMenuButtonLabel));
		return goalMenuButtonLabel.getText();
	}
	
	
	
	@FindBy(xpath = "//div[@id='EPMBulkAddQuestions-div3']//button")
	private WebElement UploadButton;

	public void uploadButton() {
		// TODO Auto-generated method stub
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(UploadButton)))
		.click();
		
	}
	@FindBy(xpath = "//i[@data-icon-name='BulkUpload']")
	public WebElement addBulkGoalsButton;
	

	public void clickBulkAddGoals() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(addBulkGoalsButton)))
		.click();
		
	}
	
	@FindBy(xpath = "//button[@id='EPMGoalQuestionsBack-Primarybutton1']")
	public WebElement updateButton;
	

	public void clickUpdateButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(updateButton)))
		.click();
		
	}
	
	

	public String getFrequency() {
		// TODO Auto-generated method stub
		return getFrequencySelectDropdown.getText();
	}

}
