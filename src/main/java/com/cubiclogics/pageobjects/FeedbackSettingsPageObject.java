package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FeedbackSettingsPageObject {

    private WebDriver driver;
    private WebDriverWait wait;

    public FeedbackSettingsPageObject(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // LONG WAIT
        PageFactory.initElements(driver, this);
    }

    // =====================================================
    // SAVE ICON
    // =====================================================

    @FindBy(name = "SaveIconButton12")
    private WebElement saveIconButton;

    public void clickSaveIcon() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(saveIconButton)
        )).click();
    }

    // =====================================================
    // SHOW RECEIVED FEEDBACK – RADIO BUTTONS
    // =====================================================

    @FindBy(id = "ChoiceGroup1145-Yes")
    private WebElement showFeedbackYesRadio;

    @FindBy(id = "ChoiceGroup1145-No")
    private WebElement showFeedbackNoRadio;

    public void selectShowReceivedFeedbackYes() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(showFeedbackYesRadio)
        )).click();
    }

    public void selectShowReceivedFeedbackNo() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(showFeedbackNoRadio)
        )).click();
    }

    public boolean isShowReceivedFeedbackYesSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(showFeedbackYesRadio)
        )).isSelected();
    }

    public boolean isShowReceivedFeedbackNoSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(showFeedbackNoRadio)
        )).isSelected();
    }

    // =====================================================
    // ALLOW MAIL TO MANAGER – TOGGLE
    // =====================================================

    @FindBy(id = "Allow-Manager-MainSettings")
    private WebElement allowMailToManagerToggle;

    public void clickAllowMailToManagerToggle() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(allowMailToManagerToggle)
        )).click();
    }

    public boolean isAllowMailToManagerEnabled() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(allowMailToManagerToggle)
        )).getAttribute("aria-checked").equalsIgnoreCase("true");
    }

    // =====================================================
    // ALLOW ANONYMOUS FEEDBACK – TOGGLE
    // (Same ID reused in DOM → locator scoped by second occurrence)
    // =====================================================

    @FindBy(xpath = "(//button[@id='Allow-Manager-MainSettings'])[2]")
    private WebElement allowAnonymousFeedbackToggle;

    public void clickAllowAnonymousFeedbackToggle() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(allowAnonymousFeedbackToggle)
        )).click();
    }

    public boolean isAllowAnonymousFeedbackEnabled() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(allowAnonymousFeedbackToggle)
        )).getAttribute("aria-checked").equalsIgnoreCase("true");
    }
}
