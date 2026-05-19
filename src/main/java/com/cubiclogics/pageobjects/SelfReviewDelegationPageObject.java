package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SelfReviewDelegationPageObject {

    private WebDriver driver;
    private WebDriverWait wait;

    public SelfReviewDelegationPageObject(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // LONG wait
        PageFactory.initElements(driver, this);
    }

    /* ========================= SAVE ICON ========================= */

    @FindBy(id = "EPMMainSetting-icon93")
    private WebElement saveIconButton;

    /* ========================= OPTIONAL SELF REVIEW TOGGLE ========================= */

    @FindBy(id = "EPMMainSetting-Toggle42")
    private WebElement optionalSelfReviewToggle;

    @FindBy(id = "EPMMainSetting-Toggle42-stateText")
    private WebElement optionalSelfReviewToggleStateText;

    /* ========================= ENABLE DELEGATION TOGGLE ========================= */

    @FindBy(id = "EPMMainSetting-Toggle45")
    private WebElement enableDelegationToggle;

    @FindBy(id = "EPMMainSetting-Toggle45-stateText")
    private WebElement enableDelegationToggleStateText;

    /* ============================================================
                            CLICK METHODS
       ============================================================ */

    // Click Save icon
    public void clickSaveIcon() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(saveIconButton)
        )).click();
    }

    // Click Optional Self Review toggle
    public void clickOptionalSelfReviewToggle() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(optionalSelfReviewToggle)
        )).click();
    }

    // Click Enable Delegation toggle
    public void clickEnableDelegationToggle() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(enableDelegationToggle)
        )).click();
    }

    /* ============================================================
                            GET METHODS
       ============================================================ */

    // Optional Self Review toggle text (On / Off)
    public String getOptionalSelfReviewToggleStateText() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(optionalSelfReviewToggleStateText)
        ));
        return optionalSelfReviewToggleStateText.getText().trim();
    }

    // Optional Self Review toggle state (true / false)
    public boolean isOptionalSelfReviewToggleEnabled() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(optionalSelfReviewToggle)
        ));
        return Boolean.parseBoolean(
                optionalSelfReviewToggle.getAttribute("aria-checked")
        );
    }

    // Enable Delegation toggle text (On / Off)
    public String getEnableDelegationToggleStateText() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(enableDelegationToggleStateText)
        ));
        return enableDelegationToggleStateText.getText().trim();
    }

    // Enable Delegation toggle state (true / false)
    public boolean isEnableDelegationToggleEnabled() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(enableDelegationToggle)
        ));
        return Boolean.parseBoolean(
                enableDelegationToggle.getAttribute("aria-checked")
        );
    }
}
