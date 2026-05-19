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

public class PerformanceBonusSettingsPageObject {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    public PerformanceBonusSettingsPageObject(WebDriver driver) {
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

    /* -------------------- CURRENCY SEPARATOR CHECKBOXES -------------------- */

    @FindBy(id = "separator-international-default")
    private WebElement internationalSeparatorCheckbox;

    @FindBy(id = "separator-india-default")
    private WebElement indiaSeparatorCheckbox;

    @FindBy(id = "separator-none-default")
    private WebElement noSeparatorCheckbox;

    public void clickInternationalSeparator() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(internationalSeparatorCheckbox)));
        internationalSeparatorCheckbox.click();
    }

    public boolean isInternationalSeparatorSelected() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(internationalSeparatorCheckbox)));
        return internationalSeparatorCheckbox.isSelected();
    }

    public void clickIndiaSeparator() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(indiaSeparatorCheckbox)));
        indiaSeparatorCheckbox.click();
    }

    public boolean isIndiaSeparatorSelected() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(indiaSeparatorCheckbox)));
        return indiaSeparatorCheckbox.isSelected();
    }

    public void clickNoSeparator() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(noSeparatorCheckbox)));
        noSeparatorCheckbox.click();
    }

    public boolean isNoSeparatorSelected() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(noSeparatorCheckbox)));
        return noSeparatorCheckbox.isSelected();
    }

    /* -------------------- PERFORMANCE BONUS VISIBILITY (REACT DROPDOWN) -------------------- */

    @FindBy(id = "EPMMainSetting-div142")
    private WebElement performanceBonusDropdown;

    public void selectPerformanceBonusRole() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(performanceBonusDropdown)));

        actions.moveToElement(performanceBonusDropdown)
               .click(performanceBonusDropdown).build()
               .perform();
    }

    
    
    @FindBy(xpath = "//div[@id='EPMMainSetting-div142']//div[contains(@class,'Select__multi-value__label')]")
	public WebElement getPerformanceBonusDropdown;

	public String getcategoryDropDownValue() {
		wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(getPerformanceBonusDropdown)));
		return getPerformanceBonusDropdown.getText();

	}
 
    /* -------------------- ENABLE N/A RATING TEXTBOX -------------------- */

    @FindBy(id = "EPMMainSetting-Textfield9")
    private WebElement naRatingTextBox;

    public String getNARatingText() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(naRatingTextBox)));
        return naRatingTextBox.getAttribute("value");
    }

    /* -------------------- ENABLE N/A RATING TOGGLE -------------------- */

    @FindBy(id = "Enable-NARating")
    private WebElement enableNARatingToggle;

    public void clickEnableNARatingToggle() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(enableNARatingToggle)));
        enableNARatingToggle.click();
    }

    public boolean isNARatingEnabled() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(enableNARatingToggle)));
        return Boolean.parseBoolean(enableNARatingToggle.getAttribute("aria-checked"));
    }
}
