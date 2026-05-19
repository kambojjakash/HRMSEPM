package com.cubiclogics.pageobjects;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ThreeSixtyFeedbackPageObject {

    private WebDriver driver;
    private WebDriverWait wait;

    public ThreeSixtyFeedbackPageObject(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @FindBy(id = "TextField754")
    private WebElement feedbackNameInputField;

    @FindBy(id = "TextField778")
    private WebElement feedbackPeriodInputField;

    @FindBy(id = "TextField782")
    private WebElement feedbackRemindersInputField;

    @FindBy(id = "Toggle785")
    private WebElement lastDayFeedbackReminderToggle;

    @FindBy(id = "Toggle787")
    private WebElement selectDefaultRatingToggle;

    @FindBy(xpath = "//button[@class='ms-Button ms-Button--primary button1 root-525']")
    private WebElement saveButton;

    @FindBy(xpath = "//button[@class='ms-Button ms-Button--default button2 root-527']")
    private WebElement cancelButton;

    @FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-2')]")
    private WebElement choiceFieldOption2;

    @FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-3')]")
    private WebElement choiceFieldOption3;

    @FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-5')]")
    private WebElement choiceFieldOption5;

    @FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-7')]")
    private WebElement choiceFieldOption7;

    @FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-9')]")
    private WebElement choiceFieldOption9;

    @FindBy(xpath = "//input[contains(@id, 'ChoiceGroup') and contains(@id, '-10')]")
    private WebElement choiceFieldOption10;

    @FindBy(xpath = "//div[contains(@class,'ms-Panel-headerText') and text()='Add Feedback 360']")
    private WebElement addFeedback360Header;

    @FindBy(xpath = "//button[contains(@class,'ms-Panel-closeButton') and @title='Close']")
    private WebElement closeButton;

    @FindBy(xpath = "//div[contains(@class,'ms-ChoiceFieldGroup')]")
    private WebElement feedbackScaleGroup;

    @FindBy(xpath = "//button[.//span[contains(@class,'ms-Button-label') and text()='Add']]")
    private WebElement addButton;

    public void clickCloseButton() {
        wait.until(ExpectedConditions.elementToBeClickable(closeButton)).click();
    }

    public String getHeaderText() {
        return wait.until(ExpectedConditions.visibilityOf(addFeedback360Header)).getText();
    }

    public void enterFeedbackName(String feedbackName) {
        WebElement input = wait.until(ExpectedConditions.visibilityOf(feedbackNameInputField));
        input.clear();
        input.sendKeys(feedbackName);
    }

    public void selectFeedbackScale(int scale) {
        WebElement group = wait.until(ExpectedConditions.visibilityOf(feedbackScaleGroup));
        WebElement radio = group.findElement(By.xpath(".//label[.//span[text()='" + scale + "']]/preceding-sibling::input"));
        wait.until(ExpectedConditions.elementToBeClickable(radio)).click();
    }

    public void enterFeedbackPeriod(int days) {
        WebElement input = wait.until(ExpectedConditions.visibilityOf(feedbackPeriodInputField));
        input.clear();
        input.sendKeys(String.valueOf(days));
    }

    public int getFeedbackPeriod() {
        String value = wait.until(ExpectedConditions.visibilityOf(feedbackPeriodInputField)).getAttribute("value");
        return Integer.parseInt(value);
    }

    public void enterFeedbackReminders(int days) {
        WebElement input = wait.until(ExpectedConditions.visibilityOf(feedbackRemindersInputField));
        input.clear();
        input.sendKeys(String.valueOf(days));
    }

    public int getFeedbackReminders() {
        String value = wait.until(ExpectedConditions.visibilityOf(feedbackRemindersInputField)).getAttribute("value");
        return Integer.parseInt(value);
    }

    public void setLastDayFeedbackReminder(boolean enable) {
        WebElement toggle = wait.until(ExpectedConditions.elementToBeClickable(lastDayFeedbackReminderToggle));
        boolean isChecked = Boolean.parseBoolean(toggle.getAttribute("aria-checked"));
        if (isChecked != enable) {
            toggle.click();
        }
    }

    public void setSelectDefaultRating(boolean enable) {
        WebElement toggle = wait.until(ExpectedConditions.elementToBeClickable(selectDefaultRatingToggle));
        boolean isChecked = Boolean.parseBoolean(toggle.getAttribute("aria-checked"));
        if (isChecked != enable) {
            toggle.click();
        }
    }

    public boolean isLastDayFeedbackReminderEnabled() {
        WebElement toggle = wait.until(ExpectedConditions.visibilityOf(lastDayFeedbackReminderToggle));
        return Boolean.parseBoolean(toggle.getAttribute("aria-checked"));
    }

    public boolean isSelectDefaultRatingEnabled() {
        WebElement toggle = wait.until(ExpectedConditions.visibilityOf(selectDefaultRatingToggle));
        return Boolean.parseBoolean(toggle.getAttribute("aria-checked"));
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
}