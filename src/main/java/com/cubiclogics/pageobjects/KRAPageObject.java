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

public class KRAPageObject {

	private WebDriver driver;
	private WebDriverWait wait;
	Actions actions;

	public KRAPageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		actions = new Actions(driver);
		PageFactory.initElements(driver, this);
	}

	// ===================== WebElements =====================

	// Panel close button
	@FindBy(css = "button.ms-Panel-closeButton")
	private WebElement closePanelButton;

	// Category react-select input
	@FindBy(xpath = "//div[@id='EPMAddQuestionBack-div4']//div[contains(@class,'select__control')]")
	public WebElement categorySelectDropdown;

	// KRA(s) textarea
	@FindBy(id = "EPMAddQuestionBack-textfield1")
	private WebElement kraTextarea;

	// Reference input
	@FindBy(id = "EPMAddQuestionBack-textfield2")
	private WebElement referenceInput;

	// Weightage input
	
	
	
	@FindBy(id = "EPMAddQuestionBack-textfield3")
	public WebElement weightageInput;

	// File upload input
	@FindBy(id = "file-input-AddQuestion")
	private WebElement attachmentInput;

	// Save button
	@FindBy(name = "saveQuestionButtonAB2")
	private WebElement saveButton;

	// Save & Add More buttoncategoryColumn
	@FindBy(name = "saveAndAddMoreButtonAB2")
	private WebElement saveAndAddMoreButton;

	@FindBy(xpath = "//div[@data-item-key='column3']")
	public WebElement categoryColumn;

	@FindBy(xpath = "//div[@id='EPMAddQuestionBack-div4']//div[contains(@class,'select__multi-value__label')]")
	public WebElement getcategoryDropDownValue;

	public String getcategoryDropDownValue() {
		return getcategoryDropDownValue.getText();

	}

//	List<WebElement> selectedValues = driver
//			.findElements(By.xpath("//div[contains(@class,'select__multi-value__label')]"));
//
//	public void getmultiplevalue() {
//		for (WebElement value : selectedValues) {
//			System.out.println(value.getText());
//		}
//	}

	// ===================== Action Methods =====================

	public void selectCategoryDropDown() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(categorySelectDropdown)));
		actions.moveToElement(categorySelectDropdown).click(categorySelectDropdown).build().perform();

	}

	public void enterKRA(String kraText) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(kraTextarea)));
		kraTextarea.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		kraTextarea.sendKeys(kraText);
	}

	public void enterReference(String reference) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(referenceInput)));
		referenceInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		referenceInput.sendKeys(reference);
	}

	public void enterWeightage(String weightage) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(weightageInput)));
		weightageInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		weightageInput.sendKeys(weightage);
	}

	public void uploadAttachment(String filePath) {
		wait.until(ExpectedConditions
				.refreshed(ExpectedConditions.presenceOfElementLocated(By.id("file-input-AddQuestion"))))
				.sendKeys(filePath);
	}

	public void clickSave() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveButton))).click();
	}

	public void clickSaveAndAddMore() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveAndAddMoreButton))).click();
	}

	public void closePanel() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(closePanelButton))).click();
	}

	// ===================== Get / Validation Methods =====================

	public String getKRAValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(kraTextarea)))
				.getAttribute("value");
	}

	public String getReferenceValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(referenceInput)))
				.getAttribute("value");
	}

	public String getWeightageValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(weightageInput)))
				.getAttribute("value");
	}

	public boolean isSaveButtonEnabled() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(saveButton))).isEnabled();
	}

