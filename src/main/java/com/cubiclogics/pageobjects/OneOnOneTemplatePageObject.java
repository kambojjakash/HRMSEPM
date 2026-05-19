package com.cubiclogics.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OneOnOneTemplatePageObject {

	WebDriver driver;

	// Instance variable for WebDriverWait
	WebDriverWait wait;

	// Constructor to initialize PageFactory
	public OneOnOneTemplatePageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Initialize WebDriverWait
		PageFactory.initElements(driver, this);
	}

	// Locators for the required fields and buttons
	private By createButtonLocator = By.id("EPMOneOnOneTemplate-primarybutton1");
	private By cancelButtonLocator = By.id("EPMOneOnOneTemplate-defaultbutton1");
	private By templateNameInputLocator = By.id("EPMOneOnOneTemplate-textfield1");

	// For the Plus Icon
	private By talkPointPlusIconLocator = By
			.xpath("(//div[@id='EPMOneOnOneTemplate-div9']//button[@name='addPointsButton_'])[1]");
	private By actionPointPlusIconLocator = By
			.xpath("(//div[@id='EPMOneOnOneTemplate-div9']//button[@name='addPointsButton_'])[2]");
	private By newPointSectionPointPlusIconLocator = By.xpath("//button[@title='Add New points section']");

	// For the Delete Icon
	private By deleteIconLocator = By.xpath("//i[@data-icon-name='Delete']");

	// For the Clock Icon
	private By clockIconLocator = By.xpath("//i[@data-icon-name='Clock']");

	// For the Persona Icon
	private By personaIconLocator = By.xpath("//div[contains(@class, 'ms-Persona')]");

	// Method to click on "Create" button
	public void clickCreateButton() {
		WebElement el = wait.until(ExpectedConditions
				.refreshed(ExpectedConditions.elementToBeClickable(driver.findElement(createButtonLocator))));
		el.click();
	}
	
	

	// Method to click on "Cancel" button
	public void clickCancelButton() {
		WebElement el = wait.until(ExpectedConditions
				.refreshed(ExpectedConditions.elementToBeClickable(driver.findElement(cancelButtonLocator))));
		el.click();
	}

	// Method to enter text in the "Template Name" input field
	public void enterTemplateName(String templateName) {
		WebElement el = wait.until(ExpectedConditions
				.refreshed(ExpectedConditions.visibilityOf(driver.findElement(templateNameInputLocator))));
		el.clear(); // Clear any existing text
		el.sendKeys(templateName); // Enter the provided text
	}

	// Method to enter text in the "Notes" text area

	// Correct locator for ReactQuill editor
	private By notesEditorLocator = By
			.xpath("//div[@id='EPMOneOnOneTemplate-reactquill']//div[@contenteditable='true']");

	public void enterNotes(String notes) {

		WebElement editor = wait.until(ExpectedConditions.elementToBeClickable(notesEditorLocator));

		editor.click(); // Important for React editors

		// Clear existing content
		editor.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);


		// Enter new content
		editor.sendKeys(notes);
	}

	// Method to click on Plus Icon (Talking Point)
	public void clickTalkPointPlusIcon() {
		WebElement el = wait.until(ExpectedConditions
				.refreshed(ExpectedConditions.elementToBeClickable(driver.findElement(talkPointPlusIconLocator))));
		el.click();
	}

	// Method to click on Plus Icon (Action Point)
	public void clickActionPointPlusIcon() {
		WebElement el = wait.until(ExpectedConditions
				.refreshed(ExpectedConditions.elementToBeClickable(driver.findElement(actionPointPlusIconLocator))));
		el.click();
	}

	// Method to click on Plus Icon (New Point Section)
	public void clickNewPointSectionPointPlusIcon() {
		WebElement el = wait.until(ExpectedConditions.refreshed(
				ExpectedConditions.elementToBeClickable(driver.findElement(newPointSectionPointPlusIconLocator))));
		el.click();
	}

	// Method to click on Delete Icon
	public void clickDeleteIcon() {
		WebElement el = wait.until(ExpectedConditions
				.refreshed(ExpectedConditions.elementToBeClickable(driver.findElement(deleteIconLocator))));
		el.click();
	}

	// Method to click on Clock Icon
	public void clickClockIcon() {
		WebElement el = wait.until(ExpectedConditions
				.refreshed(ExpectedConditions.elementToBeClickable(driver.findElement(clockIconLocator))));
		el.click();
	}

	// Method to click on Persona Icon
	public void clickPersonaIcon() {
		WebElement el = wait.until(ExpectedConditions
				.refreshed(ExpectedConditions.elementToBeClickable(driver.findElement(personaIconLocator))));
		el.click();
	}

	@FindBy(xpath = "(//div[@id='EPMOneOnOneTemplate-div12']//input)[1]")
	private WebElement inputField1;

	@FindBy(xpath = "(//div[@id='EPMOneOnOneTemplate-div12']//input)[2]")
	private WebElement inputField2;

	@FindBy(xpath = "(//div[@id='EPMOneOnOneTemplate-div12']//input)[3]")
	private WebElement inputField3;

	@FindBy(xpath = "//div[@id='EPMOneOnOneAllTemplate-div8']//div[@data-item-key='column1']//input")
	private WebElement templateNameSearch;

	public void enterSearchTemplateName(String text) {
		wait.until(ExpectedConditions.visibilityOf(templateNameSearch));
		templateNameSearch.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		templateNameSearch.sendKeys(text);
	}

	// Method to enter text in input field 1
	public void enterTalkingPointtext(String text) {
		WebElement el = wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(inputField1)));
		el.clear(); // Clear any existing text
		el.sendKeys(text); // Enter the provided text
	}

	// Method to enter text in input field 2
	public void enterActionPointtext(String text) {
		WebElement el = wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(inputField2)));
		el.clear(); // Clear any existing text
		el.sendKeys(text); // Enter the provided text
	}

	// Method to enter text in input field 3
	public void enterNewSectionTalkingPointtext(String text) {
		WebElement el = wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(inputField3)));
		el.clear(); // Clear any existing text
		el.sendKeys(text); // Enter the provided text
	}

	// Using @FindBy annotation
	@FindBy(id = "EPMOneOnOneAllTemplate-commandbarbutton1")
	private WebElement createNewTemplateButton;

	public void clickCreateNewTemplateButton() {
		// Wait until the "Create New Template" button is clickable and then click it
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(createNewTemplateButton)))
				.click();
		;

	}

	// ================= GETTERS FOR UPDATE TEMPLATE SCREEN =================

	// Template Name (Value attribute)
	private By updateTemplateNameLocator = By
			.xpath("//div[@class='TemplateName']//input[@placeholder='Template Name']");

	// Talking Point Section Title
	private By talkingPointSectionTitleLocator = By.xpath("(//p[text()='Talking Point(s)'])[1]");

	// Action Point Section Title
	private By actionPointSectionTitleLocator = By.xpath("(//p[text()='Action Point(s)'])[1]");

	// Custom Section Title
	private By sectionNameTitleLocator = By.xpath("(//p[text()='Section Name'])[1]");

	// Talking Point Description
	private By talkingPointDescriptionLocator = By.xpath("(//input[@class='Discription'])[1]");

	// Action Point Description
	private By actionPointDescriptionLocator = By.xpath("(//input[@class='Discription'])[2]");

	// Talking Point Input Value
	private By talkingPointValueLocator = By.xpath("(//input[contains(@class,'inpt-for-keyup')])[1]");

	// Action Point Input Value
	private By actionPointValueLocator = By.xpath("(//input[contains(@class,'inpt-for-keyup')])[2]");

	// Custom Section Input Value
	private By sectionTalkingPointValueLocator = By.xpath("(//input[contains(@class,'inpt-for-keyup')])[3]");

	// Notes Text (React Quill)
	private By updateNotesLocator = By
			.xpath("//div[@id='EPMOneOnOneAllTemplate-reactquill1']//div[@class='ql-editor']");

	// Get Template Name value
	public String getUpdateTemplateName() {
		WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(updateTemplateNameLocator));
		return el.getAttribute("value");
	}

	// Get Talking Point Section Title
	public String getTalkingPointSectionTitle() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(talkingPointSectionTitleLocator)).getText();
	}

	// Get Action Point Section Title
	public String getActionPointSectionTitle() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(actionPointSectionTitleLocator)).getText();
	}

	// Get Custom Section Title
	public String getSectionNameTitle() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(sectionNameTitleLocator)).getText();
	}

	// Get Talking Point Description
	public String getTalkingPointDescription() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(talkingPointDescriptionLocator))
				.getAttribute("value");
	}

	// Get Action Point Description
	public String getActionPointDescription() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(actionPointDescriptionLocator))
				.getAttribute("value");
	}

	// Get Talking Point Input Value
	public String getTalkingPointValue() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(talkingPointValueLocator))
				.getAttribute("value");
	}

	// Get Action Point Input Value
	public String getActionPointValue() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(actionPointValueLocator)).getAttribute("value");
	}

	// Get Custom Section Talking Point Value
	public String getSectionTalkingPointValue() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(sectionTalkingPointValueLocator))
				.getAttribute("value");
	}

	// Get Notes Text
	public String getUpdateNotesText() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(updateNotesLocator)).getText();
	}
	
	

    public void editTalkingPointValue(String value) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(talkingPointValueLocator));

        element.click();
        element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
        element.sendKeys(value);
    }

    public void editActionPointValue(String value) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(actionPointValueLocator));

        element.click();
        element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
        element.sendKeys(value);
    }

    public void editSectionTalkingPointValue(String value) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(sectionTalkingPointValueLocator));

        element.click();
        element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
        element.sendKeys(value);
    }

    public void editUpdateTemplateName(String templateName) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(updateTemplateNameLocator));

        element.click();
        element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
        element.sendKeys(templateName);
    }

    public void editUpdateNotes(String notes) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(updateNotesLocator));

        element.click();
        element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
        element.sendKeys(notes);
    }
    
    
    @FindBy(id="EPMOneOnOneAllTemplate-primarybutton1")
    WebElement updateButton;
    
    public void clickUpdateButton () {
    	
    wait.until(
                ExpectedConditions.elementToBeClickable(updateButton));
    	updateButton.click();
		
	}


}
