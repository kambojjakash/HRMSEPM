package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AppraiserReviewColumnSettingPageObject {

    WebDriver driver;
    WebDriverWait wait;

    public AppraiserReviewColumnSettingPageObject(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /* ================= CHECKBOXES ================= */
    // Using value of text field as stable unique identifier

    @FindBy(xpath = "//input[@value='Category']/following-sibling::div//input[@type='checkbox']")
    private WebElement categoryCheckbox;

    @FindBy(xpath = "//input[@value=\"KRA Description\"]/following-sibling::div//input[@type='checkbox']")
    private WebElement kraDescriptionCheckbox;

    @FindBy(xpath = "//input[@value='KRA(s)']/following-sibling::div//input[@type='checkbox']")
    private WebElement kraCheckbox;

    @FindBy(xpath = "//input[@value='Weightage']/following-sibling::div//input[@type='checkbox']")
    private WebElement weightageCheckbox;

    @FindBy(xpath = "//input[@value='Self Rating']/following-sibling::div//input[@type='checkbox']")
    private WebElement selfRatingCheckbox;

    @FindBy(xpath = "//input[@value='Remarks']/following-sibling::div//input[@type='checkbox']")
    private WebElement remarksCheckbox;

    @FindBy(xpath = "//input[@value=\"Appraiser's Rating\"]/following-sibling::div//input[@type='checkbox']")
    private WebElement appraiserRatingCheckbox;

    @FindBy(xpath = "//input[@value=\"Appraiser's Remarks\"]/following-sibling::div//input[@type='checkbox']")
    private WebElement appraiserRemarksCheckbox;

    /* ================= BUTTONS ================= */

    @FindBy(xpath = "//button[@title='save']")
    private WebElement saveButton;

    @FindBy(xpath = "//button[@title='Close']")
    private WebElement closeButton;

    /* ================= CHECKBOX CLICK METHODS ================= */

    public void clickCategoryCheckbox() {
        wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(categoryCheckbox))).click();
    }

    public void clickKraDescriptionCheckbox() {
        wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(kraDescriptionCheckbox))).click();
    }

    public void clickKraCheckbox() {
        wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(kraCheckbox))).click();
    }

    public void clickWeightageCheckbox() {
        wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(weightageCheckbox))).click();
    }

    public void clickSelfRatingCheckbox() {
        wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(selfRatingCheckbox))).click();
    }

    public void clickRemarksCheckbox() {
        wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(remarksCheckbox))).click();
    }

    public void clickAppraiserRatingCheckbox() {
        wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(appraiserRatingCheckbox))).click();
    }

    public void clickAppraiserRemarksCheckbox() {
        wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(appraiserRemarksCheckbox))).click();
    }

    /* ================= CHECKBOX GET METHODS ================= */

    public boolean isCategoryCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(categoryCheckbox))).isSelected();
    }

    public boolean isKraDescriptionCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(kraDescriptionCheckbox))).isSelected();
    }

    public boolean isKraCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(kraCheckbox))).isSelected();
    }

    public boolean isWeightageCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(weightageCheckbox))).isSelected();
    }

    public boolean isSelfRatingCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(selfRatingCheckbox))).isSelected();
    }

    public boolean isRemarksCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(remarksCheckbox))).isSelected();
    }

    public boolean isAppraiserRatingCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(appraiserRatingCheckbox))).isSelected();
    }

    public boolean isAppraiserRemarksCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(appraiserRemarksCheckbox))).isSelected();
    }

    /* ================= BUTTON CLICK METHODS ================= */

    public void clickSaveButton() {
        wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveButton))).click();
    }

    public void clickCloseButton() {
        wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(closeButton))).click();
    }
    
    
    //////////// Goals ///////////////////
    
    // ---------------- WebElements using top div + input[@name] ----------------
    @FindBy(xpath = "//div[@id='EPMDragableColumnsDiv2']//input[@name='Checkbox1']")
    private WebElement goalsInput;

    @FindBy(xpath = "//div[@id='EPMDragableColumnsDiv2']//input[@name='columnName-column10']")
    private WebElement categoryInput;

    @FindBy(xpath = "//div[@id='EPMDragableColumnsDiv2']//input[@name='columnName-column9']")
    private WebElement targetUnitInput;

    @FindBy(xpath = "//div[@id='EPMDragableColumnsDiv2']//input[@name='columnName-column2']")
    private WebElement weightageInput;

    @FindBy(xpath = "//div[@id='EPMDragableColumnsDiv2']//input[@name='columnName-column3']")
    private WebElement targetInput;

    @FindBy(xpath = "//div[@id='EPMDragableColumnsDiv2']//input[@name='columnName-column4']")
    private WebElement achievedInput;

    @FindBy(xpath = "//div[@id='EPMDragableColumnsDiv2']//input[@name='columnName-SelfRatingG']")
    private WebElement selfRatingInput;

    @FindBy(xpath = "//div[@id='EPMDragableColumnsDiv2']//input[@name='columnName-column6']")
    private WebElement remarksInput;

    @FindBy(xpath = "//div[@id='EPMDragableColumnsDiv2']//input[@name='columnName-ManagerGoalRating']")
    private WebElement appraisersRatingInput;

    @FindBy(xpath = "//div[@id='EPMDragableColumnsDiv2']//input[@name='columnName-column8']")
    private WebElement appraisersRemarksInput;

    // ---------------- Helper Methods ----------------
    private void clickCheckbox(WebElement inputElement) {
        WebElement checkbox = inputElement.findElement(By.xpath("./following-sibling::div//input[@type='checkbox']"));
        wait.until(ExpectedConditions.elementToBeClickable(checkbox));
        checkbox.click();
    }

    private boolean isCheckboxSelected(WebElement inputElement) {
        WebElement checkbox = inputElement.findElement(By.xpath("./following-sibling::div//input[@type='checkbox']"));
        wait.until(ExpectedConditions.visibilityOf(checkbox));
        return checkbox.isSelected();
    }

    private void refreshAndWait(WebElement inputElement) {
        driver.navigate().refresh();
        WebElement checkbox = inputElement.findElement(By.xpath("./following-sibling::div//input[@type='checkbox']"));
        wait.until(ExpectedConditions.visibilityOf(checkbox));
    }

    // ---------------- Public Methods ----------------
    public void clickGoalsCheckbox() { clickCheckbox(goalsInput); }
    public boolean isGoalsCheckboxSelected() { return isCheckboxSelected(goalsInput); }

    public void clickGoalsCategoryCheckbox() { clickCheckbox(categoryInput); }
    public boolean isGoalsCategoryCheckboxSelected() { return isCheckboxSelected(categoryInput); }

    public void clickTargetUnitCheckbox() { clickCheckbox(targetUnitInput); }
    public boolean isTargetUnitCheckboxSelected() { return isCheckboxSelected(targetUnitInput); }

    public void clickGoalsWeightageCheckbox() { clickCheckbox(weightageInput); }
    public boolean isGoalsWeightageCheckboxSelected() { return isCheckboxSelected(weightageInput); }

    public void clickTargetCheckbox() { clickCheckbox(targetInput); }
    public boolean isTargetCheckboxSelected() { return isCheckboxSelected(targetInput); }

    public void clickAchievedCheckbox() { clickCheckbox(achievedInput); }
    public boolean isAchievedCheckboxSelected() { return isCheckboxSelected(achievedInput); }

    public void clickGoalsSelfRatingCheckbox() { clickCheckbox(selfRatingInput); }
    public boolean isGoalsSelfRatingCheckboxSelected() { return isCheckboxSelected(selfRatingInput); }

    public void clickGoalsRemarksCheckbox() { clickCheckbox(remarksInput); }
    public boolean isGoalsRemarksCheckboxSelected() { return isCheckboxSelected(remarksInput); }

    public void clickAppraisersRatingCheckbox() { clickCheckbox(appraisersRatingInput); }
    public boolean isAppraisersRatingCheckboxSelected() { return isCheckboxSelected(appraisersRatingInput); }

    public void clickAppraisersRemarksCheckbox() { clickCheckbox(appraisersRemarksInput); }
    public boolean isAppraisersRemarksCheckboxSelected() { return isCheckboxSelected(appraisersRemarksInput); }

    // Example refresh method
    public void refreshAndWaitForGoalsCheckbox() { refreshAndWait(goalsInput); }
    
    
    /// Skills
    
    
    

}
    

