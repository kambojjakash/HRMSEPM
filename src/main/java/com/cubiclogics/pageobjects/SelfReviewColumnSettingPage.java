package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SelfReviewColumnSettingPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public SelfReviewColumnSettingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /* =========================
       BUTTON WEBELEMENTS
       ========================= */

    @FindBy(name = "saveIconButton")
    private WebElement saveButton;

    @FindBy(css = "button[aria-label='Close']")
    private WebElement closeButton;

    @FindBy(name = "KRA(s)")
    private WebElement kraTab;

    @FindBy(name = "Goals")
    private WebElement goalsTab;

    @FindBy(name = "Competency & Skills")
    private WebElement competencyTab;

    /* =========================
       CHECKBOX WEBELEMENTS
       ========================= */

    @FindBy(xpath = "//input[@name='columnName-column1']/ancestor::div[contains(@class,'ms-TextField')]//input[@type='checkbox']")
    private WebElement kraCheckbox;

    @FindBy(xpath = "//input[@name='columnName-Category']/ancestor::div[contains(@class,'ms-TextField')]//input[@type='checkbox']")
    private WebElement categoryCheckbox;

    @FindBy(xpath = "//input[@name='columnName-Remarks']/ancestor::div[contains(@class,'ms-TextField')]//input[@type='checkbox']")
    private WebElement kraDescriptionCheckbox;

    @FindBy(xpath = "//input[@name='columnName-weightage']/ancestor::div[contains(@class,'ms-TextField')]//input[@type='checkbox']")
    private WebElement weightageCheckbox;

    @FindBy(xpath = "//input[@name='columnName-column2']/ancestor::div[contains(@class,'ms-TextField')]//input[@type='checkbox']")
    private WebElement selfRatingCheckbox;

    @FindBy(xpath = "//input[@name='columnName-column3']/ancestor::div[contains(@class,'ms-TextField')]//input[@type='checkbox']")
    private WebElement remarksCheckbox;

    /* =========================
       BUTTON CLICK METHODS
       ========================= */

    public void clickSaveButton() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(saveButton))).click();
    }

    public void clickCloseButton() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(closeButton))).click();
    }

    public void clickKraTab() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(kraTab))).click();
    }

    public void clickGoalsTab() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(goalsTab))).click();
    }

    public void clickCompetencyTab() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(competencyTab))).click();
    }

    /* =========================
       CHECKBOX CLICK METHODS
       ========================= */

    public void selectKraCheckbox() {
        WebElement cb = wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(kraCheckbox)));
        if (!cb.isSelected()) {
            cb.click();
        }
    }

    public boolean isKraCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(kraCheckbox))).isSelected();
    }

    public void selectCategoryCheckbox() {
        WebElement cb = wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(categoryCheckbox)));
        if (!cb.isSelected()) {
            cb.click();
        }
    }

    public boolean isCategoryCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(categoryCheckbox))).isSelected();
    }

    public void selectRemarksCheckbox() {
        WebElement cb = wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(remarksCheckbox)));
        if (!cb.isSelected()) {
            cb.click();
        }
    }

    public boolean isRemarksCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(remarksCheckbox))).isSelected();
    }

    public void selectWeightageCheckbox() {
        WebElement cb = wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(weightageCheckbox)));
        if (!cb.isSelected()) {
            cb.click();
        }
    }

    public boolean isWeightageCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(weightageCheckbox))).isSelected();
    }

    public void selectSelfRatingCheckbox() {
        WebElement cb = wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(selfRatingCheckbox)));
        if (!cb.isSelected()) {
            cb.click();
        }
    }

    public boolean isSelfRatingCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(selfRatingCheckbox))).isSelected();
    }

