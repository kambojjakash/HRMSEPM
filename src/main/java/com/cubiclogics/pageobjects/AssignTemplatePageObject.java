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

public class AssignTemplatePageObject {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    public AssignTemplatePageObject(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }

   
    @FindBy(xpath = "//button[@name='Assign Template(s)']")
    private WebElement assignTemplateButton;
    
    public void clickAssignTemplateButton() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(assignTemplateButton)
        ));
        assignTemplateButton.click();
    }
    
    @FindBy(xpath = "//button[@name='addRoleTemplateButton0']")
    private WebElement addAssignTemplateButton;
    
    public void clickAddAssignTemplateButton() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(addAssignTemplateButton)
        ));
        addAssignTemplateButton.click();
    }

    
    
    
    
    
    
    
  
    
    

    @FindBy(xpath = "//button[@title='Close' and @aria-label='Close']")
    private WebElement closeButton;

    // ===============================
    // Select Template Dropdown (React Select)
    // Unique input id
    // ===============================

    @FindBy(xpath = "//div[@id='EPMAddAssigntempalte-div8']//input[@class='Select__input']")
    private WebElement selectTemplateDropdownInput;

    // ===============================
    // ---------- METHODS -------------
    // ===============================

    // Get header text
  

    // Click Close button
    public void clickCloseButton() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(closeButton)
        ));
        actions.moveToElement(closeButton)
               .click()
               .build()
               .perform();
    }

    // Enter text and select value from dropdown
    public void selectTemplate(String templateName) {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(selectTemplateDropdownInput)
        ));

        actions.moveToElement(selectTemplateDropdownInput)
               .click()
               .pause(Duration.ofMillis(300))
               .sendKeys(templateName)
               .pause(Duration.ofMillis(500))
               .sendKeys(Keys.ENTER)
               .build()
               .perform();
    }

    // Get selected dropdown value
    public String getSelectedTemplateValue() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(selectTemplateDropdownInput)
        ));
        return selectTemplateDropdownInput.getAttribute("value");
    }
    
    
    @FindBy(id = "EPMAssignTemplate-lable2")
    private WebElement weightageLabel;

    // ===============================
    // Weightage Input Field (Unique ID)
    // ===============================

    @FindBy(id = "EPMAssignTemplate-lable9")
    private WebElement weightageInput;

    // ===============================
    // Add Button (Unique ID)
    // ===============================

    @FindBy(xpath = "//div[@id='EPMAssignTemplate-div46']//button[contains(@id,'EPMAssignTemplate')]")
    private WebElement addButton;

    // ===============================
    // ---------- METHODS -------------
    // ===============================

    // Enter weightage value
    public void enterWeightage(String weight) {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(weightageInput)
        ));
        weightageInput.clear();
        weightageInput.sendKeys(weight);
    }

    // Get weightage value
    public String getWeightageValue() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(weightageInput)
        ));
        return weightageInput.getAttribute("value");
    }

    // Click Add button
    public void clickAddButton() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(addButton)
        ));
        addButton.click();
    }

    // Get Weightage label text
    public String getWeightageLabelText() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(weightageLabel)
        ));
        return weightageLabel.getText().trim();
    }
    
    // ===============================
    // Save Button (Unique by name)
    // ===============================

    @FindBy(xpath = "//button[@name='SaveButtonR1']")
    private WebElement saveButton;

    // ===============================
    // -------- METHODS -------------
    // ===============================

    // Click Save button
    public void clickSaveButton() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(saveButton)
        ));
        saveButton.click();
    }
    
    @FindBy(id = "EPMAssignTemplate-b3")
    private WebElement totalPercentageText;

    // ===============================
    // -------- METHODS -------------
    // ===============================

    // Get Total Percentage value
    public String getTotalPercentage() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(totalPercentageText)
        ));
        return totalPercentageText.getText().trim();
    }

    
  

    public String getValueByRowAndColumn(int rowNumber, String columnName) {

        String columnKey = getColumnKey(columnName);

        String cellXpath =
                "//div[@data-automationid='DetailsRow' and @data-item-index='" + (rowNumber - 1) + "']" +
                "//div[@data-automation-key='" + columnKey + "']";

        WebElement cell = wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(cellXpath))
        ));

        // Weightage column contains input
        if (columnName.equalsIgnoreCase("weightage")) {
            WebElement input = cell.findElement(By.xpath(".//input"));
            return input.getAttribute("value").trim();
        }

        // Select / Category column contains text
        return cell.getText().trim();
    }

    // ===============================
    // Delete Row by Row Number
    // ===============================

    public void deleteRowByRowNumber(int rowNumber) {

        String deleteButtonXpath =
                "//div[@data-automationid='DetailsRow' and @data-item-index='" + (rowNumber - 1) + "']" +
                "//button[contains(@name,'DeleteButtonR')]";

        WebElement deleteButton = wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(By.xpath(deleteButtonXpath))
        ));

        deleteButton.click();
    }

    // ===============================
    // Column Name → Automation Key Mapper
    // ===============================

    private String getColumnKey(String columnName) {

        switch (columnName.toLowerCase()) {
            case "select":
            case "goal":
                return "column1";

            case "category":
                return "column2";

            case "weightage":
                return "column3";

            case "action":
                return "column4";

            default:
                throw new IllegalArgumentException(
                        "Invalid column name: " + columnName
                );
        }
    }
    
    
    
    
    @FindBy(id = "EPMAssignTemplate-lable5")
	private WebElement searchInput;

	public void enterRatingName(String ratingName) {
		wait.until(ExpectedConditions.visibilityOf(searchInput));
		searchInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		searchInput.sendKeys(ratingName);
	}

	  @FindBy(xpath = "//button[@id='EPMBnulkAddTemplates-primarybutton1']")
	    private WebElement updateButton;
	  
	  
	  
	  
	    @FindBy(xpath = "//div[@id='EPMAddAssigntempalte-div15']//div[contains(@class,'Select__value')]")
	    private WebElement appraisalCycleDropdown;

	    // ✅ Selected value text (appears after selection)
	    @FindBy(xpath = "//div[@id='EPMAddAssigntempalte-div15']//div[contains(@class,'Select__single-value')]")
	    private WebElement selectedAppraisalCycleText;

	    // 🔹 Click dropdown using Actions + Explicit Wait
	    public void clickAppraisalCycleDropdown() {

	        wait.until(ExpectedConditions.elementToBeClickable(appraisalCycleDropdown));

	        actions
	                .moveToElement(appraisalCycleDropdown)
	                .click()
	                .perform();
	    }

	    
	    
	    @FindBy(xpath="//div[@id='EPMAddAssigntempalte-div15']//input[@class='Select__input']")
	    WebElement selectAppraisalCycleDropDown;
	    
	    
	    
	    public void SelectAppraisalCycleDropdown(String input) {

	    	
			wait.until(ExpectedConditions.refreshed(
	                ExpectedConditions.elementToBeClickable(selectAppraisalCycleDropDown)
	        ));

	        actions.moveToElement(selectAppraisalCycleDropDown)
	               .click()
	               .pause(Duration.ofMillis(300))
	               .sendKeys(input)
	               .pause(Duration.ofMillis(500))
	               .sendKeys(Keys.ENTER)
	               .build()
	               .perform();
	    }

	    
	    
	    
	    
	    
	    
	    // 🔹 Get selected dropdown text
	    public String getSelectedAppraisalCycle() {

	        wait.until(ExpectedConditions.visibilityOf(selectedAppraisalCycleText));
	        return selectedAppraisalCycleText.getText();
	    }
	    
	    
	    
	    
	 // ✅ Department dropdown clickable area
	    @FindBy(xpath = "//div[@id='EPMAddAssigntempalte-div17']//div[contains(@class,'Select__value')]")
	    private WebElement departmentDropdown;

	    // ✅ Selected Department text
	    @FindBy(xpath = "//div[@id='EPMAddAssigntempalte-div17']//div[contains(@class,'Select__single-value')]")
	    private WebElement selectedDepartmentText;

	    // 🔹 Click Department dropdown using Actions + Explicit Wait
	    public void clickDepartmentDropdown() {

	        wait.until(ExpectedConditions.elementToBeClickable(departmentDropdown));

	        actions
	                .moveToElement(departmentDropdown)
	                .click()
	                .perform();
	    }

	    // 🔹 Get selected Department text
	    public String getSelectedDepartment() {

	        wait.until(ExpectedConditions.visibilityOf(selectedDepartmentText));
	        return selectedDepartmentText.getText();
	    }

	    
	    
	 // ✅ Title dropdown clickable area
	    @FindBy(xpath = "//div[@id='EPMAddAssigntempalte-div19']//div[contains(@class,'Select__value')]")
	    private WebElement titleDropdown;

	    // ✅ Selected Title values (multi-select → multiple elements)
	    @FindBy(xpath = "//div[@id='EPMAddAssigntempalte-div19']//div[contains(@class,'Select__multi-value__label')]")
	    private List<WebElement> selectedTitleTexts;

	    // 🔹 Click Title dropdown using Actions + Explicit Wait
	    public void clickTitleDropdown() {

	        wait.until(ExpectedConditions.elementToBeClickable(titleDropdown));

	        actions
	                .moveToElement(titleDropdown)
	                .click()
	                .perform();
	    }

	    // 🔹 Get selected Title text(s)
	    public String getSelectedTitles() {

	        wait.until(ExpectedConditions.visibilityOfAllElements(selectedTitleTexts));

	        StringBuilder titles = new StringBuilder();

	        for (WebElement title : selectedTitleTexts) {
	            titles.append(title.getText()).append(", ");
	        }

	        // Remove trailing comma
	        return titles.length() > 0
	                ? titles.substring(0, titles.length() - 2)
	                : "";
	    }
	    
	    
	    
	 // ✅ Location dropdown clickable area
	    @FindBy(xpath = "//div[@id='EPMAddAssigntempalte-div21']//div[contains(@class,'Select__value')]")
	    private WebElement locationDropdown;

	    // ✅ Selected Location text
	    @FindBy(xpath = "//div[@id='EPMAddAssigntempalte-div21']//div[contains(@class,'Select__single-value')]")
	    private WebElement selectedLocationText;

	    // 🔹 Click Location dropdown using Actions + Explicit Wait
	    public void clickLocationDropdown() {

	        wait.until(ExpectedConditions.elementToBeClickable(locationDropdown));

	        actions
	                .moveToElement(locationDropdown)
	                .click()
	                .perform();
	    }

	    // 🔹 Get selected Location text
	    public String getSelectedLocation() {

	        wait.until(ExpectedConditions.visibilityOf(selectedLocationText));
	        return selectedLocationText.getText();
	    }

	    
	 // ✅ Company dropdown clickable area
	    @FindBy(xpath = "//div[@id='EPMAddAssigntempalte-div23']//div[contains(@class,'Select__value')]")
	    private WebElement companyDropdown;

	    // ✅ Selected Company text
	    @FindBy(xpath = "//div[@id='EPMAddAssigntempalte-div23']//div[contains(@class,'Select__single-value')]")
	    private WebElement selectedCompanyText;

	    // 🔹 Click Company dropdown using Actions + Explicit Wait
	    public void clickCompanyDropdown() {

	        wait.until(ExpectedConditions.elementToBeClickable(companyDropdown));

	        actions
	                .moveToElement(companyDropdown)
	                .click()
	                .perform();
	    }

	    // 🔹 Get selected Company text
	    public String getSelectedCompany() {

	        wait.until(ExpectedConditions.visibilityOf(selectedCompanyText));
	        return selectedCompanyText.getText();
	    }

	    
	    
	    
	    
	    
	    @FindBy(xpath = "//div[@id='EPMAssignTemplate-div46']//button[contains(@name,'KRA')]")
	    public WebElement kraTab;

	    @FindBy(xpath = "//div[@id='EPMAssignTemplate-div46']//button[contains(@name,'Goals')]")
	    public WebElement goalsTab;

	    @FindBy(xpath = "//div[@id='EPMAssignTemplate-div46']//button[contains(@name,'Competency')]")
	    public WebElement competencyTab;

	

	    public void clickKRATab() {
	        wait.until(ExpectedConditions.elementToBeClickable(kraTab)).click();
	    }

	    public void clickGoalsTab() {
	        wait.until(ExpectedConditions.elementToBeClickable(goalsTab)).click();
	    }

	    public void clickCompetencyTab() {
	        wait.until(ExpectedConditions.elementToBeClickable(competencyTab)).click();
	    }

	    
	    @FindBy(xpath="//div[@id='EPMAddAssigntempalte-div12']//input[@class='Select__input']")
	    WebElement assignTemplateBy;
		public void selectAssignTemplateBy(String input) {
			
			
			wait.until(ExpectedConditions.refreshed(
	                ExpectedConditions.elementToBeClickable(assignTemplateBy)
	        ));

	        actions.moveToElement(assignTemplateBy)
	               .click()
	               .pause(Duration.ofMillis(300))
	               .sendKeys(input)
	               .pause(Duration.ofMillis(500))
	               .sendKeys(Keys.ENTER)
	               .build()
	               .perform();
			// TODO Auto-generated method stub
			
		}

	   

	    
	    
	    
	    
	    
	    
	    
	}


