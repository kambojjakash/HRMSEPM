package com.cubiclogics.pageobjects;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class KPICycleReviewPageObject {

	private WebDriver driver;
	private WebDriverWait wait;

	// Constructor to initialize the WebDriver and WebDriverWait
	public KPICycleReviewPageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//label[@id='EPMKPI-label17']")
	public WebElement NoKPICycleMessage;

	// KRA Pivot Button
	@FindBy(xpath = "//button[contains(@data-content,'KRA')]")
	public WebElement kraPivot;

	// Goals Pivot Button
	@FindBy(xpath = "//button[contains(@name,'Goal')]")
	public WebElement goalsPivot;

	// Competency Pivot Button
	@FindBy(xpath = "//button[contains(@name,'Competency')]")
	public WebElement competencyPivot;

	// Locator for the KRA Pivot button
	private By kraPivotButton = By.xpath("//button[contains(@name,'KRA')]");

	// Locator for the Goals Pivot button
	private By goalsPivotButton = By.xpath("//button[contains(@name,'Goal')]");

	// Locator for the Competency Pivot button
	private By competencyPivotButton = By.xpath("//button[contains(@name,'Competency')]");;

	// Locator for the Summary Pivot button
	private By summaryPivotButton = By.xpath("//button[@name='Summary']");

	// Locator for the Add button
	private By addButton = By.id("EPMKPI-primarybutton4");

	// Locator for the "Next" button
	private By nextButton = By.id("EPMKPI-primarybutton3");

	// Locator for user details
	private By userName = By.id("EPMKPI-label20");
	private By userRole = By.xpath("//div[@id='EPMKPI-div190']/span");
	private By doj = By.xpath("//div[@id='EPMKPI-div192']/i");
	private By status = By.xpath("//div[@id='EPMKPI-div193']/i");

	// Method to click the KRA Pivot button
	public void clickKRAPivot() {
		WebElement kraButton = wait.until(ExpectedConditions.elementToBeClickable(kraPivotButton));
		kraButton.click();
	}

	// Method to click the Goals Pivot button
	public void clickGoalsPivot() {
		WebElement goalsButton = wait.until(ExpectedConditions.elementToBeClickable(goalsPivotButton));
		goalsButton.click();
	}

	// Method to click the Competency Pivot button
	public void clickCompetencyPivot() {
		WebElement competencyButton = wait.until(ExpectedConditions.elementToBeClickable(competencyPivotButton));
		competencyButton.click();
	}

	// Method to click the Summary Pivot button
	public void clickSummaryPivot() {
		WebElement summaryButton = wait.until(ExpectedConditions.elementToBeClickable(summaryPivotButton));
		summaryButton.click();
	}

	// Method to click the "Add" button
	public void clickAddButton() {
		WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(addButton));
		addBtn.click();
	}

	// Method to click the "Next" button
	public void clickNextButton() {
		WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(nextButton));
		nextBtn.click();
	}

	// Methods to get individual user details
	public String getUserName() {
		WebElement userNameElement = wait.until(ExpectedConditions.visibilityOfElementLocated(userName));
		return userNameElement.getText();
	}

	public String getUserRole() {
		WebElement userRoleElement = wait.until(ExpectedConditions.visibilityOfElementLocated(userRole));
		return userRoleElement.getText();
	}

	public String getDOJ() {
		WebElement dojElement = wait.until(ExpectedConditions.visibilityOfElementLocated(doj));
		return dojElement.getText();
	}

	public String getStatus() {
		WebElement statusElement = wait.until(ExpectedConditions.visibilityOfElementLocated(status));
		return statusElement.getText();
	}

	///// KRA ////////// =======

	// =========================
	// WebElements
	// =========================

	// Panel Header
	@FindBy(xpath = "//div[contains(@class,'ms-Panel-headerText') and text()='Add KRA']")
	private WebElement addKRAHeader;

	// Close Button
	@FindBy(xpath = "//button[@aria-label='Close']")
	private WebElement closeButton;

	// Category Dropdown Input (React Select)
	@FindBy(xpath = "//div[@id='EPMAddQuestionEmployeeDiv2']//input[contains(@id,'react-select') and contains(@id,'input')]")
	private WebElement categoryDropdownInput;

	// KRA Textarea
	@FindBy(id = "EPMAddQuestionEmployee-textfield1")
	private WebElement kraTextArea;

	// Weightage Input
	@FindBy(id = "EPMAddQuestionEmployee-textfield2")
	private WebElement weightageInput;

	// Save Button
	@FindBy(id = "save")
	private WebElement saveButton;

	// Save & Add More Button
	@FindBy(id = "saveAndAdd")
	private WebElement saveAndAddButton;

	// =========================
	// Action Methods
	// =========================

	public String getHeaderText() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(addKRAHeader)));
		return addKRAHeader.getText();
	}

	public void selectCategory(String categoryName) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(categoryDropdownInput)))
				.click();

		categoryDropdownInput.sendKeys(categoryName);
		categoryDropdownInput.sendKeys(Keys.ENTER);
	}

	public void enterKRA(String kraText) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(kraTextArea)));
		kraTextArea.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		kraTextArea.sendKeys(kraText);
	}

	public void enterWeightage(String weight) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(weightageInput)));
		weightageInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		weightageInput.sendKeys(weight);
	}

	public void clickSave() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveButton))).click();
	}

	public void clickSaveAndAddMore() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveAndAddButton))).click();
	}

	public void clickClose() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(closeButton))).click();
	}

	////////// =============== Goals =============== ////////////

	// Panel Header
	@FindBy(xpath = "//div[contains(@class,'ms-Panel-headerText') and text()='Add Goal']")
	private WebElement addGoalHeader;

	// Close Button
	@FindBy(xpath = "//button[@aria-label='Close']")
	private WebElement goalcloseButton;

	// Goal Textarea
	@FindBy(id = "EPMAddGoalEmployee-textfield1")
	private WebElement goalTextArea;

	// Target Input
	@FindBy(id = "EPMAddGoalEmployee-textfield2")
	private WebElement goaltargetInput;

	// Target Unit Radio Buttons
	@FindBy(xpath = "//*[contains(@id,'ChoiceGroup') and contains(@id,'AbsoluteNumber')]")
	private WebElement goalabsoluteNumberRadio;

	@FindBy(xpath = "//label[contains(@for,'ChoiceGroup') and contains(@for,'AveragePercentage')]")
	private WebElement goalaveragePercentageRadio;

	@FindBy(xpath = "//label[contains(@for,'ChoiceGroup') and contains(@for,'Text')]")
	private WebElement goaltextRadio;
	// Category React Dropdown
	@FindBy(xpath = "//div[@id='EPMAddGoalEmployeeDiv8']//input[contains(@id,'react-select') and contains(@id,'input')]")
	private WebElement goalcategoryDropdownInput;

	// Weightage Field
	@FindBy(id = "EPMAddGoalEmployee-textfield4")
	private WebElement goalweightageInput;

	// Save Button
	@FindBy(id = "save")
	private WebElement goalsaveButton;

	// Save & Add More Button
	@FindBy(id = "saveAndAdd")
	private WebElement goalsaveAndAddButton;

	// =========================
	// Action Methods
	// =========================

	public void enterGoal(String goalText) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(goalTextArea)));
		goalTextArea.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		goalTextArea.sendKeys(goalText);
	}

	public void goalselectAbsoluteNumber() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(goalabsoluteNumberRadio)))
				.click();
	}

	public void goalselectAveragePercentage() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(goalaveragePercentageRadio)))
				.click();
	}

	public void goalselectTextTarget() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(goaltextRadio))).click();
	}

	public void goalenterTarget(String targetValue) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(goaltargetInput)));
		goaltargetInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		goaltargetInput.sendKeys(targetValue);
	}

	public void goalselectCategory(String categoryName) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(goalcategoryDropdownInput)))
				.click();

		goalcategoryDropdownInput.sendKeys(categoryName);
		goalcategoryDropdownInput.sendKeys(Keys.ENTER);
	}

	public void goalenterWeightage(String weight) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(goalweightageInput)));
		weightageInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		weightageInput.sendKeys(weight);
	}

	public void goalclickSave() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(goalsaveButton))).click();
	}

	public void goalclickSaveAndAddMore() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(goalsaveAndAddButton))).click();
	}

	public void goalclickClose() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(goalcloseButton))).click();
	}

	////////////// Competency ///////////

	// =========================
	// WebElements
	// =========================

	// Competency & Skills Textarea
	@FindBy(id = "EPMAddObjectiveEmployee-textfield2")
	private WebElement competencyTextArea;

	// Target Radio Buttons
	@FindBy(xpath = "//label[contains(@for,'ChoiceGroup') and contains(@for,'AbsoluteNumber')]")
	private WebElement competencyAbsoluteNumberRadio;

	// Average Percentage
	@FindBy(xpath = "//label[contains(@for,'ChoiceGroup') and contains(@for,'AveragePercentage')]")
	private WebElement competencyAveragePercentageRadio;

	// Text
	@FindBy(xpath = "//label[contains(@for,'ChoiceGroup') and contains(@for,'Text')]")
	private WebElement competencyTextRadio;

	// Target Input
	@FindBy(id = "EPMAddObjectiveEmployee-textfield3")
	private WebElement CompetencytargetInput;

	// Category React Dropdown
	@FindBy(xpath = "//div[@id='EPMAddObjectiveEmployeeDiv8']//input[contains(@id,'react-select') and contains(@id,'input')]")
	private WebElement CompetencycategoryDropdownInput;

	// Weightage Input
	@FindBy(id = "EPMAddObjectiveEmployee-textfield1")
	private WebElement CompetencyweightageInput;

	// Save Button
	@FindBy(id = "save")
	private WebElement CompetencysaveButton;

	// Save & Add More Button
	@FindBy(id = "saveAndAdd")
	private WebElement CompetencysaveAndAddButton;

	// =========================
	// Action Methods
	// =========================

	public void enterCompetency(String competencyText) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(competencyTextArea)));
		competencyTextArea.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		competencyTextArea.sendKeys(competencyText);
	}

	public void CompetencyselectAbsoluteNumber() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(competencyAbsoluteNumberRadio)))
				.click();
	}

	public void CompetencyselectAveragePercentage() {
		wait.until(
				ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(competencyAveragePercentageRadio)))
				.click();
	}

	public void CompetencyselectTextTarget() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(competencyTextRadio))).click();
	}

	public void CompetencyenterTarget(String targetValue) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(CompetencytargetInput)));
		CompetencytargetInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		CompetencytargetInput.sendKeys(targetValue);
	}

	public void CompetencyselectCategory(String categoryName) {
		wait.until(
				ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(CompetencycategoryDropdownInput)))
				.click();

		CompetencycategoryDropdownInput.sendKeys(categoryName);
		CompetencycategoryDropdownInput.sendKeys(Keys.ENTER);
	}

	public void CompetencyenterWeightage(String weight) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(CompetencyweightageInput)));
		CompetencyweightageInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		CompetencyweightageInput.sendKeys(weight);
	}

	public void CompetencyclickSave() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(CompetencysaveButton))).click();
	}

	public void CompetencyclickSaveAndAddMore() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(CompetencysaveAndAddButton)))
				.click();
	}

	////////////////////// Summary /////////////////

	// ============================
	// PIVOT TABS
	// ============================

	@FindBy(xpath = "//button[contains(@name,'Achievements')")
	private WebElement achievementsTab;

	@FindBy(xpath = "//button[contains(@name,'Self Reflections')")
	private WebElement selfReflectionsTab;

	@FindBy(xpath = "//button[contains(@name,'Employee's Action Plan')")
	private WebElement actionPlanTab;

	@FindBy(xpath = "//button[@name='Summary by Employee']")
	private WebElement summaryTab;

	// ============================
	// LABELS
	// ============================

	@FindBy(id = "EPMKPI-label1")
	private WebElement achievementsLabel;

	@FindBy(id = "EPMKPI-label2")
	private WebElement selfReflectionLabel;

	@FindBy(id = "EPMKPI-label3")
	private WebElement actionPlanLabel;

	@FindBy(id = "EPMKPI-label5")
	private WebElement summaryLabel;

	// ============================
	// QUILL EDITORS
	// ============================

	// Achievements
	@FindBy(xpath = "//div[@id='Achievements']//div[contains(@class,'ql-editor')]")
	public WebElement achievementsTextBox;

	// Self Reflections
	@FindBy(xpath = "//div[@id='Self Reflections']//div[contains(@class,'ql-editor')]")
	public WebElement selfReflectionTextBox;

	// Employee Action Plan
	@FindBy(xpath = "//div[contains(@id,'Action Plan')]//div[contains(@class,'ql-editor')]")
	public WebElement actionPlanTextBox;

	// Summary by Employee
	@FindBy(xpath = "//div[@id='SummaryByEmployee']//div[contains(@class,'ql-editor')]")
	public WebElement summaryTextBox;

	@FindBy(xpath = "//div[@id='SummaryByAppraiser']//div[contains(@class,'ql-editor')]")
	public WebElement summaryByAppraiserTextBox;

	@FindBy(xpath = "//div[@id='Agreed Upon Goals']//div[contains(@class,'ql-editor')]")
	public WebElement agreedUponGoalsTextBox;

	// ============================
	// COMMON BUTTONS (Example)
	// ============================

	// ==========================================================
	// ================= ACTION METHODS =========================
	// ==========================================================

	// ===== Click Pivot =====

	public void clickAchievementsTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(achievementsTab))).click();
	}

	public void clickSelfReflectionsTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(selfReflectionsTab))).click();
	}

	public void clickActionPlanTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(actionPlanTab))).click();
	}

	public void clickSummaryTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(summaryTab))).click();
	}

	// ===== Get Pivot Text =====

	public String getAchievementsTabText() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(achievementsTab))).getText();
	}

	public String getSelfReflectionsTabText() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(selfReflectionsTab))).getText();
	}

	public String getActionPlanTabText() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(actionPlanTab))).getText();
	}

	public String getSummaryTabText() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(summaryTab))).getText();
	}

	// ===== Get Label Text =====

	public String getAchievementsLabelText() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(achievementsLabel))).getText();
	}

	public String getSelfReflectionLabelText() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(selfReflectionLabel))).getText();
	}

	public String getActionPlanLabelText() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(actionPlanLabel))).getText();
	}

	public String getSummaryLabelText() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(summaryLabel))).getText();
	}

	// ===== Enter Text Methods =====

	public void enterAchievements(String text) {
		WebElement element = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(achievementsTextBox)));
		element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		element.sendKeys(text);
	}

	public void enterSelfReflections(String text) {
		WebElement element = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(selfReflectionTextBox)));
		element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		element.sendKeys(text);
	}

	public void enterActionPlan(String text) {
		WebElement element = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(actionPlanTextBox)));
		element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		element.sendKeys(text);
	}

	public void enterSummary(String text) {
		WebElement element = wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(summaryTextBox)));
		element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		element.sendKeys(text);
	}

	public void enterSummaryByAppraiser(String text) {
		WebElement element = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(summaryByAppraiserTextBox)));
		element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		element.sendKeys(text);
	}

	public void enterAgreedGoals(String text) {
		WebElement element = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(agreedUponGoalsTextBox)));
		element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		element.sendKeys(text);
	}

	// ===== Get Text From Editors =====

	@FindBy(xpath = "//div[@id='Achievements']//div[contains(@class,'ql-editor')]")
	private WebElement getachievementsTextBox;

	// Self Reflections
	@FindBy(xpath = "//div[@id='Self Reflections']//div[contains(@class,'ql-editor')]")
	private WebElement getselfReflectionTextBox;

	// Employee Action Plan
	@FindBy(xpath = "//div[contains(@id,'Action Plan')]//div[contains(@class,'ql-editor')]")
	private WebElement getactionPlanTextBox;

	// Summary by Employee
	@FindBy(xpath = "//div[@id='SummaryByEmployee']//div[contains(@class,'ql-editor')]")
	private WebElement getsummaryTextBox;

	public String getAchievementsValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(getachievementsTextBox)))
				.getText();
	}

	public String getSelfReflectionValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(getselfReflectionTextBox)))
				.getText();
	}

	public String getActionPlanValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(getactionPlanTextBox)))
				.getText();
	}

	public String getSummaryValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(getsummaryTextBox))).getText();
	}

	public String getSummaryByAppraiserValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(summaryByAppraiserTextBox)))
				.getText();
	}

	public String getAgreedGoalsValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(agreedUponGoalsTextBox)))
				.getText();
	}

	@FindBy(xpath = "//button[@name='DefaultSaveButton1']")
	private WebElement saveasDraftButton;

	@FindBy(xpath = "//button[@name='PrimarySaveButton202']")
	private WebElement submitSignButton;

	// ============================
	// SIGN IN TEXTBOX (Example)
	// ============================

	@FindBy(xpath = "//input[@id='SignatureFeild']")
	private WebElement signInTextBox;

	@FindBy(xpath = "//input[@id='EPMKPI-TextField34']")
	private WebElement nameAsPerCompanyRecords;

	public String getnameAsPerCompanyRecordsSignInValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(nameAsPerCompanyRecords)))
				.getAttribute("value");
	}

	// ===== Sign In Textbox =====

	public void enterSignInText(String text) {
		WebElement element = wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(signInTextBox)));
		element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		element.sendKeys(text);
	}

	public String getSignInValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(signInTextBox)))
				.getAttribute("value");
	}

	// ===== Buttons =====

	public void clickSaveasDraftButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveasDraftButton))).click();
	}

	public void clickSubmitSignButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(submitSignButton))).click();
	}

	@FindBy(id = "TermsAndConditions")
	private WebElement termsAndConditionsSection;

	public List<String> getTermsAndConditionsList() {

		List<WebElement> paragraphs = termsAndConditionsSection.findElements(By.tagName("p"));

		List<String> textList = new ArrayList<>();

		for (WebElement element : paragraphs) {
			textList.add(element.getText().trim());
		}

		return textList;
	}

	@FindBy(xpath = "//div[@id='AcceptTerms']//div[contains(@class,'ms-Checkbox-checkbox')]")
	public WebElement termsCheckBox;

	public void clicktermsCheckBox() {

		if (!termsCheckBox.isSelected()) {
			wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(termsCheckBox))).click();
		}

	}

	////////// =======================//////////////===================////////////////////////============
	/// Manager View//////////////

	// KPI Tab
	private By kpiTab = By.xpath("//button[@role='tab' and @name='KPI']");

	// My Team Tab
	private By myTeamTab = By.xpath("//button[@name='My Team' and contains(@id,'Tab1')]");

	public void clickKPITab() {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(kpiTab));
		element.click();
	}

	public void clickMyTeamTab() {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(myTeamTab));
		element.click();
	}

	private By nameFilterTextBox = By.xpath("//input[@name='EPMDetailsListFilterTF']");

	public void enterNameSearch(String name) {

		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(nameFilterTextBox));

		element.click();
		element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		element.sendKeys(name);
	}

	private By myTeamAddButton = By.xpath("//button[@id='MYTeam-primarybutton5']");

	public void clickMyTeamAddButton() {
		WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(myTeamAddButton));
		addBtn.click();
	}

	private By weightageTextBoxes = By.xpath("//input[@name='weightage']");
	private By weightageGoalTextBoxes = By.xpath("//input[@name='weightageGoal']");

	public void enterWeightageForAll(int value) {

		List<WebElement> weightageList = wait
				.until(ExpectedConditions.presenceOfAllElementsLocatedBy(weightageTextBoxes));

		for (WebElement element : weightageList) {

			wait.until(ExpectedConditions.elementToBeClickable(element));

			element.click();
			element.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
			element.sendKeys(String.valueOf(value));
		}

	}

	public void enterGoalWeightageForAll(int value) {

		List<WebElement> weightageList = wait
				.until(ExpectedConditions.presenceOfAllElementsLocatedBy(weightageGoalTextBoxes));

		for (WebElement element : weightageList) {

			wait.until(ExpectedConditions.elementToBeClickable(element));

			element.click();
			element.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
			element.sendKeys(String.valueOf(value));
		}
	}

	@FindBy(xpath = "//div[@id='MYTeam-div143']//span[contains(@id,'header') and contains(@id,'name') and text()='Weightage']")
	public WebElement weigtageColumn;

	private By approveButton = By.id("MYTeam-primarybutton8");
	private By rejectButton = By.id("MYTeam-primarybutton9");

	public void clickApproveButton() {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(approveButton));
		element.click();
	}

	public void clickRejectButton() {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(rejectButton));
		element.click();
	}

	private By managerSignInTextBox = By.xpath("//input[@id='SignatureFeild']");

	private By managerameAsPerCompanyRecords = By.xpath("//input[@id='MYTeam-textifield15']");

	// ===== Get Manager Name =====

	public String getmanagerameAsPerCompanyRecords() {

		return wait
				.until(ExpectedConditions
						.refreshed(ExpectedConditions.visibilityOfElementLocated(managerameAsPerCompanyRecords)))
				.getAttribute("value");
	}

	// ===== Enter Sign In Text =====

	public void entermanagerSignInTextBox(String text) {

		WebElement element = wait.until(
				ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(managerSignInTextBox)));

		element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		element.sendKeys(text);
	}

	// ===== Get Sign In Value =====

	public String getManagerSignInTextBoxValue() {

		return wait
				.until(ExpectedConditions
						.refreshed(ExpectedConditions.visibilityOfElementLocated(managerSignInTextBox)))
				.getAttribute("value");
	}
}
