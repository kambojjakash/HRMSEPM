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

public class MyTemplatePageObject {

	WebDriver driver;
	WebDriverWait wait;
	Actions actions;

	// ---------- Constructor ----------
	public MyTemplatePageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		this.actions = new Actions(driver);
		PageFactory.initElements(driver, this);
	}

	//button[@name='My Template(s)']
	
	@FindBy(xpath = "//button[@name='My Template(s)']")
	private WebElement myTemplateTab;
	
	public void clickMyTemplateTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(myTemplateTab)));
	    myTemplateTab.click();
	}
	
	
	// -------- Add Template Button --------
	@FindBy(id = "EPMRoleTemplates-commandbarbutton10")
	private WebElement addTemplateButton;

	// -------- Bulk Add Button --------
	@FindBy(id = "EPMRoleTemplates-commandbarbutton11")
	private WebElement bulkAddTemplateButton;

	// -------- Search Input --------
	@FindBy(id = "EPMRoleTemplates-searchbox5")
	private WebElement searchBox;

	// -------- Compact View Button --------
	@FindBy(id = "EPMRoleTemplates-icon11")
	private WebElement compactViewButton;

	
	
	// Click on Add Template
	public void clickAddTemplate() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(addTemplateButton)));
	    addTemplateButton.click();
	}

	// Click on Bulk Add
	public void clickBulkAddTemplate() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(bulkAddTemplateButton)));
	   
	    bulkAddTemplateButton.click();
	}

	// Enter text in Search box
	public void searchRoleTemplate(String value) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(searchBox)));
	    searchBox.clear();
	    searchBox.sendKeys(value);
	}

	// Get value from Search box
	public String getSearchValue() {
	    wait.until(ExpectedConditions.visibilityOf(searchBox));
	    return searchBox.getAttribute("value").trim();
	}

	// Click on Compact View icon
	public void clickCompactView() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(compactViewButton)));
	    compactViewButton.click();
	}

	
	
	
	
	
	
	
	// ---------- WebElements (Unique & Stable) ----------

	@FindBy(id = "Panel2893-headerText")
	private WebElement addTemplateHeader;

	@FindBy(id = "EPMAddRoleTemplate-textfield2")
	private WebElement templateNameInput;

	@FindBy(id = "EPMAddRoleTemplate-textfield1")
	private WebElement descriptionInput;

	// ---------- Dropdown Inputs (Unique Parent-Based Locators) ----------

	@FindBy(xpath = "//div[@id='EPMAddRoleTemplate-select1']")
	private WebElement cloneTemplateDropdown;

	@FindBy(xpath = "//div[@id='EPMAddRoleTemplate-select2']")
	public WebElement jobTitleDropdown;

	@FindBy(xpath = "//div[@id='EPMAddRoleTemplate-select3']")
	public WebElement companyDropdown;

	@FindBy(xpath = "//div[@id='EPMAddRoleTemplate-select4']")
	public WebElement departmentDropdown;

	@FindBy(xpath = "//div[@id='EPMAddRoleTemplate-select5']")
	public WebElement locationDropdown;

	// ---------- Buttons ----------

	@FindBy(xpath = "//button[@name='SavePrimaryButton12']")
	private WebElement saveButton;

	// ---------- Enter Text Methods ----------

	public void enterTemplateName(String templateName) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(templateNameInput)));
		templateNameInput.clear();
		templateNameInput.sendKeys(templateName);
	}

	public void enterDescription(String description) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(descriptionInput)));
		descriptionInput.clear();
		descriptionInput.sendKeys(description);
	}

	// ---------- Dropdown Selection (Actions Class) ----------

	public void selectCloneTemplate(String templateName) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(cloneTemplateDropdown)));

		actions.moveToElement(cloneTemplateDropdown).click().sendKeys(templateName).pause(Duration.ofMillis(500))
				.sendKeys(Keys.ENTER).build().perform();
	}

	public void selectJobTitle(String jobTitle) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(jobTitleDropdown)));

		actions.moveToElement(jobTitleDropdown).click().sendKeys(jobTitle).pause(Duration.ofMillis(500))
				.sendKeys(Keys.ENTER).build().perform();
	}

	public void selectCompany(String company) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(companyDropdown)));

		actions.moveToElement(companyDropdown).click().sendKeys(company).pause(Duration.ofMillis(500))
				.sendKeys(Keys.ENTER).build().perform();
	}

	public void selectDepartment(String department) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(departmentDropdown)));

		actions.moveToElement(departmentDropdown).click().sendKeys(department).pause(Duration.ofMillis(500))
				.sendKeys(Keys.ENTER).build().perform();
	}

	public void selectLocation(String location) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(locationDropdown)));

		actions.moveToElement(locationDropdown).click().sendKeys(location).pause(Duration.ofMillis(500))
				.sendKeys(Keys.ENTER).build().perform();
	}

	// ---------- Click Method ----------

	public void clickSaveButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveButton)));
		saveButton.click();
	}

	// ---------- Get Value Methods ----------

	public String getTemplateNameValue() {
		wait.until(ExpectedConditions.visibilityOf(templateNameInput));
		return templateNameInput.getAttribute("value");
	}

	public String getDescriptionValue() {
		wait.until(ExpectedConditions.visibilityOf(descriptionInput));
		return descriptionInput.getAttribute("value");
	}

	// ---------- Panel Visibility Validation ----------

	public boolean isAddTemplatePanelVisible() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(addTemplateHeader)));
		return addTemplateHeader.isDisplayed();
	}

	// ------- get dropdown values --------//

	// ---------- Dropdown Selected Value Elements ----------

	@FindBy(xpath = "//div[@id='EPMAddRoleTemplate-select1']//div[contains(@class,'select__single-value')]")
	private WebElement cloneTemplateSelectedValue;

	@FindBy(xpath = "//div[@id='EPMAddRoleTemplate-select2']//div[contains(@class,'select__multi-value__label')]")
	private WebElement jobTitleSelectedValue;

	@FindBy(xpath = "//div[@id='EPMAddRoleTemplate-select3']//div[contains(@class,'select__single-value')]")
	private WebElement companySelectedValue;

	@FindBy(xpath = "//div[@id='EPMAddRoleTemplate-select4']//div[contains(@class,'select__single-value')]")
	private WebElement departmentSelectedValue;

	@FindBy(xpath = "//div[@id='EPMAddRoleTemplate-select5']//div[contains(@class,'select__single-value')]")
	private WebElement locationSelectedValue;

	public String getCloneTemplateValue() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(cloneTemplateSelectedValue)));
		return cloneTemplateSelectedValue.getText().trim();
	}

	public String getJobTitleValue() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(jobTitleSelectedValue)));
		return jobTitleSelectedValue.getText().trim();
	}

	public String getCompanyValue() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(companySelectedValue)));
		return companySelectedValue.getText().trim();
	}

	public String getDepartmentValue() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(departmentSelectedValue)));
		return departmentSelectedValue.getText().trim();
	}

	public String getLocationValue() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(locationSelectedValue)));
		return locationSelectedValue.getText().trim();
	}
	
	
	// All visible rows
	@FindBy(xpath = "//div[@data-automationid='DetailsRow']")
	private List<WebElement> detailRows;

	
	
	public void selectItemsAndEnterWeights(int numberOfItems, String weightValues) {

	    String[] weights = weightValues.split(",");

	    if (weights.length < numberOfItems) {
	        throw new IllegalArgumentException(
	            "Weight values count is less than number of items to select");
	    }

	    int itemsToProcess = Math.min(numberOfItems, detailRows.size());

	    for (int i = 0; i < itemsToProcess; i++) {

	        WebElement row = detailRows.get(i);

	        // Checkbox inside the same row
	        WebElement checkbox = row.findElement(
	            By.xpath(".//input[@type='checkbox']")
	        );

	        // Weight input inside the same row
	        WebElement weightInput = row.findElement(
	            By.xpath(".//input[@type='number']")
	        );

	        // Select checkbox if not already selected
	        if (!checkbox.isSelected()) {
	            wait.until(ExpectedConditions.elementToBeClickable(checkbox));
	            checkbox.click();
	        }

	        // Enter weight value
	        wait.until(ExpectedConditions.visibilityOf(weightInput));
	        weightInput.clear();
	        weightInput.sendKeys(weights[i].trim());
	    }
	}

	  @FindBy(xpath = "//button[@id='EPMBnulkAddTemplates-primarybutton1']")
	    private WebElement updateButton;

}
