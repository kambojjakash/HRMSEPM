package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class KPISettingsPageObject {

    private WebDriver driver;
    private WebDriverWait wait;

    public KPISettingsPageObject(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // LONG wait
        PageFactory.initElements(driver, this);
    }

    /* ========================= SAVE ICON ========================= */

    @FindBy(id = "EPMMainSetting-icon88")
    private WebElement saveIconButton;

    /* ========================= RADIO BUTTONS ========================= */

    @FindBy(xpath = "//input[contains(@id,'ChoiceGroup') and contains(@id,'HR')]")
    private WebElement approverHRRadio;

    @FindBy(xpath = "//input[contains(@id,'ChoiceGroup') and contains(@id,'Manager')]")
    private WebElement approverManagerRadio;

    @FindBy(xpath = "//input[contains(@id,'ChoiceGroup') and contains(@id,'Both')]")
    private WebElement approverBothRadio;

    /* ========================= KPI TEXTBOX ========================= */

    @FindBy(id = "EPMMainSetting-Textfield17")
    private WebElement renameKPITextbox;

    /* ============================================================
                            CLICK METHODS
       ============================================================ */

    // Click Save icon
    public void clickSaveIcon() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(saveIconButton)
        )).click();
    }

    /* ============================================================
                        RADIO BUTTON METHODS
       ============================================================ */

    // Select HR approver
    public void selectHRApprover() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(approverHRRadio)
        )).click();
    }

    // Select Manager approver
    public void selectManagerApprover() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(approverManagerRadio)
        )).click();
    }

    // Select Both approver
    public void selectBothApprover() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(approverBothRadio)
        )).click();
    }

    // Is HR selected
    public boolean isHRApproverSelected() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(approverHRRadio)
        ));
        return approverHRRadio.isSelected();
    }

    // Is Manager selected
    public boolean isManagerApproverSelected() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(approverManagerRadio)
        ));
        return approverManagerRadio.isSelected();
    }

    // Is Both selected
    public boolean isBothApproverSelected() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(approverBothRadio)
        ));
        return approverBothRadio.isSelected();
    }

    /* ============================================================
                        TEXTBOX METHODS
       ============================================================ */

    // Enter KPI name
    public void enterKPIName(String kpiName) {
        WebElement textbox = wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(renameKPITextbox)
        ));
        textbox.clear();
        textbox.sendKeys(kpiName);
    }

    // Get KPI name text
    public String getKPIName() {
        WebElement textbox = wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(renameKPITextbox)
        ));
        return textbox.getAttribute("value");
    }
}
