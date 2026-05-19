package com.cubiclogics.testcases;

import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.AfterGroups;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.AppraisalCyclePageObject;
import com.cubiclogics.pageobjects.GeneralSettingsPageObject;
import com.cubiclogics.pageobjects.HRReviewPageObject;
import com.cubiclogics.pageobjects.PraisePageObject;
import com.cubiclogics.pageobjects.RequestsPageObject;
import com.cubiclogics.pageobjects.SideNavPanelPageObject;
import com.cubiclogics.pageobjects.User_SelfReviewPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

@Listeners(listeners.TestListener.class)
public class ExpiredSelfReviewExtensionTest extends Base {

	public ExpiredSelfReviewExtensionTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	Helper helper;
	Actions actions;
	Utils utils;
	LoginPageTest loginpagetest;
	GeneralSettingsPageObject generalsettingspageobject;
	AppraisalCyclePageObject appraisalPage;
	SideNavPanelPageObject sidnavpanelpageobject;
	DetailListReader detaillistreader;

	Map<String, String> appraisalcycledata;

	private String expiredCycleName;
	private String justification;
	private Helper helper2;

	private LoginPageTest loginpagetest2;
	private Utils utils2;
	private DetailListReader detaillistreader2;
	private PraisePageObject praisePage2;
	private WebDriver driver2;
	private User_SelfReviewPageObject userselfreviewpageobject2;

	private Helper helper4;
	private LoginPageTest loginpagetest4;
	private Utils utils4;
	private DetailListReader detaillistreader4;
	private PraisePageObject praisePage4;
	private WebDriver driver4;
	private User_SelfReviewPageObject userselfreviewpageobject4;
	private Actions actions4;
	private WebDriverWait wait4;
	private HRReviewPageObject hrreviewpageobject4;
	private RequestsPageObject requestPage;

	@BeforeClass
	public void Browser_Launch_And_Login(ITestContext context) throws IOException, InterruptedException {

		launchBrowser();
		// WebDriver driver = getDriver();
		context.setAttribute("WebDriver", getDriver());
		appraisalPage = new AppraisalCyclePageObject(getDriver());
		generalsettingspageobject = new GeneralSettingsPageObject(getDriver());
		utils = new Utils(getDriver());

		loginpagetest = new LoginPageTest();
		sidnavpanelpageobject = new SideNavPanelPageObject(getDriver());
		detaillistreader = new DetailListReader(getDriver());
		helper = new Helper(getDriver());
		actions = new Actions(getDriver());
		actions = new Actions(getDriver());
		appraisalcycledata = new HashMap<String, String>();
		loginpagetest.loginToApplication(getDriver());
		appraisalcycledata = utils.getJsonData("createAppraisalForm");

	}

	@BeforeGroups("user")
	public void launchUser(ITestContext context) throws IOException, InterruptedException {
//		WebDriverManager.chromedriver().setup();
//
//		ChromeOptions options = new ChromeOptions();
//		options.setExperimentalOption("debuggerAddress", "localhost:9222");
//		driver2 = new ChromeDriver(options);
//
//		driver2.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
//		driver2.manage().window().maximize();

		driver2 = createDriver();
		context.setAttribute("WebDriver2", driver2);
		utils2 = new Utils(driver2);
		loginpagetest2 = new LoginPageTest();

		helper2 = new Helper(driver2);
		// actions2 = new Actions(driver2);
		detaillistreader2 = new DetailListReader(driver2);
		// this.wait2 = new WebDriverWait(driver2, Duration.ofSeconds(30));
		userselfreviewpageobject2 = new User_SelfReviewPageObject(driver2);
		loginpagetest2.loginToApplication(driver2, ConfigProp.UserEmailId.getKey(), ConfigProp.UserPassword.getKey());

	}

	@BeforeMethod(alwaysRun = true)
	public void setupTest(Method method, ITestResult result) {

		// ✅ Assign correct driver based on group
		if (method.isAnnotationPresent(Test.class)) {

			Test test = method.getAnnotation(Test.class);

			if (Arrays.asList(test.groups()).contains("user")) {
				result.setAttribute("driver", driver2);
			}
//				else if (Arrays.asList(test.groups()).contains("manager")) {
////				result.setAttribute("driver", driver3);}
			else if (Arrays.asList(test.groups()).contains("hrHeadAdmin")) {
				result.setAttribute("driver", driver4);
			} else {
				result.setAttribute("driver", getDriver()); // admin/default
			}
		}
	}

