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

public class AppraisalCyclePageObject {

	private WebDriver driver;
	private WebDriverWait wait;
	private org.openqa.selenium.interactions.Actions actions;
	JavascriptExecutor js;

	public AppraisalCyclePageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		actions = new Actions(driver);
		js = (JavascriptExecutor) driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@placeholder='Enter appraisal name']")
	private WebElement appraisalCycleNameInput;

	@FindBy(xpath = "(//span[contains(@id,'option') and contains(@class,'ms-Dropdown-title') ])[2]")
	private WebElement appraisalCycleDurationDropdown;

	@FindBy(xpath = "(//div[contains(@id,'DatePicker')])[1]")
	private WebElement appraisalCycleStartDate;

	@FindBy(xpath = "(//div[contains(@id,'DatePicker')])[2]")
	private WebElement appraisalCycleEndDate;

	@FindBy(xpath = "//div[@id='EPMAppraisal-div41']//div[contains(@class,'ms-DatePicker')]")
	private WebElement reviewStartDate;

	@FindBy(id = "EPMAppraisal-textfield3")
	private WebElement selfReviewDaysInput;

	@FindBy(id = "EPMAppraisal-textfield4")
	private WebElement appraiserReviewDaysInput;

	@FindBy(id = "EPMAppraisal-textfield5")
	private WebElement collaborationDaysInput;

	@FindBy(id = "EPMAppraisal-textfield6")
	private WebElement reviewConclusionDaysInput;

	@FindBy(xpath = "//button[@id='ReoccuranceApp']")
	private WebElement recurrenceToggle;

	@FindBy(xpath = "//button[@id='hideRatingApp']")
	private WebElement ratingToggle;

	@FindBy(xpath = "//button[@id='categoryContentApp']")
	private WebElement categoryToggle;

	@FindBy(xpath = "//button[@id='WeightageContentAPP']")
	private WebElement weightageToggle;

	@FindBy(xpath = "//div[@id='EPMAppraisal-div89']//button")
	private WebElement saveButton;

	@FindBy(xpath = "//div[@id='EPMAppraisal-div79']//button")
	private WebElement releaseButton;

	@FindBy(xpath = "//button[@id='EPMAppraisal-primarybutton2']")
	private WebElement updateButton;

	public void enterAppraisalCycleName(String name) {
		wait.until(ExpectedConditions.visibilityOf(appraisalCycleNameInput));
		appraisalCycleNameInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		appraisalCycleNameInput.sendKeys(name);
	}

	public void selectAppraisalCycleDuration() {
		wait.until(ExpectedConditions.elementToBeClickable(appraisalCycleDurationDropdown));
		actions.moveToElement(appraisalCycleDurationDropdown).click(appraisalCycleDurationDropdown).perform();
	}

	public void setAppraisalCycleStartDate() {
		// wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(appraisalCycleStartDate)));
		actions.moveToElement(appraisalCycleStartDate).click(appraisalCycleStartDate).perform();
		// Add logic to select the start date
	}

	public void setAppraisalCycleEndDate() {

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(appraisalCycleEndDate)));
		actions.moveToElement(appraisalCycleEndDate).click(appraisalCycleEndDate).perform();
	}

	public void setreviewStartDate() {

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(reviewStartDate)));
		actions.moveToElement(reviewStartDate).click(reviewStartDate).build().perform();
	}

	public void enterSelfReviewDays(String days) {
		wait.until(ExpectedConditions.visibilityOf(selfReviewDaysInput));
		selfReviewDaysInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		selfReviewDaysInput.sendKeys(days);
	}

	public void enterAppraiserReviewDays(String days) {
		wait.until(ExpectedConditions.visibilityOf(appraiserReviewDaysInput));
		appraiserReviewDaysInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		appraiserReviewDaysInput.sendKeys(days);
	}

	public void enterCollaborationDays(String days) {
		wait.until(ExpectedConditions.visibilityOf(collaborationDaysInput));
		collaborationDaysInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		collaborationDaysInput.sendKeys(days);
	}

	public void enterReviewConclusionDays(String days) {
		wait.until(ExpectedConditions.visibilityOf(reviewConclusionDaysInput));
		reviewConclusionDaysInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		reviewConclusionDaysInput.sendKeys(days);
	}

	public String isRecurrenceEnabled() {

		By locater = By.xpath("//button[@id='editReoccuranceApp']");
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locater)).getAttribute("aria-checked");
	}

	public String isRatingEnabled() {

		By locater = By.xpath("//button[@id='editRatingContentApp']");
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locater)).getAttribute("aria-checked");
	}

	public String isCategoryEnabled() {
		By locator = By.xpath("//button[@id='editcategoryContentApp']");
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getAttribute("aria-checked");
	}

	public String isWeightageEnabled() {
		By locator = By.xpath("//button[@id='editWeightageContentApp']");
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getAttribute("aria-checked");
	}

	public String isReleaseEnabled() {
		By locator = By.xpath("//button[@id='editReleaseBYManagerTTApp']");
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getAttribute("aria-checked");
	}

	public void clickSaveButton() {
		wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
	}

	public void clickUpdateButton() {
		wait.until(ExpectedConditions.elementToBeClickable(updateButton)).click();
	}

	public void clickToggleRecurrence() {
		wait.until(ExpectedConditions.elementToBeClickable(recurrenceToggle));
		actions.moveToElement(recurrenceToggle).click(recurrenceToggle).build().perform();
	}

	public void clickToggleRating() {
		wait.until(ExpectedConditions.elementToBeClickable(ratingToggle));
		actions.moveToElement(ratingToggle).click(ratingToggle).build().perform();

	}

	public void clickToggleCategory() {
		wait.until(ExpectedConditions.elementToBeClickable(categoryToggle));
		actions.moveToElement(categoryToggle).click(categoryToggle).build().perform();
	}

	public void clickToggleWeightage() {
		wait.until(ExpectedConditions.elementToBeClickable(weightageToggle));
		actions.moveToElement(weightageToggle).click(weightageToggle).build().perform();
	}

	public void clickToggleRelease() {
		wait.until(ExpectedConditions.elementToBeClickable(releaseButton));
		actions.moveToElement(releaseButton).click(releaseButton).build().perform();
	}

	public String getAppraisalCycleName() {
		return wait.until(ExpectedConditions.visibilityOf(appraisalCycleNameInput)).getAttribute("value");
	}

	public String getSelfReviewDays() {
		By selfreviewdayslocater = By.id("EPMAppraisal-textfield9");
		return wait.until(ExpectedConditions.visibilityOfElementLocated(selfreviewdayslocater)).getAttribute("value");
	}

	public String getAppraiserReviewDays() {
		By locater = By.id("EPMAppraisal-textfield10");
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locater)).getAttribute("value");
	}

	public String getCollaborationDays() {

		By locater = By.id("EPMAppraisal-textfield11");
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locater)).getAttribute("value");
	}

	public String getReviewConclusionDays() {
		By locater = By.id("EPMAppraisal-textfield12");
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locater)).getAttribute("value");
	}

	// ---- Dropdown ----

	public String getAppraisalCycleDuration() {
		return wait.until(ExpectedConditions.visibilityOf(appraisalCycleDurationDropdown))
				.findElement(By.xpath("//div[@id='EPMAppraisal-div95']//span[contains(@id,'Dropdown')]")).getText();
	}

	// ---- Date Pickers ----

	public String getAppraisalCycleStartDateValue() {
		return wait.until(ExpectedConditions.visibilityOf(appraisalCycleStartDate)).getText();
	}

	public String getAppraisalCycleEndDateValue() {
		return wait.until(ExpectedConditions.visibilityOf(appraisalCycleEndDate)).getText();

	}

	@FindBy(xpath = " //div[@class='SubCustomCommandBarStyles']")
	private WebElement addAppraisalCycleButton;

	public void clickAddAppraisalCycleButton() {

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(addAppraisalCycleButton)))
				.click();

	}

	@FindBy(xpath = "//div[@id='EPMAppraisal-div70']//div[contains(@class,'container')]")
	private WebElement ratingDropdown;

	public void cickRatingDropdown() {
		wait.until(ExpectedConditions.elementToBeClickable(ratingDropdown));
		actions.moveToElement(ratingDropdown).click(ratingDropdown).build().perform();
	}

	public String getRatingValue() {
		return wait.until(ExpectedConditions.visibilityOf(ratingDropdown)).getText();
	}

	@FindBy(xpath = "//input[@placeholder='Name']")
	private WebElement columnSearchInput;

	public void enterColumnSearchText(String text) {
		wait.until(ExpectedConditions.visibilityOf(columnSearchInput));
		columnSearchInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		columnSearchInput.sendKeys(text);
	}

	@FindBy(xpath = "//input[contains(@id,'ChoiceGroup') and contains(@id,'Question')]")
	private WebElement calculateRatingQuestionRadio;

	@FindBy(xpath = "//input[contains(@id,'ChoiceGroup') and contains(@id,'Category')]")
	private WebElement calculateRatingCategoryRadio;

	@FindBy(xpath = "//input[contains(@id,'ChoiceGroup') and contains(@id,'Both')]")
	private WebElement calculateRatingBothRadio;

	public void selectCalculateRatingOption(String option) {

		if (option.equalsIgnoreCase("Question")) {
			// wait.until(ExpectedConditions.elementToBeClickable(calculateRatingQuestionRadio));
			// actions.moveToElement(calculateRatingQuestionRadio).click().build().perform();
		}

		if (option.equalsIgnoreCase("Category")) {
			// wait.until(ExpectedConditions.elementToBeClickable(calculateRatingCategoryRadio));
			actions.moveToElement(calculateRatingCategoryRadio).click().build().perform();
		}

		if (option.equalsIgnoreCase("Both")) {
			// wait.until(ExpectedConditions.elementToBeClickable(calculateRatingBothRadio));
			actions.moveToElement(calculateRatingBothRadio).click().build().perform();
		}
	}