//	@FindBy(id = "ChoiceGroup1081-AbsoluteNumber")
//	private WebElement absoluteNumberRadio;
//
//	@FindBy(id = "ChoiceGroup1081-AveragePercentage")
//	private WebElement averagePercentageRadio;
//
//	@FindBy(id = "ChoiceGroup1081-Text")
//	private WebElement textRadio;
//
//	// =============================== Duration – Radio Buttons
//	// ===============================
//
//	@FindBy(id = "ChoiceGroup1088-Frequency")
//	private WebElement frequencyRadio;
//
//	@FindBy(id = "ChoiceGroup1088-CustomDate")
//	private WebElement customDateRadio;
//
//	// =============================== CLICK METHODS – Target Unit
//	// ===============================
//
//	public void clickAbsoluteNumber() {
//		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(absoluteNumberRadio))).click();
//	}
//
//	public void clickAveragePercentage() {
//		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(averagePercentageRadio)))
//				.click();
//	}
//
//	public void clickText() {
//		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(textRadio))).click();
//	}
//
//	// =============================== CLICK METHODS – Duration
//	// ===============================
//
//	public void clickFrequency() {
//		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(frequencyRadio))).click();
//	}
//
//	public void clickCustomDate() {
//		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(customDateRadio))).click();
//	}
//
//	// =============================== GET SELECTED METHODS – Target Unit
//	// ===============================
//
//	public boolean isAbsoluteNumberSelected() {
//		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(absoluteNumberRadio)))
//				.isSelected();
//	}
//
//	public boolean isAveragePercentageSelected() {
//		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(averagePercentageRadio)))
//				.isSelected();
//	}
//
//	public boolean isTextSelected() {
//		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(textRadio))).isSelected();
//	}
//
//	public String getSelectedTargetUnit() {
//		if (isAbsoluteNumberSelected()) {
//			return "Absolute Number";
//		}
//		if (isAveragePercentageSelected()) {
//			return "Average Percentage";
//		}
//		return "Text";
//	}
//
//	// =============================== GET SELECTED METHODS – Duration
//	// ===============================
//
//	public boolean isFrequencySelected() {
//		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(frequencyRadio))).isSelected();
//	}
//
//	public boolean isCustomDateSelected() {
//		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(customDateRadio))).isSelected();
//	}
//
//	public String getSelectedDuration() {
//		if (isFrequencySelected()) {
//			return "Frequency";
//		}
//		return "Custom Date";
//	}

	@FindBy(xpath = "//div[@id='EPMQuestionsBack-cpmmandbarbutton1']")
	private WebElement addKRADropdownButton;

	public void clickAddKRADropdown() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(addKRADropdownButton))).click();
	}

	// =============================== SEARCH BOX ===============================

	@FindBy(name = "questionSearchBox")
	private WebElement kraSearchBox;

	public void enterSearchText(String text) {
		WebElement element = wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(kraSearchBox)));
		element.clear();
		element.sendKeys(text);
	}

	public String getSearchText() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(kraSearchBox)))
				.getAttribute("value");
	}

	// =============================== DUE DATE / FREQUENCY DROPDOWN
	// ===============================

	@FindBy(id = "react-select-2-input")
	private WebElement dueDateFrequencyDropdown;

	public void enterDueDateOrFrequency(String value) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(dueDateFrequencyDropdown)))
				.sendKeys(value);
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

	@FindBy(xpath = "//span[text()='Goals']/ancestor::button")
	private WebElement addGoalDropdownButton;

	public void clickAddGoalDropdown() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(addGoalDropdownButton)))
				.click();
	}

	@FindBy(xpath = "//button[@role='menuitem']//span[contains(text(),'Bulk KRA')]")
	private WebElement bulkAddMenuItem;

	@FindBy(xpath = "//button[@role='menuitem']//span[contains(text(),'Add KRA')]")
	private WebElement addKRAMenuItem;

	public void clickAddKRA() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(addKRAMenuItem))).click();
	}

	@FindBy(xpath = "//div[@data-item-key='column5']")
	public WebElement weightageColumn;

	@FindBy(name = "updateQuestionButtonAB2")
	public WebElement updateButton;

	public void clickUpdate() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(updateButton))).click();

	}
	
	@FindBy(xpath = "//button[@id='EPMBulkAddQuestions-primarybutton1']")
	public WebElement uploadButton;

	

	public void clickUploadButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(uploadButton))).click();
		
	}

	
	@FindBy(xpath = "//i[@data-icon-name=\"BulkUpload\"]")
	public WebElement addBulkKRAButton;
	
	
	public void clickBulkAddKRA() {
		// TODO Auto-generated method stub
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(addBulkKRAButton))).click();
	}

}