	@BeforeGroups("hrHeadAdmin")

	public void launchHRHeadAdmin(ITestContext context) throws IOException, InterruptedException {

//		WebDriverManager.chromedriver().setup();
//		ChromeOptions options = new ChromeOptions();
//		options.setExperimentalOption("debuggerAddress", "localhost:9222");
//		driver4 = new ChromeDriver(options);
//		driver4.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
//		driver4.manage().window().maximize();

		driver4 = createDriver();
		context.setAttribute("WebDriver4", driver4);

		wait4 = new WebDriverWait(driver4, Duration.ofSeconds(30));
		helper4 = new Helper(driver4);
		utils4 = new Utils(driver4);
		actions4 = new Actions(driver4);

		requestPage = new RequestsPageObject(driver4);
		// datacontainer = new HashMap<String, String>();
		detaillistreader4 = new DetailListReader(driver4);

		hrreviewpageobject4 = new HRReviewPageObject(driver4);
		loginpagetest4 = new LoginPageTest();
		loginpagetest4.loginToApplication(driver4, ConfigProp.HRHeadAdminEmailId.getKey(),
				ConfigProp.HRHeadAdminEmailPassword.getKey());

	}

	@Test(priority = 1)
	public void fill_AppraisalCycleForm_And_Validate() throws InterruptedException {
		helper.visitToAppraisalCyclePage();

		utils.waitTillShimmerDisappear2();
		appraisalPage.clickAddAppraisalCycleButton();
		System.out.println();

		expiredCycleName = "Demo-Expired_Cycle" + RandomStringUtils.randomAlphabetic(8);
		String duration = appraisalcycledata.get("appraisalCycleDuration");
		System.out.println("Appaisal cycle name_s"+expiredCycleName);
		String selfReviewDays = appraisalcycledata.get("selfReviewDays");
		String appraiserReviewDays = appraisalcycledata.get("appraiserReviewDays");
		String collaborationDays = appraisalcycledata.get("collaborationDays");
		String reviewConclusionDays = appraisalcycledata.get("reviewConclusionDays");

		String cyclestartdate;
		String reviewstartdate = utils.generateRandomPastDate(45);
		if (appraisalcycledata.get("appraisalCycleStartDate").equalsIgnoreCase("Current")) {

			cyclestartdate = utils.getCurrentDate();
		}

		else {
			cyclestartdate = appraisalcycledata.get("appraisalCycleStartDate");
		}

		System.out.println(reviewstartdate);
		String endDate = utils.generateRandomFutureDate(15);
		appraisalPage.enterAppraisalCycleName(expiredCycleName);
		appraisalPage.selectAppraisalCycleDuration();

		utils.selectDropDownOptionType2(duration);

		Thread.sleep(2000);

		appraisalPage.setAppraisalCycleStartDate();
		utils.selectDate2(cyclestartdate);// Add date selection logic if needed

		appraisalPage.setreviewStartDate();
		Thread.sleep(2000);
		utils.selectDate2(reviewstartdate);

		appraisalPage.enterSelfReviewDays(selfReviewDays);
		appraisalPage.enterAppraiserReviewDays(appraiserReviewDays);
		appraisalPage.enterCollaborationDays(collaborationDays);
		appraisalPage.enterReviewConclusionDays(reviewConclusionDays);

		// Toggle switches (enable if not already enabled)

		if (appraisalcycledata.get("recurrence").equalsIgnoreCase("true")) {
			appraisalPage.clickToggleRecurrence();
		}

		if (appraisalcycledata.get("rating").equalsIgnoreCase("true")) {
			appraisalPage.clickToggleRating();
		}

		if (appraisalcycledata.get("category").equalsIgnoreCase("true")) {
			appraisalPage.clickToggleCategory();
		}

		if (appraisalcycledata.get("weightage").equalsIgnoreCase("true")) {
			appraisalPage.clickToggleWeightage();
		}

		if (appraisalcycledata.get("releaseByManager").equalsIgnoreCase("true")) {
			appraisalPage.clickToggleRelease();
		}

		if (appraisalcycledata.get("attachment").equalsIgnoreCase("true")) {
			utils.uploadBulkFile(ConfigProp.InstuctionPDFFile.getKey());
		}

		appraisalPage.selectCalculateRatingOption(appraisalcycledata.get("calculationType"));
		appraisalPage.selectRatingDisplayOption(appraisalcycledata.get("ratingType"));

		appraisalPage.clickSaveButton();
		softassert.assertTrue(utils.actionompletedalert(), "Action completed alert not shown");
		utils.waitTillAlertDisappear();

//		softassert.assertTrue(utils.isPageDisplayed(ConfigProp.AppraisalCycleUserDetailPageId.getKey()),
//				"Add User or Employee Detail list is not displayed");
		utils.waitTillShimmerDisappear2();
		appraisalPage.clickAddUserMenuButton();
		Thread.sleep(1000);
		appraisalPage.clickAddUserOption();
		utils.waitTillShimmerDisappear2();
		appraisalPage.enterEmployeeNameSearch(ConfigProp.UserName.getKey());
		Thread.sleep(2000);

		if (utils.isNoDataAvailableDisplayed(ConfigProp.AppraisalCycleAddUserPageId.getKey()))

		{
			appraisalPage.clickCancelEmployeeButton();
			utils.closePage(2);

		}

		else {

			utils.clickCircleIconGivenRowAndPage(ConfigProp.AppraisalCycleAddUserPageId.getKey(), 1);
			appraisalPage.clickSelectedUsersSaveButton();

			softassert.assertTrue(utils.actionompletedalert(), "Action completed alert not shown");
			utils.waitTillAlertDisappear();
			utils.closePage(2);

		}

		Thread.sleep(3000);

		appraisalPage.enterColumnSearchText(expiredCycleName);
		Thread.sleep(2000);

		String addedAppriasalCycle = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.AddAppraisalCycleDetailPageId.getKey(), 1, "Name");

