package com.cubiclogics.pageobjects;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class User_SelfReviewPageObject {

	private WebDriver driver;
	private WebDriverWait wait;
	Actions actions;
	private JavascriptExecutor jsExecutor;

	public User_SelfReviewPageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		this.actions = new Actions(driver);
		jsExecutor = (JavascriptExecutor) driver;
		PageFactory.initElements(driver, this);
	}

	// ✅ Employee View dropdown clickable area
	@FindBy(xpath = "//div[@id='EPMEmployeeViewDiv292']//div[contains(@class,'select__value')]")
	private WebElement selectappraisalcycleDropdown;

	// ✅ Selected Employee View text
	@FindBy(xpath = "//div[@id='EPMEmployeeViewDiv292']//div[contains(@class,'select__single-value')]")
	private WebElement selectappraisalcycleDropdownText;

	// 🔹 Click Employee View dropdown using Actions + Explicit Wait
	public void clickSelectappraisalcycleDropdown() {

		By locator = By.xpath("//div[@id='EPMEmployeeViewDiv292']//div[contains(@class,'select__value')]");

		WebElement el = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(locator)));

		actions.moveToElement(el).click().perform();
	}

	@FindBy(xpath = "//div[@id='EPMEmployeeViewDiv292']//div[contains(@class,'select__value')]")
	private WebElement appraisalcycleDropdown;

	public void selectAppraisalDropdown(String value) {
		By locator = By.xpath("//div[@class='EPMpivotCustomBGcolor']//div[contains(@class,'value-container')]");

		WebElement el = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(locator)));

		actions.click(el).sendKeys(value).sendKeys("\n").build().perform();
	}

	// 🔹 Get selected Employee View text
	public String getSelectedEmployeeView() {

		wait.until(ExpectedConditions.visibilityOf(selectappraisalcycleDropdownText));
		return selectappraisalcycleDropdownText.getText();
	}

	//////////////////////////// pivots////////////////////////////////////////////////////////////////
	// Instructions button
	@FindBy(xpath = "//div[@id='KPAPivot']//button[contains(@id,'Pivot') and contains(@name,'Instructions')]")
	public WebElement instructionsButton;

	// KRA(s)-999 button
	@FindBy(xpath = "//div[@id='KPAPivot']//button[contains(@id,'Pivot') and contains(@name,'KRA')]")
	public WebElement kraButton;

	// Goals-999 button
	@FindBy(xpath = "//div[@id='KPAPivot']//button[contains(@id,'Pivot') and contains(@name,'Goal')]")
	public WebElement goalsButton;

	// Competency & Skills-999 button
	@FindBy(xpath = "//div[@id='KPAPivot']//button[contains(@id,'Pivot') and contains(@name,'Competency')]")
	public WebElement competencyButton;

	// Overall Rating button
	@FindBy(xpath = "//div[@id='KPAPivot']//button[contains(@id,'Pivot') and contains(@name,'Overall')]")
	private WebElement overallRatingButton;

	// Summary button
	@FindBy(xpath = "//div[@id='KPAPivot']//button[contains(@id,'Pivot') and contains(@name,'Summary')]")
	private WebElement summaryButton;

	public void clickInstructionsButton() {
		wait.until(ExpectedConditions.elementToBeClickable(instructionsButton));
		instructionsButton.click();
	}

	public void clickKRAButton() {
		wait.until(ExpectedConditions.elementToBeClickable(kraButton));

		actions.moveToElement(kraButton).click(kraButton).build().perform();
		// kraButton.click();
	}

	public void clickGoalsButton() {
		wait.until(ExpectedConditions.elementToBeClickable(goalsButton));
		actions.moveToElement(goalsButton).click(goalsButton).build().perform();
		// goalsButton.click();
	}

	public void clickCompetencyButton() {
		wait.until(ExpectedConditions.elementToBeClickable(competencyButton));
		actions.moveToElement(competencyButton).click(competencyButton).build().perform();
		// competencyButton.click();
	}

	public void clickOverallRatingButton() {
		wait.until(ExpectedConditions.elementToBeClickable(overallRatingButton));
		actions.moveToElement(overallRatingButton).click(overallRatingButton).build().perform();
		// overallRatingButton.click();
	}

	public void clickSummaryButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(summaryButton)));
		actions.moveToElement(summaryButton).click(summaryButton).build().perform();
		// summaryButton.click();
	}

	public String getInstructionsButtonName() {
		return instructionsButton.getAttribute("name");
	}

	public String getKRAButtonName() {
		return kraButton.getAttribute("name");
	}

	public String getGoalsButtonName() {
		return goalsButton.getAttribute("name");
	}

	public String getCompetencyButtonName() {
		return competencyButton.getAttribute("name");
	}

	public String getOverallRatingButtonName() {
		return overallRatingButton.getAttribute("name");
	}

	public String getSummaryButtonName() {
		return summaryButton.getAttribute("name");
	}

	///////////////////// Employee Info

	// Employee Name
	@FindBy(xpath = "//div[@id='EPMEmployeeViewDiv300']//label[contains(@class,'livePersonaName')]")
	private WebElement employeeNameText;

	// Designation / Role
	@FindBy(xpath = "//span[@id='EPMEmployeeView-span18']")
	private WebElement employeeDesignationText;

	// Reporting Manager
	@FindBy(xpath = "//div[@id='EPMEmployeeViewDiv302']")
	private WebElement reportingManagerText;

	// DOJ label (if needed as full text)
	@FindBy(xpath = "//i[@id='EPMEmployeeView-i3']")
	private WebElement dojText;

	// Status
	@FindBy(xpath = "//i[@id='EPMEmployeeView-i4']")
	private WebElement employeeStatusText;

	public String getEmployeeName() {
		wait.until(ExpectedConditions.visibilityOf(employeeNameText));
		return employeeNameText.getText().trim();
	}

	public String getEmployeeDesignation() {
		wait.until(ExpectedConditions.visibilityOf(employeeDesignationText));
		return employeeDesignationText.getText().trim();
	}

	public String getReportingManagerName() {
		wait.until(ExpectedConditions.visibilityOf(reportingManagerText));
		return reportingManagerText.getText().trim();
	}

	public String getDOJText() {
		wait.until(ExpectedConditions.visibilityOf(dojText));
		return dojText.getText().trim();
	}

	public String getEmployeeStatus() {
		wait.until(ExpectedConditions.visibilityOf(employeeStatusText));
		return employeeStatusText.getText().trim();
	}

	@FindBy(xpath = "//div[@id='EPMEmployeeViewDiv294']//label")
	private WebElement cycleEndDateText;

	public String getCycleEndDate() {
		wait.until(ExpectedConditions.visibilityOf(cycleEndDateText));
		String fullText = cycleEndDateText.getText().trim();
		return fullText.replaceAll(".*by\\s+", "").trim();
	}

	////////////////// Columns ///////////

	@FindBy(xpath = "//div[@id='EPMEmployeeViewDiv314']//span[contains(@id,'column1-name')]")
	private WebElement krasColumnHeaderText;

	public String getKrasColumnHeaderText() {
		wait.until(ExpectedConditions.visibilityOf(krasColumnHeaderText));
		return krasColumnHeaderText.getText().trim();
	}

	@FindBy(xpath = "//div[@id='EPMEmployeeViewDiv318']//span[contains(@id,'column1-name')]")
	private WebElement goalColumnHeaderText;

	public String getGoalColumnHeaderText() {
		wait.until(ExpectedConditions.visibilityOf(goalColumnHeaderText));
		return goalColumnHeaderText.getText().trim();
	}

	@FindBy(xpath = "//div[@id='EPMEmployeeViewDiv321']//span[contains(@id,'column1-name')]")
	private WebElement skillColumnHeaderText;

	public String getSkillColumnHeaderText() {
		wait.until(ExpectedConditions.visibilityOf(skillColumnHeaderText));
		return skillColumnHeaderText.getText().trim();
	}

	@FindBy(xpath = "//div[@data-item-key='Remarks']")
	public WebElement KRADescriptionColumn;

	@FindBy(xpath = "//div[@data-item-key='weightage']")
	public WebElement KRAWeightageColumn;

	@FindBy(xpath = "//div[@id='EPMEmployeeViewDiv318']//span[text()='Weightage']")
	public WebElement goalWeightageColumn;

	@FindBy(xpath = "//div[@id='EPMEmployeeViewDiv322']//span[contains(@aria-labelledby,'weightage-name')]")
	public WebElement SkillWeightageColumn;

	@FindBy(xpath = "//b[@id='EPMEmployeeView-b4']")
	public WebElement KRATotalWeightage;

	public String getKRATotalWeightage() {
		wait.until(ExpectedConditions.visibilityOf(KRATotalWeightage));
		return KRATotalWeightage.getText().trim();
	}

	@FindBy(xpath = "//button[@name='DownloadAttachmentButton2']")
	private List<WebElement> KRAattachmentButtons;

	public int getAttachmentButtonCount() {
		wait.until(ExpectedConditions.visibilityOfAllElements(KRAattachmentButtons));
		return KRAattachmentButtons.size();
	}

	@FindBy(xpath = "//button[@name='DownloadAttachmentButton6']")
	private List<WebElement> GoalsattachmentButtons;

	public int getGoalattachmentButtons() {
		wait.until(ExpectedConditions.visibilityOfAllElements(GoalsattachmentButtons));
		return GoalsattachmentButtons.size();
	}

	@FindBy(xpath = "//button[@name='DownloadAttachmentButton8']")
	private List<WebElement> skillAttachmentButtons;

	public int getSkillAttachmentButtons() {
		wait.until(ExpectedConditions.visibilityOfAllElements(skillAttachmentButtons));
		return skillAttachmentButtons.size();
	}

	@FindBy(xpath = "//button[@id='EPMEmployeeView-primarybutton1']")
	WebElement NextButton;

	public void clicNextButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(NextButton)));
		NextButton.click();
	}

	// FindBy annotations for each individual row's "Average Rating" cell
	@FindBy(xpath = "//div[@role='grid']//div[@data-item-index='0']//div[@aria-colindex='2']")
	private WebElement firstRowAverageRating;

	@FindBy(xpath = "//div[@role='grid']//div[@data-item-index='1']//div[@aria-colindex='2']")
	private WebElement secondRowAverageRating;

	@FindBy(xpath = "//div[@role='grid']//div[@data-item-index='2']//div[@aria-colindex='2']")
	private WebElement thirdRowAverageRating;

	@FindBy(xpath = "//div[@role='grid']//div[@data-item-index='3']//div[@aria-colindex='2']")
	private WebElement fourthRowAverageRating;

	// Method to get the "Average Rating" for the first row
	public void getFirstRowAverageRating() throws InterruptedException {

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(firstRowAverageRating)));
		System.out.println("First Row Average Rating: " + firstRowAverageRating.getText());
	}

	// Method to get the "Average Rating" for the second row
	public void getSecondRowAverageRating() throws InterruptedException {

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(secondRowAverageRating)));
		System.out.println("Second Row Average Rating: " + secondRowAverageRating.getText());
	}

	// Method to get the "Average Rating" for the third row
	public void getThirdRowAverageRating() throws InterruptedException {

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(thirdRowAverageRating)));
		System.out.println("Third Row Average Rating: " + thirdRowAverageRating.getText());
	}

	// Method to get the "Average Rating" for the fourth row
	public void getFourthRowAverageRating() throws InterruptedException {

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(fourthRowAverageRating)));
		System.out.println("Fourth Row Average Rating: " + fourthRowAverageRating.getText());
	}

	////////////// Top Ratings after submition///

	@FindBy(id = "EPMEmployeeView-text28")
	private WebElement topOverallRatingText;

	@FindBy(id = "EPMEmployeeView-text29")
	private WebElement topKraRatingText;

	@FindBy(id = "EPMEmployeeView-text30")
	private WebElement topGoalsRatingText;

	@FindBy(id = "EPMEmployeeView-text31")
	private WebElement topCompetencySkillsRatingText;

	@FindBy(id = "EPMEmployeeView-text32")
	private WebElement topReviewCompletionDateText;

	// ===============================
	// TOP VALUE GET METHODS (Return double without %)
	// ===============================

	// Method to get Overall Rating value as double
	public double topGetOverallRatingText() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(topOverallRatingText)));

		return Double.parseDouble(topOverallRatingText.getText().replace("%", "").trim());
	}

	// Method to get "KRA(s)-365" value as double
	public double topGetKraRatingText() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(topKraRatingText)));

		return Double.parseDouble(topKraRatingText.getText().replace("%", "").trim());
	}

	// Method to get "Goals-365" value as double
	public double topGetGoalsRatingText() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(topGoalsRatingText)));

		return Double.parseDouble(topGoalsRatingText.getText().replace("%", "").trim());
	}

	// Method to get "Competency & Skills-365" value as double
	public double topGetCompetencySkillsRatingText() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(topCompetencySkillsRatingText)));

		return Double.parseDouble(topCompetencySkillsRatingText.getText().replace("%", "").trim());
	}

	// Method to get "Review completion date" text with explicit wait
	public String topGetReviewCompletionDateText() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(topReviewCompletionDateText)));
		return topReviewCompletionDateText.getText();
	}

	////////// Summary/////////////////////////

	@FindBy(xpath = "//div[@id='EPMEmployeeViewDiv323']//button[contains(@id,'Pivot') and contains(@name,'Acheivement')]")
	public WebElement achievementsTab;

	@FindBy(xpath = "//div[@id='EPMEmployeeViewDiv323']//button[contains(@id,'Pivot') and contains(@name,'Self Refle')]")
	public WebElement selfReflectionsTab;

	@FindBy(xpath = "//div[@id='EPMEmployeeViewDiv323']//button[contains(@id,'Pivot') and contains(@name,'Action Plan')]")
	public WebElement employeeActionPlanTab;

	@FindBy(xpath = "//div[@id='EPMEmployeeViewDiv323']//button[contains(@id,'Pivot') and contains(@name,'Summary Employee')]")
	public WebElement summaryByEmployeeTab;

	public String getAchievementsTabName() {
		return achievementsTab.getAttribute("name");
	}

	public String getSelfReflectionsTabName() {
		return selfReflectionsTab.getAttribute("name");
	}

	public String getEmployeeActionPlanTabName() {
		return employeeActionPlanTab.getAttribute("name");
	}

	public String getSummaryByEmployeeTabName() {
		return summaryByEmployeeTab.getAttribute("name");
	}

	@FindBy(xpath = "//div[@id='EPMEmployeeView-reactquill1']//div[contains(@class,'ql-editor')]")
	public WebElement acheivementTextBox;

	@FindBy(xpath = "//div[@id='EPMEmployeeView-reactquill1']//div[contains(@class,'ql-editor')]//p")
	private WebElement getacheivementTextBox;

	public void enterAcheivementTextBox(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(acheivementTextBox)));
		acheivementTextBox.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		acheivementTextBox.sendKeys(text);
	}

	public String getAcheivementText() {

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(getacheivementTextBox)));
		return getacheivementTextBox.getText();
	}

	// ============================
	// SELF REFLECTION
	// ============================

	@FindBy(xpath = "//div[@id='EPMEmployeeView-reactquil3']//div[contains(@class,'ql-editor')]")
	public WebElement selfReflectionTextBox;

	@FindBy(xpath = "//div[@id='EPMEmployeeView-reactquil3']//div[contains(@class,'ql-editor')]//p")
	private WebElement getSelfReflectionTextBox;

	public void enterSelfReflectionText(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(selfReflectionTextBox)));
		selfReflectionTextBox.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		selfReflectionTextBox.sendKeys(text);
	}

	public String getSelfReflectionText() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(getSelfReflectionTextBox)));
		return getSelfReflectionTextBox.getText();
	}

	// ============================
	// ACTION PLAN
	// ============================

	@FindBy(xpath = "//div[@id='EPMEmployeeView-reactquill5']//div[contains(@class,'ql-editor')]")
	public WebElement actionPlanTextBox;

	@FindBy(xpath = "//div[@id='EPMEmployeeView-reactquill5']//div[contains(@class,'ql-editor')]//p")
	private WebElement getActionPlanTextBox;

	public void enterActionPlanText(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(actionPlanTextBox)));
		actionPlanTextBox.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		actionPlanTextBox.sendKeys(text);
	}

	public String getActionPlanText() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(getActionPlanTextBox)));
		return getActionPlanTextBox.getText();
	}

	// ============================
	// SUMMARY BY EMPLOYEE
	// ============================

	@FindBy(xpath = "//div[@id='EPMEmployeeView-reactquill7']//div[contains(@class,'ql-editor')]")
	public WebElement summaryByEmployeeTextBox;

	@FindBy(xpath = "//div[@id='EPMEmployeeView-reactquill7']//div[contains(@class,'ql-editor')]//p")
	private WebElement getSummaryByEmployeeTextBox;

	public void enterSummaryByEmployeeText(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(summaryByEmployeeTextBox)));
		summaryByEmployeeTextBox.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		summaryByEmployeeTextBox.sendKeys(text);
	}

	public String getSummaryByEmployeeText() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(getSummaryByEmployeeTextBox)));
		return getSummaryByEmployeeTextBox.getText();
	}

	@FindBy(xpath = "//label[@id='EPMEmployeeView-label3']")
	private WebElement achievementsLabel;

	public String getAchievementsLabelText() {
		wait.until(ExpectedConditions.visibilityOf(achievementsLabel));
		return achievementsLabel.getText();
	}

	@FindBy(xpath = "//div[@id='Self Reflections-365']//label")
	private WebElement selfReflectionsLabel;

	public String getSelfReflectionsLabelText() {
		wait.until(ExpectedConditions.visibilityOf(selfReflectionsLabel));
		return selfReflectionsLabel.getText();
	}

	@FindBy(xpath = "//div[@id=\"Employee's Action Plan-365\"]//label")
	private WebElement employeeActionPlanLabel;

	public String getEmployeeActionPlanLabelText() {
		wait.until(ExpectedConditions.visibilityOf(employeeActionPlanLabel));
		return employeeActionPlanLabel.getText();
	}

	@FindBy(xpath = "//div[@id='Summary by Employee-365']//label")
	private WebElement summaryByEmployeeLabel;

	public String getSummaryByEmployeeLabelText() {
		wait.until(ExpectedConditions.visibilityOf(summaryByEmployeeLabel));
		return summaryByEmployeeLabel.getText();
	}

	@FindBy(xpath = "//button[@id='Attachment-icon1']")
	private WebElement saveAttachmentButton;

	public void clickSaveAttachmentButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(saveAttachmentButton)));
		saveAttachmentButton.click();
	}

	@FindBy(xpath = "//input[@id='SignatureFeild']")
	private WebElement signTextBox;

	public void enterSignText(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(signTextBox)));
		signTextBox.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		signTextBox.sendKeys(text);
	}

	public String getSignText() {
	WebElement el=	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@id='EPM-user-sign-value']")));
		return el.getText();
	}

	@FindBy(xpath = "//div[@id='AcceptTerms']//input")
	private WebElement termsAndConditionsCheckbox;

	public void selectCheckbox() {
		if (!termsAndConditionsCheckbox.isSelected()) {
			// termsAndConditionsCheckbox.click();
			actions.moveToElement(termsAndConditionsCheckbox).click(termsAndConditionsCheckbox).build().perform();
			// Click to select the checkbox
		}
	}

	// Method to check if the checkbox is selected
	public boolean isCheckboxSelected() {
		return termsAndConditionsCheckbox.isSelected(); // Returns true if the checkbox is selected
	}

	@FindBy(xpath = "//input[@id='EPMEmployeeView-textField2']")
	private WebElement namePercompanyRecord;

	public String getNamePercompanyRecord() {
		wait.until(ExpectedConditions.visibilityOf(namePercompanyRecord));
		return namePercompanyRecord.getAttribute("value");
	}

	public void selectRatingOption(int ratingNumber, WebDriver driver2, WebElement element) {
		// XPath to find the option by its text content

		String xpath = "//button[contains(@id, 'RatingDropdown1-list') and @data-index='" + (ratingNumber - 1) + "']";

		WebElement ratingOption = driver2.findElement(By.xpath(xpath));

		try {

			ratingOption.click();
		}

		catch (Exception e) {

			actions.moveToElement(element).pause(Duration.ofSeconds(1)).click().build().perform();
			try {
				Thread.sleep(1000);
				ratingOption.click();
			} catch (Exception e2) {
			}

		}

	}

	public void selectGoalRatingOption(int ratingNumber, WebDriver driver2, WebElement element) {

		String xpath = "//button[contains(@id, 'RatingDropdown3-list') and @data-index='" + (ratingNumber - 1) + "']";

		WebElement ratingOption = driver2.findElement(By.xpath(xpath));
		try {

			ratingOption.click();
		}

		catch (Exception e) {

			actions.moveToElement(element).pause(Duration.ofSeconds(1)).click().build().perform();
			try {
				Thread.sleep(1000);
				ratingOption.click();
			} catch (Exception e2) {
			}

		}
	}

	public void selecCompetenctyRatingOption(int ratingNumber, WebDriver driver2, WebElement element) {

		String xpath = "//button[contains(@id, 'Dropdown') and @data-index='" + (ratingNumber - 1) + "']";

		WebElement ratingOption = driver2.findElement(By.xpath(xpath));
		try {

			ratingOption.click();
		}

		catch (Exception e) {

			actions.moveToElement(element).pause(Duration.ofSeconds(1)).click().build().perform();
			try {
				Thread.sleep(1000);
				ratingOption.click();
			} catch (Exception e2) {
			}

		}
	}

	// =========================
	// Save as Draft Button
	// =========================
	@FindBy(xpath = "//button[contains(@id,'DefaultButton') and contains(@name,'DefaultSaveButton')]")
	private WebElement saveAsDraftButton;

	public void clickSaveAsDraftButton() {
		wait.until(ExpectedConditions.elementToBeClickable(saveAsDraftButton));
		saveAsDraftButton.click();
	}

	// =========================
	// Submit & Sign Button
	// =========================
	@FindBy(xpath = "//button[@name='TargetElementButton']")
	private WebElement submitAndSignButton;

	public void clickSubmitAndSignButton() {
		wait.until(ExpectedConditions.elementToBeClickable(submitAndSignButton));
		submitAndSignButton.click();
	}

	// =========================
	// Request Employee to Resubmit Review Button
	// =========================
	@FindBy(xpath = "//button[contains(@id,'PrimaryButton3') and contains(@name,'SaveButton703')]")
	private WebElement requestResubmitButton;

	public void clickRequestResubmitButton() {
		wait.until(ExpectedConditions.elementToBeClickable(requestResubmitButton));
		requestResubmitButton.click();
	}

	@FindBy(id = "SignatureFeild")
	private WebElement signatureTextField;

	public void enterSignatureText(String text) {
		wait.until(ExpectedConditions.visibilityOf(signatureTextField));
		signatureTextField.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		signatureTextField.sendKeys(text);
	}

	public String getSignatureFieldValue() {
		wait.until(ExpectedConditions.visibilityOf(signatureTextField));
		return signatureTextField.getAttribute("value").trim();
	}

	// =========================
	// Manager Name (Read-only Text Field)
	// =========================
	@FindBy(id = "EpmManagerView-TextField29")
	private WebElement managerNameTextField;

	public String getManagerNameValue() {
		wait.until(ExpectedConditions.visibilityOf(managerNameTextField));
		return managerNameTextField.getAttribute("value").trim();
	}

	// =========================
	// Request Additional Reviewer(s) Button
	// =========================
	@FindBy(xpath = "//button[normalize-space()='Request Additional Reviewer(s)']")
	private WebElement requestAdditionalReviewerButton;

	public void clickRequestAdditionalReviewerButton() {
		wait.until(ExpectedConditions.elementToBeClickable(requestAdditionalReviewerButton));
		requestAdditionalReviewerButton.click();
	}

	/// Additional Manager

	// =========================
	// Name (React Select Input)
	// =========================
	@FindBy(id = "react-select-3-input")
	private WebElement nameDropdownInput;

	public void enterName(String name) {
		wait.until(ExpectedConditions.visibilityOf(nameDropdownInput));
		nameDropdownInput.sendKeys(name);
	}

	public String getSelectedNameValue() {
		wait.until(ExpectedConditions.visibilityOf(nameDropdownInput));
		return nameDropdownInput.getAttribute("value").trim();
	}

	// =========================
	// Weightage Input
	// =========================
	@FindBy(id = "EpmManagerView-TextField36")
	private WebElement weightageTextField;

	public void enterWeightage(String weightage) {
		wait.until(ExpectedConditions.visibilityOf(weightageTextField));
		weightageTextField.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		weightageTextField.sendKeys(weightage);
	}

	public String getWeightageValue() {
		wait.until(ExpectedConditions.visibilityOf(weightageTextField));
		return weightageTextField.getAttribute("value").trim();
	}

	// =========================
	// Manager Name (Persona Text)
	// =========================
	@FindBy(xpath = "//label[contains(@class,'mangerpersona')]//div[1]")
	private WebElement managerNameText;

	public String getManagerNameText() {
		wait.until(ExpectedConditions.visibilityOf(managerNameText));
		return managerNameText.getText().trim();
	}

	// =========================
	// Save Button
	// =========================
	@FindBy(id = "save")
	private WebElement saveButton;

	public void clickSaveButton() {
		wait.until(ExpectedConditions.elementToBeClickable(saveButton));
		saveButton.click();
	}

	// =========================
	// Save & Add More Button
	// =========================
	@FindBy(id = "saveAndAdd")
	private WebElement saveAndAddMoreButton;

	public void clickSaveAndAddMoreButton() {
		wait.until(ExpectedConditions.elementToBeClickable(saveAndAddMoreButton));
		saveAndAddMoreButton.click();
	}

	@FindBy(xpath = "//div[@data-item-key='weightage']//span[@role='button']")
	public WebElement weightageColumnHeaderButton;

	@FindBy(xpath = "//span[text()='KRA Description']")
	public WebElement kraDescriptionColumnHeader;

	@FindBy(xpath = "//span[contains(@id,'header') and contains(@id,'weightage')]")
	public WebElement kraweightageColumnHeader;

	@FindBy(xpath = "//span[@role='button' and contains(@id,'header') and contains(@id,'column2')]")
	public WebElement kraselfRatingColumnHeader;

	@FindBy(xpath = "//span[@role='button' and contains(@id,'header') and contains(@id,'column3')]")
	public WebElement goalachievedColumnHeader;

	@FindBy(xpath = "//span[@role='button' and contains(@id,'header') and contains(@id,'column4')]")
	public WebElement goalSelfRatingColumnHeader;

	@FindBy(xpath = "//span[@role='button' and contains(@id,'header') and contains(@id,'column4')]")
	public WebElement competencySelfRatingColumn4Header;

	@FindBy(xpath = "//span[@role='button' and contains(@id,'header') and contains(@id,'column3')]")
	public WebElement competencyachievedColumnHeader;

	@FindBy(xpath = "//span[@role='button' and contains(@id,'header') and contains(@id,'weightage')]")
	public WebElement competencyweightageColumnHeader;

	@FindBy(xpath = "//span[@role='button' and contains(@id,'header') and contains(@id,'Category')]")
	public WebElement competencycategoryColumnHeader;

	@FindBy(id = "EPMrequest-link2")
	private WebElement clickhereButton;

	public void clickclickhereButton() {
		wait.until(ExpectedConditions.elementToBeClickable(clickhereButton));
		clickhereButton.click();
	}

	// Locators for the dialog header elements
	private By dialogTitle = By.id("Dialog75-title"); // Dialog title
	private By topButton = By.className("topButton-400"); // Button inside the dialog header

	// Method to get the dialog title text
	public String getDialogTitle() {
		WebElement titleElement = driver.findElement(dialogTitle);
		wait.until(ExpectedConditions.visibilityOf(titleElement)); // Wait for the title to be visible
		String titleText = titleElement.getText(); // Get the title text

		return titleText; // Return the title text
	}

	// Method to click the top button inside the dialog header
	public void clickTopButton() {
		WebElement buttonElement = driver.findElement(topButton);
		wait.until(ExpectedConditions.elementToBeClickable(buttonElement)); // Wait for the button to be clickable
		buttonElement.click(); // Click the button
		System.out.println("Clicked the top button.");
	}

	// Using @FindBy for WebElement locators

	@FindBy(xpath = "//textarea[@id='EPMrequest-textfield1']") // Textarea for entering text
	private WebElement textArea;

	@FindBy(id = "EPMrequest-primarybutton2") // Submit button
	private WebElement submitButton;

	@FindBy(id = "EPMrequest-defaultbutton2") // Cancel button
	private WebElement cancelButton;

	// Method to enter text in the text area
	public void enterJusyification(String text) {
		wait.until(ExpectedConditions.visibilityOf(textArea)); // Wait for the text area to be visible
		textArea.clear(); // Clear any existing text
		textArea.sendKeys(text); // Enter the new text

	}

	// Method to click the submit button
	public void clickSubmitButton() {
		wait.until(ExpectedConditions.elementToBeClickable(submitButton)); // Wait for the button to be clickable
		submitButton.click(); // Click the submit button
		System.out.println("Clicked the submit button.");
	}

	// Method to click the cancel button
	public void clickCancelButton() {
		wait.until(ExpectedConditions.elementToBeClickable(cancelButton)); // Wait for the cancel button to be clickable
		cancelButton.click(); // Click the cancel button
		System.out.println("Clicked the cancel button.");
	}

	@FindBy(id = "EPMrequest-label2") // Cancel button
	private WebElement expiredmessage;

	public String getExpiredMessage() {

		wait.until(ExpectedConditions.visibilityOf(expiredmessage)); // Wait for the title to be visible
		return expiredmessage.getText();

	}

	@FindBy(id = "EPMrequest-label1") // Cancel button
	private WebElement requestedmessage;

	public String getRequestedmessage() {

		wait.until(ExpectedConditions.visibilityOf(requestedmessage)); // Wait for the title to be visible
		return requestedmessage.getText();

	}

	@FindBy(xpath = "//div[@id='EPMEmployeeViewDiv294']") // Cancel button
	public WebElement liveCycleMessageBar;

	@FindBy(xpath = "//div[@id='KPAPivot']//div[@role='tablist']") // Cancel button
	public WebElement selfReviewTabs;

	private By kraRating = By.xpath(
			"//div[contains(text(), 'KRA')]/ancestor::div[@role='row']//div[contains(@class, 'ms-DetailsRow-cell')][2]//div[@id='EPMEmployeeViewDiv152']");
	private By goalsRating = By.xpath(
			"//div[contains(text(), 'Goal')]/ancestor::div[@role='row']//div[contains(@class, 'ms-DetailsRow-cell')][2]//div[@id='EPMEmployeeViewDiv152']");
	private By competencyRating = By.xpath(
			"//div[contains(text(), 'Competency')]/ancestor::div[@role='row']//div[contains(@class, 'ms-DetailsRow-cell')][2]//div[@id='EPMEmployeeViewDiv152']");
	private By overallRating = By.xpath("//b[@id='EPMEmployeeView-b67']");

	// Constructor to initialize the driver

	// Method to get the rating for 'KRA(s)'
	public String getKraOverallRating() {
		WebElement kraRatingElement = driver.findElement(kraRating);
		return kraRatingElement.getText().trim();
	}

	// Method to get the rating for 'Goals'
	public String getGoalsOverallRating() {
		WebElement goalsRatingElement = driver.findElement(goalsRating);
		return goalsRatingElement.getText().trim();
	}

	// Method to get the rating for 'Competency & Skills'
	public String getCompetencyOverallRating() {
		WebElement competencyRatingElement = driver.findElement(competencyRating);
		return competencyRatingElement.getText().trim();
	}

	// Method to get the rating for 'Overall Rating'
	public String getOverallRating() {
		WebElement overallRatingElement = driver.findElement(overallRating);
		return overallRatingElement.getText().trim();
	}

	@FindBy(xpath = "//div[contains(text(), 'KRA')]/ancestor::div[@role='row']//div[contains(@class, 'ms-DetailsRow-cell')][2]//div[@id='EPMEmployeeViewDiv152']")
	public WebElement kraOverallRating;

	@FindBy(xpath = "//div[contains(text(), 'Goal')]/ancestor::div[@role='row']//div[contains(@class, 'ms-DetailsRow-cell')][2]//div[@id='EPMEmployeeViewDiv152']")
	public WebElement goalsOverallRating;

	@FindBy(xpath = "//div[contains(text(), 'Competency')]/ancestor::div[@role='row']//div[contains(@class, 'ms-DetailsRow-cell')][2]//div[@id='EPMEmployeeViewDiv152']")
	public WebElement competencyOverallRating;

	@FindBy(xpath = "//div[contains(text(), 'Overall Rating')]/ancestor::div[@role='row']//div[contains(@class, 'ms-DetailsRow-cell')][2]")
	public WebElement overallOverallRating;

	// Using @FindBy to locate elements by their ID
	@FindBy(xpath = "//span[@id='EPMEmployeeView-b9']")
	private WebElement goalTotalRating;

	@FindBy(id = "EPMEmployeeView-b13")
	private WebElement competecyTotalRating;

	@FindBy(id = "EPMEmployeeView-b4")
	private WebElement kraTotalRating;

	// Method to get the text of each element
	public String getgoalTotalRating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(goalTotalRating)));
		return goalTotalRating.getText(); // Retrieve text from element with ID 'EPMEmployeeView-b9'
	}

	public String getCompetecyTotalRating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(competecyTotalRating)));
		return competecyTotalRating.getText(); // Retrieve text from element with ID 'EPMEmployeeView-b13'
	}

	public String getkraTotalRating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(kraTotalRating)));
		return kraTotalRating.getText(); // Retrieve text from element with ID 'EPMEmployeeView-b4'
	}

	@FindBy(xpath = "//div[@id='TermsAndConditions']//span[@id='DisplayText-span2']")
	private WebElement termsConditionMoreLink;

	public void clickTermsConditionMoreLink() {
		wait.until(ExpectedConditions.elementToBeClickable(termsConditionMoreLink)); // Wait for the button to be
																						// clickable
		termsConditionMoreLink.click(); // Click the submit button
	}

	@FindBy(xpath = "//div[@id='TermsAndConditions']//p")
	private WebElement termsConditionText;

	public String getTermsConditionText() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(termsConditionText)));
		return termsConditionText.getText();
	}

	@FindBy(xpath = "//div[@id='EPMEmployeeViewDiv158']")
	public WebElement instructionView;

	@FindBy(xpath = "//div[@class='rpv-core__canvas-layer']")
	public WebElement instructionCenterView;

	// ======================= absolute Number =======================

	@FindBy(id = "EPMEmployeeView-b5")
	private WebElement absoluteNumberTotalKRARating;

	@FindBy(id = "EPMEmployeeView-b10")
	private WebElement absoluteNumberTotalGoalRating;

	@FindBy(id = "EPMEmployeeView-b14")
	private WebElement absoluteNumberTotalCompetencyRating;

	public String getAbsoluteNumberTotalKRARating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(absoluteNumberTotalKRARating)));

		return absoluteNumberTotalKRARating.getText().trim(); // Example: "16/20"
	}

	public String getAbsoluteNumberTotalGoalRating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(absoluteNumberTotalGoalRating)));

		return absoluteNumberTotalGoalRating.getText().trim(); // Example: "16/20"
	}

	public String getAbsoluteNumberTotalCompetencyRating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(absoluteNumberTotalCompetencyRating)));

		return absoluteNumberTotalCompetencyRating.getText().trim(); // Example: "6.00/20"
	}

	// ======================= Locators =======================

	private By absoluteNumberKraRating = By.xpath(
			"//div[contains(text(),'KRA')]/ancestor::div[@role='row']//div[contains(@class,'ms-DetailsRow-cell')][2]//div[@id='EPMEmployeeViewDiv156']");

	private By absoluteNumberGoalsRating = By.xpath(
			"//div[contains(text(),'Goal')]/ancestor::div[@role='row']//div[contains(@class,'ms-DetailsRow-cell')][2]//div[@id='EPMEmployeeViewDiv156']");

	private By absoluteNumberCompetencyRating = By.xpath(
			"//div[contains(text(),'Competency')]/ancestor::div[@role='row']//div[contains(@class,'ms-DetailsRow-cell')][2]//div[@id='EPMEmployeeViewDiv156']");

	private By absoluteNumberOverallRating = By.xpath("//b[@id='EPMEmployeeView-b1']");

	// ======================= Methods =======================

	public String getabsoluteNumberOverAllKraRating() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(absoluteNumberKraRating));
		return driver.findElement(absoluteNumberKraRating).getText().trim();
	}

	public String getabsoluteNumberOverAllGoalsRating() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(absoluteNumberGoalsRating));
		return driver.findElement(absoluteNumberGoalsRating).getText().trim();
	}

	public String getabsoluteNumberOverAllCompetencyRating() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(absoluteNumberCompetencyRating));
		return driver.findElement(absoluteNumberCompetencyRating).getText().trim();
	}

	public String getabsoluteNumberOverallRating() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(absoluteNumberOverallRating));
		return driver.findElement(absoluteNumberOverallRating).getText().trim();
	}

	
	// Method to get "Overall Rating" value as String
	public String absoluteNumberTopGetOverallRatingText() {
	    wait.until(ExpectedConditions.refreshed(
	            ExpectedConditions.visibilityOf(topOverallRatingText)));

	    return topOverallRatingText.getText().trim();
	}


	// Method to get "KRA(s)-365" value as String
	public String absoluteNumberTopGetKraRatingText() {
	    wait.until(ExpectedConditions.refreshed(
	            ExpectedConditions.visibilityOf(topKraRatingText)));

	    return topKraRatingText.getText().trim();
	}


	// Method to get "Goals-365" value as String
	public String absoluteNumberTopGetGoalsRatingText() {
	    wait.until(ExpectedConditions.refreshed(
	            ExpectedConditions.visibilityOf(topGoalsRatingText)));

	    return topGoalsRatingText.getText().trim();
	}


	// Method to get "Competency & Skills-365" value as String
	public String absoluteNumberTopGetCompetencySkillsRatingText() {
	    wait.until(ExpectedConditions.refreshed(
	            ExpectedConditions.visibilityOf(topCompetencySkillsRatingText)));

	    return topCompetencySkillsRatingText.getText().trim();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	// ======================= absolute Average =======================

	@FindBy(id = "EPMEmployeeView-b6")
	private WebElement absoluteAverageTotalKRARating;
	
	@FindBy(id = "EPMEmployeeView-b9")
	private WebElement absoluteAverageTotalGoalRating;

	@FindBy(id = "EPMEmployeeView-b15")
	private WebElement absoluteAverageTotalCompetencyRating;

	public double getAbsoluteAverageTotalKRARating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(absoluteAverageTotalKRARating)));

		return Double.parseDouble(absoluteAverageTotalKRARating.getText().trim());
	}

	public double getAbsoluteAverageTotalGoalRating() {

	    wait.until(ExpectedConditions.visibilityOf(absoluteAverageTotalGoalRating));

	    String value = absoluteAverageTotalGoalRating
	                        .getText()
	                        .replace("%", "")   // Safe even if % not present
	                        .trim();

	    return Double.parseDouble(value);
	}
	
	public double getAbsoluteAverageTotalCompetencyRating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(absoluteAverageTotalCompetencyRating)));

		return Double.parseDouble(absoluteAverageTotalCompetencyRating.getText().trim());
	}

	private By absoluteAverageKraRating = By.xpath(
			"//div[contains(text(),'KRA')]/ancestor::div[@role='row']//div[contains(@class,'ms-DetailsRow-cell')][2]//div[@id='EPMEmployeeViewDiv154']");

	private By absoluteAverageGoalsRating = By.xpath(
			"//div[contains(text(),'Goal')]/ancestor::div[@role='row']//div[contains(@class,'ms-DetailsRow-cell')][2]//div[@id='EPMEmployeeViewDiv154']");

	private By absoluteAverageCompetencyRating = By.xpath(
			"//div[contains(text(),'Competency')]/ancestor::div[@role='row']//div[contains(@class,'ms-DetailsRow-cell')][2]//div[@id='EPMEmployeeViewDiv154']");

	private By absoluteAverageOverallRating = By.xpath("//b[@id='EPMEmployeeView-b0']");

	public double getabsoluteAverageOverallKraRating() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(absoluteAverageKraRating));

		String value = driver.findElement(absoluteAverageKraRating).getText().replace("%", "").trim();

		return Double.parseDouble(value);
	}

	public double getabsoluteAverageOverallGoalsRating() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(absoluteAverageGoalsRating));

		String value = driver.findElement(absoluteAverageGoalsRating).getText().replace("%", "").trim();

		return Double.parseDouble(value);
	}

	public double getabsoluteAverageOverallCompetencyRating() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(absoluteAverageCompetencyRating));

		String value = driver.findElement(absoluteAverageCompetencyRating).getText().replace("%", "").trim();

		return Double.parseDouble(value);
	}

	public double getabsoluteAverageOverallRating() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(absoluteAverageOverallRating));

		String value = driver.findElement(absoluteAverageOverallRating).getText().replace("%", "").trim();

		return Double.parseDouble(value);
	}

}
