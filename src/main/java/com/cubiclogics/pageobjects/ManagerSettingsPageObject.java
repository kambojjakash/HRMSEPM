package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ManagerSettingsPageObject {

    WebDriver driver;
    WebDriverWait wait;

    public ManagerSettingsPageObject(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // LONG wait
        PageFactory.initElements(driver, this);
    }

    /* ========================= SAVE ICON ========================= */

    @FindBy(id = "EPMMainSetting-icon99")
    private WebElement saveIconButton;

    /* ========================= TOGGLE ========================= */

    @FindBy(id = "EPMMainSetting-Toggle48")
    private WebElement additionalManagerVisibilityToggle;

    /* ========================= TOGGLE STATE TEXT ========================= */

    @FindBy(id = "EPMMainSetting-Toggle48-stateText")
    private WebElement additionalManagerVisibilityToggleStateText;

    /* ==============================================================
                            CLICK METHODS
       ============================================================== */

    // Click Save icon
    public void clickSaveIcon() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(saveIconButton)
        )).click();
    }

    // Click Additional Manager Visibility toggle
    public void clickAdditionalManagerVisibilityToggle() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(additionalManagerVisibilityToggle)
        )).click();
    }

    /* ==============================================================
                            GET METHODS
       ============================================================== */

    // Get toggle state text (On / Off)
    public String getAdditionalManagerVisibilityToggleState() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(additionalManagerVisibilityToggleStateText)
        ));
        return additionalManagerVisibilityToggleStateText.getText().trim();
    }

    // Check if toggle is enabled using aria-checked
    public boolean isAdditionalManagerVisibilityToggleEnabled() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(additionalManagerVisibilityToggle)
        ));
        return Boolean.parseBoolean(
                additionalManagerVisibilityToggle.getAttribute("aria-checked")
        );
    }
}
