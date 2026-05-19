package com.cubiclogics.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class KRAModuleSectionPageObject {

    private WebDriver driver;
    private WebDriverWait wait;

    public KRAModuleSectionPageObject(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        PageFactory.initElements(driver, this);
    }

    // =========================
    // INPUT FIELDS
    // =========================

    @FindBy(id = "EPMMainSetting-Textfield10")
    private WebElement achievementsInput;

    @FindBy(id = "EPMMainSetting-Textfield11")
    private WebElement selfReflectionsInput;

    @FindBy(id = "EPMMainSetting-Textfield12")
    private WebElement employeeActionPlanInput;

    @FindBy(id = "EPMMainSetting-Textfield13")
    private WebElement summaryByEmployeeInput;

    @FindBy(id = "EPMMainSetting-Textfield14")
    private WebElement summaryByAppraiserInput;

    @FindBy(id = "EPMMainSetting-Textfield15")
    private WebElement agreedGoalsInput;

    @FindBy(id = "EPMMainSetting-Textfield16")
    private WebElement categoryInput;

    // =========================
    // TOGGLES
    // =========================

    @FindBy(id = "EPMMainSetting-Toggle22")
    private WebElement achievementsToggle;

    @FindBy(id = "EPMMainSetting-Toggle23")
    private WebElement selfReflectionsToggle;

    @FindBy(id = "EPMMainSetting-Toggle24")
    private WebElement employeeActionPlanToggle;

    @FindBy(id = "EPMMainSetting-Toggle25")
    private WebElement summaryByEmployeeToggle;

    @FindBy(id = "EPMMainSetting-Toggle26")
    private WebElement summaryByAppraiserToggle;

    @FindBy(id = "EPMMainSetting-Toggle27")
    private WebElement agreedGoalsToggle;

    @FindBy(id = "EPMMainSetting-Toggle28")
    private WebElement categoryToggle;

    @FindBy(id = "EPMMainSetting-Toggle29")
    private WebElement weightageToggle;

    @FindBy(id = "EPMMainSetting-Toggle30")
    private WebElement kraDescriptionToggle;

    @FindBy(id = "EPMMainSetting-Toggle31")
    private WebElement targetToggle;

    @FindBy(id = "EPMMainSetting-Toggle33")
    private WebElement achievedToggle;

    @FindBy(id = "EPMMainSetting-Toggle35")
    private WebElement mandatoryKRAToggle;

    @FindBy(id = "EPMMainSetting-Toggle36")
    private WebElement disableAttachmentToggle;

    // =========================
    // ENTER TEXT METHODS
    // =========================
    public boolean isTargetInputPresent(String path) {

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement el = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath(path))
            );

            return el != null;

        } catch (Exception e) {
            return false;
        }
    }
    public void enterAchievementsName(String value) {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.visibilityOf(achievementsInput)
        )).sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE), value);
    }

    public void enterSelfReflectionsName(String value) {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.visibilityOf(selfReflectionsInput)
        )).sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE), value);
    }

    public void enterEmployeeActionPlanName(String value) {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.visibilityOf(employeeActionPlanInput)
        )).sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE), value);
    }

    public void enterSummaryByEmployeeName(String value) {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.visibilityOf(summaryByEmployeeInput)
        )).sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE), value);
    }

    public void enterSummaryByAppraiserName(String value) {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.visibilityOf(summaryByAppraiserInput)
        )).sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE), value);
    }

    public void enterAgreedGoalsName(String value) {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.visibilityOf(agreedGoalsInput)
        )).sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE), value);
    }

    public void enterCategoryName(String value) {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.visibilityOf(categoryInput)
        )).sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE), value);
    }

    // =========================
    // GET VALUE METHODS
    // =========================

    public String getAchievementsName() {
        return wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.visibilityOf(achievementsInput)
        )).getAttribute("value");
    }

    public String getSelfReflectionsName() {
        return wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.visibilityOf(selfReflectionsInput)
        )).getAttribute("value");
    }

    public String getEmployeeActionPlanName() {
        return wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.visibilityOf(employeeActionPlanInput)
        )).getAttribute("value");
    }

    public String getSummaryByEmployeeName() {
        return wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.visibilityOf(summaryByEmployeeInput)
        )).getAttribute("value");
    }

    public String getSummaryByAppraiserName() {
        return wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.visibilityOf(summaryByAppraiserInput)
        )).getAttribute("value");
    }

    public String getAgreedGoalsName() {
        return wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.visibilityOf(agreedGoalsInput)
        )).getAttribute("value");
    }

    public String getCategoryName() {
        return wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.visibilityOf(categoryInput)
        )).getAttribute("value");
    }

    
    
    // =========================
    // TOGGLE CLICK METHODS
    // =========================

    
    public void toggleAchievements() {
        wait.until(
            ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(achievementsToggle)
            )
        ).click();
    }

    public void toggleSelfReflections() {
        wait.until(
            ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(selfReflectionsToggle)
            )
        ).click();
    }

    public void toggleEmployeeActionPlan() {
        wait.until(
            ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(employeeActionPlanToggle)
            )
        ).click();
    }

    public void toggleSummaryByEmployee() {
        wait.until(
            ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(summaryByEmployeeToggle)
            )
        ).click();
    }

    public void toggleSummaryByAppraiser() {
        wait.until(
            ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(summaryByAppraiserToggle)
            )
        ).click();
    }

    public void toggleAgreedGoals() {
        wait.until(
            ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(agreedGoalsToggle)
            )
        ).click();
    }

    public void toggleCategory() {
        wait.until(
            ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(categoryToggle)
            )
        ).click();
    }

    public void toggleWeightage() {
        wait.until(
            ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(weightageToggle)
            )
        ).click();
    }

    public void toggleKRADescription() {
        wait.until(
            ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(kraDescriptionToggle)
            )
        ).click();
    }

    public void toggleTarget() {
        wait.until(
            ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(targetToggle)
            )
        ).click();
    }

    public void toggleAchieved() {
        wait.until(
            ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(achievedToggle)
            )
        ).click();
    }

    public void toggleMandatoryKRA() {
        wait.until(
            ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(mandatoryKRAToggle)
            )
        ).click();
    }

    public void toggleDisableAttachment() {
        wait.until(
            ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(disableAttachmentToggle)
            )
        ).click();
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    // =========================
    // GET TOGGLE STATE METHODS
    // =========================

    
    public boolean isAchievementsEnabled() {
        return Boolean.parseBoolean(
            wait.until(
                ExpectedConditions.refreshed(
                    ExpectedConditions.visibilityOf(achievementsToggle)
                )
            ).getAttribute("aria-checked")
        );
    }

    public boolean isSelfReflectionsEnabled() {
        return Boolean.parseBoolean(
            wait.until(
                ExpectedConditions.refreshed(
                    ExpectedConditions.visibilityOf(selfReflectionsToggle)
                )
            ).getAttribute("aria-checked")
        );
    }

    public boolean isEmployeeActionPlanEnabled() {
        return Boolean.parseBoolean(
            wait.until(
                ExpectedConditions.refreshed(
                    ExpectedConditions.visibilityOf(employeeActionPlanToggle)
                )
            ).getAttribute("aria-checked")
        );
    }

    public boolean isSummaryByEmployeeEnabled() {
        return Boolean.parseBoolean(
            wait.until(
                ExpectedConditions.refreshed(
                    ExpectedConditions.visibilityOf(summaryByEmployeeToggle)
                )
            ).getAttribute("aria-checked")
        );
    }

    public boolean isSummaryByAppraiserEnabled() {
        return Boolean.parseBoolean(
            wait.until(
                ExpectedConditions.refreshed(
                    ExpectedConditions.visibilityOf(summaryByAppraiserToggle)
                )
            ).getAttribute("aria-checked")
        );
    }

    public boolean isAgreedGoalsEnabled() {
        return Boolean.parseBoolean(
            wait.until(
                ExpectedConditions.refreshed(
                    ExpectedConditions.visibilityOf(agreedGoalsToggle)
                )
            ).getAttribute("aria-checked")
        );
    }

    public boolean isCategoryEnabled() {
        return Boolean.parseBoolean(
            wait.until(
                ExpectedConditions.refreshed(
                    ExpectedConditions.visibilityOf(categoryToggle)
                )
            ).getAttribute("aria-checked")
        );
    }

    public boolean isWeightageEnabled() {
        return Boolean.parseBoolean(
            wait.until(
                ExpectedConditions.refreshed(
                    ExpectedConditions.visibilityOf(weightageToggle)
                )
            ).getAttribute("aria-checked")
        );
    }

    public boolean isKRADescriptionEnabled() {
        return Boolean.parseBoolean(
            wait.until(
                ExpectedConditions.refreshed(
                    ExpectedConditions.visibilityOf(kraDescriptionToggle)
                )
            ).getAttribute("aria-checked")
        );
    }

    public boolean isTargetEnabled() {
        return Boolean.parseBoolean(
            wait.until(
                ExpectedConditions.refreshed(
                    ExpectedConditions.visibilityOf(targetToggle)
                )
            ).getAttribute("aria-checked")
        );
    }

    public boolean isAchievedEnabled() {
        return Boolean.parseBoolean(
            wait.until(
                ExpectedConditions.refreshed(
                    ExpectedConditions.visibilityOf(achievedToggle)
                )
            ).getAttribute("aria-checked")
        );
    }

    public boolean isMandatoryKRAEnabled() {
        return Boolean.parseBoolean(
            wait.until(
                ExpectedConditions.refreshed(
                    ExpectedConditions.visibilityOf(mandatoryKRAToggle)
                )
            ).getAttribute("aria-checked")
        );
    }

    public boolean isDisableAttachmentEnabled() {
        return Boolean.parseBoolean(
            wait.until(
                ExpectedConditions.refreshed(
                    ExpectedConditions.visibilityOf(disableAttachmentToggle)
                )
            ).getAttribute("aria-checked")
        );
    }

    
    @FindBy(xpath = "//button[@id='EPMMainSetting-icon73']")
    private WebElement saveIcon;

    // =========================
    // ENTER TEXT METHODS
    // =========================

    public void clickSaveIcon() {
        wait.until(ExpectedConditions.refreshed(
            ExpectedConditions.visibilityOf(saveIcon)
        )).click();
    }


    
    
  
    
    
}
