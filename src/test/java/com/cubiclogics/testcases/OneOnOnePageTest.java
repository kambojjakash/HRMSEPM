package com.cubiclogics.testcases;

import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterGroups;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.AppraisalCyclePageObject;
import com.cubiclogics.pageobjects.HomeMainTabsPageObject;
import com.cubiclogics.pageobjects.HomePageObject;
import com.cubiclogics.pageobjects.KPICycleReviewPageObject;
import com.cubiclogics.pageobjects.KRAModuleSectionPageObject;
import com.cubiclogics.pageobjects.ManagerViewPageObject;
import com.cubiclogics.pageobjects.ModulesPageObject;
import com.cubiclogics.pageobjects.OneOnOnePageObject;
import com.cubiclogics.pageobjects.OneOnOneTemplatePageObject;
import com.cubiclogics.pageobjects.PraisePageObject;
import com.cubiclogics.pageobjects.RatingsPageObject;
import com.cubiclogics.pageobjects.User_SelfReviewPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

import io.github.bonigarcia.wdm.WebDriverManager;

@Listeners(listeners.TestListener.class)
public class OneOnOnePageTest extends Base {

	public OneOnOnePageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	private KRAModuleSectionPageObject kRAModuleSectionPage2;
	private Helper helper2;

	private LoginPageTest loginpagetest2;
	//private Utils utils2;
	private static ThreadLocal<Utils> utils2 = new ThreadLocal<>();
	private DetailListReader detaillistreader2;
	private PraisePageObject praisePage2;
	private WebDriver driver2;
	private OneOnOnePageObject oneOnOnePage2;
	private Actions actions2;
	private WebDriverWait wait2;

	private KRAModuleSectionPageObject kRAModuleSectionPage3;
	private Helper helper3;
	private LoginPageTest loginpagetest3;
	private Utils utils3;

	
	
	private DetailListReader detaillistreader3;
	private PraisePageObject praisePage3;
	private WebDriver driver3;
	private User_SelfReviewPageObject userselfreviewpageobject3;
	private ManagerViewPageObject managerViewPage;
	private Actions actions3;
	private WebDriverWait wait3;
	private OneOnOnePageObject oneOnOnePage3;

	private Helper helper4;
	private LoginPageTest loginpagetest4;
	private Utils utils4;
	private DetailListReader detaillistreader4;
	private PraisePageObject praisePage4;
	private WebDriver driver4;
	private OneOnOnePageObject oneOnOnePage4;
	private ModulesPageObject modulePage4;
	private Actions actions4;
	private WebDriverWait wait4;
	private HomeMainTabsPageObject homeMainTabsPage4;
	private OneOnOneTemplatePageObject templatePage4;

	private String meetingTitle;
	private String startDate;
	private String startTime;
	private String endTime;

	private Map<String, String> datacontainer;

	@BeforeMethod(alwaysRun = true)
	public void setupTest(Method method, ITestResult result) {

		// ✅ Assign correct driver based on group
		if (method.isAnnotationPresent(Test.class)) {

			Test test = method.getAnnotation(Test.class);

			if (Arrays.asList(test.groups()).contains("user")) {
				result.setAttribute("driver", driver2);
			} else if (Arrays.asList(test.groups()).contains("manager")) {
				result.setAttribute("driver", driver3);
			} else if (Arrays.asList(test.groups()).contains("hRHeadAdmin")) {
				result.setAttribute("driver", driver4);
			}

//			else {
//				result.setAttribute("driver", getDriver()); // admin/default
//			}
		}
	}

	@BeforeGroups("user")
	public void launchUser(ITestContext context) throws IOException, InterruptedException {

		this.driver2 = createDriver();
		context.setAttribute("WebDriver2", driver2);
		
		utils2.set(new Utils(driver2)); // ✅ SET
		//utils2 = new Utils(driver2);

		helper2 = new Helper(driver2);
		actions2 = new Actions(driver2);
		detaillistreader2 = new DetailListReader(driver2);
		this.wait2 = new WebDriverWait(driver2, Duration.ofSeconds(30));
		oneOnOnePage2 = new OneOnOnePageObject(driver2);
		loginpagetest2 = new LoginPageTest();
		loginpagetest2.loginToApplication(driver2, ConfigProp.UserEmailId.getKey(), ConfigProp.UserPassword.getKey());

	}