		softassert.assertEquals(addedAppriasalCycle, expiredCycleName,
				"Appraisal Cycle Name is not matching in detail list");

		utils.clickFirstElipseIcon();
		utils.clickEditIcon();

		Thread.sleep(2000);
		softassert.assertEquals(appraisalPage.getAppraisalCycleName(), expiredCycleName,
				"Appraisal Cycle Name is not matching");
		softassert.assertEquals(appraisalPage.getAppraisalCycleDuration(), duration,
				"Appraisal Cycle Duration is not matching");
		softassert.assertEquals(appraisalPage.getSelfReviewDays(), selfReviewDays, "Self Review Days is not matching");
		softassert.assertEquals(appraisalPage.getAppraiserReviewDays(), appraiserReviewDays,
				"Appraiser Review Days is not matching");
		softassert.assertEquals(appraisalPage.getCollaborationDays(), collaborationDays,
				"Collaboration Days is not matching");
		softassert.assertEquals(appraisalPage.getReviewConclusionDays(), reviewConclusionDays,
				"Review Conclusion Days is not matching");

		softassert.assertEquals(appraisalPage.isRecurrenceEnabled(),
				(appraisalcycledata.get("recurrence")).toLowerCase(), "Recurrence toggle state is not matching");

		softassert.assertEquals(appraisalPage.isRatingEnabled(), appraisalcycledata.get("rating").toLowerCase(),
				"Rating toggle state is not matching");
		softassert.assertEquals(appraisalPage.isCategoryEnabled(), appraisalcycledata.get("category").toLowerCase(),
				"Category toggle state is not matching");
		softassert.assertEquals(appraisalPage.isWeightageEnabled(), appraisalcycledata.get("weightage").toLowerCase(),
				"Weightage toggle state is not matching");
		softassert.assertEquals(appraisalPage.isReleaseEnabled(),
				appraisalcycledata.get("releaseByManager").toLowerCase(),
				"Release by manager toggle state is not matching");

		softassert.assertEquals(appraisalPage.getSelectedCalculateRatingOption().toLowerCase(),
				appraisalcycledata.get("calculationType").toLowerCase(), "Calculation type is not matching");
		softassert.assertEquals(appraisalPage.getSelectedRatingDisplayOption().toLowerCase(),
				appraisalcycledata.get("ratingType").toLowerCase(), "Rating type is not matching");