//////// ---------- Goals ---------------- ////////////
    
    
 // Goals
    @FindBy(xpath = "//input[@name='columnName-column1']/ancestor::div[contains(@class,'ms-TextField')]//input[@type='checkbox']")
    private WebElement goalsCheckbox;

    // Category
    @FindBy(xpath = "//input[@name='columnName-column10']/ancestor::div[contains(@class,'ms-TextField')]//input[@type='checkbox']")
    private WebElement goalscategoryCheckbox;

    // Target Unit
    @FindBy(xpath = "//input[@name='columnName-column9']/ancestor::div[contains(@class,'ms-TextField')]//input[@type='checkbox']")
    private WebElement targetUnitCheckbox;

    // Weightage
    @FindBy(xpath = "//input[@name='columnName-column2']/ancestor::div[contains(@class,'ms-TextField')]//input[@type='checkbox']")
    private WebElement goalsweightageCheckbox;

    // Target
    @FindBy(xpath = "//input[@name='columnName-column3']/ancestor::div[contains(@class,'ms-TextField')]//input[@type='checkbox']")
    private WebElement targetCheckbox;

    // Achieved
    @FindBy(xpath = "//input[@name='columnName-column4']/ancestor::div[contains(@class,'ms-TextField')]//input[@type='checkbox']")
    private WebElement achievedCheckbox;

    // Self Rating
    @FindBy(xpath = "//input[@name='columnName-SelfRatingG']/ancestor::div[contains(@class,'ms-TextField')]//input[@type='checkbox']")
    private WebElement goalsselfRatingCheckbox;

    // Remarks
    @FindBy(xpath = "//input[@name='columnName-column6']/ancestor::div[contains(@class,'ms-TextField')]//input[@type='checkbox']")
    private WebElement goalsremarksCheckbox;

    

    /* ================= CLICK METHODS ================= */

    public void clickGoalsCheckbox() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(goalsCheckbox)
        )).click();
    }

    public void clickCategoryCheckbox() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(categoryCheckbox)
        )).click();
    }

    public void clickTargetUnitCheckbox() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(targetUnitCheckbox)
        )).click();
    }

    public void clickWeightageCheckbox() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(weightageCheckbox)
        )).click();
    }

    public void clickTargetCheckbox() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(targetCheckbox)
        )).click();
    }

    public void clickAchievedCheckbox() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(achievedCheckbox)
        )).click();
    }

    public void clickSelfRatingCheckbox() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(selfRatingCheckbox)
        )).click();
    }

    public void clickRemarksCheckbox() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(remarksCheckbox)
        )).click();
    }

    /* ================= GET / IS SELECTED METHODS ================= */

    public boolean isGoalsCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(goalsCheckbox)
        )).isSelected();
    }

    public boolean isGoalsCategoryCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(categoryCheckbox)
        )).isSelected();
    }

    public boolean isTargetUnitCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(targetUnitCheckbox)
        )).isSelected();
    }

    public boolean isGoalsWeightageCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(weightageCheckbox)
        )).isSelected();
    }

    public boolean isTargetCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(targetCheckbox)
        )).isSelected();
    }

    public boolean isAchievedCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(achievedCheckbox)
        )).isSelected();
    }

    public boolean isGoalsSelfRatingCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(selfRatingCheckbox)
        )).isSelected();
    }

    public boolean isGoalsRemarksCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(remarksCheckbox)
        )).isSelected();
    }
    
    
    
    ///////////////////// Skills ///////////////
    
    
    
    @FindBy(xpath = "//input[@value='Competency & Skills']/following-sibling::div//input[@type='checkbox']")
    private static WebElement competencySkillsCheckbox;

    @FindBy(xpath = "//input[@value='Category']/following-sibling::div//input[@type='checkbox']")
    private static WebElement skillcategoryCheckbox;

    @FindBy(xpath = "//input[@value='Target Unit']/following-sibling::div//input[@type='checkbox']")
    private static WebElement skilltargetUnitCheckbox;

    @FindBy(xpath = "//input[@value='Weightage']/following-sibling::div//input[@type='checkbox']")
    private static WebElement skillweightageCheckbox;

    @FindBy(xpath = "//input[@value='Target']/following-sibling::div//input[@type='checkbox']")
    private static WebElement skilltargetCheckbox;

    @FindBy(xpath = "//input[@value='Achieved']/following-sibling::div//input[@type='checkbox']")
    private static WebElement skillachievedCheckbox;

    @FindBy(xpath = "//input[@value='Self Rating']/following-sibling::div//input[@type='checkbox']")
    private static WebElement skillselfRatingCheckbox;

    @FindBy(xpath = "//input[@value='Remarks']/following-sibling::div//input[@type='checkbox']")
    private static WebElement skillremarksCheckbox;

    
    
    /* ================= CLICK METHODS ================= */

    public void clickCompetencyAndSkillsCheckbox() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(competencySkillsCheckbox)
        )).click();
    }

    public void clickSkillCategoryCheckbox() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(categoryCheckbox)
        )).click();
    }

    public void clickSkillTargetUnitCheckbox() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(targetUnitCheckbox)
        )).click();
    }

    public void clickSkillWeightageCheckbox() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(weightageCheckbox)
        )).click();
    }

    public void clickSkillTargetCheckbox() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(targetCheckbox)
        )).click();
    }

    public void clickSkillAchievedCheckbox() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(achievedCheckbox)
        )).click();
    }

    public void clickSkillSelfRatingCheckbox() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(selfRatingCheckbox)
        )).click();
    }

    public void clickSkillRemarksCheckbox() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(remarksCheckbox)
        )).click();
    }

    /* ================= IS SELECTED / GET METHODS ================= */

    public boolean isCompetencyAndSkillsCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(competencySkillsCheckbox)
        )).isSelected();
    }

    public boolean isSkillCategoryCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(categoryCheckbox)
        )).isSelected();
    }

    public boolean isSkillTargetUnitCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(targetUnitCheckbox)
        )).isSelected();
    }

    public boolean isSkillWeightageCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(weightageCheckbox)
        )).isSelected();
    }

    public boolean isSkillTargetCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(targetCheckbox)
        )).isSelected();
    }

    public boolean isSkillAchievedCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(achievedCheckbox)
        )).isSelected();
    }

    public boolean isSkillSelfRatingCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(selfRatingCheckbox)
        )).isSelected();
    }

    public boolean isSkillRemarksCheckboxSelected() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(remarksCheckbox)
        )).isSelected();
    }
    
    
    
}
