package com.cubiclogics.pageobjects;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdditionalManagerSettingsPageObject {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    public AdditionalManagerSettingsPageObject(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // LONG wait
        PageFactory.initElements(driver, this);
    	actions = new Actions(driver);
    }

    /* -------------------- Save Icon -------------------- */

    @FindBy(name = "SaveIconButton9")
    private WebElement saveIconButton;

    /* -------------------- Toggle -------------------- */

    @FindBy(xpath = "//button[@role='switch']")
    private WebElement showOtherAppraisersRemarksToggle;

    /* -------------------- Toggle State Label -------------------- */



    /* ============================================================
                          ACTION METHODS
       ============================================================ */

    // Click Save Icon
    public void clickSaveIcon() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(saveIconButton)
        )).click();
    }

    // Click Toggle
    public void clickShowOtherAppraisersRemarksToggle() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(showOtherAppraisersRemarksToggle)
        )).click();
    }

    /* ============================================================
                          GET METHODS
       ============================================================ */


    // Check if toggle is enabled using aria-checked
    public boolean isShowOtherAppraisersRemarksToggleEnabled() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(showOtherAppraisersRemarksToggle)
        ));
        return Boolean.parseBoolean(
                showOtherAppraisersRemarksToggle.getAttribute("aria-checked")
        );
    }
    
    
    
    
    