		softassert.assertAll();

	}

	public void selectAppraisalCycleAtUserSelfReview() throws InterruptedException {

		helper2.visitSelfReview();
		utils2.waitTillShimmerDisappear2();
		Thread.sleep(2000);
		userselfreviewpageobject2.selectAppraisalDropdown(expiredCycleName);
		Thread.sleep(4000);

	}

	@Test(groups = "user", priority = 2, dependsOnMethods = "fill_AppraisalCycleForm_And_Validate")
	public void extend_Review_Request_By_User_And_Validation() throws InterruptedException, IOException {

		selectAppraisalCycleAtUserSelfReview();
		String expiredMesage = "Looks like you did not complete your self review within the time given to you, in case you wish to complete, please click here to raise your request.";

		softassert.assertEquals(userselfreviewpageobject2.getExpiredMessage(), expiredMesage,
				"Expired message is not matching");

		userselfreviewpageobject2.clickclickhereButton();
		justification = "Please extend the self review day till tomorrow";
		userselfreviewpageobject2.enterJusyification(justification);
		Thread.sleep(2000);
		userselfreviewpageobject2.clickSubmitButton();

		softassert.assertTrue(utils2.actionompletedalert(), "Alert is not displayed");
		utils2.waitTillAlertDisappear();

		String requestedMesage = "The request for a review period extension has been submitted. Please wait for the HR approval";

		softassert.assertEquals(userselfreviewpageobject2.getRequestedmessage(), requestedMesage,
				"Requested message is not matching");

		softassert.assertAll();

	}

	@Test(groups = "hrHeadAdmin", priority = 3, dependsOnMethods = "extend_Review_Request_By_User_And_Validation", alwaysRun = true)
	public void approve_User_Review_Extension__Request_BY_HR() throws InterruptedException

	{

		helper4.visitRequest();
		utils4.waitTillShimmerDisappear2();
		requestPage.clickAppraisalCycleButton();
		utils4.waitTillShimmerDisappear2();
		requestPage.enterappraisalCycleSearch(expiredCycleName);
		Thread.sleep(2000);
		requestPage.enterEmployeeNameText(ConfigProp.UserName.getKey());
		Thread.sleep(2000);
		String userjustification = detaillistreader4
				.getValueForGivenColumnNameAndRow(ConfigProp.ExtendAppraisalCyclePageId.getKey(), 1, "Justification");

		softassert.assertEquals(userjustification, justification, "Jutification message is not matching");

		utils4.clickCircleIconGivenRowAndPage(ConfigProp.ExtendAppraisalCyclePageId.getKey(), 1);
		requestPage.clickExtendButton();
		utils4.clickConfirmButton2();
		softassert.assertTrue(utils4.actionompletedalert(), "Alert is not displayed");
		Thread.sleep(2000);
		String status = detaillistreader4
				.getValueForGivenColumnNameAndRow(ConfigProp.ExtendAppraisalCyclePageId.getKey(), 1, "Status");

		softassert.assertEquals(status, "Approved", "Requested message is not matching");
		softassert.assertAll();

	}

	@Test(groups = "user", priority = 4, dependsOnMethods = "approve_User_Review_Extension__Request_BY_HR")
	public void validate_Review_Extented_By_HR_At_User() throws InterruptedException

	{

		selectAppraisalCycleAtUserSelfReview();

		softassert.assertTrue(utils2.displayCheck(userselfreviewpageobject2.liveCycleMessageBar),
				"Live Appraisal cycle message not appeared");
		softassert.assertTrue(utils2.displayCheck(userselfreviewpageobject2.selfReviewTabs),
				"Self-review tabs are not appeared");

		softassert.assertAll();

	}

	@AfterGroups(value = { "admin", "user", "hrHeadAdmin" }, alwaysRun = true)
	public void tearDown() {
		if (getDriver() != null)
			getDriver().quit();
		System.out.println("Admin view Driver quited");

		if (driver2 != null) {
			driver2.quit();
			System.out.println("User view Driver quited");
		}

//		if (driver3 != null) {
//			driver3.quit();
//			System.out.println("Manager view Driver quited");
//			kRAModuleSectionPage3 = null;
//			helper3 = null;
//			loginpagetest3 = null;
//			utils3 = null;
//			detaillistreader3 = null;
//			praisePage3 = null;
//			driver3 = null;
//			userselfreviewpageobject3 = null;
//			managerViewPage = null;
//			actions3 = null;
//			wait3 = null;
//		}

		if (driver4 != null) {
			driver4.quit();
			System.out.println("HR view Driver quited");
		}

	}

}