//	public String getSelectedCalculateRatingOption() {
//
//		if (wait.until(ExpectedConditions.visibilityOf(calculateRatingQuestionRadio)).isSelected()) {
//			return "Question";
//		}
//
//		if (wait.until(ExpectedConditions.visibilityOf(calculateRatingCategoryRadio)).isSelected()) {
//			return "Category";
//		}
//
//		if (wait.until(ExpectedConditions.visibilityOf(calculateRatingBothRadio)).isSelected()) {
//			return "Both";
//		}
//
//		return "";
//	}

	public String getSelectedCalculateRatingOption() {

		if (calculateRatingQuestionRadio.isSelected()) {
			return "Question";
		}

		if (calculateRatingCategoryRadio.isSelected()) {
			return "Category";
		}

		if (calculateRatingBothRadio.isSelected()) {
			return "Both";
		}

		return "";
	}

	@FindBy(xpath = "//input[contains(@id,'ChoiceGroup') and contains(@id,'Rating Only')]")
	private WebElement ratingOnlyRadio;

	@FindBy(xpath = "//input[contains(@id,'ChoiceGroup') and contains(@id,'Label Only')]")
	private WebElement labelOnlyRadio;

	@FindBy(xpath = "//input[contains(@id,'ChoiceGroup') and contains(@id,'Rating With Label')]")
	private WebElement ratingWithLabelRadio;

	public void selectRatingDisplayOption(String option) {

		if (option.equalsIgnoreCase("Rating Only")) {
			// wait.until(ExpectedConditions.elementToBeClickable(ratingOnlyRadio));
			// actions.moveToElement(ratingOnlyRadio).click().build().perform();
		}

		if (option.equalsIgnoreCase("Label Only")) {
			// wait.until(ExpectedConditions.elementToBeClickable(labelOnlyRadio));
			actions.moveToElement(labelOnlyRadio).click().build().perform();
		}

		if (option.equalsIgnoreCase("Rating With Label")) {
			// wait.until(ExpectedConditions.elementToBeClickable(ratingWithLabelRadio));
			actions.moveToElement(ratingWithLabelRadio).click().build().perform();
		}
	}

	public String getSelectedRatingDisplayOption() {

		if (ratingOnlyRadio.isSelected()) {
			return "Rating Only";
		}

		if (labelOnlyRadio.isSelected()) {
			return "Label Only";
		}

		if (ratingWithLabelRadio.isSelected()) {
			return "Rating With Label";
		}

		return "";
	}

	@FindBy(xpath = "//div[@id='EpmEmployeeSelection']//button[@role='menuitem']")
	private WebElement addUserMenuButton;

	private By addUserMenuOption = By.xpath("//span[text()='Add User']");

	@FindBy(xpath = "//button[@id='EPMEmployeeSelection-primarybtton1']")
	private WebElement selectedUsersSaveButton;

	@FindBy(xpath = "//div[@id='EPMEmployeeSelection-div1']//div[contains(@class,'ms-Checkbox') and contains(@class,'is-enabled')]")
	private WebElement selectHeaderCircleIcon;

	@FindBy(xpath = "//div[@id='EPMEmployeeSelection-primarybtton1")
	private WebElement addUserButton;

	public void clickAddUserMenuButton() {
		wait.until(ExpectedConditions.elementToBeClickable(addUserMenuButton)).click();
	}

	public void clickAddUserOption() {
		WebElement el = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.presenceOfElementLocated(addUserMenuOption)));
		// actions.moveToElement(driver.findElement(addUserMenuOption)).click().perform();
		js.executeScript("arguments[0].click()", el);
	}

	public void clickSelectHeaderCircleIcon() {
		// TODO Auto-generated method stub
		// wait.until(ExpectedConditions.visibilityOf(selectHeaderCircleIcon));
		// actions.moveToElement(selectHeaderCircleIcon).click(selectHeaderCircleIcon).build().perform();
		selectHeaderCircleIcon.click();
	}

	@FindBy(xpath = "//div[@id='EPMEmployeeSelection-div12']//input[@placeholder='Name of the Employee']")
	private WebElement employeeNameSearchInput;

	public void enterEmployeeNameSearch(String employeeName) {
		wait.until(ExpectedConditions.visibilityOf(employeeNameSearchInput));
		employeeNameSearchInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		employeeNameSearchInput.sendKeys(employeeName);
	}

	@FindBy(xpath = "(//div[@id='EPMEmployeeSelection-div2']//div[contains(@class,'ms-Checkbox') and contains(@class,'is-enabled')])[1]")
	private WebElement selectFirstRowCircleIcon;

	public void clickFirstRowCircleIcon() {
		actions.moveToElement(wait.until(ExpectedConditions.elementToBeClickable(selectFirstRowCircleIcon))).click()
				.build().perform();
	}

	@FindBy(xpath = "//button[@name='cancelEmployeeButton']")
	private WebElement cancelEmployeeButton;

	public void clickCancelEmployeeButton() {
		wait.until(ExpectedConditions.elementToBeClickable(cancelEmployeeButton));
		actions.moveToElement(cancelEmployeeButton).click(cancelEmployeeButton).build().perform();
	}

	public void clickSelectedUsersSaveButton() {
		// TODO Auto-generated method stub
		wait.until(ExpectedConditions.elementToBeClickable(selectedUsersSaveButton));
		actions.moveToElement(selectedUsersSaveButton).click(selectedUsersSaveButton).build().perform();

	}

	///////////// ========== Edit Page =====================
	///////////// /////////////////////////////

	@FindBy(id = "EPMAppraisal-textfield8")
	private WebElement editAppraisalCycleNameInput;

	@FindBy(id = "Dropdown314")
	private WebElement editAppraisalCycleDurationDropdown;

	@FindBy(id = "DatePicker428-label")
	private WebElement editAppraisalCycleEndDate;

	@FindBy(id = "EPMAppraisal-textfield9")
	private WebElement editSelfReviewDaysInput;

	@FindBy(id = "EPMAppraisal-textfield10")
	private WebElement editAppraiserReviewDaysInput;

	@FindBy(id = "EPMAppraisal-textfield11")
	private WebElement editCollaborationDaysInput;

	@FindBy(id = "EPMAppraisal-textfield12")
	private WebElement editReviewConclusionDaysInput;

	@FindBy(id = "editReoccuranceApp")
	private WebElement editRecurrenceToggle;

	@FindBy(id = "editRatingContentApp")
	private WebElement editRatingToggle;

	@FindBy(id = "editcategoryContentApp")
	private WebElement editCategoryToggle;

	@FindBy(id = "editWeightageContentApp")
	private WebElement editWeightageToggle;

	@FindBy(id = "editReleaseBYManagerTTApp")
	private WebElement editReleaseByManagerToggle;

	@FindBy(id = "file-input-bulkAddAppraisal")
	private WebElement editAttachmentInput;

	@FindBy(id = "EPMAppraisal-primarybutton2")
	private WebElement editUpdateButton;

	// ============================
	// Action Methods
	// ============================

	public void editEnterAppraisalCycleName(String name) {
		wait.until(ExpectedConditions.visibilityOf(editAppraisalCycleNameInput));
		editAppraisalCycleNameInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		editAppraisalCycleNameInput.sendKeys(name);
	}

	public void editSelectAppraisalCycleDuration() {
		wait.until(ExpectedConditions.elementToBeClickable(editAppraisalCycleDurationDropdown));
		actions.moveToElement(editAppraisalCycleDurationDropdown).click(editAppraisalCycleDurationDropdown).perform();
	}

	public void editEnterSelfReviewDays(String days) {
		wait.until(ExpectedConditions.visibilityOf(editSelfReviewDaysInput));
		editSelfReviewDaysInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		editSelfReviewDaysInput.sendKeys(days);
	}

	public void editEnterAppraiserReviewDays(String days) {
		wait.until(ExpectedConditions.visibilityOf(editAppraiserReviewDaysInput));
		editAppraiserReviewDaysInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		editAppraiserReviewDaysInput.sendKeys(days);
	}

	public void editEnterCollaborationDays(String days) {
		wait.until(ExpectedConditions.visibilityOf(editCollaborationDaysInput));
		editCollaborationDaysInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		editCollaborationDaysInput.sendKeys(days);
	}

	public void editEnterReviewConclusionDays(String days) {
		wait.until(ExpectedConditions.visibilityOf(editReviewConclusionDaysInput));
		editReviewConclusionDaysInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		editReviewConclusionDaysInput.sendKeys(days);
	}

	public void editClickRecurrenceToggle() {
		wait.until(ExpectedConditions.elementToBeClickable(editRecurrenceToggle));
		actions.moveToElement(editRecurrenceToggle).click(editRecurrenceToggle).perform();
	}

	public String editIsRecurrenceEnabled() {
		return wait.until(ExpectedConditions.visibilityOf(editRecurrenceToggle)).getAttribute("aria-checked");
	}

	public void editClickRatingToggle() {
		wait.until(ExpectedConditions.elementToBeClickable(editRatingToggle));
		actions.moveToElement(editRatingToggle).click(editRatingToggle).perform();
	}

	public void editClickCategoryToggle() {
		wait.until(ExpectedConditions.elementToBeClickable(editCategoryToggle));
		actions.moveToElement(editCategoryToggle).click(editCategoryToggle).perform();
	}

	public void editClickWeightageToggle() {
		wait.until(ExpectedConditions.elementToBeClickable(editWeightageToggle));
		actions.moveToElement(editWeightageToggle).click(editWeightageToggle).perform();
	}

	public void editClickReleaseByManagerToggle() {
		wait.until(ExpectedConditions.elementToBeClickable(editReleaseByManagerToggle));
		actions.moveToElement(editReleaseByManagerToggle).click(editReleaseByManagerToggle).perform();
	}

	public void editUploadAttachment(String filePath) {
		wait.until(ExpectedConditions.visibilityOf(editAttachmentInput));
		editAttachmentInput.sendKeys(filePath);
	}

	public void editClickUpdateButton() {
		wait.until(ExpectedConditions.elementToBeClickable(editUpdateButton));
		actions.moveToElement(editUpdateButton).click(editUpdateButton).perform();
	}

}