	public void launchManager(ITestContext context) throws IOException, InterruptedException {
		this.driver3 = createDriver();
		context.setAttribute("WebDriver3", driver3);
		loginpagetest3 = new LoginPageTest();
		wait3 = new WebDriverWait(driver3, Duration.ofSeconds(30));
		helper3 = new Helper(driver3);
		utils3 = new Utils(driver3);
		actions3 = new Actions(driver3);
		// datacontainer = new HashMap<String, String>();
		detaillistreader3 = new DetailListReader(driver3);
		oneOnOnePage3 = new OneOnOnePageObject(driver3);
		loginpagetest3.loginToApplication(driver3, ConfigProp.ManagerEmailId.getKey(),
				ConfigProp.ManagerEmailPassword.getKey());

	}

	@BeforeGroups("hRHeadAdmin")
	public void launchHRHeadAdmin(ITestContext context) throws IOException, InterruptedException {

		this.driver4 = createDriver();
		context.setAttribute("WebDriver4", driver4);
		loginpagetest4 = new LoginPageTest();
		wait4 = new WebDriverWait(driver4, Duration.ofSeconds(30));
		helper4 = new Helper(driver4);
		utils4 = new Utils(driver4);
		actions4 = new Actions(driver4);
		 templatePage4 = new OneOnOneTemplatePageObject(driver4);

		// datacontainer = new HashMap<String, String>();
		detaillistreader4 = new DetailListReader(driver4);
		oneOnOnePage4 = new OneOnOnePageObject(driver4);
		modulePage4 = new ModulesPageObject(driver4);
		homeMainTabsPage4 = new HomeMainTabsPageObject(driver4);
		loginpagetest4.loginToApplication(driver4, ConfigProp.HRHeadAdminEmailId.getKey(),
				ConfigProp.HRHeadAdminEmailPassword.getKey());

	}

	@Test(priority = 1, groups = "hRHeadAdmin")
	public void enable_OneOnOne_And_Validate() throws InterruptedException {

		helper4.visitHome();

		utils4.waitTillShimmerDisappear();
		if (!utils4.displayCheck(homeMainTabsPage4.oneOnOneTab))

		{
			helper4.visitModulePage();
			utils4.waitTillShimmerDisappear();

			if (!modulePage4.isOneOnOneToggleOn()) {
				modulePage4.toggleOneOnOne();
				modulePage4.clickSave();

				softassert.assertTrue(utils4.actionompletedalert(), "Alert is not displayed");
			}

			helper4.visitModulePage();
			utils4.waitTillShimmerDisappear();
			softassert.assertTrue(modulePage4.isOneOnOneToggleOn(), "One-on-One toggle is not in enabled state");

			helper4.vistToHome();
			utils4.waitTillShimmerDisappear();

			softassert.assertFalse(utils4.displayCheck(homeMainTabsPage4.oneOnOneTab),
					"1:1 tab is not displaying on Home page");

			softassert.assertAll();

		}
	}

	public void fillOneAndOneForm() throws InterruptedException

