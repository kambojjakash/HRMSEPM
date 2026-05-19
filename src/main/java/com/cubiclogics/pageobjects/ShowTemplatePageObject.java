
package com.cubiclogics.pageobjects;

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
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // ===================== Header & Buttons =====================

    @FindBy(id = "Panel2496-headerText")
    private WebElement showTemplateHeader;

    @FindBy(xpath = "//button[@aria-label='Close']")
    private WebElement closeButton;

    @FindBy(xpath = "//button[@aria-label='save']")
    private WebElement saveButton;

    // ===================== Toggles =====================

    @FindBy(xpath = "//button[@id='EPMMainSetting-Toggle37']")
    private WebElement jobTitleToggle;

    @FindBy(xpath = "//button[@id='EPMMainSetting-Toggle38']")
    private WebElement companyToggle;

    @FindBy(xpath = "//button[@id='EPMMainSetting-Toggle39']")
    private WebElement departmentToggle;

    @FindBy(xpath = "//button[@id='EPMMainSetting-Toggle40']")
    private WebElement locationToggle;

    // ===================== Click Methods =====================

    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    public void clickClose() {
        wait.until(ExpectedConditions.elementToBeClickable(closeButton)).click();
    }

    public void toggleJobTitle() {
        wait.until(ExpectedConditions.elementToBeClickable(jobTitleToggle)).click();
    }

    public void toggleCompany() {
        wait.until(ExpectedConditions.elementToBeClickable(companyToggle)).click();
    }

    public void toggleDepartment() {
        wait.until(ExpectedConditions.elementToBeClickable(departmentToggle)).click();
    }

    public void toggleLocation() {
        wait.until(ExpectedConditions.elementToBeClickable(locationToggle)).click();
    }

    // ===================== Get Value / Get State Methods =====================

    public String getHeaderText() {
        return wait.until(ExpectedConditions.visibilityOf(showTemplateHeader))
                   .getText();
    }

    public boolean isJobTitleEnabled() {
        return wait.until(ExpectedConditions.visibilityOf(jobTitleToggle))
                   .getAttribute("aria-checked")
                   .equalsIgnoreCase("true");
    }

    public boolean isCompanyEnabled() {
        return wait.until(ExpectedConditions.visibilityOf(companyToggle))
                   .getAttribute("aria-checked")
                   .equalsIgnoreCase("true");
    }

    public boolean isDepartmentEnabled() {
        return wait.until(ExpectedConditions.visibilityOf(departmentToggle))
                   .getAttribute("aria-checked")
                   .equalsIgnoreCase("true");
    }

    public boolean isLocationEnabled() {
        return wait.until(ExpectedConditions.visibilityOf(locationToggle))
                   .getAttribute("aria-checked")
                   .equalsIgnoreCase("true");
    }
    
    
    
}
