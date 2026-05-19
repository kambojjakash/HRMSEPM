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

public class OneOnOnePageObject {

	private WebDriver driver;
	private WebDriverWait wait;
	private Actions actions;

	public OneOnOnePageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		this.actions = new Actions(driver);
		PageFactory.initElements(driver, this);
	}

	/*
	 * ======================= Pivot Tabs =======================
	 */

	@FindBy(xpath = "//div[@id='EPMNewMeeting-div13']//button[@role='tab' and @name='Meetings']")
	private WebElement meetingsTab;

	@FindBy(xpath = "//div[@id='EPMNewMeeting-div13']//button[@role='tab' and @name='My Tasks']")
	private WebElement myTasksTab;

	//// Search

	@FindBy(xpath = "//div[@id='EPMMyTask-div12']//input")
	private WebElement taskSearch;

	public void entertaskSearch(String text) {
		wait.until(ExpectedConditions.visibilityOf(taskSearch));
		taskSearch.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		taskSearch.sendKeys(text);
	}

	@FindBy(xpath = "//div[@id='EPMTaskList-div32']//input")
	private WebElement meetingTitleSearch;

	public void enterMeetingTitleSearch(String text) {
		wait.until(ExpectedConditions.elementToBeClickable(meetingTitleSearch));
		meetingTitleSearch.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		meetingTitleSearch.sendKeys(text);
	}

	/*
	 * ======================= Command Bar Buttons =======================
	 */

	@FindBy(xpath = "//div[@id='EPMNewMeeting-div15']//button[contains(@class,'AddMeeting') and @title='New']")
	private WebElement newMeetingButton;

	@FindBy(xpath = "//div[@id='EPMNewMeeting-div16']//button[@title='Modify Columns']")
	private WebElement modifyColumnsButton;

	/*
	 * ======================= Click Actions =======================
	 */

	public void clickMeetingsTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(meetingsTab)));
		actions.moveToElement(meetingsTab).click(meetingsTab).build().perform();
	}

	public void clickMyTasksTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(myTasksTab))).click();
	}

	public void clickNewMeetingButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(newMeetingButton))).click();
	}

	public void clickModifyColumnsButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(modifyColumnsButton))).click();
	}

	/*
	 * ========================= Text Fields =========================
	 */

	@FindBy(id = "EPMNewMeeting-textfield1")
	private WebElement meetingTitleInput;

	public void enterMeetingTitle(String title) {
		WebElement el = wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(meetingTitleInput)));
		el.clear();
		el.sendKeys(title);
	}

	public String getMeetingTitle() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(meetingTitleInput)))
				.getAttribute("value");
	}

	/*
	 * ========================= People Picker =========================
	 */

	@FindBy(xpath = "//input[@placeholder='Meeting with..']")
	private WebElement peoplePickerInput;

	public void enterMeetingWith(String name) {
		WebElement el = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(peoplePickerInput)));
		el.sendKeys(name);
		el.sendKeys(Keys.ENTER);
	}

	/*
	 * ========================= Date Pickers (Read-only text)
	 * =========================
	 */

	@FindBy(id = "DatePicker379-label")
	private WebElement startDateText;

	@FindBy(id = "DatePicker386-label")
	private WebElement endDateText;

	public String getStartDate() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(startDateText))).getText();
	}

	public String getEndDate() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(endDateText))).getText();
	}

	/*
	 * ========================= Checkbox =========================
	 */

	@FindBy(id = "Reoccurance")
	private WebElement recurrenceCheckbox;

	public void toggleRecurrence() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(recurrenceCheckbox))).click();
	}

	public boolean isRecurrenceChecked() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(recurrenceCheckbox)))
				.isSelected();
	}

	/*
	 * ========================= Button =========================
	 */

	@FindBy(id = "EPMNewMeeting-primarybtton1")
	private WebElement sendButton;

	public void clickSend() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(sendButton))).click();
	}

	// ✅ Meeting Template dropdown clickable area
	@FindBy(xpath = "//div[@id='EPMNewMeeting-div25']//div[contains(@class,'css-12wtn30-control')]")
	private WebElement meetingTemplateDropdown;

	// ✅ Selected Meeting Template text
	@FindBy(xpath = "//div[@id='EPMNewMeeting-div25']//div[contains(@class,'singleValue')]")
	private WebElement selectedMeetingTemplateText;

	// 🔹 Click Meeting Template dropdown
	public void clickMeetingTemplateDropdown() {

		wait.until(ExpectedConditions.elementToBeClickable(meetingTemplateDropdown));

		actions.moveToElement(meetingTemplateDropdown).click().perform();
	}

	// 🔹 Get selected Meeting Template
	public String getSelectedMeetingTemplate() {

		wait.until(ExpectedConditions.visibilityOf(selectedMeetingTemplateText));
		return selectedMeetingTemplateText.getText();
	}

	@FindBy(xpath = "//div[@id='EPMNewMeeting-div33']//div[contains(@id,'DatePicker')]")
	private WebElement startTimeDatePicker;

	@FindBy(xpath = "//div[@id='EPMNewMeeting-div38']//div[contains(@id,'DatePicker')]")
	private WebElement endTimeDatePicker;

	public String getStartTimeDatePicker() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(startTimeDatePicker)));
		return startTimeDatePicker.getText().trim();
	}

	public String getEndTimeDatePicker() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(endTimeDatePicker)));
		return endTimeDatePicker.getText().trim();
	}

	public void clickStartTimeDatePicker() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(startTimeDatePicker)));
		startTimeDatePicker.click();
	}

	public void clickEndTimeDatePicker() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(endTimeDatePicker)));
		endTimeDatePicker.click();
	}

	// ✅ Start Time dropdown clickable area
	@FindBy(xpath = "//div[@id='EPMNewMeeting-div34']//div[contains(@class,'css-12wtn30-control')]")
	private WebElement startTimeDropdown;

	// ✅ Selected Start Time text
	@FindBy(xpath = "//div[@id='EPMNewMeeting-div34']//div[contains(@class,'singleValue')]")
	private WebElement selectedStartTimeText;

	// 🔹 Click Start Time dropdown

	// 🔹 Get selected Start Time
	public String getSelectedStartTime() {

		wait.until(ExpectedConditions.visibilityOf(staerTimeDropdown));
		return staerTimeDropdown.getAttribute("value");
	}

	// ✅ End Time dropdown clickable area
	@FindBy(xpath = "//div[@id='EPMNewMeeting-div34']//input")
	private WebElement staerTimeDropdown;

	// ✅ Selected End Time text
	@FindBy(xpath = "//div[@id='EPMNewMeeting-div39']//input")
	private WebElement endTimeDropdown;

	// 🔹 Click End Time dropdown
