package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SettingsPageObject {

    WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    public SettingsPageObject(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15), Duration.ofSeconds(20)); // Wait time can be adjusted
        this.actions = new Actions(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ---------- WebElements Using ID ----------------

    @FindBy(id = "EPMMainSetting-span25")
    private WebElement kraModuleSection;

    @FindBy(id = "kpiSettings")
    private WebElement kpiSettings;

    @FindBy(id = "selfReviewDelegation")
    private WebElement selfReviewDelegation;

    @FindBy(id = "managerOfManagers")
    private WebElement managerOfManagers;

    @FindBy(id = "columnSettings")
    private WebElement columnSettings;

    @FindBy(id = "EPMMainSetting-span37")
    private WebElement calculation;

    @FindBy(id = "feedbackSettings")
    private WebElement feedbackSettings;

    @FindBy(id = "oneToOneSettings")
    private WebElement oneToOneSettings;

    @FindBy(id = "performanceBonusSetting")
    private WebElement performanceBonusSetting;

    @FindBy(id = "pdfSettings")
    private WebElement pdfSettings;

    // ---------- Click Methods ------------------------

    public void clickKraModuleSection() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(kraModuleSection)));
        
        try 
        {
        	Thread.sleep(2000);
        }
        
        
        catch(Exception e)
        {}
        
        actions.moveToElement(kraModuleSection).click(kraModuleSection).build().perform();
    }

    public void clickKpiSettings() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(kpiSettings)
        )).click();
    }

    public void clickSelfReviewDelegation() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(selfReviewDelegation)
        )).click();
    }

    public void clickManagerOfManagers() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(managerOfManagers)
        )).click();
    }

    public void clickColumnSettings() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(columnSettings)
        )).click();
    }

    public void clickCalculation() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(calculation)
        )).click();
    }

    public void clickFeedbackSettings() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(feedbackSettings)
        )).click();
    }

    public void clickOneToOneSettings() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(oneToOneSettings)
        )).click();
    }

    public void clickPerformanceBonusSetting() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(performanceBonusSetting)
        )).click();
    }

    public void clickPdfSettings() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(pdfSettings)
        )).click();
    }

    @FindBy(id = "EPMMainSetting-span64")
    private WebElement notifications;

    @FindBy(id = "EPMMainSetting-span66")
    private WebElement welcomeNotification;

    @FindBy(xpath = "//div[@id='EPMMainSetting-div116']")
    private WebElement users;

    public void clickNotifications() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(notifications)
        )).click();
    }

    public void clickUsers() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(users)
        )).click();
    }

    public void clickWelcomeNotification() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(welcomeNotification)
        )).click();
    }

    // ===================== Features Section =====================

    // Ratings
    @FindBy(id = "EPMMainSetting-span48")
    private WebElement ratingsFeature;

    // 360 Feedback
    @FindBy(id = "EPMMainSetting-span50")
    private WebElement feedback360Feature;

    // Appraisal Cycle
    @FindBy(id = "EPMMainSetting-span54")
    private WebElement appraisalCycleFeature;

    // KPI Cycle
    @FindBy(id = "EPMMainSetting-span56")
    private WebElement kpiCycleFeature;

    // Modules
    @FindBy(id = "EPMMainSetting-span58")
    private WebElement modulesFeature;

    // Show Template
    @FindBy(id = "EPMMainSetting-span60")
    private WebElement showTemplateFeature;

    // Upload Instructions
    @FindBy(id = "EPMMainSetting-span61")
    private WebElement uploadInstructionsFeature;

    public void clickRatingsFeature() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(ratingsFeature)
        )).click();
    }

    public void click360FeedbackFeature() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(feedback360Feature)
        ));
        actions.moveToElement(feedback360Feature).click(feedback360Feature).build().perform();
    }

    public void clickAppraisalCycleFeature() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(appraisalCycleFeature)
        )).click();
    }

    public void clickKPICycleFeature() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(kpiCycleFeature)
        )).click();
    }

    public void clickModulesFeature() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(modulesFeature)
        )).click();
    }

    public void clickShowTemplateFeature() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(showTemplateFeature)
        )).click();
    }

    public void clickUploadInstructionsFeature() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(uploadInstructionsFeature)
        )).click();
    }

    @FindBy(xpath = "//div[@id='EPMMainSetting-div114']")
    private WebElement generalSettings;

    public void clickGeneralSettings() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.elementToBeClickable(generalSettings)
        ));
        actions.moveToElement(generalSettings).click().build().perform();
    }

}
