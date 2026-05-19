package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ModulesPageObject {

    private WebDriver driver;
    private WebDriverWait wait;

    public ModulesPageObject(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        PageFactory.initElements(driver, this);
    }

    // ===================== Header / Buttons =====================

    @FindBy(xpath = "//label[text()='Modules']")
    private WebElement modulesHeader;

    @FindBy(xpath = "//button[@aria-label='Close']")
    private WebElement closeButton;

    @FindBy(xpath = "//button[@id='EPMMainSettingsSaveButton']")
    private WebElement saveButton;

    // ===================== Text Fields =====================

    @FindBy(id = "EPMMainSettingsKRAInput")
    private WebElement kraNameInput;

    @FindBy(id = "moduleOnchangeGoalTextField")
    private WebElement goalsNameInput;

    @FindBy(id = "moduleOnchangeObjectiveTextField_Two")
    private WebElement competencySkillsInput;

    @FindBy(id = "moduleOnchangeFeedbackTextField_Two")
    private WebElement feedback360Input;

    // ===================== Toggles (XPath + button tag) =====================

    @FindBy(xpath = "//button[@id='KRA-MainSettings']")
    private WebElement kraToggle;

    @FindBy(xpath = "//button[@id='Goal-MainSettings']")
    private WebElement goalsToggle;

    @FindBy(xpath = "//button[@id='Objective-MainSettings']")
    private WebElement competencyToggle;

    @FindBy(xpath = "//button[@id='ThreeSixtyFeedback-MainSettings']")
    private WebElement feedback360Toggle;

    @FindBy(xpath = "//button[@id='EPMMainSetting-Toggle17']")
    private WebElement additionalReviewsToggle;

    @FindBy(xpath = "//button[@id='EPMMainSetting-Toggle18']")
    private WebElement pipToggle;

    @FindBy(xpath = "//button[@id='EPMMainSetting-Toggle19']")
    private WebElement praiseToggle;

    @FindBy(xpath = "//button[@id='EPMMainSetting-Toggle20']")
    private WebElement oneOnOneToggle;

    @FindBy(xpath = "//button[@id='EPMMainSetting-Toggle21']")
    private WebElement performanceBonusToggle;

    // ===================== Click Methods =====================

    public void clickSave() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(saveButton)
        )).click();
    }

    public void clickClose() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(closeButton)
        )).click();
    }

    public void toggleKRA() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(kraToggle)
        )).click();
    }

    public void toggleGoals() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(goalsToggle)
        )).click();
    }

    public void toggleCompetencySkills() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(competencyToggle)
        )).click();
    }

    public void toggle360Feedback() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(feedback360Toggle)
        )).click();
    }

    public void toggleAdditionalReviews() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(additionalReviewsToggle)
        )).click();
    }

    public void togglePIP() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(pipToggle)
        )).click();
    }

    public void togglePraise() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(praiseToggle)
        )).click();
    }

    public void toggleOneOnOne() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(oneOnOneToggle)
        )).click();
    }

    public void togglePerformanceBonus() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(performanceBonusToggle)
        )).click();
    }

    // ===================== Enter Methods =====================

    public void enterKRAName(String name) {
        WebElement el = wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(kraNameInput)
        ));
        el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE)); // Select and delete the existing text
        el.sendKeys(name); // Enter the new text
    }

    public void enterGoalsName(String name) {
        WebElement el = wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(goalsNameInput)
        ));
        el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE)); // Select and delete the existing text
        el.sendKeys(name); // Enter the new text
    }

    public void enterCompetencySkillsName(String name) {
        WebElement el = wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(competencySkillsInput)
        ));
        el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE)); // Select and delete the existing text
        el.sendKeys(name); // Enter the new text
    }

    public void enter360FeedbackName(String name) {
        WebElement el = wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(feedback360Input)
        ));
        el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE)); // Select and delete the existing text
        el.sendKeys(name); // Enter the new text
    }

    // ===================== Get Value / Get State Methods =====================

    public String getHeaderText() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(modulesHeader)
        )).getText();
    }

    public String getKRAName() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(kraNameInput)
        )).getAttribute("value");
    }

    public String getGoalsName() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(goalsNameInput)
        )).getAttribute("value");
    }

    public String getCompetencySkillsName() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(competencySkillsInput)
        )).getAttribute("value");
    }

    public String get360FeedbackName() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(feedback360Input)
        )).getAttribute("value");
    }

    public boolean isKRAToggleOn() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(kraToggle)
        )).getAttribute("aria-checked").equalsIgnoreCase("true");
    }

    public boolean isGoalsToggleOn() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(goalsToggle)
        )).getAttribute("aria-checked").equalsIgnoreCase("true");
    }

    public boolean isCompetencyToggleOn() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(competencyToggle)
        )).getAttribute("aria-checked").equalsIgnoreCase("true");
    }

    public boolean is360FeedbackToggleOn() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(feedback360Toggle)
        )).getAttribute("aria-checked").equalsIgnoreCase("true");
    }

    public boolean isAdditionalReviewsToggleOn() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(additionalReviewsToggle)
        )).getAttribute("aria-checked").equalsIgnoreCase("true");
    }

    public boolean isPIPToggleOn() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(pipToggle)
        )).getAttribute("aria-checked").equalsIgnoreCase("true");
    }

    public boolean isPraiseToggleOn() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(praiseToggle)
        )).getAttribute("aria-checked").equalsIgnoreCase("true");
    }

    public boolean isOneOnOneToggleOn() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(oneOnOneToggle)
        )).getAttribute("aria-checked").equalsIgnoreCase("true");
    }

    public boolean isPerformanceBonusToggleOn() {
        return wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(performanceBonusToggle)
        )).getAttribute("aria-checked").equalsIgnoreCase("true");
    }
}