//    public void clickEndTimeDropdown() {
//
//        wait.until(ExpectedConditions.elementToBeClickable(endTimeDropdown));
//
//        actions
//                .moveToElement(endTimeDropdown)
//                .click()
//                .perform();
//    }
//    

	public void clickStartTimeDropdown(String time) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(staerTimeDropdown))).click();

		staerTimeDropdown.sendKeys(time);
		staerTimeDropdown.sendKeys(Keys.ENTER);
	}

	public void clickEndTimeDropdown(String time) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(endTimeDropdown))).click();

		endTimeDropdown.sendKeys(time);
		endTimeDropdown.sendKeys(Keys.ENTER);
	}

	// 🔹 Get selected End Time
	public String getSelectedEndTime() {

		wait.until(ExpectedConditions.visibilityOf(endTimeDropdown));
		return endTimeDropdown.getAttribute("value");
	}

	@FindBy(xpath = "(//div[@id='EPMNewMeeting-div93']//button[@title='Add New points'])[1]")
	private WebElement talkingPointAddButton;

	@FindBy(xpath = "(//div[@id='EPMNewMeeting-div93']//button[@title='Add New points'])[2]")
	private WebElement actionPointAddButton;

	@FindBy(xpath = "(//div[@id='EPMNewMeeting-div93']//button[@title='Add New points'])[3]")
	private WebElement agendaSettingAddButton;

	public void clickTalkingPointAddButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(talkingPointAddButton)));
		talkingPointAddButton.click();
	}

	public void clickActionPointAddButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(actionPointAddButton)));
		actionPointAddButton.click();
	}

	public void clickAgendaSettingAddButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(agendaSettingAddButton)));
		agendaSettingAddButton.click();
	}

	public void assignUserAndDateForAllRows(String userName, String dateText) {

		int rowCount = getActionPointRowCount();

		for (int i = 0; i < rowCount; i++) {

			// Click persona (optional but safe)
			WebElement persona = wait
					.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(personaByRow(i))));
			persona.click();

			// Enter & select user
			WebElement assignInput = wait.until(ExpectedConditions
					.refreshed(ExpectedConditions.visibilityOfElementLocated(assignTaskInputByRow(i))));
			assignInput.click();
			assignInput.clear();
			assignInput.sendKeys(userName);

			By userOption = By.xpath("//div[contains(@class,'cp-search-menu')]//span[text()='" + userName + "']");

			WebElement user = wait
					.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(userOption)));
			user.click();

			// Select date
			WebElement dateField = wait
					.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(datePickerByRow(i))));
			dateField.click();

			By dateValue = By.xpath("//div[contains(@class,'ms-DatePicker')]//span[text()='" + dateText + "']");

			WebElement date = wait
					.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(dateValue)));
			date.click();
		}
	}

	private By personaByRow(int rowIndex) {
		return By
				.xpath("//div[@id='EPMNewMeeting-div93']//div[contains(@class,'poitpersona')][@id='" + rowIndex + "']");
	}

	private By assignTaskInputByRow(int rowIndex) {
		return By.xpath("//div[@id='EPMNewMeeting-div93']//textarea[@id='" + rowIndex
				+ "']/following::input[contains(@class,'cp-search-input')][1]");
	}

	private By datePickerByRow(int rowIndex) {
		return By.xpath(
				"//div[@id='EPMNewMeeting-div93']//div[@class='ms-DatePicker']//div[@id='" + rowIndex + "-label']");
	}

	private int getActionPointRowCount() {
		return driver.findElements(By.xpath("//div[@id='EPMNewMeeting-div93']//button[@title='Add New points']"))
				.size();
	}

	@FindBy(xpath = "//label[@id='PMDragdropAttch-label1']")
	private WebElement attachmentText;

	public String getAttachmentText() {

		wait.until(ExpectedConditions.visibilityOf(attachmentText));
		return attachmentText.getText();
	}

	@FindBy(xpath = "//div[contains(@id,'Panel') and contains(@id,'headerText')]")
	private WebElement panelHeader;

	public String getPanelHeader() {

		wait.until(ExpectedConditions.visibilityOf(panelHeader));
		return panelHeader.getText().trim();
	}

	// Meeting Date (Desktop)
	@FindBy(xpath = "//div[contains(@class,'TimeDetilDESKTOP')]//i[@data-icon-name='Calendar']/parent::label")
	private WebElement meetingDateLabel;

	// Meeting Time
	@FindBy(xpath = "//div[contains(@class,'TimeDetilDESKTOP')]//i[@data-icon-name='Clock']/parent::label")
	private WebElement meetingTimeLabel;

	// Meeting Duration
	@FindBy(xpath = "//div[contains(@class,'TimeDetilDESKTOP')]//label[contains(text(),'hour')]")
	private WebElement meetingDurationLabel;

	// First Participant Name
	@FindBy(xpath = "(//div[contains(@class,'TimeDetilDESKTOP')]//div[@class='EPM-Persoan-User-Details']//div[@style][1])[2]")
	private WebElement firstParticipantName;

	// Second Participant Name
	@FindBy(xpath = "(//div[@id='EPMTaskList-div74']//div[@class='EPM-Persoan-User-Details']//div[@style][1])[2]")
	private WebElement secondParticipantName;

	// ========================
	// Cleaned Getter Methods
	// ========================

	public String getMeetingDate() {
		wait.until(ExpectedConditions.visibilityOf(meetingDateLabel));
		String rawText = meetingDateLabel.getText();

		// Keep only numbers and '/'
		return rawText.replaceAll("[^0-9/]", "").trim();
	}

	public String getMeetingTime() {
		wait.until(ExpectedConditions.visibilityOf(meetingTimeLabel));
		String rawText = meetingTimeLabel.getText();

		// Keep only time characters
		return rawText.replaceAll("[^0-9: apmAPM]", "").replaceAll("\\s+", " ").trim().toLowerCase();
	}

	public String getMeetingDuration() {
		wait.until(ExpectedConditions.visibilityOf(meetingDurationLabel));
		String rawText = meetingDurationLabel.getText();

		return rawText.replaceAll("[^\\x00-\\x7F]", "") // remove hidden unicode icons
				.replaceAll("\\s+", " ").trim();
	}

	public String getFirstParticipantName() {
		wait.until(ExpectedConditions.visibilityOf(firstParticipantName));
		String rawText = firstParticipantName.getText();

		// Extract only first line (remove designation)
		return rawText.replaceAll("[^\\x00-\\x7F]", "").split("\\n")[0].trim();
	}

	public String getSecondParticipantName() {
		wait.until(ExpectedConditions.visibilityOf(secondParticipantName));
		String rawText = secondParticipantName.getText();

		// Extract only first line (remove designation)
		return rawText.replaceAll("[^\\x00-\\x7F]", "").split("\\n")[0].trim();
	}

	private By cancelMeetingIcon = By.xpath("//span[normalize-space()='Cancel']");
	private By rescheduleButton = By.id("EPMMeetingUpdate-primarybutton1");
	private By cancelMeetingButton = By.id("EPMMeetingUpdate-defaultbutton2");
	private By editMeetingIcon = By.id("EPMReviewDashbord-ActionButton10");

	public void clickCancelMeetingIcon() {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(cancelMeetingIcon));
		element.click();
	}

	public void clickRescheduleButton() {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(rescheduleButton));
		element.click();
	}

	public void clickCancelMeetingButton() {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(cancelMeetingButton));
		element.click();
	}

	public void clickEditMeetingIcon() {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(editMeetingIcon));
		element.click();
	}

	private By saveAsDraftButton = By.id("EPMOneOnOneAllTemplate-Defaultbutton2");

	public void clickSaveAsDraft() {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(saveAsDraftButton));
		element.click();

	}
	
	
	
	///////////// Reschedule page /////////////////
	
	
	public class OneOnOneEditPage {

	    WebDriver driver;

	    public OneOnOneEditPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // ===== Start Date =====
	    @FindBy(id = "EPMMeetingUpdate-datepicker2-label")
	    WebElement startDatePicker;

	    // ===== Start Time Dropdown =====
	    @FindBy(xpath = "//div[@id='EPMMeetingUpdate-selelt2']//div[contains(@class,'singleValue')]")
	    WebElement startTimeDropdown;

	    // ===== End Date =====
	    @FindBy(id = "EPMMeetingUpdate-datepicker5-label")
	    WebElement endDatePicker;

	    // ===== End Time Dropdown =====
	    @FindBy(xpath = "//div[@id='EPMMeetingUpdate-selelt3']//div[contains(@class,'singleValue')]")
	    WebElement endTimeDropdown;

	    // ===== Talking Point =====
	    @FindBy(xpath = "(//input[contains(@class,'inpt-for-keyup')])[1]")
	    WebElement talkingPointInput;

	    // ===== Action Point =====
	    @FindBy(xpath = "(//input[contains(@class,'inpt-for-keyup')])[2]")
	    WebElement actionPointInput;

	    // ===== Notes (Quill Editor) =====
	    @FindBy(xpath = "//div[@class='ql-editor']")
	    WebElement notesEditor;

	    // ===== Recurrence Checkbox =====
	    @FindBy(id = "Reoccurance")
	    WebElement recurrenceCheckbox;

	    // ===== Reschedule Button =====
	    @FindBy(id = "EPMMeetingUpdate-primarybutton1")
	    WebElement rescheduleButton;

	    // ===== Cancel Meeting Button =====
	    @FindBy(id = "EPMMeetingUpdate-defaultbutton2")
	    WebElement cancelMeetingButton;
	}
	
	
	
	
	///////////// Reschedule meeting ///////////////
	
	
	// ===== EDIT START DATE =====
	@FindBy(id = "EPMMeetingUpdate-datepicker2-label")
	WebElement editStartDatePicker;

	// ===== EDIT END DATE =====
	@FindBy(id = "EPMMeetingUpdate-datepicker5-label")
	WebElement editEndDatePicker;

	// ===== START TIME DROPDOWN =====
	@FindBy(xpath = "//div[@id='EPMMeetingUpdate-div16']//input")
	WebElement editStartTimeDropdown;

	// ===== END TIME DROPDOWN =====
	@FindBy(xpath = "//div[@id='EPMMeetingUpdate-div21']//input")
	WebElement editEndTimeDropdown;

	// ===== TALKING POINT INPUT =====
	@FindBy(xpath = "(//input[@class='inpt-for-keyup'])[1]")
	WebElement editTalkingPointInput;

	// ===== ACTION POINT INPUT =====
	@FindBy(xpath = "(//input[@class='inpt-for-keyup'])[2]")
	WebElement editActionPointInput;

	// ===== RECURRENCE CHECKBOX =====
	@FindBy(id = "Reoccurance")
	WebElement editRecurrenceCheckbox;

	// ===== NOTES (QUILL EDITOR) =====
	@FindBy(xpath = "//div[@id='EPMMeetingUpdate-reactquill1']//p")
	WebElement editNotesEditor;

	// ===== RESCHEDULE BUTTON =====
	@FindBy(id = "EPMMeetingUpdate-primarybutton1")
	WebElement editRescheduleButton;
	
	
	
	
	public void editClickStartDatePicker() {
	    wait.until(ExpectedConditions.elementToBeClickable(editStartDatePicker)).click();
	}

	public void editClickEndDatePicker() {
	    wait.until(ExpectedConditions.elementToBeClickable(editEndDatePicker)).click();
	}

	public void editSelectStartTime(String startTime) {
	  
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(editStartTimeDropdown))).click();

		editStartTimeDropdown.sendKeys(startTime);
		editStartTimeDropdown.sendKeys(Keys.ENTER);
	      
	    
	}

	public void editSelectEndTime(String endTime) { 
	    
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(editEndTimeDropdown))).click();

		editEndTimeDropdown.sendKeys(endTime);
		editEndTimeDropdown.sendKeys(Keys.ENTER);
	}

	public void editEnterTalkingPoint(String text) {
	    wait.until(ExpectedConditions.visibilityOf(editTalkingPointInput)).click();
	    editTalkingPointInput.sendKeys(Keys.CONTROL + "a");
	    editTalkingPointInput.sendKeys(Keys.DELETE);
	    editTalkingPointInput.sendKeys(text);
	}

	public void editEnterActionPoint(String text) {
	    wait.until(ExpectedConditions.visibilityOf(editActionPointInput)).click();
	    editActionPointInput.sendKeys(Keys.CONTROL + "a");
	    editActionPointInput.sendKeys(Keys.DELETE);
	    editActionPointInput.sendKeys(text);
	}

	public void editEnterNotes(String notes) {
	    wait.until(ExpectedConditions.visibilityOf(editNotesEditor)).click();
	    editNotesEditor.sendKeys(Keys.CONTROL + "a");
	    editNotesEditor.sendKeys(Keys.DELETE);
	    editNotesEditor.sendKeys(notes);
	}

	public void editToggleRecurrence() {
	    wait.until(ExpectedConditions.elementToBeClickable(editRecurrenceCheckbox)).click();
	}

	public void editClickReschedule() {
	    wait.until(ExpectedConditions.elementToBeClickable(editRescheduleButton)).click();
	}
	
	
	
	
	
	
	//////////////// Save Form or Draft
	
	
	
	// Meeting Title
	@FindBy(id = "EPMNewMeeting-textfield1")
	WebElement meetingTitleInputSaveForm;

	// Meeting Template (selected value)
	@FindBy(css = "#EPMNewMeeting-div25 .css-1pjb0v-singleValue")
	WebElement meetingTemplateValue;

	// Participant Name (People picker - first selected user)
	@FindBy(css = ".cp-selected-item .cp-selected-name")
	WebElement participantName;

	// Start Date
	@FindBy(id = "DatePicker1294-label")
	WebElement startDate;

	// End Date
	@FindBy(id = "DatePicker1301-label")
	WebElement endDate;

	// Start Time
	@FindBy(css = "#EPMNewMeeting-div34 .css-1pjb0v-singleValue")
	WebElement startTime;

	// End Time
	@FindBy(css = "#EPMNewMeeting-div39 .css-1pjb0v-singleValue")
	WebElement endTime;

	// Talking Point textarea (first one)
	@FindBy(xpath = "(//textarea[contains(@class,'Textarea')])[1]")
	WebElement talkingPoint;

	// Action Point textarea
	@FindBy(xpath = "(//textarea[contains(@class,'Textarea')])[2]")
	WebElement actionPoint;

	// Notes (Quill editor)
	@FindBy(css = ".ql-editor")
	WebElement notesText;

	// Attachment file name
	@FindBy(css = ".AttachFileLabel")
	WebElement attachmentName;

	
	
	public String getMeetingTitleSaveForm() {
	    return meetingTitleInputSaveForm.getAttribute("value").trim();
	}

	public String getMeetingTemplateSaveForm() {
	    return meetingTemplateValue.getText().trim();
	}

	public String getParticipantNameSaveForm() {
	    return participantName.getText().trim();
	}

	public String getStartDateSaveForm() {
	    return startDate.getText().trim();
	}

	public String getEndDateSaveForm() {
	    return endDate.getText().trim();
	}

	public String getStartTimeSaveForm() {
	    return startTime.getText().trim();
	}

	public String getEndTimeSaveForm() {
	    return endTime.getText().trim();
	}

	public String getTalkingPointSaveForm() {
	    return talkingPoint.getAttribute("value").trim();
	}

	public String getActionPointSaveForm() {
	    return actionPoint.getAttribute("value").trim();
	}

	public String getNotesSaveForm() {
	    return notesText.getText().trim();
	}

	public String getAttachmentNameSaveForm() {
	    return attachmentName.getText().trim();
	}
	
	
	
	
	
	

}