	{
		helper4.visitToOneOnOneMeetings();

		utils4.waitTillShimmerDisappear2();
		oneOnOnePage4.clickNewMeetingButton();
		Thread.sleep(2000);
		meetingTitle = "1:1 Meeting" + RandomStringUtils.randomAlphabetic(10);
		startDate = utils4.generateRandomFutureDate(15);
		startTime = "10:00 AM";
		endTime = "11:30 AM";

		oneOnOnePage4.clickMeetingsTab();

		Thread.sleep(2000);
		oneOnOnePage4.enterMeetingTitle(meetingTitle);
		oneOnOnePage4.enterMeetingWith(ConfigProp.UserEmailId.getKey());

		utils4.selectUserFromSuggestionDropdown(ConfigProp.UserEmailId.getKey());

		String selectedstartdate = oneOnOnePage4.getStartTimeDatePicker();

		String selectedenddate = oneOnOnePage4.getEndTimeDatePicker();

		softassert.assertEquals(selectedstartdate, selectedenddate, "Date should be same");

		oneOnOnePage4.clickMeetingTemplateDropdown();

		utils4.selectDropDownOptionByIndex(0);

		oneOnOnePage4.clickStartTimeDatePicker();

		utils4.selectDate(startDate);
		oneOnOnePage4.clickStartTimeDropdown(startTime);

		oneOnOnePage4.clickEndTimeDropdown(endTime);

		// oneOnOnePage4.assignUserAndDateForAllRows(actionPointAssignee, dueDate);

		utils4.uploadBulkFile(ConfigProp.SampleExcelFile.getKey());

	}

/*	@Test(priority = 1)
	public void fill_OneOnOneTemplateForm_And_Validate_On_OneOnOne_ScheduleMeetingPage() throws InterruptedException {
		helper4.visitToOneOnOneTemplate();
		templatePage4.clickCreateNewTemplateButton();
		oneOnOneTemplateName = "1:1 Template" + RandomStringUtils.randomAlphabetic(10);
		String talkingpointText = "Talking Point" + RandomStringUtils.randomAlphabetic(10);
		String actionpointText = "Action Point" + RandomStringUtils.randomAlphabetic(10);
		String sectionpointText = "New action Point" + RandomStringUtils.randomAlphabetic(10);
		String notesText = "Notes" + RandomStringUtils.randomAlphabetic(10);

		templatePage4.enterTemplateName(oneOnOneTemplateName);

		// Fill Talking Point(s)
		templatePage4.enterTalkingPointtext(talkingpointText);

		// Fill Action Point(s)
		templatePage4.enterActionPointtext(actionpointText);

		// Fill New Section Talking Point(s)
		templatePage4.clickNewPointSectionPointPlusIcon();
		templatePage4.enterNewSectionTalkingPointtext(sectionpointText);

		// Fill Notes\
		Thread.sleep(2000);
		templatePage4.enterNotes(notesText);

		// Click on the 'Create' button to submit the form
		templatePage4.clickCreateButton();

		softassert.assertTrue(utils4.actionompletedalert(), "Action completed alert not shown");
		utils4.waitTillAlertDisappear();
		Thread.sleep(2000);
		templatePage4.enterSearchTemplateName(oneOnOneTemplateName);
		Thread.sleep(2000);

		String addedTemplateName = detaillistreader4
				.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneTemplatePageId.getKey(), 1, "Name");

		softassert.assertEquals(addedTemplateName, oneOnOneTemplateName,
				"One on One Template Name is not matching in detail list");
		Thread.sleep(2000);

		utils4.clickFirstRowPencilIcon2(ConfigProp.OneonOneTemplatePageId.getKey());// Wait for the action to complete
																					// (use appropriate wait conditions
		Thread.sleep(2000); // in production)

		softassert.assertEquals(templatePage4.getUpdateTemplateName(), oneOnOneTemplateName);

		softassert.assertEquals(templatePage4.getTalkingPointValue(), talkingpointText);

		softassert.assertEquals(templatePage4.getActionPointValue(), actionpointText);

		softassert.assertEquals(templatePage4.getSectionTalkingPointValue(), sectionpointText);

		softassert.assertEquals(templatePage4.getUpdateNotesText(), notesText);

		helper4.visitToOneOnOneMeetings();

		utils4.waitTillShimmerDisappear2();
		oneOnOnePage4.clickNewMeetingButton();
		Thread.sleep(2000);
		oneOnOnePage4.clickMeetingTemplateDropdown();
		softassert.assertTrue(utils4.verifyDropDownListItems(addedTemplateName),
				"Added 1:1 template is not appeared on the Schedule 1:1 page");

		softassert.assertAll();

	} */

