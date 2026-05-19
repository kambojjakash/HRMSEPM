package com.cubiclogics.testcases;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.AppraisalCyclePageObject;
import com.cubiclogics.pageobjects.RatingsPageObject;
import com.cubiclogics.pageobjects.User_SelfReviewPageObject;
import com.cubiclogics.pageobjects.FeedbackTemplatePageObject;
import com.cubiclogics.pageobjects.GeneralSettingsPageObject;
import com.cubiclogics.pageobjects.HomeMainTabsPageObject;
import com.cubiclogics.pageobjects.KRAModuleSectionPageObject;
import com.cubiclogics.pageobjects.ManagerViewPageObject;
import com.cubiclogics.pageobjects.ModulesPageObject;
import com.cubiclogics.pageobjects.OneOnOnePageObject;
import com.cubiclogics.pageobjects.PDFSettingsPageObject;
import com.cubiclogics.pageobjects.PraisePageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;
import com.pageobjects.FeedbackPageObject;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

//@Listeners(listeners.TestListener.class)
public class FeedbackPageTest extends Base {
	public FeedbackPageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	private Helper helper;
	LoginPageTest loginpagetest;
	Utils utils;
	DetailListReader detaillistreader;
	SoftAssert softassert = new SoftAssert();
	AppraisalCyclePageObject appraisalPage;
	HashMap<String, String> ratingdata;
	ModulesPageObject modulePage;

	GeneralSettingsPageObject generalsettingspageobject;
	private PDFSettingsPageObject pdfSettings;
	private KRAModuleSectionPageObject kRAModuleSectionPage;
	private KRAModuleSectionPageObject kRAModuleSectionPage2;
	private Helper helper2;
	private LoginPageTest loginpagetest2;
	private Utils utils2;
	private DetailListReader detaillistreader2;
	private PraisePageObject praisePage2;
	private WebDriver driver2;
	private FeedbackPageObject feedbackPage2;
	private Actions actions2;
	private WebDriverWait wait2;
	private String templateName;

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
	private FeedbackPageObject feedbackPage3;

	private Helper helper4;
	private LoginPageTest loginpagetest4;
	private Utils utils4;
	private DetailListReader detaillistreader4;
	private FeedbackTemplatePageObject feedbackTemplatePage4;
	private WebDriver driver4;
	private FeedbackPageObject feedbackPage4;
	private ModulesPageObject modulePage4;
	private Actions actions4;
	private WebDriverWait wait4;
	private HomeMainTabsPageObject homeMainTabsPage4;

