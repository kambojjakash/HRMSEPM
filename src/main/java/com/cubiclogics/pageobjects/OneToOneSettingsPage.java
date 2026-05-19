package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OneToOneSettingsPage {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    public OneToOneSettingsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }

    /* -------------------- SAVE BUTTON -------------------- */

    @FindBy(id = "EPMMainSettingsSaveButton")
    private WebElement saveButton;

    public void clickSaveButton() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(saveButton)));
        saveButton.click();
    }

    /* -------------------- TEXT BOX -------------------- */

    @FindBy(id = "onChangeDayMeetingTextField")
    private WebElement editableDaysTextBox;

    public void enterEditableDays(String value) {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(editableDaysTextBox)));
        editableDaysTextBox.clear();
        editableDaysTextBox.sendKeys(value);
    }

    public String getEditableDaysText() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(editableDaysTextBox)));
        return editableDaysTextBox.getAttribute("value");
    }

    /* -------------------- TOGGLES -------------------- */

    // Report visibility for HR
    @FindBy(id = "EPMMainSetting-Toggle13")
    private WebElement reportVisibilityToggle;

    public void clickReportVisibilityToggle() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(reportVisibilityToggle)));
        reportVisibilityToggle.click();
    }

    public boolean isReportVisibilityEnabled() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(reportVisibilityToggle)));
        return Boolean.parseBoolean(reportVisibilityToggle.getAttribute("aria-checked"));
    }

    // Hide Recurrence
    @FindBy(id = "EPMMainSetting-Toggle14")
    private WebElement hideRecurrenceToggle;

    public void clickHideRecurrenceToggle() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(hideRecurrenceToggle)));
        hideRecurrenceToggle.click();
    }

    public boolean isHideRecurrenceEnabled() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(hideRecurrenceToggle)));
        return Boolean.parseBoolean(hideRecurrenceToggle.getAttribute("aria-checked"));
    }

    // Trigger Event from App
    @FindBy(id = "EPMMainSetting-Toggle16")
    private WebElement triggerEventToggle;

    public void clickTriggerEventToggle() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(triggerEventToggle)));
        triggerEventToggle.click();
    }

    public boolean isTriggerEventEnabled() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(triggerEventToggle)));
        return Boolean.parseBoolean(triggerEventToggle.getAttribute("aria-checked"));
    }

    /* -------------------- ACTIONS EXAMPLE (FOR FUTURE DROPDOWN) -------------------- */

    public void clickUsingActions(WebElement element) {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(element)));
        actions.moveToElement(element).click().perform();
    }
}