	@Test(priority = 2, groups = "hRHeadAdmin")
	public void create_OneOnOneMeeting_With_Users_By_HR() throws InterruptedException, IOException {

		fillOneAndOneForm();
		Thread.sleep(500);
		oneOnOnePage4.clickSend();
		softassert.assertTrue(utils4.actionompletedalert(), "Alert is not displayed");

		utils4.waitTillAlertDisappear();
		oneOnOnePage4.enterMeetingTitleSearch(meetingTitle);

		Thread.sleep(2000);
		String actualMeetingTitle = detaillistreader4
				.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneMeetingId.getKey(), 1, "Title");
		String addedStartDate = detaillistreader4
				.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneMeetingId.getKey(), 1, "Start Date");
		String addedEndDate = detaillistreader4.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneMeetingId.getKey(),
				1, "End Date");
		String Status = detaillistreader4.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneMeetingId.getKey(), 1,
				"Status");
		String name = detaillistreader4.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneMeetingId.getKey(), 1,
				"Name");
		String requestedBy = detaillistreader4.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneMeetingId.getKey(),
				1, "Requested By");

		System.out.println(name);

		System.out.println(requestedBy);

		softassert.assertEquals(actualMeetingTitle, meetingTitle,
				"One on One meeting title should be present in the list after creation");

		softassert.assertEquals(addedStartDate, startDate, "Start Date should match the created meeting start date");

		softassert.assertEquals(addedEndDate, startDate, "End Date should match the created meeting end date");

		softassert.assertEquals(Status, "Scheduled", "Meeting status should match the expected status");

		softassert.assertEquals(actualMeetingTitle, meetingTitle,
				"One on One meeting should be present in the list after creation");

		utils4.clickFirstRowPencilIcon2(ConfigProp.OneonOneMeetingId.getKey());

		Thread.sleep(2000);

		softassert.assertEquals(oneOnOnePage4.getMeetingDate(), startDate, "Meeting Date doesn't match!");

		softassert.assertEquals(oneOnOnePage4.getMeetingTime(), "10:00 am", "Meeting Time doesn't match!");

		softassert.assertEquals(oneOnOnePage4.getMeetingDuration(), "(1 hour 30 minutes)",
				"Meeting Duration doesn't match!");

		softassert.assertEquals(oneOnOnePage4.getFirstParticipantName(), ConfigProp.UserName.getKey(),
				"First Participant name doesn't match!");

		softassert.assertEquals(oneOnOnePage4.getSecondParticipantName(), ConfigProp.HRHeadAdminName.getKey(),
				"Second Participant name doesn't match!");

		softassert.assertAll();
	}  

	//@Test(priority = 3, groups = "user", dependsOnMethods = "create_OneOnOneMeeting_With_Users_By_HR")
	public void user_Meeting_Validation() throws InterruptedException, IOException {
		helper2.visitToOneOnOneMeetings();
	//	utils2.waitTillShimmerDisappear2();
		
		utils2.get().waitTillShimmerDisappear2();
		oneOnOnePage2.enterMeetingTitleSearch(meetingTitle);

		Thread.sleep(2000);

		String actualMeetingTitle = detaillistreader2
				.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneMeetingId.getKey(), 1, "Title");

		String addedStartDate = detaillistreader2
				.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneMeetingId.getKey(), 1, "Start Date");

		String addedEndDate = detaillistreader2.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneMeetingId.getKey(),
				1, "End Date");

		String Status = detaillistreader2.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneMeetingId.getKey(), 1,
				"Status");

		softassert.assertEquals(actualMeetingTitle, meetingTitle,
				"One on One meeting title should be present in the list after creation");

		softassert.assertEquals(addedStartDate, startDate, "Start Date should match the created meeting start date");

		softassert.assertEquals(addedEndDate, startDate, "End Date should match the created meeting end date");

		softassert.assertEquals(Status, "Scheduled", "Meeting status should match the expected status");

		softassert.assertEquals(actualMeetingTitle, meetingTitle,
				"One on One meeting should be present in the list after creation");
		utils2.get().clickFirstRowPencilIcon2(ConfigProp.OneonOneMeetingId.getKey());
	//	utils2.clickFirstRowPencilIcon2(ConfigProp.OneonOneMeetingId.getKey());
		utils2.get().waitForSpinnerToDisappear();
	//	utils2.waitForSpinnerToDisappear();
		Thread.sleep(2000);

		softassert.assertEquals(oneOnOnePage2.getMeetingDate(), startDate, "Meeting Date doesn't match!");

		softassert.assertEquals(oneOnOnePage2.getMeetingTime(), "10:00 am", "Meeting Time doesn't match!");

		softassert.assertEquals(oneOnOnePage2.getMeetingDuration(), "(1 hour 30 minutes)",
				"Meeting Duration doesn't match!");

		softassert.assertEquals(oneOnOnePage2.getFirstParticipantName(), ConfigProp.UserName.getKey(),
				"First Participant name doesn't match!");

		softassert.assertEquals(oneOnOnePage2.getSecondParticipantName(), ConfigProp.HRHeadAdminName.getKey(),
				"Second Participant name doesn't match!");

		softassert.assertAll();
	}

	@Test(priority = 4, groups = "hRHeadAdmin")
	public void delete_One_one_One_Meeting_And_Validation() throws InterruptedException, IOException {

		helper4.visitToOneOnOneMeetings();
		utils4.waitTillShimmerDisappear2();
		Thread.sleep(2000);
		if (utils4.detailListCountofFirstPage(ConfigProp.OneonOneMeetingId.getKey()).size() == 0) {

		}
		String actualMeetingTitle = detaillistreader4
				.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneMeetingId.getKey(), 1, "Title");

		utils4.clickFirstRowDeleteIcon(ConfigProp.OneonOneMeetingId.getKey());
		utils4.clickConfirmButton();
		softassert.assertTrue(utils4.actionompletedalert(), "Alert is not displayed");
		utils4.waitTillAlertDisappear();
		oneOnOnePage4.enterMeetingTitleSearch(actualMeetingTitle);
		Thread.sleep(2000);

		softassert.assertEquals(utils4.getTextNoDataAvailable(ConfigProp.OneonOneMeetingId.getKey()),
				"no data available", "Deleted item existed");
		softassert.assertAll();

	}

	@Test(priority = 5, groups = "hRHeadAdmin")
	public void cancel_meeting_By_Clicking_CancelIcon_And_Validate() throws InterruptedException {

		fillOneAndOneForm();

		Thread.sleep(500);
		oneOnOnePage4.clickSend();
		softassert.assertTrue(utils4.actionompletedalert(), "Alert is not displayed");

		utils4.waitTillAlertDisappear();
		oneOnOnePage4.enterMeetingTitleSearch(meetingTitle);

		utils4.clickFirstRowPencilIcon2(ConfigProp.OneonOneMeetingId.getKey());

		utils4.waitForSpinnerToDisappear();
		Thread.sleep(2000);
		oneOnOnePage4.clickCancelMeetingIcon();
		utils4.clickConfirmButton();
		softassert.assertTrue(utils4.actionompletedalert(), "Alert is not displayed");

		utils4.waitTillAlertDisappear();
		oneOnOnePage4.enterMeetingTitleSearch(meetingTitle);
		Thread.sleep(2000);

		softassert.assertEquals(utils4.getTextNoDataAvailable(ConfigProp.OneonOneMeetingId.getKey()),
				"no data available", "Deleted item existed");
		softassert.assertAll();

	}

	@Test(priority = 6, groups = "hRHeadAdmin")
	public void cancel_meeting_By_Clicking_CancelButton_And_Validate() throws InterruptedException

	{

		fillOneAndOneForm();

		Thread.sleep(500);
		oneOnOnePage4.clickSend();
		softassert.assertTrue(utils4.actionompletedalert(), "Alert is not displayed");

		utils4.waitTillAlertDisappear();
		oneOnOnePage4.enterMeetingTitleSearch(meetingTitle);

		utils4.clickFirstRowPencilIcon2(ConfigProp.OneonOneMeetingId.getKey());

		utils4.waitForSpinnerToDisappear();
		Thread.sleep(2000);
		oneOnOnePage4.clickEditMeetingIcon();
		oneOnOnePage4.clickCancelMeetingButton();
		utils4.clickConfirmButton();
		softassert.assertTrue(utils4.actionompletedalert(), "Alert is not displayed");

		utils4.waitTillAlertDisappear();
		oneOnOnePage4.enterMeetingTitleSearch(meetingTitle);
		Thread.sleep(2000);

		softassert.assertEquals(utils4.getTextNoDataAvailable(ConfigProp.OneonOneMeetingId.getKey()),
				"no data available", "Deleted item existed");
		softassert.assertAll();

	}

	@Test(priority = 7, groups = "hRHeadAdmin")
	public void fill_One_On_One_Form_And_SaveAsDraft_And_validate() throws InterruptedException {

		fillOneAndOneForm();
		Thread.sleep(500);
		oneOnOnePage4.clickSaveAsDraft();
		softassert.assertTrue(utils4.actionompletedalert(), "Alert is not displayed");

		utils4.waitTillAlertDisappear();
		oneOnOnePage4.enterMeetingTitleSearch(meetingTitle);

		Thread.sleep(2000);
		String actualMeetingTitle = detaillistreader4
				.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneMeetingId.getKey(), 1, "Title");
		String addedStartDate = detaillistreader4
				.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneMeetingId.getKey(), 1, "Start Date");
		String addedEndDate = detaillistreader4.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneMeetingId.getKey(),
				1, "End Date");
		String Status = detaillistreader4.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneMeetingId.getKey(), 1,
				"Status");
		String name = detaillistreader4.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneMeetingId.getKey(), 1,
				"Name");
		String requestedBy = detaillistreader4.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneMeetingId.getKey(),
				1, "Requested By");

		System.out.println(name);

		System.out.println(requestedBy);

		softassert.assertEquals(actualMeetingTitle, meetingTitle,
				"One on One meeting title should be present in the list after creation");

		softassert.assertEquals(addedStartDate, startDate, "Start Date should match the created meeting start date");

		softassert.assertEquals(addedEndDate, startDate, "End Date should match the created meeting end date");

		softassert.assertEquals(Status, "Draft", "Meeting status should match the expected status");

		softassert.assertEquals(actualMeetingTitle, meetingTitle,
				"One on One meeting should be present in the list after creation");

		utils4.clickFirstRowPencilIcon2(ConfigProp.OneonOneMeetingId.getKey());

		utils4.waitForSpinnerToDisappear();
		Thread.sleep(2000);

	
		
		
		softassert.assertEquals(oneOnOnePage4.getMeetingTitle(), meetingTitle,
		        "Meeting Title doesn't match!");

