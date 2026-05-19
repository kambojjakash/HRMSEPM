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

public class RatingsPageObject {

	private WebDriver driver;
	private WebDriverWait wait;
	Actions actions;

	public RatingsPageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // Updated to use Duration
		PageFactory.initElements(driver, this);
		actions = new Actions(driver);
	}

	@FindBy(xpath = "//div[@id='Panel592-headerText']")
	private WebElement newRatingHeader;

	@FindBy(xpath = "//label[text()='Rating Name']//following-sibling::div//input")
	private WebElement ratingNameInputField;

	@FindBy(xpath = "//button[@title='close']")
	private WebElement closeButton;

	@FindBy(xpath = "//span[text()='Save']")
	private WebElement saveButton;

	@FindBy(xpath = "//button[@class='ms-Button ms-Button--default button2 root-539']")
	private WebElement cancelButton;

	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-2')]")
	private WebElement scaleOption2;

	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-3')]")
	private WebElement scaleOption3;

	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-4')]")
	private WebElement scaleOption4;

	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-5')]")
	private WebElement scaleOption5;

	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-6')]")
	private WebElement scaleOption6;

	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-7')]")
	private WebElement scaleOption7;

	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-8')]")
	private WebElement scaleOption8;

	@FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-9')]")
	private WebElement scaleOption9;

	@FindBy(xpath = "//input[contains(@type, 'radio') and contains(@id, '-10')]")
	private WebElement scaleOption10;

	@FindBy(xpath = "//div[@class='SubCustomCommandBarStyles']")
	private WebElement addButton;

	@FindBy(xpath = "//div[@id='EpmRating']//..//input[@role='searchbox']")
	private WebElement searchInput;

	public void enterRatingName(String ratingName) {
		wait.until(ExpectedConditions.visibilityOf(ratingNameInputField));
		ratingNameInputField.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		ratingNameInputField.sendKeys(ratingName);
	}


	public void click10Rating() {
		actions.moveToElement(scaleOption10).click(scaleOption10).build().perform();
	}

	public void clickCloseButton() {
		wait.until(ExpectedConditions.elementToBeClickable(closeButton)).click();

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

	public void enterSearchText(String text) {
wait.until(ExpectedConditions.elementToBeClickable(searchInput));
		searchInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		searchInput.sendKeys(text);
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
		case 4:
			scaleOption = scaleOption4;
			break;
		case 5:
			scaleOption = scaleOption5;
			break;
		case 6:
			scaleOption = scaleOption6;
			break;
		case 7:
			scaleOption = scaleOption7;
			break;
		case 8:
			scaleOption = scaleOption8;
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
		// wait.until(ExpectedConditions.elementToBeClickable(scaleOption)).click();
		actions.moveToElement(scaleOption).click(scaleOption).build().perform();

	}

	public String getRatingName() {
		return wait.until(ExpectedConditions.visibilityOf(ratingNameInputField)).getAttribute("value");
	}

	public String getSelectedScaleValue() {

		if (scaleOption2.isSelected()) {
			return "2";
		}
		if (scaleOption3.isSelected()) {
			return "3";
		}
		if (scaleOption4.isSelected()) {
			return "4";
		}
		if (scaleOption5.isSelected()) {
			return "5";
		}
		if (scaleOption6.isSelected()) {
			return "6";
		}
		if (scaleOption7.isSelected()) {
			return "7";
		}
		if (scaleOption8.isSelected()) {
			return "8";
		}
		if (scaleOption9.isSelected()) {
			return "9";
		}
		if (scaleOption10.isSelected()) {
			return "10";
		}

		return "";
	}

	@FindBy(xpath = "//button[@id='RatingsEdit-primarybutton1']")
	WebElement updateButton;

	public void clickUpdateButton() {
		wait.until(ExpectedConditions.elementToBeClickable(updateButton)).click();
	}

}