////Top Buttons or pivots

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

    
	
	// ================= Columns ====================////////

	// WebElement for the goal rating column
	@FindBy(xpath = "//span[contains(@id,'ManagerGoalRating-name')]")
	public WebElement goalRatingColumn;

	// WebElement for the KRA rating column
	@FindBy(xpath = "//div[@id='EPMManagerAdditionalReviewDiv124']//span[contains(@id,'ManagerRating-name')]")
	public WebElement kraRatingColumn;

	// WebElement for the competency rating column
	@FindBy(xpath = "//span[contains(@id,'ManageradditionalObjectivesRating-name')]")
	public WebElement competencyRatingColumn;

	@FindBy(xpath = "//div[@id='EPMManagerAdditionalReviewDiv123']//div[@id='EPMManagerAdditionalReviewDiv110']//span[text()='Weightage']")
	public WebElement kraWeightageColumn;

	@FindBy(xpath = "//div[@id='EPMManagerAdditionalReviewDiv127']//div[@id='EPMManagerAdditionalReviewDiv110']//span[text()='Weightage']")
	public WebElement goalWeightageColumn;

	@FindBy(xpath = "//div[@id='EPMManagerAdditionalReviewDiv130']//div[@id='EPMManagerAdditionalReviewDiv110']//span[text()='Weightage']")
	public WebElement competencyWeightageColumn;

	// WebElement for the input field
	@FindBy(id = "SignatureFeild")
	private WebElement goalSignatureField;

	
	
	
	
	//////////// Ratings ?/////////////////////
	
	
	/*
	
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
		
		
		*/
		
		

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

	
	
	
	

	

	@FindBy(id = "EPMMangerAdditionalReview-b13")
	private WebElement selfTotalKRARating;

	@FindBy(id = "EPMMangerAdditionalReview-b22")
	private WebElement additionalAppraiserTotalKRARating;

	@FindBy(id = "EPMManagerView-b35")
	private WebElement selfTotalGoalRating;

	@FindBy(id = "EPMManagerView-b44")
	private WebElement addtionalAppraiserTotalGoalRating;

	@FindBy(id = "EPMManagerView-b54")
	private WebElement selfTotalCompetencyRating;

	@FindBy(id = "EPMManagerView-b61")
	private WebElement additionalAppraiserTotalCompetencyRating;

	public double getselfTotalKRARating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(selfTotalKRARating)));

		return Double.parseDouble(selfTotalKRARating.getText().replace("%", "").trim());
	}

	public double getappraiserTotalKRARatingValue() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(additionalAppraiserTotalKRARating)));

		return Double.parseDouble(additionalAppraiserTotalKRARating.getText().replace("%", "").trim());
	}

	public double getSelfTotalGoalRating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(selfTotalGoalRating)));

		return Double.parseDouble(selfTotalGoalRating.getText().replace("%", "").trim());
	}

	public double getappraiserTotalGoalRating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(addtionalAppraiserTotalGoalRating)));

		return Double.parseDouble(addtionalAppraiserTotalGoalRating.getText().replace("%", "").trim());
	}

	public double getSelfTotalCompetencyRating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(selfTotalCompetencyRating)));

		return Double.parseDouble(selfTotalCompetencyRating.getText().replace("%", "").trim());
	}

	public double getappraiserTotalCompetencyRating() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(additionalAppraiserTotalCompetencyRating)));

		return Double.parseDouble(additionalAppraiserTotalCompetencyRating.getText().replace("%", "").trim());

	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@FindBy(xpath = "//div[@id='Agreed Upon GoalsAdditional']//div[contains(@class,'ql-editor')]")
	public WebElement agreedUponGoalsTextBox;

	public void enterAgreedUponGoalsText(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(agreedUponGoalsTextBox)));
		agreedUponGoalsTextBox.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		agreedUponGoalsTextBox.sendKeys(text);
	}


	@FindBy(xpath = "//div[@id='Summary by AppraiserAdditional']//div[contains(@class,'ql-editor')]")
	public WebElement summaryByAppraiserTextBox;

	public void enterSummaryByAppraiserText(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(summaryByAppraiserTextBox)));
		summaryByAppraiserTextBox.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		summaryByAppraiserTextBox.sendKeys(text);
	}

	@FindBy(id = "EPMManagerAdditionalReview-textfield1")
	private WebElement textField;
	public String getComp() {
		return textField.getAttribute("value");
	}


	
	
	// WebElement for the "Save as Draft" button
	@FindBy(id = "EPMManagerAdditionalReview-defaultbutton2")
	private WebElement saveAsDraftButton;

	// WebElement for the "Submit & Sign" button
	@FindBy(id = "EPMManagerAdditionalReview-primarybutton4")
	private WebElement submitAndSignButton;



	// Method to click "Save as Draft" button
	public void clickSaveAsDraftButton() {
		saveAsDraftButton.click();
	}

	// Method to click "Submit & Sign" button
	public void clickSubmitAndSignButton() {
		submitAndSignButton.click();
	}

	
	
	
	

	
	
	
	public void enterTextInSignatureField(String text) {
		// Wait until the input field is visible
				wait.until(ExpectedConditions.visibilityOf(goalSignatureField));

				// Clear the field (if needed) and enter the text
				goalSignatureField.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
				; // Optional if you want to clear the existing text
				goalSignatureField.sendKeys(text);
		
	}
	
    
	

	
	
	

	// AbosulteNumber

	@FindBy(id = "EPMMangerAdditionalReview-b15")
	private WebElement absoluteNumberSelfReviewTotalKRARating;

	@FindBy(id = "EPMMangerAdditionalReview-b23")
	private WebElement absoluteNumberAppraiserReviewTotalKRARating;

	@FindBy(id = "EPMMangerAdditionalReview-b32")
	private WebElement absoluteNumberSelfReviewTotalGoalRating;

	@FindBy(id = "EPMMangerAdditionalReview-b40")
	private WebElement absoluteNumberAppraiserReviewTotalGoalRating;

	@FindBy(id = "EPMMangerAdditionalReview-b49")
	private WebElement absoluteNumberSelfReviewTotalCompetencyRating;

	@FindBy(id = "EPMMangerAdditionalReview-b56")
	private WebElement absoluteNumberAppraiserReviewTotalCompetencyRating;

	// ✅ Get Text Methods With Wait

	public String getAbsoluteNumberSelfReviewTotalKRARating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteNumberSelfReviewTotalKRARating));
		return absoluteNumberSelfReviewTotalKRARating.getText().trim();
	}

	public String getAbsoluteNumberAdditionalAppraiserReviewTotalKRARating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteNumberAppraiserReviewTotalKRARating));
		return absoluteNumberAppraiserReviewTotalKRARating.getText().trim();
	}

	public String getAbsoluteNumberSelfReviewTotalGoalRating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteNumberSelfReviewTotalGoalRating));
		return absoluteNumberSelfReviewTotalGoalRating.getText().trim();
	}

	public String getAbsoluteNumberAdditionalAppraiserReviewTotalGoalRating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteNumberAppraiserReviewTotalGoalRating));
		return absoluteNumberAppraiserReviewTotalGoalRating.getText().trim();
	}

	public String getAbsoluteNumberSelfReviewTotalCompetencyRating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteNumberSelfReviewTotalCompetencyRating));
		return absoluteNumberSelfReviewTotalCompetencyRating.getText().trim();
	}

	public String getAbsoluteNumberAdditionalAppraiserReviewTotalCompetencyRating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteNumberAppraiserReviewTotalCompetencyRating));
		return absoluteNumberAppraiserReviewTotalCompetencyRating.getText().trim();
	}
	
	
	
	//////// OverAll Rating
	
	// Locators for KRA Self Rating and Appraiser Rating
	private By kraSelfRating = By
			.id("EPMManagerAdditionalReviewDiv83");
	private By kraAppraiserRating = By
			.id("EPMManagerAdditionalReviewDiv88");

	// Locators for Goals Self Rating and Appraiser Rating
	private By goalsSelfRating = By
			.id("EPMManagerAdditionalReviewDiv83");
	private By goalsAppraiserRating = By
			.id("EPMManagerAdditionalReviewDiv88");

	// Locators for Competency Self Rating and Appraiser Rating
	private By competencySelfRating = By.id(
			"EPMManagerAdditionalReviewDiv83");
	private By competencyAppraiserRating = By.id(
			"EPMManagerAdditionalReviewDiv88");

	// Locators for Overall Rating Self Rating and Appraiser Rating
	private By overallSelfRating = By
			.id("EPMMangerAdditionalReview-b6");
	private By overallAppraiserRating = By
			.xpath("EPMMangerAdditionalReview-b9");
	
	
	
	
	
	
	
	
	
	
	
	
	
	
		
	// Method to get the KRA Self Rating
	public String getAbsoluteNumberKraOverAllSelfRating() {
	    WebElement el = wait.until(
	            ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(kraSelfRating)));
	    return el.getText().replace("%", "").trim();
	}

	// Method to get the KRA Appraiser Rating
	public String getAbsoluteNumberKraOverAllAdditionalAppraiserRating() {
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
	public String getAbsoluteNumberGoalsOverAllAdditionalAppraiserRating() {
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
	public String getAbsoluteNumberCompetencyOverAllAdditionalAppraiserRating() {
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
	public String getAbsoluteNumberOverallAdditionalAppraiserRating() {
	    WebElement el = wait.until(
	            ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(overallAppraiserRating)));
	    return el.getText().replace("%", "").trim();
	}
	
	
	
	
	
	
	
	
	

	///////// ================= Absolute Average Rating =================/////////

	@FindBy(id = "EPMMangerAdditionalReview-b17")
	private WebElement absoluteAverageSelfReviewTotalKRARating;

	@FindBy(id = "EPMMangerAdditionalReview-b25")
	private WebElement absoluteAverageAppraiserReviewTotalKRARating;

	@FindBy(id = "EPMMangerAdditionalReview-b34")
	private WebElement absoluteAverageSelfReviewTotalGoalRating;

	@FindBy(id = "EPMMangerAdditionalReview-b42")
	private WebElement absoluteAverageAppraiserReviewTotalGoalRating;

	@FindBy(id = "EPMMangerAdditionalReview-b51")
	private WebElement absoluteAverageSelfReviewTotalCompetencyRating;

	@FindBy(id = "EPMMangerAdditionalReview-b58")
	private WebElement absoluteAverageAppraiserReviewTotalCompetencyRating;

	public double getAbsoluteAverageSelfReviewTotalKRARating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteAverageSelfReviewTotalKRARating));
		return Double.parseDouble(absoluteAverageSelfReviewTotalKRARating.getText().trim());
	}

	public double getAbsoluteAverageAdditionalAppraiserReviewTotalKRARating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteAverageAppraiserReviewTotalKRARating));
		return Double.parseDouble(absoluteAverageAppraiserReviewTotalKRARating.getText().trim());
	}

	public double getAbsoluteAverageSelfReviewTotalGoalRating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteAverageSelfReviewTotalGoalRating));
		return Double.parseDouble(absoluteAverageSelfReviewTotalGoalRating.getText().trim());
	}

	public double getAbsoluteAverageAdditionalAppraiserReviewTotalGoalRating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteAverageAppraiserReviewTotalGoalRating));
		return Double.parseDouble(absoluteAverageAppraiserReviewTotalGoalRating.getText().trim());
	}

	public double getAbsoluteAverageSelfReviewTotalCompetencyRating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteAverageSelfReviewTotalCompetencyRating));
		return Double.parseDouble(absoluteAverageSelfReviewTotalCompetencyRating.getText().trim());
	}

	public double getAbsoluteAverageAdditionalAppraiserReviewTotalCompetencyRating() {
		wait.until(ExpectedConditions.visibilityOf(absoluteAverageAppraiserReviewTotalCompetencyRating));
		return Double.parseDouble(absoluteAverageAppraiserReviewTotalCompetencyRating.getText().trim());
	}
	
	
	

	
	
	
	

	public void selectRatingOption(int ratingNumber, WebElement element) {
		// XPath to find the option by its text content

		String xpath = "//button[contains(@id, 'dropdown') and @data-index='" + (ratingNumber - 1) + "']";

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
	
	
	
	
	
	
	
    
    
}