//		softassert.assertEquals(oneOnOnePage4.getMeetingTemplateSaveForm(), expectedTemplateName,
//		        "Meeting Template doesn't match!");

		softassert.assertEquals(oneOnOnePage4.getParticipantNameSaveForm(), ConfigProp.UserName.getKey(),
		        "Participant name doesn't match!");

//		softassert.assertEquals(oneOnOnePage4.getStartDate(), startDate,
//		        "Start Date doesn't match!");
//
//		softassert.assertEquals(oneOnOnePage4.getEndDate(), startDate,
//		        "End Date doesn't match!");

		softassert.assertEquals(oneOnOnePage4.getStartTimeSaveForm(), "10:00 AM",
		        "Start Time doesn't match!");

		softassert.assertEquals(oneOnOnePage4.getEndTimeSaveForm(), "11:30 AM",
		        "End Time doesn't match!");
//
//		softassert.assertEquals(oneOnOnePage4.getTalkingPointSaveForm(), expectedTalkingPoint,
//		        "Talking Point doesn't match!");
//
//		softassert.assertEquals(oneOnOnePage4.getActionPointSaveForm(), expectedActionPoint,
//		        "Action Point doesn't match!");
//
//		softassert.assertEquals(oneOnOnePage4.getNotesSaveForm(), expectedNotes,
//		        "Notes doesn't match!");

		softassert.assertEquals(oneOnOnePage4.getAttachmentNameSaveForm(), "Sample.pdf",
		        "Attachment name doesn't match!");
		
		
		
		
		

		softassert.assertAll();

	}
	
	
	@Test (priority = 8, groups = "hRHeadAdmin" ,description = "Need to test and make stable")
	public void editOneOnOneMeeting() throws InterruptedException {

		fillOneAndOneForm();

		Thread.sleep(500);
		oneOnOnePage4.clickSend();
		softassert.assertTrue(utils4.actionompletedalert(), "Alert is not displayed");

		utils4.waitTillAlertDisappear();
		oneOnOnePage4.enterMeetingTitleSearch(meetingTitle);

		utils4.clickFirstRowPencilIcon2(ConfigProp.OneonOneMeetingId.getKey());

		utils4.waitForSpinnerToDisappear();
		Thread.sleep(2000);
		oneOnOnePage4.clickEditMeetingIcon();
		
		Thread.sleep(2000);
	    

	    String updatedStartDate = utils4.generateRandomFutureDate(10);
	    String updatedStartTime = "02:30 PM";
	    String updatedEndTime = "11:30 PM";

	    String talkingPoint = "Updated Talking Point " + RandomStringUtils.randomAlphabetic(5);
	    String actionPoint = "Updated Action Point " + RandomStringUtils.randomAlphabetic(5);
	    String notes = "Updated Notes " + RandomStringUtils.randomAlphabetic(10);

	    // ===== DATE =====
	    oneOnOnePage4.editClickStartDatePicker();
	    utils4.selectDate(updatedStartDate);

	    // ===== TIME =====
	    Thread.sleep(1000);
	    oneOnOnePage4.editSelectStartTime(updatedStartTime);
	    Thread.sleep(1000);
	    oneOnOnePage4.editSelectEndTime(updatedEndTime);

	    // ===== TALKING & ACTION POINTS =====
//	    oneOnOnePage4.editEnterTalkingPoint(talkingPoint);
	    oneOnOnePage4.editEnterActionPoint(actionPoint);

	    // ===== NOTES =====
	    oneOnOnePage4.editEnterNotes(notes);

	    // ===== RECURRENCE =====
	//    oneOnOnePage4.editToggleRecurrence();

	    // ===== SUBMIT =====
	    oneOnOnePage4.editClickReschedule();

	    // Optional: add toast validation8
	}
	
	
	
	
	
	
	
	
	
	
	

	@AfterGroups({ "hRHeadAdmin", "user" })
	public void tearDown() {
//		if (getDriver() != null)
//			getDriver().quit();
//		System.out.println("Admin view Driver quited");

		if (driver2 != null) {
			driver2.quit();
			System.out.println("User view Driver quited");
		}

		if (driver3 != null) {
			driver3.quit();
			System.out.println("Manager view Driver quited");
			kRAModuleSectionPage3 = null;
			helper3 = null;
			loginpagetest3 = null;
			utils3 = null;
			detaillistreader3 = null;
			praisePage3 = null;
			driver3 = null;
			userselfreviewpageobject3 = null;
			managerViewPage = null;
			actions3 = null;
			wait3 = null;
		}

		if (driver4 != null) {
			driver4.quit();
			System.out.println("HR view Driver quited");
		}

	}

}
