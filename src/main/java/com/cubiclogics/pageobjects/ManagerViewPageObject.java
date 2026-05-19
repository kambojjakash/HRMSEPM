package com.cubiclogics.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ManagerViewPageObject {

	WebDriver driver;
	WebDriverWait wait;
	Actions actions;

	public ManagerViewPageObject(WebDriver driver) {
		this.driver = driver;
		// Instantiate WebDriverWait in the constructor
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		actions = new Actions(driver);
		PageFactory.initElements(driver, this);

	}

	// Locating the Direct Reportee tab using XPath with contains
	@FindBy(xpath = "//*[contains(@id, 'Pivot') and contains(@id, 'Tab0')]")
	private WebElement directReporteesTab;

	// Locating the Indirect Reportee tab using XPath with contains
	@FindBy(xpath = "//*[contains(@id, 'Pivot') and contains(@id, 'Tab1')]")
	private WebElement indirectReporteesTab;

	@FindBy(id = "EpmManagerViewSrchIcon3")
	private WebElement searchButton;

	@FindBy(id = "EpmManagerViewRefreshIcon3")
	private WebElement refreshButton;

	@FindBy(id = "EpmManagerViewViewicn3")
	private WebElement compactViewButton;

	@FindBy(id = "EpmManagerViewTripleIcon3")
	private WebElement modifyColumnsButton;

	// Constructor to initialize the WebDriver and WebDriverWait

	// Method to click on Direct Reportee Tab
	public void clickDirectReporteesTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(directReporteesTab)));
		directReporteesTab.click();
	}

	// Method to click on Indirect Reportee Tab
	public void clickIndirectReporteesTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(indirectReporteesTab)));
		indirectReporteesTab.click();
	}

	// Method to click on Search Button
	public void clickSearchButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(searchButton)));
		searchButton.click();
	}

	// Method to click on Refresh Button
	public void clickRefreshButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(refreshButton)));
		refreshButton.click();
	}

	// Method to click on Compact View Button
	public void clickCompactViewButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(compactViewButton)));
		compactViewButton.click();
	}

	// Method to click on Modify Columns Button
	public void clickModifyColumnsButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(modifyColumnsButton)));
		modifyColumnsButton.click();
	}

	/////////////// Search Columns//////////////////

	@FindBy(xpath = "//input[@id= 'name']")
	private WebElement nameSearchBox;

	@FindBy(xpath = "//input[contains(@id, 'EPMDetailsListDepartments')]")
	private WebElement departmentsSearchBox;

	@FindBy(xpath = "//input[contains(@id, 'EPMDetailsListAppraisal Cycle')]")
	private WebElement appraisalCycleSearchBox;

	@FindBy(xpath = "//input[contains(@id, 'EPMDetailsListSelf Review Status')]")
	private WebElement selfReviewStatusSearchBox;

	@FindBy(xpath = "//input[contains(@id, 'EPMDetailsListAppraiser\\'s Review Status')]")
	private WebElement appraisersReviewStatusSearchBox;

	@FindBy(xpath = "//input[contains(@id, 'EPMDetailsListAdditional Reviews')]")
	private WebElement additionalReviewsSearchBox;

	@FindBy(xpath = "//input[contains(@id, 'EPMDetailsListAction')]")
	private WebElement actionSearchBox;

	public void enterTextInNameSearchBox(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(nameSearchBox)));
		nameSearchBox.sendKeys(text);
	}

	public void enterTextInDepartmentsSearchBox(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(departmentsSearchBox)));
		departmentsSearchBox.sendKeys(text);
	}

	public void enterTextInAppraisalCycleSearchBox(String text) {
		// Define the locator for the Appraisal Cycle search box
		By locator = By.xpath("//input[@id='review_cycle']");

		// Wait until the element is visible and refreshed
		WebElement searchBox = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(locator)));

		// Re-locate the element to ensure it's not stale before interacting with it
		searchBox = wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(locator)));

		// Perform the action to click and enter text
		actions.moveToElement(searchBox).click().sendKeys(text).build().perform();
	}

	public void enterTextInSelfReviewStatusSearchBox(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(selfReviewStatusSearchBox)));
		selfReviewStatusSearchBox.sendKeys(text);
	}

	public void enterTextInAppraisersReviewStatusSearchBox(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(appraisersReviewStatusSearchBox)));
		appraisersReviewStatusSearchBox.sendKeys(text);
	}

	public void enterTextInAdditionalReviewsSearchBox(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(additionalReviewsSearchBox)));
		additionalReviewsSearchBox.sendKeys(text);
	}

	public void enterTextInActionSearchBox(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(actionSearchBox)));
		actionSearchBox.sendKeys(text);
	}

	@FindBy(xpath = "//div[@id='EPMManagerViewDiv213']//label[contains(@class,'livePersonaName')]")
	private WebElement employeeNameText;

	public String getEmployeeName() {
		wait.until(ExpectedConditions.visibilityOf(employeeNameText));
		return employeeNameText.getText().trim();
	}

	@FindBy(xpath = "//div[@id='EPMManagerViewDiv213']//span[contains(@class,'truncate-text')]")
	private WebElement employeeDesignationText;

	public String getEmployeeDesignation() {
		wait.until(ExpectedConditions.visibilityOf(employeeDesignationText));
		return employeeDesignationText.getText().trim();
	}

	@FindBy(xpath = "//div[@id='EPMManagerViewDiv214']/div[1]")
	private WebElement reportingManagerNameText;

	public String getReportingManagerName() {
		wait.until(ExpectedConditions.visibilityOf(reportingManagerNameText));
		return reportingManagerNameText.getText().trim();
	}

	@FindBy(xpath = "//div[@id='EPMManagerViewDiv216']//i")
	private WebElement employeeDOJText;

	public String getEmployeeDOJ() {
		wait.until(ExpectedConditions.visibilityOf(employeeDOJText));
		return employeeDOJText.getText().replace("DOJ:", "").trim();
	}

	//// Top Buttons or pivots

	// =========================
	// KRA Pivot Button
	// =========================
	@FindBy(xpath = "//button[contains(@id,'Pivot') and contains(@name,'KRA')]")
	public WebElement kraButton;

	public void clickKRAButton() {
		wait.until(ExpectedConditions.elementToBeClickable(kraButton));
		actions.moveToElement(kraButton).click(kraButton).build().perform();

	}

	public String getKRAButtonName() {
		return kraButton.getAttribute("name");
	}

	// =========================
	// Goals Pivot Button
	// =========================
	@FindBy(xpath = "//button[contains(@id,'Pivot') and contains(@name,'Goals')]")
	public WebElement goalsButton;

	public void clickGoalsButton() {
		wait.until(ExpectedConditions.elementToBeClickable(goalsButton));

		actions.moveToElement(goalsButton).click(goalsButton).build().perform();
		// goalsButton.click();
	}

	public String getGoalsButtonName() {
		return goalsButton.getAttribute("name");
	}

	// =========================
	// Competency & Skills Pivot Button
	// =========================
	@FindBy(xpath = "//button[contains(@id,'Pivot') and contains(@name,'Competency')]")
	public WebElement competencyButton;

	public void clickCompetencyButton() {
		wait.until(ExpectedConditions.elementToBeClickable(competencyButton));
		actions.moveToElement(competencyButton).click(competencyButton).build().perform();

	}

	public String getCompetencyButtonName() {
		return competencyButton.getAttribute("name");
	}

	// =========================
	// Overall Rating Pivot Button
	// =========================
	@FindBy(xpath = "//button[contains(@id,'Pivot') and contains(@name,'Overall')]")
	private WebElement overallRatingButton;

	public void clickOverallRatingButton() {
		wait.until(ExpectedConditions.elementToBeClickable(overallRatingButton));
		overallRatingButton.click();
	}

	// =========================
	// Summary Pivot Button
	// =========================
	@FindBy(xpath = "//button[contains(@id,'Pivot') and contains(@name,'Summary')]")
	private WebElement summaryButton;

	public void clickSummaryButton() {
		wait.until(ExpectedConditions.elementToBeClickable(summaryButton));
		actions.moveToElement(summaryButton).click(summaryButton).build().perform();
	}

	// =========================
	// Achievements Pivot Button
	// =========================
	@FindBy(xpath = "//button[contains(@id,'Pivot') and contains(@name,'Achievements')]")
	public WebElement achievementsButton;

	public String getAchievementsButtonName() {
		return achievementsButton.getAttribute("name");
	}

	// =========================
	// Self Reflections Pivot Button
	// =========================
	@FindBy(xpath = "//button[contains(@id,'Pivot') and contains(@name,'Self Reflections')]")
	public WebElement selfReflectionsButton;

	public String getSelfReflectionsButtonName() {
		return selfReflectionsButton.getAttribute("name");
	}

	// =========================
	// Employee's Action Plan Pivot Button
	// =========================
	@FindBy(xpath = "//button[contains(@id,'Pivot') and contains(@name,\"Employee's Action Plan\")]")
	public WebElement employeeActionPlanButton;

	public String getEmployeeActionPlanButtonName() {
		return employeeActionPlanButton.getAttribute("name");
	}

	// =========================
	// Summary by Employee Pivot Button
	// =========================
	@FindBy(xpath = "//button[contains(@id,'Pivot') and contains(@name,'Summary by Employee')]")
	public WebElement summaryByEmployeeButton;

	public String getSummaryByEmployeeButtonName() {
		return summaryByEmployeeButton.getAttribute("name");
	}

	// =========================
	// Summary by Appraiser Pivot Button
	// =========================
	@FindBy(xpath = "//button[contains(@id,'Pivot') and contains(@name,'Summary by Appraiser')]")
	public WebElement summaryByAppraiserButton;

	public String getSummaryByAppraiserButtonName() {
		return summaryByAppraiserButton.getAttribute("name");
	}

	// =========================
	// Agreed Upon Goals Pivot Button
	// =========================
	@FindBy(xpath = "//button[contains(@id,'Pivot') and contains(@name,'Agreed Upon Goals')]")
	public WebElement agreedUponGoalsButton;

	public String getAgreedUponGoalsButtonName() {
		return agreedUponGoalsButton.getAttribute("name");
	}

	// =========================
	// Achievements Label
	// =========================
	@FindBy(id = "EPMManagerView-label2")
	private WebElement achievementsLabel;

	public String getAchievementsLabelText() {
		return achievementsLabel.getText().trim();
	}

	// =========================
	// Self Reflections Label
	// =========================
	@FindBy(id = "EPMManagerView-label3")
	private WebElement selfReflectionsLabel;

	public String getSelfReflectionsLabelText() {
		return selfReflectionsLabel.getText().trim();
	}

	// =========================
	// Employee's Action Plan Label
	// =========================
	@FindBy(id = "EPMManagerView-label4")
	private WebElement employeeActionPlanLabel;

	public String getEmployeeActionPlanLabelText() {
		return employeeActionPlanLabel.getText().trim();
	}

	// =========================
	// Summary by Employee Label
	// =========================
	@FindBy(id = "EPMManagerView-label5")
	private WebElement summaryByEmployeeLabel;

	public String getSummaryByEmployeeLabelText() {
		return summaryByEmployeeLabel.getText().trim();
	}

	// =========================
	// Agreed Upon Goals Label
	// =========================
	@FindBy(id = "EPMManagerView-label6")
	private WebElement agreedUponGoalsLabel;

	public String getAgreedUponGoalsLabelText() {
		return agreedUponGoalsLabel.getText().trim();
	}

	// =========================
	// Summary by Appraiser Label
	// =========================
	@FindBy(id = "EPMManagerView-label7")
	private WebElement summaryByAppraiserLabel;

	public String getSummaryByAppraiserLabelText() {
		return summaryByAppraiserLabel.getText().trim();
	}

	// =========================
	// Company Records Name Label
	// =========================
	@FindBy(id = "EPMManagerView-label24")
	private WebElement companyRecordNameLabel;

	public String getCompanyRecordNameLabelText() {
		return companyRecordNameLabel.getText().trim();
	}

	// =========================
	// Signature Instruction Label
	// =========================
	@FindBy(id = "EPMManagerView-label28")
	private WebElement signatureInstructionLabel;

	public String getSignatureInstructionLabelText() {
		return signatureInstructionLabel.getText().trim();
	}

	// =========================
	// Achievements – Paragraph Text
	// =========================
	@FindBy(xpath = "//div[@id='Achievements']//div[contains(@class,'ql-editor')]//p")
	private WebElement achievementsParagraphText;

	public String getAchievementsParagraphText() {
		wait.until(ExpectedConditions.visibilityOf(achievementsParagraphText));
		return achievementsParagraphText.getText().trim();
	}

	// =========================
	// Self Reflections – Paragraph Text
	// =========================
	@FindBy(xpath = "//div[@id='Self Reflections']//div[contains(@class,'ql-editor')]//p")
	private WebElement selfReflectionsParagraphText;

	public String getSelfReflectionsParagraphText() {
		wait.until(ExpectedConditions.visibilityOf(selfReflectionsParagraphText));
		return selfReflectionsParagraphText.getText().trim();
	}

	// =========================
	// Employee's Action Plan – Paragraph Text
	// =========================
	@FindBy(xpath = "//div[@id=\"Employee's Action Plan\"]//div[contains(@class,'ql-editor')]//p")
	private WebElement employeeActionPlanParagraphText;

	public String getEmployeeActionPlanParagraphText() {
		wait.until(ExpectedConditions.visibilityOf(employeeActionPlanParagraphText));
		return employeeActionPlanParagraphText.getText().trim();
	}

	// =========================
	// Summary by Employee – Paragraph Text
	// =========================
	@FindBy(xpath = "//div[@id='Summary by Employee']//div[contains(@class,'ql-editor')]//p")
	private WebElement summaryByEmployeeParagraphText;

	public String getSummaryByEmployeeParagraphText() {
		wait.until(ExpectedConditions.visibilityOf(summaryByEmployeeParagraphText));
		return summaryByEmployeeParagraphText.getText().trim();
	}

	// =========================
	// Summary by Appraiser – Paragraph Text
	// =========================
	@FindBy(xpath = "//div[@id='Summary by Appraiser']//div[contains(@class,'ql-editor')]//p")
	private WebElement summaryByAppraiserParagraphText;

	public String getSummaryByAppraiserParagraphText() {
		wait.until(ExpectedConditions.visibilityOf(summaryByAppraiserParagraphText));
		return summaryByAppraiserParagraphText.getText().trim();
	}

	// =========================
	// Agreed Upon Goals – Paragraph Text
	// =========================
	@FindBy(xpath = "//div[@id='Agreed Upon Goals']//div[contains(@class,'ql-editor')]//p")
	private WebElement agreedUponGoalsParagraphText;

	public String getAgreedUponGoalsParagraphText() {
		wait.until(ExpectedConditions.visibilityOf(agreedUponGoalsParagraphText));
		return agreedUponGoalsParagraphText.getText().trim();
	}

	@FindBy(xpath = "//div[@id='Agreed Upon Goals']//div[contains(@class,'ql-editor')]")
	public WebElement agreedUponGoalsTextBox;

	public void enterAgreedUponGoalsText(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(agreedUponGoalsTextBox)));
		agreedUponGoalsTextBox.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		agreedUponGoalsTextBox.sendKeys(text);
	}

	@FindBy(xpath = "//div[@id='Summary by Appraiser']//div[contains(@class,'ql-editor')]")
	public WebElement summaryByAppraiserTextBox;

	public void enterSummaryByAppraiserText(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(summaryByAppraiserTextBox)));
		summaryByAppraiserTextBox.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		summaryByAppraiserTextBox.sendKeys(text);
	}

	public void selectRatingOption(int ratingNumber, WebElement element) {
		// XPath to find the option by its text content

		String xpath = "//button[contains(@id, 'Dropdown') and @data-index='" + (ratingNumber - 1) + "']";

		// button[contains(@id, 'RatingDropdown1-list') and @data-index='" +
		// ratingNumber + "']

		// Find the element using XPath
		WebElement ratingOption = driver.findElement(By.xpath(xpath));

		// Click the rating option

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

	// ================= Columns ====================////////

	// WebElement for the goal rating column
	@FindBy(xpath = "//div[@id='EPMManagerViewDiv122']")
	public WebElement goalRatingColumn;

	// WebElement for the KRA rating column
	@FindBy(xpath = "//div[@id='EPMManagerViewDiv66']")
	public WebElement kraRatingColumn;

	// WebElement for the competency rating column
	@FindBy(xpath = "//div[@id='EPMManagerViewDiv150']")
	public WebElement competencyRatingColumn;

	@FindBy(xpath = "//div[@id='EPMManagerViewDiv237']//span[text()='Weightage']")
	public WebElement kraWeightageColumn;

	@FindBy(xpath = "//div[@id='EPMManagerViewDiv240']//span[text()='Weightage']")
	public WebElement goalWeightageColumn;

	@FindBy(xpath = "//div[@id='EPMManagerViewDiv245']//span[text()='Weightage']")
	public WebElement competencyWeightageColumn;

	// WebElement for the input field
	@FindBy(id = "SignatureFeild")
	private WebElement goalSignatureField;

	// Method to enter text into the Signature Field
	public void enterTextInSignatureField(String text) {
		// Wait until the input field is visible
		wait.until(ExpectedConditions.visibilityOf(goalSignatureField));

		// Clear the field (if needed) and enter the text
		goalSignatureField.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		; // Optional if you want to clear the existing text
		goalSignatureField.sendKeys(text);
	}

	public String getTextFromSignatureField() {
		// Wait until the input field is visible
		wait.until(ExpectedConditions.visibilityOf(goalSignatureField));

		// Return the value entered in the Signature field
		return goalSignatureField.getAttribute("value");
	}

	// WebElement for the input field
	@FindBy(id = "EpmManagerView-TextField29")
	private WebElement textField;

	// Method to get the value of the input field
	public String getComp() {
		return textField.getAttribute("value");
	}

	// WebElement for the "Save as Draft" button
	@FindBy(id = "EPMManagerView-DefaultButton7")
	private WebElement saveAsDraftButton;

	// WebElement for the "Submit & Sign" button
	@FindBy(id = "EPMManagerView-PrimaryButton1")
	private WebElement submitAndSignButton;

	// WebElement for the "Request the Employee to Resubmit the Review" button
	@FindBy(id = "EPMManagerView-PrimaryButton3")
	private WebElement requestResubmitButton;

	// Method to click "Save as Draft" button
	public void clickSaveAsDraftButton() {
		saveAsDraftButton.click();
	}

	// Method to click "Submit & Sign" button
	public void clickSubmitAndSignButton() {
		submitAndSignButton.click();
	}

	// Method to click "Request the Employee to Resubmit the Review" button
	public void clickRequestResubmitButton() {
		requestResubmitButton.click();
	}

	// WebElement for the first element
	@FindBy(xpath = "//div[@id='EPMManagerViewDiv237']//span[contains(@id,'header') and contains(@id,'column1-name')]")
	private WebElement kracolumnname;

	// Method to get text from the first element
	public String getKracolumnname() {
		return kracolumnname.getText();
	}

	// WebElement for the second element
	@FindBy(xpath = "//div[@id='EPMManagerViewDiv240']//span[contains(@id,'header') and contains(@id,'column1-name')]")
	private WebElement goalcolumnname;

	// Method to get text from the second element
	public String getgoalcolumnname() {
		return goalcolumnname.getText();
	}

	// WebElement for the third element
	@FindBy(xpath = "//div[@id='EPMManagerViewDiv245']//span[contains(@id,'header') and contains(@id,'column1-name')]")
	private WebElement competencycolumnname;

	// Method to get text from the third element
	public String getcompetencycolumnname() {
		return competencycolumnname.getText();
	}

	// WebElement for the "Release" button
	@FindBy(id = "EPMManagerViewUploadicon")
	public WebElement releaseButton;

	// Method to click the "Release" button with explicit wait
	public void clickReleaseButton() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Set a timeout of 10 seconds
		wait.until(ExpectedConditions.elementToBeClickable(releaseButton)); // Wait until the element is clickable
		releaseButton.click(); // Click the element
	}

	// WebElement for the "Export" button
	@FindBy(id = "EPMManagerViewExportIcon")
	private WebElement exportButton;

	// Method to click the "Export" button with explicit wait
	public void clickExportButton() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Set a timeout of 10 seconds
		wait.until(ExpectedConditions.elementToBeClickable(exportButton)); // Wait until the element is clickable
		exportButton.click(); // Click the element
	}

	// WebElement for the "Send Reminder" button
	@FindBy(id = "EPMManagerViewRmdrbtn")
	private WebElement reminderButton;

	// Method to click the "Send Reminder" button with explicit wait
	public void clickReminderButton() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Set a timeout of 10 seconds
		wait.until(ExpectedConditions.elementToBeClickable(reminderButton)); // Wait until the element is clickable
		if (!reminderButton.getAttribute("aria-disabled").equals("true")) { // Check if button is enabled
			reminderButton.click(); // Click the element if it is enabled
		} else {
			System.out.println("Reminder button is disabled.");
		}
	}

	// Locators for KRA Self Rating and Appraiser Rating
	private By kraSelfRating = By
			.xpath("//div[contains(text(), 'KRA')]/ancestor::div[@role='row']//div[@aria-colindex='2']");
	private By kraAppraiserRating = By
			.xpath("//div[contains(text(), 'KRA')]/ancestor::div[@role='row']//div[@aria-colindex='3']");

	// Locators for Goals Self Rating and Appraiser Rating
	private By goalsSelfRating = By
			.xpath("//div[contains(text(), 'Goal')]/ancestor::div[@role='row']//div[@aria-colindex='2']");
	private By goalsAppraiserRating = By
			.xpath("//div[contains(text(), 'Goal')]/ancestor::div[@role='row']//div[@aria-colindex='3']");

	// Locators for Competency Self Rating and Appraiser Rating
	private By competencySelfRating = By.xpath(
			"//div[contains(text(), 'Competency')]/ancestor::div[@role='row']//div[@aria-colindex='2']");
	private By competencyAppraiserRating = By.xpath(
			"//div[contains(text(), 'Competency')]/ancestor::div[@role='row']//div[@aria-colindex='3']");

	// Locators for Overall Rating Self Rating and Appraiser Rating
	private By overallSelfRating = By
			.xpath("//div[contains(text(), 'Overall Rating')]/ancestor::div[@role='row']//div[@aria-colindex='2']");
	private By overallAppraiserRating = By
			.xpath("//div[contains(text(), 'Overall Rating')]/ancestor::div[@role='row']//div[@aria-colindex='3']");

	// Method to get the KRA Self Rating
	public double getKraOverAllSelfRating() {
		WebElement el = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(kraSelfRating)));
		return Double.parseDouble(el.getText().replace("%", "").trim());
	}

	// Method to get the KRA Appraiser Rating
	public double getKraOverAllAppraiserRating() {
		WebElement el = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(kraAppraiserRating)));
		return Double.parseDouble(el.getText().replace("%", "").trim());
	}

	// Method to get the Goals Self Rating
	public double getGoalsOverAllSelfRating() {
		WebElement el = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(goalsSelfRating)));
		return Double.parseDouble(el.getText().replace("%", "").trim());
	}

	// Method to get the Goals Appraiser Rating
	public double getGoalsOverAllAppraiserRating() {
		WebElement el = wait.until(
				ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(goalsAppraiserRating)));
		return Double.parseDouble(el.getText().replace("%", "").trim());
	}

	// Method to get the Competency Self Rating
	public double getCompetencyOverAllSelfRating() {
		WebElement el = wait.until(
				ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(competencySelfRating)));
		return Double.parseDouble(el.getText().replace("%", "").trim());
	}

	// Method to get the Competency Appraiser Rating
	public double getCompetencyOverAllAppraiserRating() {
		WebElement el = wait.until(
				ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(competencyAppraiserRating)));
		return Double.parseDouble(el.getText().replace("%", "").trim());
	}

	// Method to get the Overall Self Rating
	public double getOverallSelfRating() {
		WebElement el = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(overallSelfRating)));
		return Double.parseDouble(el.getText().replace("%", "").trim());
	}

	// Method to get the Overall Appraiser Rating
	public double getOverallAppraiserRating() {
		WebElement el = wait.until(
				ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(overallAppraiserRating)));
		return Double.parseDouble(el.getText().replace("%", "").trim());
	}

	// Utility method to get the rating text from an element
	private String getRating(By locator) {
		try {
			WebElement ratingElement = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
			return ratingElement.getText().trim();
		} catch (Exception e) {
			return "Error fetching rating";
		}
	}

	@FindBy(id = "EPMManagerView-b18")
	private WebElement selfTotalKRARating;

	@FindBy(id = "EPMManagerView-b27")
	private WebElement appraiserTotalKRARating;

	@FindBy(id = "EPMManagerView-b35")
	private WebElement selfTotalGoalRating;

	@FindBy(id = "EPMManagerView-b44")
	private WebElement appraiserTotalGoalRating;

	@FindBy(id = "EPMManagerView-b54")
	private WebElement selfTotalCompetencyRating;

	@FindBy(id = "EPMManagerView-b61")
	private WebElement appraiserTotalCompetencyRating;

	public double getselfTotalKRARating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(selfTotalKRARating)));

		return Double.parseDouble(selfTotalKRARating.getText().replace("%", "").trim());
	}

	public double getappraiserTotalKRARatingValue() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(appraiserTotalKRARating)));

		return Double.parseDouble(appraiserTotalKRARating.getText().replace("%", "").trim());
	}

	public double getSelfTotalGoalRating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(selfTotalGoalRating)));

		return Double.parseDouble(selfTotalGoalRating.getText().replace("%", "").trim());
	}

	public double getappraiserTotalGoalRating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(appraiserTotalGoalRating)));

		return Double.parseDouble(appraiserTotalGoalRating.getText().replace("%", "").trim());
	}

	public double getSelfTotalCompetencyRating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(selfTotalCompetencyRating)));

		return Double.parseDouble(selfTotalCompetencyRating.getText().replace("%", "").trim());
	}

	public double getappraiserTotalCompetencyRating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(appraiserTotalCompetencyRating)));

		return Double.parseDouble(appraiserTotalCompetencyRating.getText().replace("%", "").trim());

	}

	//////////////////

	// ======================= WebElements =======================

	@FindBy(xpath = "//div[@id='EPMManagerViewDiv218']//span")
	private WebElement topOverallRatingText;

	@FindBy(xpath = "//div[@id='EPMManagerViewDiv219']//span")
	private WebElement topKraRatingText;

	@FindBy(xpath = "//div[@id='EPMManagerViewDiv220']//span")
	private WebElement topGoalsRatingText;

	@FindBy(xpath = "//div[@id='EPMManagerViewDiv221']//span")
	private WebElement topCompetencyRatingText;

	// ======================= Methods =======================

	public double topGetOverallRating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(topOverallRatingText)));

		return Double.parseDouble(topOverallRatingText.getText().replace("%", "").trim());
	}

	public double topGetKraRating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(topKraRatingText)));

		return Double.parseDouble(topKraRatingText.getText().replace("%", "").trim());
	}

	public double topGetGoalsRating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(topGoalsRatingText)));

		return Double.parseDouble(topGoalsRatingText.getText().replace("%", "").trim());
	}

	public double topGetCompetencyRating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(topCompetencyRatingText)));

		return Double.parseDouble(topCompetencyRatingText.getText().replace("%", "").trim());
	}

	// AbosulteNumber

	@FindBy(id = "EPMManagerView-b21")
	private WebElement absoluteNumberSelfReviewTotalKRARating;

	@FindBy(id = "EPMManagerView-b29")
	private WebElement absoluteNumberAppraiserReviewTotalKRARating;

	@FindBy(id = "EPMManagerView-b38")
	private WebElement absoluteNumberSelfReviewTotalGoalRating;

	@FindBy(id = "EPMManagerView-b46")
	private WebElement absoluteNumberAppraiserReviewTotalGoalRating;

	@FindBy(id = "EPMManagerView-b55")
	private WebElement absoluteNumberSelfReviewTotalCompetencyRating;

	@FindBy(id = "EPMManagerView-b62")
	private WebElement absoluteNumberAppraiserReviewTotalCompetencyRating;

	// ✅ Get Text Methods With Wait

	public String getAbsoluteNumberSelfReviewTotalKRARating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteNumberSelfReviewTotalKRARating));
		return absoluteNumberSelfReviewTotalKRARating.getText().trim();
	}

	public String getAbsoluteNumberAppraiserReviewTotalKRARating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteNumberAppraiserReviewTotalKRARating));
		return absoluteNumberAppraiserReviewTotalKRARating.getText().trim();
	}

	public String getAbsoluteNumberSelfReviewTotalGoalRating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteNumberSelfReviewTotalGoalRating));
		return absoluteNumberSelfReviewTotalGoalRating.getText().trim();
	}

	public String getAbsoluteNumberAppraiserReviewTotalGoalRating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteNumberAppraiserReviewTotalGoalRating));
		return absoluteNumberAppraiserReviewTotalGoalRating.getText().trim();
	}

	public String getAbsoluteNumberSelfReviewTotalCompetencyRating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteNumberSelfReviewTotalCompetencyRating));
		return absoluteNumberSelfReviewTotalCompetencyRating.getText().trim();
	}

	public String getAbsoluteNumberAppraiserReviewTotalCompetencyRating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteNumberAppraiserReviewTotalCompetencyRating));
		return absoluteNumberAppraiserReviewTotalCompetencyRating.getText().trim();
	}
	
	
	
	// Method to get the KRA Self Rating
	public String getAbsoluteNumberKraOverAllSelfRating() {
	    WebElement el = wait.until(
	            ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(kraSelfRating)));
	    return el.getText().replace("%", "").trim();
	}

	// Method to get the KRA Appraiser Rating
	public String getAbsoluteNumberKraOverAllAppraiserRating() {
	    WebElement el = wait.until(
	            ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(kraAppraiserRating)));
	    return el.getText().replace("%", "").trim();
	}

	// Method to get the Goals Self Rating
	public String getAbsoluteNumberGoalsOverAllSelfRating() {
	    WebElement el = wait.until(
	            ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(goalsSelfRating)));
	    return el.getText().replace("%", "").trim();
	}

	// Method to get the Goals Appraiser Rating
	public String getAbsoluteNumberGoalsOverAllAppraiserRating() {
	    WebElement el = wait.until(
	            ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(goalsAppraiserRating)));
	    return el.getText().replace("%", "").trim();
	}

	// Method to get the Competency Self Rating
	public String getAbsoluteNumberCompetencyOverAllSelfRating() {
	    WebElement el = wait.until(
	            ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(competencySelfRating)));
	    return el.getText().replace("%", "").trim();
	}

	// Method to get the Competency Appraiser Rating
	public String getAbsoluteNumberCompetencyOverAllAppraiserRating() {
	    WebElement el = wait.until(
	            ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(competencyAppraiserRating)));
	    return el.getText().replace("%", "").trim();
	}

	// Method to get the Overall Self Rating
	public String getAbsoluteNumberOverallSelfRating() {
	    WebElement el = wait.until(
	            ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(overallSelfRating)));
	    return el.getText().replace("%", "").trim();
	}

	// Method to get the Overall Appraiser Rating
	public String getAbsoluteNumberOverallAppraiserRating() {
	    WebElement el = wait.until(
	            ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(overallAppraiserRating)));
	    return el.getText().replace("%", "").trim();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	///////// ================= Absolute Average Rating =================/////////

	@FindBy(id = "EPMManagerView-b23")
	private WebElement absoluteAverageSelfReviewTotalKRARating;

	@FindBy(id = "EPMManagerView-b31")
	private WebElement absoluteAverageAppraiserReviewTotalKRARating;

	@FindBy(id = "EPMManagerView-b40")
	private WebElement absoluteAverageSelfReviewTotalGoalRating;

	@FindBy(id = "EPMManagerView-b48")
	private WebElement absoluteAverageAppraiserReviewTotalGoalRating;

	@FindBy(id = "EPMManagerView-b57")
	private WebElement absoluteAverageSelfReviewTotalCompetencyRating;

	@FindBy(id = "EPMManagerView-b64")
	private WebElement absoluteAverageAppraiserReviewTotalCompetencyRating;

	public double getAbsoluteAverageSelfReviewTotalKRARating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteAverageSelfReviewTotalKRARating));
		return Double.parseDouble(absoluteAverageSelfReviewTotalKRARating.getText().trim());
	}

	public double getAbsoluteAverageAppraiserReviewTotalKRARating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteAverageAppraiserReviewTotalKRARating));
		return Double.parseDouble(absoluteAverageAppraiserReviewTotalKRARating.getText().trim());
	}

	public double getAbsoluteAverageSelfReviewTotalGoalRating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteAverageSelfReviewTotalGoalRating));
		return Double.parseDouble(absoluteAverageSelfReviewTotalGoalRating.getText().trim());
	}

	public double getAbsoluteAverageAppraiserReviewTotalGoalRating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteAverageAppraiserReviewTotalGoalRating));
		return Double.parseDouble(absoluteAverageAppraiserReviewTotalGoalRating.getText().trim());
	}

	public double getAbsoluteAverageSelfReviewTotalCompetencyRating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteAverageSelfReviewTotalCompetencyRating));
		return Double.parseDouble(absoluteAverageSelfReviewTotalCompetencyRating.getText().trim());
	}

	public double getAbsoluteAverageAppraiserReviewTotalCompetencyRating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteAverageAppraiserReviewTotalCompetencyRating));
		return Double.parseDouble(absoluteAverageAppraiserReviewTotalCompetencyRating.getText().trim());
	}

}
