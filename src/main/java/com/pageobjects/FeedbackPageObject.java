package com.pageobjects;

import org.apache.commons.lang3.RandomStringUtils;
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

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.xpath.XPath;

public class FeedbackPageObject {

	private WebDriver driver;
	private WebDriverWait wait;
	private Actions actions;

	public FeedbackPageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		this.actions = new Actions(driver);
		PageFactory.initElements(driver, this);
	}

	// =========================
	// RECEIVED TAB
	// =========================
	@FindBy(xpath = "//button[@name='Received']")
	private WebElement receivedTab;

	// =========================
	// GIVEN TAB
	// =========================
	@FindBy(xpath = "//button[@name='Given']")
	private WebElement givenTab;

	// =========================
	// ACTION TAB
	// =========================
	@FindBy(xpath = "//button[@name='Action']")
	private WebElement actionTab;

	// =========================
	// FEEDBACK REQUEST TAB
	// =========================
	@FindBy(xpath = "//button[@name='Feedback Request(s)']")
	private WebElement feedbackRequestTab;

	// =========================
	// MY TEAM TAB
	// =========================
	@FindBy(xpath = "//button[@name='My Team']")
	private WebElement myTeamTab;

	// ==================================================
	// CLICK METHODS (WITH REFRESHED EXPECTED CONDITION)
	// ==================================================

	public void clickReceivedTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(receivedTab))).click();
		// actions.moveToElement(receivedTab).click().perform();
	}

	public void clickGivenTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(givenTab))).click();
		// actions.moveToElement(givenTab).click().perform();
	}

	public void clickActionTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(actionTab))).click();
		// actions.moveToElement(actionTab).click().perform();
	}

	public void clickFeedbackRequestTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(feedbackRequestTab))).click();
		// actions.moveToElement(feedbackRequestTab).click().perform();
	}

	public void clickMyTeamTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(myTeamTab))).click();
		// actions.moveToElement(myTeamTab).click().perform();
	}

	////// --------/////// Received

	// =========================
	// SEARCH BOX
	// =========================
	@FindBy(id = "SearchBox201")
	private WebElement feedbackSearchBox;

	// =========================
	// MODIFY COLUMNS ICON
	// =========================
	@FindBy(xpath = "//div[@id='EPMManagerViewDiv287']//button[@title='Modify Columns' or @aria-label='Settings']")
	private WebElement modifyColumnsButton;

	// ==================================================
	// ENTER TEXT METHOD
	// ==================================================
	public void enterSearchText(String searchText) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(feedbackSearchBox)));

		feedbackSearchBox.clear();
		feedbackSearchBox.sendKeys(searchText);
		feedbackSearchBox.sendKeys(Keys.ENTER);
	}

	// ==================================================
	// CLICK METHOD
	// ==================================================
	public void clickModifyColumns() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(modifyColumnsButton)));

		actions.moveToElement(modifyColumnsButton).click().perform();
	}

	/// ---- Given-----////

	@FindBy(id = "Epm360feedbackaGive-searchbox1")
	private WebElement searchTextBox;

	@FindBy(id = "react-select-4-input")
	private WebElement nameDropdownInput;

	@FindBy(id = "react-select-5-input")
	private WebElement departmentDropdownInput;

	@FindBy(id = "FDBKGIdForFilter")
	private WebElement clearFilterButton;

	@FindBy(id = "FDBKGIdForsaveFilter")
	private WebElement saveFilterButton;

	@FindBy(id = "FDBKGIdForview")
	private WebElement normalViewButton;

	@FindBy(id = "Epm360feedbackaGive-icon1")
	private WebElement modifyColumnButton;

	/*
	 * ========================================================= Enter Text Methods
	 * =========================================================
	 */

	public void givenEnterSearchText(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(searchTextBox)));
		searchTextBox.clear();
		searchTextBox.sendKeys(text);
	}

	/*
	 * ========================================================= Click Methods
	 * =========================================================
	 */

	public void clickClearFilter() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(clearFilterButton)));
		clearFilterButton.click();
	}

	public void clickSaveFilter() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveFilterButton)));
		saveFilterButton.click();
	}

	public void clickNormalView() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(normalViewButton)));
		normalViewButton.click();
	}

	public void clickModifyColumn() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(modifyColumnButton)));
		modifyColumnButton.click();
	}

	/*
	 * ========================================================= Get Value / Text
	 * Methods =========================================================
	 */

	public String getSearchTextValue() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(searchTextBox)));
		return searchTextBox.getAttribute("value").trim();
	}

	/*
	 * ========================================================= React Dropdown
	 * Selection (Actions) =========================================================
	 */

	public void selectNameFromDropdown(String name) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(nameDropdownInput)));

		actions.moveToElement(nameDropdownInput).click().sendKeys(name).pause(Duration.ofMillis(500))
				.sendKeys(Keys.ENTER).build().perform();
	}

	public void selectDepartmentFromDropdown(String department) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(departmentDropdownInput)));

		actions.moveToElement(departmentDropdownInput).click().sendKeys(department).pause(Duration.ofMillis(500))
				.sendKeys(Keys.ENTER).build().perform();
	}

	/*
	 * ========================================================= Checkbox / Radio
	 * Button (Generic) =========================================================
	 */

	public void selectCheckboxOrRadio(WebElement element) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(element)));

		if (!element.isSelected()) {
			element.click();
		}
	}

	//////////// -------------- Feedback ------------/////

	@FindBy(id = "Epm360feedbackaRequest-div31")
	private WebElement feedbackDropDownButton;

	public void clickFeedbackDropDownButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(feedbackDropDownButton)));
		feedbackDropDownButton.click();
	}

	// Contextual menu container (static state-based class)
	@FindBy(css = "div.ms-ContextualMenu.is-open")
	private WebElement contextualMenu;

	// Self option (unique visible text)
	@FindBy(xpath = "//span[text()='Self']")
	private WebElement selfOption;

	// My Team option (unique visible text)
	@FindBy(xpath = "//span[contains(@class,'ms-ContextualMenu') and text()='My Team']")
	private WebElement myTeamOption;

	/* ===================== Click Methods ===================== */

	public void clickSelf() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(selfOption))).click();
	}

	public void clickMyTeam() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(myTeamOption))).click();
	}

	@FindBy(xpath = "//div[@id='Epm360feedbackaRequest-div45']//input")
	private WebElement requestFeedbackFromInput;

	public String getRequestFeedbackFromInput() {
		return wait.until(ExpectedConditions.visibilityOf(requestFeedbackFromInput)).getAttribute("value");
	}

	@FindBy(id = "Epm360feedbackaRequest-select1")
	private WebElement selectTemplateDropdown;

	@FindBy(xpath = "//div[@id='Epm360feedbackaRequest-select1']//div[contains(@class,'singleValue')]")
	private WebElement getSelectedTemplate;

	public String getSelectedTemplate() {
		return wait.until(ExpectedConditions.visibilityOf(getSelectedTemplate)).getText();
	}

	/*
	 * ======================= Submit Button =======================
	 */

	///////// ---------- My Team - ------

	/*
	 * ===================================================== SELECT TEAM MEMBERS –
	 * MULTI SELECT DROPDOWN =====================================================
	 */

	@FindBy(id = "Epm360feedbackaRequest-select2")
	private WebElement selectTeamMembersDropdown;

	public void selectTeamMember(String value) {

		actions.moveToElement(selectTeamMembersDropdown).click().sendKeys(value).pause(Duration.ofSeconds(1))
				.sendKeys(Keys.ENTER).build().perform();

		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	/*
	 * ===================================================== SEND FEEDBACK REQUEST
	 * TO – CHECKBOXES =====================================================
	 */

	@FindBy(xpath = "//label[@for='Peers']")
	private WebElement peersCheckbox;

	@FindBy(xpath = "//label[@for='Reportee']")
	private WebElement reporteeCheckbox;

	@FindBy(xpath = "//label[@for='Manager']")
	private WebElement managerCheckbox;

	@FindBy(xpath = "//label[@for='ManagerofManager']")
	private WebElement managerOfManagerCheckbox;

	public void clickPeersCheckbox() {
		WebElement checkbox = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(peersCheckbox)));
		checkbox.click();
	}

	public void clickReporteeCheckbox() {
		WebElement checkbox = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(reporteeCheckbox)));
		checkbox.click();
	}

	public void clickManagerCheckbox() {
		WebElement checkbox = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(managerCheckbox)));
		checkbox.click();
	}

	public void clickManagerOfManagerCheckbox() {
		WebElement checkbox = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(managerOfManagerCheckbox)));
		checkbox.click();
	}

	public boolean isPeersCheckboxSelected() {
		WebElement checkbox = wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(peersCheckbox)));
		return checkbox.isSelected();
	}

	/*
	 * ===================================================== ADDITIONAL REQUEST –
	 * TEXTBOX =====================================================
	 */

	@FindBy(xpath = "//div[@id='Epm360feedbackaRequest-div67']//input[@class='cp-search-input']")
	private WebElement additionalRequestTextbox;

	public void enterAdditionalRequestTextbox(String ratingName) {
		wait.until(ExpectedConditions.visibilityOf(additionalRequestTextbox));
		additionalRequestTextbox.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		additionalRequestTextbox.sendKeys(ratingName);
	}

	public String getAdditionalRequestUserValue() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(additionalRequestTextbox)))
				.getAttribute("value");
	}

	/*
	 * ===================================================== ADDITIONAL REQUEST –
	 * SELECT TEMPLATE DROPDOWN
	 * =====================================================
	 */

	@FindBy(xpath = "//div[@id='Epm360feedbackaRequest-select3']//input")
	private WebElement SelectTemplateDropdown;

	public void clickTemplateDropdownForMyTeam() {
		wait.until(ExpectedConditions.visibilityOf(SelectTemplateDropdown));
		actions.moveToElement(SelectTemplateDropdown).click(SelectTemplateDropdown).build().perform();

	}

	@FindBy(xpath = "//div[@id='Epm360feedbackaRequest-select3']//div[contains(@class,'singleValue')]")
	private WebElement getSelectedTemplate2;

	public void selectSelectTemplateDropdown(String templateName) {

		actions.moveToElement(SelectTemplateDropdown).click().sendKeys(templateName).pause(Duration.ofSeconds(1))
				.sendKeys(Keys.ENTER).build().perform();

	}

	public String getSelectedTemplate2() {
		return wait.until(ExpectedConditions.visibilityOf(getSelectedTemplate2)).getText();
	}

	@FindBy(xpath = "//div[@id='Epm360feedbackaRequest-div3']//input")
	private WebElement employeeNameSearch;

	public void enterEmployeeNameSearch(String ratingName) {
		wait.until(ExpectedConditions.visibilityOf(employeeNameSearch));
		employeeNameSearch.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		employeeNameSearch.sendKeys(ratingName);
	}

	@FindBy(id = "Epm360feedbackaRequest-primarybutton1")
	private WebElement sendRequestButton;

	public void clickSendRequestButton() {
		wait.until(ExpectedConditions.elementToBeClickable(sendRequestButton)).click();
	}

	public void enterRequestFeedbackFromInput(String ratingName) {
		wait.until(ExpectedConditions.visibilityOf(requestFeedbackFromInput));
		requestFeedbackFromInput.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		requestFeedbackFromInput.sendKeys(ratingName);
	}

	@FindBy(id = "Epm360feedbackaRequest-primarybutton2")
	private WebElement submitButton;

	public void clickSubmitButton() {
		WebElement button = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(submitButton)));
		button.click();
	}

	@FindBy(xpath = "//div[@id='Epm360feedbackaRequest-div46']//div[contains(@class,'select__input-container')]")
	private WebElement selectTemplate;

	public void clickSelfFeedbackTemplateDropdown() {
		actions.moveToElement(selectTemplate).click(selectTemplate).build().perform();
	}
	public void selectFirstReactOption() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // wait for options
	    List<WebElement> options = wait.until(
	        ExpectedConditions.visibilityOfAllElementsLocatedBy(
	            By.xpath("//div[@role='option']")
	        )
	    );

	    // click first
	    if (!options.isEmpty()) {
	        options.get(0).click();
	    } else {
	        throw new RuntimeException("No options found");
	    }
	}
	public void selectTemplateDropdownRequestFeedback(String templateName) {
		driver.findElement(By.id("Epm360feedbackaRequest-select1")).click();
		
		selectFirstReactOption();
	}
	public void selectTemplateRole() {
		driver.findElement(By.id("Epm360feedbackaRequest-roleSelect")).click();
		
		selectFirstReactOption();
	}

	// Locators for various elements
	private By commentTextArea = By.xpath(".//textarea[@placeholder='Please enter description']"); // Text area for
																									// comments
	private By starRatingButtons = By
			.xpath(".//div[@id='Epm360feedbackaction-div42']//button[contains(@class,'ms-Rating-button')]");
	private By submitButtonFillForm = By.id("Epm360feedbackaction-primarybutton1"); // Submit button
	private By rowLabels = By.xpath("//div[contains(@class, 'ms-Grid-row')]"); // XPath for feedback rows

	// Method to fill feedback and submit
	public void fillFeedbackAndSubmit(int starCount) {
		// Initialize the data container (HashMap) to store data for each row
		Map<String, String> dataContainer = new HashMap<>();

		// Get all rows containing the feedback information (updated XPath)
		List<WebElement> rows = driver.findElements(rowLabels);

		// Iterate through each row and fill feedback
		for (WebElement row : rows) {
			try {
				// Get the label for each row (e.g., Question/Category)
				String label = row.findElement(By.xpath(".//label")).getText(); // Updated XPath to find label directly

				// Create a random comment
				String comment = "Comment " + RandomStringUtils.randomAlphabetic(10);

				// Locate and interact with the comment box (updated XPath)
				WebElement commentBox = row.findElement(commentTextArea);
				wait.until(ExpectedConditions.visibilityOf(commentBox)); // Ensure the comment box is visible
				commentBox.clear();
				commentBox.sendKeys(comment); // Send the comment text

				// Select the appropriate star rating (0 to 5 stars)

				// Store the label, comment, and star rating in the data container
				dataContainer.put(label, "Comment: " + comment + ", Star Rating: " + starCount);

				// Log the information (optional)
				System.out.println("Filled feedback for: " + label);
				System.out.println("Comment: " + comment + " | Star Rating: " + starCount);

			} catch (Exception e) {
				System.out.println("Error while filling feedback for row: " + e.getMessage());
			}
		}

		// After filling feedback for all rows, click the submit button
		WebElement submitBtn = driver.findElement(submitButtonFillForm);
		wait.until(ExpectedConditions.elementToBeClickable(submitBtn));
		if ((driver.findElements(By.xpath("//div[contains(@class,'ms-RatingStar-root')]//button[contains(@id,'-star-')]")).size() != 0))

		{
			selectRatingForAllRows(starCount);// Wait for the button to be clickable

		}

		submitBtn.click();

		// Log data container (optional)
		System.out.println("Data collected: " + dataContainer);
	}

	// Method to select the star rating for a row

	public void selectRatingForAllRows(int stars) {

		if (stars < 1 || stars > 5) {
			throw new IllegalArgumentException("Stars must be between 1 and 5");
		}

		Actions actions = new Actions(driver);

		// Wait until at least one rating group is visible
		wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//div[contains(@class,'ms-RatingStar-root')]")));

		// Get all rating groups (each row)
		List<WebElement> ratingGroups = driver.findElements(By.xpath("//div[contains(@class,'ms-RatingStar-root')]"));

		for (WebElement group : ratingGroups) {

			// Find all stars inside that row
			List<WebElement> starButtons = group.findElements(By.xpath(".//button[contains(@id,'-star-')]"));

			// Index = stars - 1 (because 0 based index)
			WebElement starToSelect = starButtons.get(stars - 1);

			wait.until(ExpectedConditions.elementToBeClickable(starToSelect));

			actions.moveToElement(starToSelect).pause(Duration.ofMillis(2000)).click().perform();
		}
	}

	private By templateSearch = By.xpath("//input[@placeholder='Template Name']");

	public void enterTemplateSearchInput(String input) {
		WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(templateSearch));
		el.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		el.sendKeys(input);
	}

}