	@BeforeClass
	public void setUp() throws IOException, InterruptedException {

		launchBrowser();
		loginpagetest = new LoginPageTest();

		loginpagetest.loginToApplication(getDriver());
		utils = new Utils(getDriver());
		helper = new Helper(getDriver());
		detaillistreader = new DetailListReader(getDriver());
		feedbackPage4 = new FeedbackPageObject(getDriver());
		appraisalPage = new AppraisalCyclePageObject(getDriver());

		modulePage = new ModulesPageObject(getDriver());

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();

		Thread.sleep(2000);

		if (!modulePage.is360FeedbackToggleOn()) {
			modulePage.toggle360Feedback();

			modulePage.clickSave();

			Assert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

	}

	@BeforeGroups({"user","managergroup"})
	public void launchUser() throws IOException, InterruptedException {
		this.driver2 = createDriver();
		utils2 = new Utils(driver2);
		loginpagetest2 = new LoginPageTest();

		helper2 = new Helper(driver2);
		actions2 = new Actions(driver2);
		detaillistreader2 = new DetailListReader(driver2);
		this.wait2 = new WebDriverWait(driver2, Duration.ofSeconds(30));
		feedbackPage2 = new FeedbackPageObject(driver2);
		loginpagetest2.loginToApplication(driver2, ConfigProp.UserEmailId.getKey(), ConfigProp.UserPassword.getKey());

	}

	@BeforeGroups("manager")
	public void launchManager() throws IOException, InterruptedException {

		this.driver3 = createDriver();

		loginpagetest3 = new LoginPageTest();
		wait3 = new WebDriverWait(driver3, Duration.ofSeconds(30));
		helper3 = new Helper(driver3);
		utils3 = new Utils(driver3);
		actions3 = new Actions(driver3);
		feedbackPage3 = new FeedbackPageObject(driver3);

		// datacontainer = new HashMap<String, String>();
		detaillistreader3 = new DetailListReader(driver3);

		userselfreviewpageobject3 = new User_SelfReviewPageObject(driver3);

		managerViewPage = new ManagerViewPageObject(driver3);
		loginpagetest3.loginToApplication(driver3, ConfigProp.ManagerEmailId.getKey(),
				ConfigProp.ManagerEmailPassword.getKey());

	}

	@BeforeGroups({ "hRHeadAdmin", "hRHeadAdmin2" })
	public void launchHRHeadAdmin() throws IOException, InterruptedException {

		this.driver4 = createDriver();

		loginpagetest4 = new LoginPageTest();
		wait4 = new WebDriverWait(driver4, Duration.ofSeconds(30));
		helper4 = new Helper(driver4);
		utils4 = new Utils(driver4);
		actions4 = new Actions(driver4);
		feedbackTemplatePage4 = new FeedbackTemplatePageObject(driver4);
		// datacontainer = new HashMap<String, String>();
		detaillistreader4 = new DetailListReader(driver4);
		feedbackPage4 = new FeedbackPageObject(driver4);
		modulePage4 = new ModulesPageObject(driver4);
		homeMainTabsPage4 = new HomeMainTabsPageObject(driver4);
		loginpagetest4.loginToApplication(driver4, ConfigProp.HRHeadAdminEmailId.getKey(),
				ConfigProp.HRHeadAdminEmailPassword.getKey());

	}
	@BeforeGroups({ "managergroup" })
	public void launchForManager() throws IOException, InterruptedException {

		this.driver4 = createDriver();

		loginpagetest4 = new LoginPageTest();
		wait4 = new WebDriverWait(driver4, Duration.ofSeconds(30));
		helper4 = new Helper(driver4);
		utils4 = new Utils(driver4);
		actions4 = new Actions(driver4);
		feedbackTemplatePage4 = new FeedbackTemplatePageObject(driver4);
		// datacontainer = new HashMap<String, String>();
		detaillistreader4 = new DetailListReader(driver4);
		feedbackPage4 = new FeedbackPageObject(driver4);
		modulePage4 = new ModulesPageObject(driver4);
		homeMainTabsPage4 = new HomeMainTabsPageObject(driver4);
		loginpagetest4.loginToApplication(driver4, ConfigProp.AdminEmailId.getKey(),
				ConfigProp.PASSWORD.getKey());

	}


	@Test(priority = 1, groups = "hRHeadAdmin")
	public void add_Feedback_Template_With_Category_And_Questions() throws InterruptedException {

		helper4.visitFeedbackTemplatePage();

		utils4.waitTillShimmerDisappear2();

		feedbackTemplatePage4.clickAddTemplateButton();

		// ===============================
		// FORM 1 – BASIC TEMPLATE DETAILS
		// ===============================

		templateName = "Auto_Template_" + RandomStringUtils.randomAlphabetic(10);

		feedbackTemplatePage4.enterTemplateName(templateName);
		// feedbackTemplatePage4.selectCloneTemplate("Default Template");
		// feedbackTemplatePage4.selectAssignTemplateTo("Department");
		feedbackTemplatePage4.setAsDefaultTemplate(true);

		Thread.sleep(2000);

		if (utils4.displayCheck(utils4.confirmButtonWebElement)) {
			utils4.clickConfirmButton2();
		}

		feedbackTemplatePage4.clickAddQuestionButton();

		Thread.sleep(2000);

		feedbackTemplatePage4.addFourCategoryQuestionCombinations();

		Thread.sleep(2000);

		feedbackTemplatePage4.clickSaveButton();

		softassert.assertTrue(utils4.actionompletedalert(), "Feedback template should be saved successfully");

		utils4.waitTillAlertDisappear();

		feedbackTemplatePage4.clickSaveTemplate();

		softassert.assertTrue(utils4.actionompletedalert(), "Feedback template should be saved successfully");

		utils4.waitTillAlertDisappear();

		feedbackTemplatePage4.enterTemplateSearchText(templateName);

		Thread.sleep(2000);

		String addedTemplateName = detaillistreader4
				.getValueForGivenColumnNameAndRow(ConfigProp.FeedbackTemplatePageId.getKey(), 1, "Name");

		softassert.assertEquals(addedTemplateName, templateName, "Feedback template should be listed after creation");

		utils4.clickFirstElipseIcon();
		utils4.clickEditIcon();

		Thread.sleep(3000);

		softassert.assertEquals(feedbackTemplatePage4.getTemplateName(), templateName,
				"Feedback template should be listed after creation");

		softassert.assertTrue(feedbackTemplatePage4.isDefaultTemplateSelected(),
				"Default template check box is not selected");

		softassert.assertAll();
	}

	@Test(priority = 2, groups = "hRHeadAdmin", dependsOnMethods = "add_Feedback_Template_With_Category_And_Questions")
	public void fill_Feedback_Request_Form_For_MyTeam_By_HRHeadAdmin() throws InterruptedException {

		helper4.visitFeedbackPage();

		feedbackPage4.clickFeedbackRequestTab();

		feedbackPage4.clickFeedbackDropDownButton();
		feedbackPage4.clickMyTeam();

		feedbackPage4.selectTeamMember(ConfigProp.UserName.getKey());

		Thread.sleep(1000);
		feedbackPage4.clickPeersCheckbox();
		feedbackPage4.clickManagerCheckbox();
		feedbackPage4.clickManagerOfManagerCheckbox();
		feedbackPage4.clickReporteeCheckbox();

		feedbackPage4.enterAdditionalRequestTextbox(ConfigProp.HRHeadAdminEmailId.getKey());
		utils4.selectUserFromSuggestionDropdown(ConfigProp.HRHeadAdminEmailId.getKey());

		feedbackPage4.selectSelectTemplateDropdown(templateName);

//		softassert.assertEquals(feedbackPage.getSelectedTemplate2(), "General Feedback Template",
//				"Selected template should match");

//		String employeeName = "Shan R";
//		feedbackPage.enterEmployeeNameSearch(employeeName);

		feedbackPage4.clickSendRequestButton();

		Assert.assertTrue(utils4.actionompletedalert(), "Feedback request should be sent successfully");
//
		// softassert.assertAll();
	}

	@Test(priority = 3, groups = "hRHeadAdmin", dependsOnMethods="add_Feedback_Template_With_Category_And_Questions")
public void fill_Feedback_Form_By_HRHeadAdmin() throws InterruptedException {

		helper4.visitFeedbackPage();
		feedbackPage4.clickActionTab();
		utils4.waitTillShimmerDisappear2();
		feedbackPage4.enterTemplateSearchInput(templateName);
		Thread.sleep(2000);
		utils4.clickFirstElipseIcon();
		utils4.clickEditIcon();
		Thread.sleep(3000);
		feedbackPage4.fillFeedbackAndSubmit(5);
		softassert.assertTrue(utils4.actionompletedalert(), "Feedback request should be sent successfully");
		softassert.assertAll();

	}

	@Test(priority = 4, groups = "managergroup")
	public void fill_Self_Feedback_Request_Form() throws InterruptedException {

		helper4.visitFeedbackPage();

		feedbackPage4.clickFeedbackRequestTab();

		feedbackPage4.clickFeedbackDropDownButton();
		feedbackPage4.clickSelf();
		Thread.sleep(2000);
		
		feedbackPage4.selectTemplateDropdownRequestFeedback(templateName);
		feedbackPage4.selectTemplateRole();
//		feedbackPage4.enterRequestFeedbackFromInput(ConfigProp.UserEmailId.getKey());
//		utils4.selectUserFromSuggestionDropdown(ConfigProp.UserEmailId.getKey());
		Thread.sleep(2000);

		feedbackPage4.clickSubmitButton();
		softassert.assertTrue(utils4.actionompletedalert(), "Feedback request should be sent successfully");

		softassert.assertAll();

	}

	@Test(groups = { "managergroup" }, priority = 6)
	public void delete_Feedback_Request_And_Validate() throws InterruptedException {

		helper4.visitFeedbackPage();

		utils4.waitTillShimmerDisappear2();
		feedbackPage4.clickFeedbackRequestTab();
		utils4.waitTillShimmerDisappear2();
		Thread.sleep(2000);
		if (utils4.detailListCountofFirstPage(ConfigProp.ThreeSixtyFeedbackRequestId.getKey()).size() > 0) {

			String actualMeetingTitle = detaillistreader4
					.getValueForGivenColumnNameAndRow(ConfigProp.ThreeSixtyFeedbackRequestId.getKey(), 1, "Title");
			utils4.clickFirstElipseIcon();
			utils4.clickUndoIcon();

			utils4.clickConfirmButton2();
			Assert.assertTrue(utils4.actionompletedalert(), "Alert is not displayed");
		
//			Thread.sleep(1000);
//			feedbackPage4.enterEmployeeNameSearch(null);
//			Thread.sleep(2000);
//
//			softassert.assertEquals(utils4.getTextNoDataAvailable(ConfigProp.ThreeSixtyFeedbackRequestId.getKey()),
//					"no data available", "Deleted item existed");

		} else {
			throw new SkipException("Skipping this test due no data available");
		}

	}

//	@Test(priority = 5, groups = "managergroup", dependsOnMethods = "fill_Self_Feedback_Request_Form")
////	@Test(priority = 5, groups = "user")
//	public void fill_Feedback_Form_By_User() throws InterruptedException {
//
//		helper2.visitFeedbackPage();
//		feedbackPage2.clickActionTab();
//		utils2.waitTillShimmerDisappear2();
//		utils2.clickFirstElipseIcon();
//		utils2.clickEditIcon();
//		Thread.sleep(3000);
//		feedbackPage2.fillFeedbackAndSubmit(5);
//		softassert.assertTrue(utils2.actionompletedalert(), "Feedback request should be sent successfully");
//
//	}

	@AfterGroups("hRHeadAdmin")
	public void quitHRHeadAdmin()

	{
		if (driver4 != null) {
			driver4.quit();
		}
	}

	@AfterGroups({ "user", "manager" })
	public void quitUser()

	{
		if (driver2 != null) {
			driver2.quit();
			System.out.println("User view Driver quited");
			kRAModuleSectionPage2 = null;
			helper2 = null;
			loginpagetest2 = null;
			utils2 = null;
			detaillistreader2 = null;

			actions2 = null;
			wait2 = null;
		}

	}

////	@AfterClass
//	public void tearDown() {
//		if (getDriver() != null)
//			getDriver().quit();
//	}

}