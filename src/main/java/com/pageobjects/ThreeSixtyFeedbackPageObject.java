package com.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ThreeSixtyFeedbackPageObject {
	private WebDriver driver;
	private WebDriverWait wait;
	private Actions actions;

	public ThreeSixtyFeedbackPageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(driver, this);
		actions = new Actions(driver);
	}

	@FindBy(xpath = "//div[@id='Panel1382-headerText']")
	private WebElement addFeedbackHeader;

	@FindBy(xpath = "//input[@id='feeedback-textfield1']")
	private WebElement feedbackNameInput;

	@FindBy(xpath = "//button[@title='Close' and contains(@class,'ms-Panel-closeButton')]")
	private WebElement closeButton;

	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-2')]")
	private WebElement scaleOption2;

	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-3')]")
	private WebElement scaleOption3;

	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-5')]")
	private WebElement scaleOption5;

	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-7')]")
	private WebElement scaleOption7;

	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-9')]")
	private WebElement scaleOption9;

	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-10')]")
	private WebElement scaleOption10;

	@FindBy(xpath = "//button[@title='Edit']")
	private WebElement editButton;

	@FindBy(xpath = "//input[@id='feeedback-textfield74']")
	private WebElement feedbackPeriodInput;

	@FindBy(xpath = "//input[@id='feeedback-textfield76']")
	private WebElement feedbackRemindersInput;

	@FindBy(xpath = "//button[@id='feeedback-toggel2']")
	private WebElement lastDayFeedbackReminderToggle;

	@FindBy(xpath = "//button[@id='feeedback-toggel1']")
	private WebElement selectDefaultRatingToggle;

	@FindBy(xpath = "//button[contains(@class,'button1') and .//span[text()='Save']]")
	private WebElement saveButton;
	
	@FindBy(id = "feeedback-Primarybutton1")
	private WebElement updateButton;

	@FindBy(xpath = "//button[contains(@class,'button2') and .//span[text()='Cancel']]")
	private WebElement cancelButton;

	@FindBy(xpath = "//div[@id='feeedback-div14']")
	private WebElement addButton;

	@FindBy(xpath = "//div[@id='feeedback-div13']//input[@role='searchbox']")
	private WebElement searchBoxInput;

	@FindBy(xpath = "//button[@title='Normal View' and contains(@class,'ms-Button--icon')]")
	private WebElement normalViewButton;

	// Click Methods
	public void clickCloseButton() {
		wait.until(ExpectedConditions.elementToBeClickable(closeButton)).click();
	}

	
	
	
	
	public void clickUpdateButton() {
		wait.until(ExpectedConditions.elementToBeClickable(updateButton)).click();
	}
	
	
	
	
	
	public void clickEditButton() {
		wait.until(ExpectedConditions.elementToBeClickable(editButton)).click();
	}

	public void clickLastDayFeedbackReminderToggle() {
		wait.until(ExpectedConditions.elementToBeClickable(lastDayFeedbackReminderToggle)).click();
		actions.moveToElement(lastDayFeedbackReminderToggle).click(lastDayFeedbackReminderToggle).build().perform();
	}

	public void clickSelectDefaultRatingToggle() {
		if (selectDefaultRatingToggle.getAttribute("aria-checked").equals("false"))
		{
			wait.until(ExpectedConditions.elementToBeClickable(selectDefaultRatingToggle)).click();
		}
		
	}

	public void clickSaveButton() {
		wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
	}

	public void clickCancelButton() {
		wait.until(ExpectedConditions.elementToBeClickable(cancelButton)).click();
	}

	public void clickAddButton() {
		wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
	}

	public void clickNormalViewButton() {
		wait.until(ExpectedConditions.elementToBeClickable(normalViewButton)).click();
	}

	// Get Methods
	public String getHeaderText() {
		return wait.until(ExpectedConditions.visibilityOf(addFeedbackHeader)).getText();
	}

	public String getFeedbackName() {
		return wait.until(ExpectedConditions.visibilityOf(feedbackNameInput)).getAttribute("value");
	}

	public String getFeedbackPeriod() {
		return wait.until(ExpectedConditions.visibilityOf(feedbackPeriodInput)).getAttribute("value");
	}

	public String getFeedbackReminders() {
		return wait.until(ExpectedConditions.visibilityOf(feedbackRemindersInput)).getAttribute("value");
	}

	public boolean isLastDayFeedbackReminderEnabled() {
		return Boolean.parseBoolean(lastDayFeedbackReminderToggle.getAttribute("aria-checked"));
	}

	public boolean isSelectDefaultRatingEnabled() {
		return Boolean.parseBoolean(selectDefaultRatingToggle.getAttribute("aria-checked"));
	}

	public int getSelectedScale() {
		if (scaleOption2.isSelected())
			return 2;
		if (scaleOption3.isSelected())
			return 3;
		if (scaleOption5.isSelected())
			return 5;
		if (scaleOption7.isSelected())
			return 7;
		if (scaleOption9.isSelected())
			return 9;
		if (scaleOption10.isSelected())
			return 10;
		return -1;
	}

	// Optionally, add set methods for input fields if needed
//	public void setFeedbackName(String name) {
//		WebElement in = driver.findElement(By.xpath("//input[@id='feeedback-textfield1']"));
////		wait.until(
////		        ExpectedConditions.refreshed(
////		            ExpectedConditions.elementToBeClickable(in)));
//		
//		in.click();
//		in.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
//		in.sendKeys(name);
//	}
	
	
	public void setFeedbackName(String ratingName) {
		wait.until(ExpectedConditions.visibilityOf(feedbackNameInput));
		feedbackNameInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		feedbackNameInput.sendKeys(ratingName);
	}
	

	public void setFeedbackPeriod(String days) {
		wait.until(ExpectedConditions.visibilityOf(feedbackPeriodInput));
		feedbackPeriodInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		feedbackPeriodInput.sendKeys(days);
	}

	public void setFeedbackReminders(String days) {
		wait.until(ExpectedConditions.visibilityOf(feedbackRemindersInput));
		feedbackRemindersInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		feedbackRemindersInput.sendKeys(days);
	}

	public void selectScaleOption(int scale) {
		WebElement scaleOption = null;
		switch (scale) {
		case 2:
			scaleOption = scaleOption2;
			break;
		case 3:
			scaleOption = scaleOption3;
			break;
		case 5:
			scaleOption = scaleOption5;
			break;
		case 7:
			scaleOption = scaleOption7;
			break;
		case 9:
			scaleOption = scaleOption9;
			break;
		case 10:
			scaleOption = scaleOption10;
			break;
		default:
			throw new IllegalArgumentException("Invalid scale option: " + scale);
		}
		actions.moveToElement(scaleOption).click(scaleOption).build().perform();
	}

	public void enterSearchText(String text) {
		wait.until(ExpectedConditions.visibilityOf(searchBoxInput));
		searchBoxInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		searchBoxInput.sendKeys(text);
	}
}