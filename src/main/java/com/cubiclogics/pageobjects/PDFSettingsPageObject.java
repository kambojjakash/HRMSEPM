package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PDFSettingsPageObject {

    WebDriver driver;
    WebDriverWait wait;

    public PDFSettingsPageObject(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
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

    /* -------------------- PDF LOGO ALIGNMENT RADIO BUTTONS -------------------- */

    @FindBy(xpath = "//input[contains(@id,'ChoiceGroup') and contains(@id,'left')]")
    private WebElement leftAlignmentRadio;

    @FindBy(xpath = "//input[contains(@id,'ChoiceGroup') and contains(@id,'-right')]")
    private WebElement rightAlignmentRadio;

    @FindBy(xpath = "//input[contains(@id,'ChoiceGroup') and contains(@id,'-center')]")
    private WebElement centerAlignmentRadio;

    public void selectLeftAlignment() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(leftAlignmentRadio)));
        leftAlignmentRadio.click();
    }

    public void selectRightAlignment() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(rightAlignmentRadio)));
        rightAlignmentRadio.click();
    }

    public void selectCenterAlignment() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(centerAlignmentRadio)));
        centerAlignmentRadio.click();
    }

    /* -------------------- GET SELECTED STATES -------------------- */

    public boolean isLeftAlignmentSelected() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(leftAlignmentRadio)));
        return leftAlignmentRadio.isSelected();
    }

    public boolean isRightAlignmentSelected() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(rightAlignmentRadio)));
        return rightAlignmentRadio.isSelected();
    }

    public boolean isCenterAlignmentSelected() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(centerAlignmentRadio)));
        return centerAlignmentRadio.isSelected();
    }

    /* -------------------- GET SELECTED ALIGNMENT TEXT -------------------- */

    public String getSelectedAlignment() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(centerAlignmentRadio)));

        if (leftAlignmentRadio.isSelected()) {
            return "Left";
        } else if (rightAlignmentRadio.isSelected()) {
            return "Right";
        } else if (centerAlignmentRadio.isSelected()) {
            return "Center";
        }
        return "None";
    }
}
