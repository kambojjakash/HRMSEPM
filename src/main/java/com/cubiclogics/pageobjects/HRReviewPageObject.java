package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HRReviewPageObject {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	Actions actions;

	public HRReviewPageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		js = (JavascriptExecutor) driver;
		actions = new Actions(driver);

		PageFactory.initElements(driver, this);
	}

	// ===========================
	// WebElements using static unique ID
	// ===========================

	@FindBy(id = "EpmHRExecutiveViewName")
	private WebElement nameFilter;

	@FindBy(id = "EpmHRExecutiveViewManager")
	private WebElement managerFilter;

	@FindBy(id = "EpmHRExecutiveViewAppraisal Cycle")
	private WebElement appraisalCycleFilter;

	@FindBy(id = "EpmHRExecutiveViewSelf Review Status")
	private WebElement selfReviewStatusFilter;

	@FindBy(id = "EpmHRExecutiveViewAppraiser's Review Status")
	private WebElement appraiserReviewStatusFilter;

	@FindBy(id = "EpmHRExecutiveViewAdditional Reviews")
	private WebElement additionalReviewsFilter;

	@FindBy(id = "EpmHRExecutiveViewReview Start Date")
	private WebElement reviewStartDateFilter;

	@FindBy(id = "EpmHRExecutiveViewCycle End Date")
	private WebElement cycleEndDateFilter;

	public By appraisalCycleDropdownIndicator = By.xpath(
			"(//div[@id='EpmHRExecutiveViewForSelect2']//div[contains(@class,'SelectAppraisalCycle__clear-indicator')])[1]");

	public void clickAppraisalCycleDropdown() {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(appraisalCycleDropdownIndicator));
	//	js.executeScript("arguments[0].click()", element);
		
		actions.moveToElement(element).click(element).build().perform();
	}

	// ===========================
	// Common Method to Clear & Enter Text
	// ===========================

	private void clearAndEnterText(WebElement element, String value) {
		wait.until(ExpectedConditions.visibilityOf(element));
		wait.until(ExpectedConditions.elementToBeClickable(element));

		element.click();
		element.sendKeys(Keys.CONTROL + "a"); // Select all
		element.sendKeys(Keys.DELETE); // Delete existing text
		element.sendKeys(value); // Enter new value
	}

	// ===========================
	// Action Methods
	// ===========================

	public void enterNameSearch(String name) {
		clearAndEnterText(nameFilter, name);
	}

	public void enterManagerSearch(String manager) {
		clearAndEnterText(managerFilter, manager);
	}

	public void enterAppraisalCycleSearch(String cycle) {
		clearAndEnterText(appraisalCycleFilter, cycle);
	}

	public void enterSelfReviewStatusSearch(String status) {
		clearAndEnterText(selfReviewStatusFilter, status);
	}

	public void enterAppraiserReviewStatusSearch(String status) {
		clearAndEnterText(appraiserReviewStatusFilter, status);
	}

	public void enterAdditionalReviewsSearch(String reviews) {
		clearAndEnterText(additionalReviewsFilter, reviews);
	}

	public void enterReviewStartDateSearch(String startDate) {
		clearAndEnterText(reviewStartDateFilter, startDate);
	}

	public void enterCycleEndDateSearch(String endDate) {
		clearAndEnterText(cycleEndDateFilter, endDate);
	}

	@FindBy(xpath = "//button[contains(@name,'KRA')]")
	public WebElement kraTab;

	@FindBy(xpath = "//button[contains(@name,'Goals')]")
	public WebElement goalsTab;

	@FindBy(xpath = "//button[contains(@name,'Competency')]")
	public WebElement competencyTab;

	@FindBy(xpath = "//button[contains(@name,'Overall Rating')]")
	private WebElement overallRatingTab;

	@FindBy(xpath = "//button[contains(@name,'Summary')]")
	private WebElement summaryTab;

	@FindBy(xpath = "//button[contains(text(),'View All Manager Review Status')]")
	private WebElement viewAllManagerReviewStatusButton;

	private String getElementText(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
		return element.getText().trim();
	}

	public String getKraTabText() {
		return getElementText(kraTab);
	}

	public String getGoalsTabText() {
		return getElementText(goalsTab);
	}

	public String getCompetencyTabText() {
		return getElementText(competencyTab);
	}

	public String getOverallRatingTabText() {
		return getElementText(overallRatingTab);
	}

	public String getSummaryTabText() {
		return getElementText(summaryTab);
	}

	public String getViewAllManagerReviewStatusText() {
		return getElementText(viewAllManagerReviewStatusButton);
	}

	private void clickElement(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
		element.click();
	}

	public void clickKraTab() {
		wait.until(ExpectedConditions.elementToBeClickable(kraTab));
		kraTab.click();
	}

	public void clickGoalsTab() {
		wait.until(ExpectedConditions.elementToBeClickable(goalsTab));
		goalsTab.click();
	}

	public void clickCompetencyTab() {
		wait.until(ExpectedConditions.elementToBeClickable(competencyTab));
		competencyTab.click();
	}

	public void clickOverallRatingTab() {
		wait.until(ExpectedConditions.elementToBeClickable(overallRatingTab));
		overallRatingTab.click();
	}

	public void clickSummaryTab() {
		wait.until(ExpectedConditions.elementToBeClickable(summaryTab));
		summaryTab.click();
	}

	public void clickViewAllManagerReviewStatus() {
		wait.until(ExpectedConditions.elementToBeClickable(viewAllManagerReviewStatusButton));
		viewAllManagerReviewStatusButton.click();
	}

	@FindBy(xpath = "//div[@id='EpmHRExecutiveViewForPagination1titleBasedKRAData']//span[contains(@id,'column1-name')]")
	private WebElement kraColumnHeader;

	@FindBy(xpath = "//div[@id='EpmHRExecutiveViewForPagination1titleBasedGoalData']//span[contains(@id,'column1-name')]")
	private WebElement goalsColumnHeader;

	@FindBy(xpath = "//div[@id='EpmHRExecutiveViewForPagination1viewliststyle']//span[contains(@id,'column1-name')]")
	private WebElement competencyColumnHeader;

	// ===============================
	// Get Text Methods (With Explicit Wait)
	// ===============================

	public String getKraColumnHeaderText() {
		wait.until(ExpectedConditions.visibilityOf(kraColumnHeader));
		return kraColumnHeader.getText().trim();
	}

	public String getGoalsColumnHeaderText() {
		wait.until(ExpectedConditions.visibilityOf(goalsColumnHeader));
		return goalsColumnHeader.getText().trim();
	}

	public String getCompetencyColumnHeaderText() {
		wait.until(ExpectedConditions.visibilityOf(competencyColumnHeader));
		return competencyColumnHeader.getText().trim();
	}

	// ==============================
	// PIVOTS (contains id Tab)
	// ==============================

	@FindBy(xpath = "//div[@id='EpmHRExecutiveSummryplan']//button[contains(@id,'Tab0')]")
	private WebElement achievementsPivot;

	@FindBy(xpath = "//div[@id='EpmHRExecutiveSummryplan']//button[contains(@id,'Tab1')]")
	private WebElement selfReflectionsPivot;

	@FindBy(xpath = "//div[@id='EpmHRExecutiveSummryplan']//button[contains(@id,'Tab2')]")
	private WebElement actionPlanPivot;

	@FindBy(xpath = "//div[@id='EpmHRExecutiveSummryplan']//button[contains(@id,'Tab3')]")
	private WebElement summaryByEmployeePivot;

	@FindBy(xpath = "//div[@id='EpmHRExecutiveSummryplan']//button[contains(@id,'Tab4')]")
	private WebElement summaryByAppraiserPivot;

	@FindBy(xpath = "//div[@id='EpmHRExecutiveSummryplan']//button[contains(@id,'Tab5')]")
	private WebElement agreedGoalsPivot;

	// ==============================
	// TEXTBOX TITLES (Top Div ID)
	// ==============================

	@FindBy(id = "HRExecutiveView-Label17")
	private WebElement achievementsTitle;

	@FindBy(id = "HRExecutiveView-Label18")
	private WebElement selfReflectionsTitle;

	@FindBy(id = "HRExecutiveView-Label19")
	private WebElement actionPlanTitle;

	@FindBy(id = "HRExecutiveView-Label20")
	private WebElement summaryByEmployeeTitle;

	@FindBy(id = "HRExecutiveView-Label22")
	private WebElement summaryByAppraiserTitle;

	@FindBy(id = "HRExecutiveView-Label21")
	private WebElement agreedUponGoalsTitle;

	// ==============================
	// TEXTBOX VALUES (Quill Editor)
	// ==============================

	@FindBy(xpath = "//div[@id='Achievements']//div[contains(@class,'ql-editor')]")
	public WebElement achievementsValue;

	@FindBy(xpath = "//div[@id='Self Reflections']//div[contains(@class,'ql-editor')]")
	public WebElement selfReflectionsValue;

	@FindBy(xpath = "//div[@id=\"Employee's Action Plan\"]//div[contains(@class,'ql-editor')]")
	public WebElement actionPlanValue;

	@FindBy(xpath = "//div[@id='Summary by Employee']//div[contains(@class,'ql-editor')]")
	public WebElement summaryByEmployeeValue;

	@FindBy(xpath = "//div[@id='Summary by Appraiser']//div[contains(@class,'ql-editor')]")
	public WebElement summaryByAppraiserValue;

	@FindBy(xpath = "//div[@id='Agreed Upon Goals']//div[contains(@class,'ql-editor')]")
	public WebElement agreedUponGoalsValue;

	// ==============================
	// BUTTONS
	// ==============================

	@FindBy(id = "HRExecutiveView-PrimaryButton24")
	public WebElement submitButton;

	@FindBy(id = "DefaultSaveButton2")
	public WebElement sendBackButton;

	// =====================================================
	// GET PIVOT TEXT METHODS
	// =====================================================

	public String getAchievementsPivotText() {
		return wait.until(ExpectedConditions.visibilityOf(achievementsPivot)).getText().trim();
	}

	public String getSelfReflectionsPivotText() {
		return wait.until(ExpectedConditions.visibilityOf(selfReflectionsPivot)).getText().trim();
	}

	public String getActionPlanPivotText() {
		return wait.until(ExpectedConditions.visibilityOf(actionPlanPivot)).getText().trim();
	}

	public String getSummaryByEmployeePivotText() {
		return wait.until(ExpectedConditions.visibilityOf(summaryByEmployeePivot)).getText().trim();
	}

	public String getSummaryByAppraiserPivotText() {
		return wait.until(ExpectedConditions.visibilityOf(summaryByAppraiserPivot)).getText().trim();
	}

	public String getAgreedGoalsPivotText() {
		return wait.until(ExpectedConditions.visibilityOf(agreedGoalsPivot)).getText().trim();
	}

	// =====================================================
	// GET TITLE METHODS
	// =====================================================

	public String getAchievementsTitle() {
		return wait.until(ExpectedConditions.visibilityOf(achievementsTitle)).getText().trim();
	}

	public String getSelfReflectionsTitle() {
		return wait.until(ExpectedConditions.visibilityOf(selfReflectionsTitle)).getText().trim();
	}

	public String getActionPlanTitle() {
		return wait.until(ExpectedConditions.visibilityOf(actionPlanTitle)).getText().trim();
	}

	public String getSummaryByEmployeeTitle() {
		return wait.until(ExpectedConditions.visibilityOf(summaryByEmployeeTitle)).getText().trim();
	}

	public String getSummaryByAppraiserTitle() {
		return wait.until(ExpectedConditions.visibilityOf(summaryByAppraiserTitle)).getText().trim();
	}

	public String getAgreedUponGoalsTitle() {
		wait.until(ExpectedConditions.visibilityOf(agreedUponGoalsTitle));
		return agreedUponGoalsTitle.getText().trim();
	}
	// =====================================================
	// GET TEXTBOX VALUE METHODS
	// =====================================================

	public String getAchievementsValue() {
		return wait.until(ExpectedConditions.visibilityOf(achievementsValue)).getText().trim();
	}

	public String getSelfReflectionsValue() {
		return wait.until(ExpectedConditions.visibilityOf(selfReflectionsValue)).getText().trim();
	}

	public String getActionPlanValue() {
		return wait.until(ExpectedConditions.visibilityOf(actionPlanValue)).getText().trim();
	}

	public String getSummaryByEmployeeValue() {
		return wait.until(ExpectedConditions.visibilityOf(summaryByEmployeeValue)).getText().trim();
	}

	public String getSummaryByAppraiserValue() {
		return wait.until(ExpectedConditions.visibilityOf(summaryByAppraiserValue)).getText().trim();
	}

	public String getAgreedUponGoalsValue() {
		wait.until(ExpectedConditions.visibilityOf(agreedUponGoalsValue));
		return agreedUponGoalsValue.getText().trim();
	}

	// =====================================================
	// CLICK METHODS
	// =====================================================

	public void clickSubmitButton() {
		wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
	}

	public void clickSendBackForRevisionButton() {
		wait.until(ExpectedConditions.elementToBeClickable(sendBackButton)).click();
	}

	// ======================================================
	// HR USER DETAILS SECTION (Using XPath - Exact ID)
	// ======================================================

	@FindBy(xpath = "//label[@id='HRExecutiveView-Label11']")
	private WebElement userName;

	@FindBy(xpath = "//span[@id='HRExecutiveView-span22']")
	private WebElement userDesignation;

	@FindBy(xpath = "//div[@id='EpmHRExecutiveViewForSelect69']")
	private WebElement userManager;

	@FindBy(xpath = "//i[@id='HRExecutiveView-i1']")
	private WebElement userDOJ;

	@FindBy(xpath = "//i[@id='HRExecutiveView-i2']")
	private WebElement userStatus;

	// ======================================================
	// GET USER DETAILS METHODS
	// ======================================================

	public String getUserName() {
		wait.until(ExpectedConditions.visibilityOf(userName));
		return userName.getText().trim();
	}

	public String getUserDesignation() {
		wait.until(ExpectedConditions.visibilityOf(userDesignation));
		return userDesignation.getText().trim();
	}

	public String getUserManager() {
		wait.until(ExpectedConditions.visibilityOf(userManager));
		return userManager.getText().trim();
	}

	public String getUserDOJ() {
		wait.until(ExpectedConditions.visibilityOf(userDOJ));
		return userDOJ.getText().trim();
	}

	public String getUserStatus() {
		wait.until(ExpectedConditions.visibilityOf(userStatus));
		return userStatus.getText().trim();
	}

	// ===============================
	// WEBELEMENTS
	// ===============================

	@FindBy(id = "HRExecutiveView-Label12")
	private WebElement overallRatingLabel;

	@FindBy(id = "HRExecutiveView-TextField7")
	private WebElement overallRatingValue;

	@FindBy(id = "HRExecutiveView-Label13")
	private WebElement kra365Label;

	@FindBy(id = "HRExecutiveView-TextField8")
	private WebElement kra365Value;

	@FindBy(id = "HRExecutiveView-Label14")
	private WebElement goals365Label;

	@FindBy(id = "HRExecutiveView-TextField9")
	private WebElement goals365Value;

	@FindBy(id = "HRExecutiveView-Label15")
	private WebElement competencyLabel;

	@FindBy(id = "HRExecutiveView-TextField10")
	private WebElement competencyValue;

	@FindBy(id = "HRExecutiveView-Label16")
	private WebElement reviewCompletionDateLabel;

	@FindBy(id = "HRExecutiveView-TextField11")
	private WebElement reviewCompletionDateValue;

	// ===============================
	// GET VALUE METHODS
	// ===============================

	public double getTopOverallRating() {
		return Double.parseDouble(overallRatingValue.getText().replace("%", "").trim());
	}

	public double getTopKRA365Rating() {
		return Double.parseDouble(kra365Value.getText().replace("%", "").trim());
	}

	public double getTopGoals365Rating() {
		return Double.parseDouble(goals365Value.getText().replace("%", "").trim());
	}

	public double getTopCompetencyAndSkills365Rating() {
		return Double.parseDouble(competencyValue.getText().replace("%", "").trim());
	}

	public String getTopReviewCompletionDate() {
		return reviewCompletionDateValue.getText().trim();
	}

	// ===============================
	// GET LABEL METHODS
	// ===============================

	public String getTopOverallRatingLabel() {
		return overallRatingLabel.getText().trim();
	}

	public String getTopKRA365Label() {
		return kra365Label.getText().trim();
	}

	public String getTopGoals365Label() {
		return goals365Label.getText().trim();
	}

	public String getTopCompetencyAndSkills365Label() {
		return competencyLabel.getText().trim();
	}

	public String getTopReviewCompletionDateLabel() {
		return reviewCompletionDateLabel.getText().trim();
	}

}