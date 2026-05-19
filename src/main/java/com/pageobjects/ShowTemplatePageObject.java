package com.pageobjects;




import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ShowTemplatePageObject {

    private WebDriver driver;
    private WebDriverWait wait;

    public ShowTemplatePageObject(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    	this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    /* =========================================================
       WebElements – Static & Unique Locators
       ========================================================= */

    // Save Icon
    @FindBy(id = "EPMMainSetting-icon86")
    private WebElement saveIconButton;

    // Toggles
    @FindBy(id = "EPMMainSetting-Toggle37")
    private WebElement jobTitleToggle;

    @FindBy(id = "EPMMainSetting-Toggle38")
    private WebElement companyToggle;

    @FindBy(id = "EPMMainSetting-Toggle39")
    private WebElement departmentToggle;

    @FindBy(id = "EPMMainSetting-Toggle40")
    private WebElement locationToggle;

    /* =========================================================
       Click Methods (Toggles & Save)
       ========================================================= */

    public void clickSaveIcon() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(saveIconButton)));
        saveIconButton.click();
    }

    public void toggleJobTitle() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(jobTitleToggle)));
        jobTitleToggle.click();
    }

    public void toggleCompany() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(companyToggle)));
        companyToggle.click();
    }

    public void toggleDepartment() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(departmentToggle)));
        departmentToggle.click();
    }

    public void toggleLocation() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(locationToggle)));
        locationToggle.click();
    }

    /* =========================================================
       Get Toggle State Methods
       ========================================================= */

    public boolean isJobTitleToggleOn() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(jobTitleToggle)));
        return jobTitleToggle.getAttribute("aria-checked").equalsIgnoreCase("true");
    }

    public boolean isCompanyToggleOn() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(companyToggle)));
        return companyToggle.getAttribute("aria-checked").equalsIgnoreCase("true");
    }

    public boolean isDepartmentToggleOn() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(departmentToggle)));
        return departmentToggle.getAttribute("aria-checked").equalsIgnoreCase("true");
    }

    public boolean isLocationToggleOn() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(locationToggle)));
        return locationToggle.getAttribute("aria-checked").equalsIgnoreCase("true");
    }
}
