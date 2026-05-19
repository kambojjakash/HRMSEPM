package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HierarchyReviewManagementPageObject {

    private WebDriver driver;
    private WebDriverWait wait;

    public HierarchyReviewManagementPageObject(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // LONG wait
        PageFactory.initElements(driver, this);
    }

    /* ========================= SAVE ICON ========================= */

    @FindBy(id = "EPMMainSetting-icon98")
    private WebElement saveIconButton;

    /* ========================= TOGGLE ========================= */

    @FindBy(id = "EPMMainSetting-Toggle46")
    private WebElement managerOfManagerEditToggle;

    /* ========================= TOGGLE STATE TEXT ========================= */

    @FindBy(id = "EPMMainSetting-Toggle46-stateText")
    private WebElement managerOfManagerEditToggleStateText;

    /* ============================================================
                            CLICK METHODS
       ============================================================ */

    // Click Save icon
    public void clickSaveIcon() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(saveIconButton)
        )).click();
    }

    // Click "Allow Manager of Manager(s) to edit manager's review" toggle
    public void clickManagerOfManagerEditToggle() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(managerOfManagerEditToggle)
        )).click();
    }

    /* ============================================================
                            GET METHODS
       ============================================================ */

    // Get toggle state text (On / Off)
    public String getManagerOfManagerEditToggleState() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(managerOfManagerEditToggleStateText)
        ));
        return managerOfManagerEditToggleStateText.getText().trim();
    }

    // Get toggle state using aria-checked attribute
    public boolean isManagerOfManagerEditToggleEnabled() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(managerOfManagerEditToggle)
        ));
        return Boolean.parseBoolean(
                managerOfManagerEditToggle.getAttribute("aria-checked")
        );
    }
}
