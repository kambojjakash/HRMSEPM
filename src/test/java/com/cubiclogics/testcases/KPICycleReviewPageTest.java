package com.cubiclogics.testcases;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.KPICycleReviewPageObject;
import com.cubiclogics.pageobjects.KRAModuleSectionPageObject;
import com.cubiclogics.pageobjects.ManagerViewPageObject;
import com.cubiclogics.pageobjects.PraisePageObject;
import com.cubiclogics.pageobjects.RequestsPageObject;
import com.cubiclogics.pageobjects.User_SelfReviewPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

import io.github.bonigarcia.wdm.WebDriverManager;

public class KPICycleReviewPageTest {

	private KRAModuleSectionPageObject kRAModuleSectionPage2;
	private Helper helper2;

	private LoginPageTest loginpagetest2;
	private Utils utils2;
	private DetailListReader detaillistreader2;
	private PraisePageObject praisePage2;
	private WebDriver driver2;
	private KPICycleReviewPageObject kpiCycleReviewPage2;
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
	private KPICycleReviewPageObject kpiCycleReviewPage3;

	private Helper helper4;
	private LoginPageTest loginpagetest4;
	private Utils utils4;
	private DetailListReader detaillistreader4;
	private PraisePageObject praisePage4;
	private WebDriver driver4;
	private User_SelfReviewPageObject userselfreviewpageobject4;
//	private HRViewPageObject HRViewPage;
	private Actions actions4;
	private WebDriverWait wait4;

	private SoftAssert softassert = new SoftAssert();
	private Map<String, String> datacontainer;

	public KPICycleReviewPageTest() {
		datacontainer = new HashMap<String, String>();
	}

	public void launchUser() throws IOException {
		WebDriverManager.chromedriver().setup();

		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("debuggerAddress", "localhost:9222");
		driver2 = new ChromeDriver(options);

		// driver2.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		driver2.manage().window().maximize();
		utils2 = new Utils(driver2);
		// loginpagetest2 = new LoginPageTest();

		helper2 = new Helper(driver2);
		actions2 = new Actions(driver2);
		detaillistreader2 = new DetailListReader(driver2);
		this.wait2 = new WebDriverWait(driver2, Duration.ofSeconds(30));
		kpiCycleReviewPage2 = new KPICycleReviewPageObject(driver2);
		// loginpagetest2.loginToApplication(driver2, ConfigProp.UserEmailId.getKey(),
		// ConfigProp.UserPassword.getKey());

	}

	public void launchManager() throws IOException {

		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("debuggerAddress", "localhost:9222");
		driver3 = new ChromeDriver(options);

		driver3.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		driver3.manage().window().maximize();
		loginpagetest3 = new LoginPageTest();
		wait3 = new WebDriverWait(driver3, Duration.ofSeconds(30));
		helper3 = new Helper(driver3);
		utils3 = new Utils(driver3);
		actions3 = new Actions(driver3);
		// datacontainer = new HashMap<String, String>();
		detaillistreader3 = new DetailListReader(driver3);
		kpiCycleReviewPage3 = new KPICycleReviewPageObject(driver3);

		userselfreviewpageobject3 = new User_SelfReviewPageObject(driver3);

		managerViewPage = new ManagerViewPageObject(driver3);
//		loginpagetest3.loginToApplication(driver3, ConfigProp.ManagerEmailId.getKey(),
//				ConfigProp.ManagerEmailPassword.getKey());

	}

	public void launchHRHeadAdmin() throws IOException, InterruptedException {

		WebDriverManager.chromedriver().setup();
		driver4 = new ChromeDriver();
		driver4.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		driver4.manage().window().maximize();
		loginpagetest4 = new LoginPageTest();
		wait4 = new WebDriverWait(driver4, Duration.ofSeconds(30));
		helper4 = new Helper(driver4);
		utils4 = new Utils(driver4);
		actions4 = new Actions(driver4);

		// datacontainer = new HashMap<String, String>();
		detaillistreader4 = new DetailListReader(driver4);

		userselfreviewpageobject4 = new User_SelfReviewPageObject(driver4);

	
		loginpagetest4.loginToApplication(driver4, ConfigProp.HRHeadAdminEmailId.getKey(),
				ConfigProp.HRHeadAdminEmailPassword.getKey());

	}

	// Method to assert that the user details are as expected
	public void verifyUserDetails(String expectedUserName, String expectedUserRole, String expectedDOJ,
			String expectedStatus) {
		// Soft Assertion to verify user details
		softassert.assertEquals(kpiCycleReviewPage2.getUserName(), expectedUserName, "User Name doesn't match!");
		softassert.assertEquals(kpiCycleReviewPage2.getUserRole(), expectedUserRole, "User Role doesn't match!");
		softassert.assertEquals(kpiCycleReviewPage2.getDOJ(), expectedDOJ, "Date of Joining doesn't match!");
		softassert.assertEquals(kpiCycleReviewPage2.getStatus(), expectedStatus, "Status doesn't match!");

		// Assert all the soft assertions
		softassert.assertAll();
	}

	@Test
	public void user_KPI_Cycle_Fill_And_Validation() throws IOException, InterruptedException {
		launchUser();
		helper2.visitToKPIReviewCyclePage();

		utils2.waitForSpinnerToDisappear();
		Thread.sleep(2000);
		if (utils2.displayCheck(kpiCycleReviewPage2.NoKPICycleMessage)) {
			throw new SkipException("Skipping this test due no data available");
		}

		if (utils2.displayCheck(kpiCycleReviewPage2.kraPivot)) {
			kpiCycleReviewPage2.clickKRAPivot();

			kpiCycleReviewPage2.clickAddButton();

			Thread.sleep(2000);
			for (int i = 1; i <= 4; i++) {

				String kraText = "Increase Sales Performance - " + RandomStringUtils.randomAlphabetic(5);

				datacontainer.put("KRA" + i, kraText);

				kpiCycleReviewPage2.selectCategory("All");

				kpiCycleReviewPage2.enterKRA(kraText);

				// kpiCycleReviewPage2.enterWeightage("20");

				if (i == 4) {
					kpiCycleReviewPage2.clickSave();
					softassert.assertTrue(utils2.actionompletedalert(), "Alert is not dispalyed");
					utils2.waitTillAlertDisappear();
				} else {
					kpiCycleReviewPage2.clickSaveAndAddMore();
					softassert.assertTrue(utils2.actionompletedalert(), "Alert is not dispalyed");
				}
				utils2.waitTillAlertDisappear();

			}
			Thread.sleep(2000);
			try {
				String KRA1 = detaillistreader2.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleKRA.getKey(), 1,
						"KRA");
				String KRA2 = detaillistreader2.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleKRA.getKey(), 2,
						"KRA");
				String KRA3 = detaillistreader2.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleKRA.getKey(), 3,
						"KRA");
				String KRA4 = detaillistreader2.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleKRA.getKey(), 4,
						"KRA");
				softassert.assertEquals(KRA1, "1." + datacontainer.get("KRA1"), "Added KRA is not matching");
				softassert.assertEquals(KRA2, "2." + datacontainer.get("KRA2"), "Added KRA is not matching");
				softassert.assertEquals(KRA3, "3." + datacontainer.get("KRA3"), "Added KRA is not matching");
				softassert.assertEquals(KRA4, "4." + datacontainer.get("KRA4"), "Added KRA is not matching");
			}

			catch (Exception e) {

			}

		}
		/// Goal
		if (utils2.displayCheck(kpiCycleReviewPage2.goalsPivot)) {
			kpiCycleReviewPage2.clickGoalsPivot();

			kpiCycleReviewPage2.clickAddButton();

			Thread.sleep(2000);
			for (int i = 1; i <= 4; i++) {

				String goalText = "Increase Revenue - " + RandomStringUtils.randomAlphabetic(5);
				datacontainer.put("Goal" + i, goalText);

				// Enter Goal
				kpiCycleReviewPage2.enterGoal(goalText);

				// Select Target Unit
				kpiCycleReviewPage2.goalselectAveragePercentage();

				// Enter Target
				kpiCycleReviewPage2.goalenterTarget("10");

				kpiCycleReviewPage2.goalselectCategory("All");

				// kpiCycleReviewPage2.goalenterWeightage("25");

				if (i == 4) {
					kpiCycleReviewPage2.goalclickSave();
					softassert.assertTrue(utils2.actionompletedalert(), "Alert is not dispalyed");
					utils2.waitTillAlertDisappear();
				} else {
					kpiCycleReviewPage2.goalclickSaveAndAddMore();
					softassert.assertTrue(utils2.actionompletedalert(), "Alert is not dispalyed");
					utils2.waitTillAlertDisappear();
				}

			}
			Thread.sleep(2000);
			try {
				String Goal1 = detaillistreader2.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 1,
						"Goal");
				String Goal2 = detaillistreader2.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 2,
						"Goal");
				String Goal3 = detaillistreader2.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 3,
						"Goal");
				String Goal4 = detaillistreader2.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 4,
						"Goal");
				softassert.assertEquals(Goal1, "1." + datacontainer.get("Goal1"), "Added Goal is not matching");
				softassert.assertEquals(Goal2, "2." + datacontainer.get("Goal2"), "Added Goal is not matching");
				softassert.assertEquals(Goal3, "3." + datacontainer.get("Goal3"), "Added Goal is not matching");
				softassert.assertEquals(Goal4, "4." + datacontainer.get("Goal4"), "Added Goal is not matching");
			}

			catch (Exception e) {

			}

		}

		/// Competency

		if (utils2.displayCheck(kpiCycleReviewPage2.competencyPivot)) {
			kpiCycleReviewPage2.clickCompetencyPivot();

			kpiCycleReviewPage2.clickAddButton();

			Thread.sleep(3000);
			for (int i = 1; i <= 4; i++) {

				String competency = "Leadership & Communication - " + RandomStringUtils.randomAlphabetic(5);
				datacontainer.put("Competency" + i, competency);
				kpiCycleReviewPage2.enterCompetency(competency);

				kpiCycleReviewPage2.CompetencyselectAveragePercentage();

				kpiCycleReviewPage2.CompetencyenterTarget("10");

				kpiCycleReviewPage2.CompetencyselectCategory("All");

				// kpiCycleReviewPage2.CompetencyenterWeightage("25");

				if (i == 4) {
					kpiCycleReviewPage2.CompetencyclickSave();
					softassert.assertTrue(utils2.actionompletedalert(), "Alert is not dispalyed");
					utils2.waitTillAlertDisappear();
				} else {
					kpiCycleReviewPage2.CompetencyclickSaveAndAddMore();
					softassert.assertTrue(utils2.actionompletedalert(), "Alert is not dispalyed");
					utils2.waitTillAlertDisappear();
				}

			}
			Thread.sleep(2000);
			try {
				String Competency1 = detaillistreader2
						.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 1, "Competency");
				String Competency2 = detaillistreader2
						.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 2, "Competency");
				String Competency3 = detaillistreader2
						.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 3, "Competency");
				String Competency4 = detaillistreader2
						.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 4, "Competency");
				softassert.assertEquals(Competency1, "1." + datacontainer.get("Competency1"),
						"Added Competency is not matching");
				softassert.assertEquals(Competency2, "2." + datacontainer.get("Competency2"),
						"Added Competency is not matching");
				softassert.assertEquals(Competency3, "3." + datacontainer.get("Competency3"),
						"Added Competency is not matching");
				softassert.assertEquals(Competency4, "4." + datacontainer.get("Competency4"),
						"Added Competency is not matching");
			}

			catch (Exception e) {

			}

		}

		kpiCycleReviewPage2.clickSummaryPivot();
		Thread.sleep(2000);

		if (utils2.displayCheck(kpiCycleReviewPage2.achievementsTextBox))

		{

			String kpiAchievements = "kpiAchievements-" + RandomStringUtils.randomAlphabetic(15);
			datacontainer.put("kpiAchievements", kpiAchievements);
			kpiCycleReviewPage2.enterAchievements(kpiAchievements);
		}

		if (utils2.displayCheck(kpiCycleReviewPage2.selfReflectionTextBox))

		{
			String kpiselfReflection = "kpiselfReflection-" + RandomStringUtils.randomAlphabetic(15);
			datacontainer.put("kpiselfReflection", kpiselfReflection);
			kpiCycleReviewPage2.enterSelfReflections(kpiselfReflection);
		}

		if (utils2.displayCheck(kpiCycleReviewPage2.actionPlanTextBox))

		{
			String kpiactionPlan = "kpiactionPlan-" + RandomStringUtils.randomAlphabetic(15);
			datacontainer.put("kpiactionPlan", kpiactionPlan);

			kpiCycleReviewPage2.enterActionPlan(kpiactionPlan);
		}

		if (utils2.displayCheck(kpiCycleReviewPage2.summaryTextBox))

		{
			String kpisummary = "kpisummary-" + RandomStringUtils.randomAlphabetic(15);
			datacontainer.put("kpisummary", kpisummary);

			kpiCycleReviewPage2.enterSummary(kpisummary);
		}

		utils2.scrollToElement(kpiCycleReviewPage2.termsCheckBox);

		Thread.sleep(1000);
		kpiCycleReviewPage2.clicktermsCheckBox();

		String name = kpiCycleReviewPage2.getnameAsPerCompanyRecordsSignInValue();
		softassert.assertTrue(!name.isEmpty(), "Name as per company is not matching");
		kpiCycleReviewPage2.enterSignInText(ConfigProp.UserName.getKey());
		kpiCycleReviewPage2.clickSubmitSignButton();
		Thread.sleep(2000);
		utils2.clickConfirmButton2();
		softassert.assertTrue(utils2.actionompletedalert(), "Alert is not dispalyed");

		softassert.assertAll();
	}

	@Test(dependsOnMethods = "user_KPI_Cycle_Fill_And_Validation")
	public void user_Filled_KPI_Cycle_Prepopulate_Details_Validation() throws IOException, InterruptedException {

		launchUser();
		helper2.visitToKPIReviewCyclePage();
		utils2.waitForSpinnerToDisappear();
		Thread.sleep(2000);

		// ======================================================
		// ====================== KRA TAB =======================
		// ======================================================

		if (utils2.displayCheck(kpiCycleReviewPage2.kraPivot)) {

			kpiCycleReviewPage2.clickKRAPivot();

			Thread.sleep(2000);
			try {
				String KRA1 = detaillistreader2.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleKRA.getKey(), 1,
						"KRA");
				String KRA2 = detaillistreader2.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleKRA.getKey(), 2,
						"KRA");
				String KRA3 = detaillistreader2.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleKRA.getKey(), 3,
						"KRA");
				String KRA4 = detaillistreader2.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleKRA.getKey(), 4,
						"KRA");
				softassert.assertEquals(KRA1, "1." + datacontainer.get("KRA1"), "Added KRA is not matching");
				softassert.assertEquals(KRA2, "2." + datacontainer.get("KRA2"), "Added KRA is not matching");
				softassert.assertEquals(KRA3, "3." + datacontainer.get("KRA3"), "Added KRA is not matching");
				softassert.assertEquals(KRA4, "4." + datacontainer.get("KRA4"), "Added KRA is not matching");
			}

			catch (Exception e) {

			}

		}

		// ======================================================
		// ====================== GOALS TAB =====================
		// ======================================================

		if (utils2.displayCheck(kpiCycleReviewPage2.goalsPivot)) {

			kpiCycleReviewPage2.clickGoalsPivot();

			Thread.sleep(2000);
			try {
				String Goal1 = detaillistreader2.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 1,
						"Goal");
				String Goal2 = detaillistreader2.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 2,
						"Goal");
				String Goal3 = detaillistreader2.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 3,
						"Goal");
				String Goal4 = detaillistreader2.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 4,
						"Goal");
				softassert.assertEquals(Goal1, "1." + datacontainer.get("Goal1"), "Added Goal is not matching");
				softassert.assertEquals(Goal2, "2." + datacontainer.get("Goal2"), "Added Goal is not matching");
				softassert.assertEquals(Goal3, "3." + datacontainer.get("Goal3"), "Added Goal is not matching");
				softassert.assertEquals(Goal4, "4." + datacontainer.get("Goal4"), "Added Goal is not matching");
			}

			catch (Exception e) {

			}

		}

		// ======================================================
		// =================== COMPETENCY TAB ===================
		// ======================================================

		if (utils2.displayCheck(kpiCycleReviewPage2.competencyPivot)) {
			kpiCycleReviewPage2.clickCompetencyPivot();

			Thread.sleep(2000);
			try {
				String Competency1 = detaillistreader2
						.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 1, "Competency");
				String Competency2 = detaillistreader2
						.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 2, "Competency");
				String Competency3 = detaillistreader2
						.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 3, "Competency");
				String Competency4 = detaillistreader2
						.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 4, "Competency");
				softassert.assertEquals(Competency1, "1." + datacontainer.get("Competency1"),
						"Added Competency is not matching");
				softassert.assertEquals(Competency2, "2." + datacontainer.get("Competency2"),
						"Added Competency is not matching");
				softassert.assertEquals(Competency3, "3." + datacontainer.get("Competency3"),
						"Added Competency is not matching");
				softassert.assertEquals(Competency4, "4." + datacontainer.get("Competency4"),
						"Added Competency is not matching");
			}

			catch (Exception e) {

			}

		}

		// ======================================================
		// ====================== SUMMARY TAB ===================
		// ======================================================

		kpiCycleReviewPage2.clickSummaryPivot();
		Thread.sleep(2000);

		if (utils2.displayCheck(kpiCycleReviewPage2.achievementsTextBox)) {

			softassert.assertEquals(kpiCycleReviewPage2.getAchievementsValue(), datacontainer.get("kpiAchievements"),
					"KPI Achievements value mismatch");
		}

		if (utils2.displayCheck(kpiCycleReviewPage2.selfReflectionTextBox)) {

			softassert.assertEquals(kpiCycleReviewPage2.getSelfReflectionValue(),
					datacontainer.get("kpiselfReflection"), "KPI Self Reflection value mismatch");
		}

		if (utils2.displayCheck(kpiCycleReviewPage2.actionPlanTextBox)) {

			softassert.assertEquals(kpiCycleReviewPage2.getActionPlanValue(), // ✅ corrected method
					datacontainer.get("kpiactionPlan"), "KPI Action Plan value mismatch");
		}

		if (utils2.displayCheck(kpiCycleReviewPage2.summaryTextBox)) {

			softassert.assertEquals(kpiCycleReviewPage2.getSummaryValue(), datacontainer.get("kpisummary"),
					"KPI Summary value mismatch");
		}

		// ======================================================
		// ================= TERMS & SIGN VALIDATION ============
		// ======================================================

		utils2.scrollToElement(kpiCycleReviewPage2.termsCheckBox);
		Thread.sleep(2000);
		softassert.assertTrue(kpiCycleReviewPage2.termsCheckBox.isSelected(),
				"Terms & Conditions checkbox not selected");

		String name = kpiCycleReviewPage2.getnameAsPerCompanyRecordsSignInValue();
		softassert.assertFalse(name.isEmpty(), "Name as per company records is not matching");

		softassert.assertEquals(kpiCycleReviewPage2.getSignInValue(), // ✅ corrected method
				ConfigProp.UserName.getKey(), "KPI Action Plan value mismatch");

		softassert.assertAll();
	}

	@Test
	public void manager_KPI_Cycle_Fill_And_Validation_And_User_KPI_Validation()
			throws IOException, InterruptedException {

		launchManager();
		helper3.visitToKPIReviewCyclePage();
		utils3.waitForSpinnerToDisappear();
		kpiCycleReviewPage3.clickMyTeamTab();

		utils3.waitTillShimmerDisappear2();
		kpiCycleReviewPage3.enterNameSearch(ConfigProp.UserName.getKey());
		Thread.sleep(2000);

		try

		{
			utils3.clickFirstRowPencilIcon(ConfigProp.KPICycleMYTeam.getKey());
			String status = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleMTeamKRA.getKey(), 1,
					"Employee's KPI Status");
			softassert.assertEquals(status, "Completed", "Employee KPI Status is not matching");

		}

		catch (Exception e)

		{

		}

		Thread.sleep(2000);

		if (utils3.displayCheck(kpiCycleReviewPage3.kraPivot)) {
			kpiCycleReviewPage3.clickKRAPivot();

			kpiCycleReviewPage3.clickMyTeamAddButton();

			Thread.sleep(2000);
			for (int i = 1; i <= 1; i++) {

				String kraText = "Increase Sales Performance - " + RandomStringUtils.randomAlphabetic(5);
				datacontainer.put("KRA" + 5, kraText);

				kpiCycleReviewPage3.selectCategory("All");
				kpiCycleReviewPage3.enterKRA(kraText);

				if (i == 1) {
					kpiCycleReviewPage3.clickSave();
					softassert.assertTrue(utils3.actionompletedalert(), "Alert is not dispalyed");
					utils3.waitTillAlertDisappear();
				} else {
					kpiCycleReviewPage3.clickSaveAndAddMore();
					softassert.assertTrue(utils3.actionompletedalert(), "Alert is not dispalyed");
				}
				utils3.waitTillAlertDisappear();
			}

			Thread.sleep(2000);
			try {
				String KRA1 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleMTeamKRA.getKey(),
						1, "KRA");
				String KRA2 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleMTeamKRA.getKey(),
						2, "KRA");
				String KRA3 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleMTeamKRA.getKey(),
						3, "KRA");
				String KRA4 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleMTeamKRA.getKey(),
						4, "KRA");
				String KRA5 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleMTeamKRA.getKey(),
						5, "KRA");

				softassert.assertEquals(KRA1, "1." + datacontainer.get("KRA1"), "Added KRA is not matching");
				softassert.assertEquals(KRA2, "2." + datacontainer.get("KRA2"), "Added KRA is not matching");
				softassert.assertEquals(KRA3, "3." + datacontainer.get("KRA3"), "Added KRA is not matching");
				softassert.assertEquals(KRA4, "4." + datacontainer.get("KRA4"), "Added KRA is not matching");
				softassert.assertEquals(KRA4, "5." + datacontainer.get("KRA4"), "Added KRA is not matching");
			} catch (Exception e) {
			}

			if (utils3.displayCheck(kpiCycleReviewPage3.weigtageColumn)) {
				kpiCycleReviewPage3.enterWeightageForAll(20);
			}

		}

		/// Goal

		if (utils3.displayCheck(kpiCycleReviewPage3.goalsPivot)) {
			kpiCycleReviewPage3.clickGoalsPivot();
			kpiCycleReviewPage3.clickMyTeamAddButton();

			Thread.sleep(2000);
			for (int i = 1; i <= 1; i++) {

				String goalText = "Increase Revenue - " + RandomStringUtils.randomAlphabetic(5);
				datacontainer.put("Goal" + 5, goalText);

				kpiCycleReviewPage3.enterGoal(goalText);
				kpiCycleReviewPage3.goalselectAveragePercentage();
				kpiCycleReviewPage3.goalenterTarget("10");
				kpiCycleReviewPage3.goalselectCategory("All");

				if (i == 1) {
					kpiCycleReviewPage3.goalclickSave();
					softassert.assertTrue(utils3.actionompletedalert(), "Alert is not dispalyed");
					utils3.waitTillAlertDisappear();
				} else {
					kpiCycleReviewPage3.goalclickSaveAndAddMore();
					softassert.assertTrue(utils3.actionompletedalert(), "Alert is not dispalyed");
					utils3.waitTillAlertDisappear();
				}
			}

			Thread.sleep(2000);
			try {
				String Goal1 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 1,
						"Goal");
				String Goal2 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 2,
						"Goal");
				String Goal3 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 3,
						"Goal");
				String Goal4 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 4,
						"Goal");
				String Goal5 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 5,
						"Goal");

				softassert.assertEquals(Goal1, "1." + datacontainer.get("Goal1"), "Added Goal is not matching");
				softassert.assertEquals(Goal2, "2." + datacontainer.get("Goal2"), "Added Goal is not matching");
				softassert.assertEquals(Goal3, "3." + datacontainer.get("Goal3"), "Added Goal is not matching");
				softassert.assertEquals(Goal4, "4." + datacontainer.get("Goal4"), "Added Goal is not matching");
				softassert.assertEquals(Goal5, "5." + datacontainer.get("Goal5"), "Added Goal is not matching");
			} catch (Exception e) {
			}

			if (utils3.displayCheck(kpiCycleReviewPage3.weigtageColumn)) {
				kpiCycleReviewPage3.enterGoalWeightageForAll(20);
			}
		}
		/// Competency
		/// Goal
		if (utils3.displayCheck(kpiCycleReviewPage3.competencyPivot)) {
			kpiCycleReviewPage3.clickCompetencyPivot();
			kpiCycleReviewPage3.clickMyTeamAddButton();

			Thread.sleep(3000);
			for (int i = 1; i <= 1; i++) {

				String competency = "Leadership & Communication - " + RandomStringUtils.randomAlphabetic(5);
				datacontainer.put("Competency" + 5, competency);

				kpiCycleReviewPage3.enterCompetency(competency);
				kpiCycleReviewPage3.CompetencyselectAveragePercentage();
				kpiCycleReviewPage3.CompetencyenterTarget("10");
				kpiCycleReviewPage3.CompetencyselectCategory("All");

				if (i == 1) {
					kpiCycleReviewPage3.CompetencyclickSave();
					softassert.assertTrue(utils3.actionompletedalert(), "Alert is not dispalyed");
					utils3.waitTillAlertDisappear();
				} else {
					kpiCycleReviewPage3.CompetencyclickSaveAndAddMore();
					softassert.assertTrue(utils3.actionompletedalert(), "Alert is not dispalyed");
					utils3.waitTillAlertDisappear();
				}
			}

			Thread.sleep(2000);
			try {
				String Competency1 = detaillistreader3
						.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 1, "Competency");
				String Competency2 = detaillistreader3
						.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 2, "Competency");
				String Competency3 = detaillistreader3
						.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 3, "Competency");
				String Competency4 = detaillistreader3
						.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 4, "Competency");
				String Competency5 = detaillistreader3
						.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 4, "Competency");

				softassert.assertEquals(Competency1, "1." + datacontainer.get("Competency1"),
						"Added Competency is not matching");
				softassert.assertEquals(Competency2, "2." + datacontainer.get("Competency2"),
						"Added Competency is not matching");
				softassert.assertEquals(Competency3, "3." + datacontainer.get("Competency3"),
						"Added Competency is not matching");
				softassert.assertEquals(Competency4, "4." + datacontainer.get("Competency4"),
						"Added Competency is not matching");
				softassert.assertEquals(Competency5, "5." + datacontainer.get("Competency5"),
						"Added Competency is not matching");
			} catch (Exception e) {
			}

			if (utils3.displayCheck(kpiCycleReviewPage3.weigtageColumn)) {
				kpiCycleReviewPage3.enterWeightageForAll(20);
			}

		}

		kpiCycleReviewPage3.clickSummaryPivot();
		Thread.sleep(2000);

		if (utils3.displayCheck(kpiCycleReviewPage3.agreedUponGoalsTextBox)) {
			utils3.scrollToElement(kpiCycleReviewPage3.agreedUponGoalsTextBox);
			String agreedGoals = "kpiAchievements-" + RandomStringUtils.randomAlphabetic(15);
			datacontainer.put("agreedGoals", agreedGoals);
			kpiCycleReviewPage3.enterAgreedGoals(agreedGoals);
		}

		if (utils3.displayCheck(kpiCycleReviewPage3.summaryByAppraiserTextBox)) {
			String summaryByAppraiser = "summaryByAppraiser-" + RandomStringUtils.randomAlphabetic(15);
			datacontainer.put("summaryByAppraiser", summaryByAppraiser);
			kpiCycleReviewPage3.enterSummaryByAppraiser(summaryByAppraiser);
		}

		kpiCycleReviewPage3.clickApproveButton();

		Thread.sleep(2000);

		String name = kpiCycleReviewPage3.getmanagerameAsPerCompanyRecords();
		softassert.assertTrue(!name.isEmpty(), "Name as per company is not matching");
		kpiCycleReviewPage3.entermanagerSignInTextBox(ConfigProp.ManagerName.getKey());

		kpiCycleReviewPage3.clickApproveButton();

		Thread.sleep(2000);
		utils3.clickConfirmButton2();
		softassert.assertTrue(utils3.actionompletedalert(), "Alert is not dispalyed");

		softassert.assertAll();
	}

	@Test
	public void testThings() throws IOException, InterruptedException {

	}

	@Test
	public void verifyUserCanAddGoal() {

		if (utils2.displayCheck(kpiCycleReviewPage2.goalsPivot))

		{
			kpiCycleReviewPage2.clickGoalsPivot();

			String goalText = "Increase Revenue - " + RandomStringUtils.randomAlphabetic(5);

			// Enter Goal
			kpiCycleReviewPage2.enterGoal(goalText);

			// Select Target Unit
			kpiCycleReviewPage2.goalselectAbsoluteNumber();

			// Enter Target
			kpiCycleReviewPage2.goalenterTarget("100");

			kpiCycleReviewPage2.goalselectCategory("Sales");

			kpiCycleReviewPage2.goalenterWeightage("25");

			kpiCycleReviewPage2.goalclickSave();

		}

	}

	@Test
	public void verifyUserCanAddObjective() {

		if (utils2.displayCheck(kpiCycleReviewPage2.competencyPivot))

		{
			kpiCycleReviewPage2.clickCompetencyPivot();

			String competency = "Leadership & Communication - " + RandomStringUtils.randomAlphabetic(5);

			kpiCycleReviewPage2.enterCompetency(competency);

			kpiCycleReviewPage2.CompetencyselectAbsoluteNumber();

			kpiCycleReviewPage2.CompetencyenterTarget("10");

			kpiCycleReviewPage2.CompetencyselectCategory("Behavioral Skills");

			kpiCycleReviewPage2.CompetencyenterWeightage("25");

			kpiCycleReviewPage2.CompetencyclickSave();

		}

	}

	@Test(dependsOnMethods = "manager_KPI_Cycle_Fill_And_Validation_And_User_KPI_Validation")
	public void manager_Filled_KPICycle_Prepopulate_Details_Validation() throws IOException, InterruptedException {

		launchManager();
		helper3.visitToKPIReviewCyclePage();
		utils3.waitForSpinnerToDisappear();

		kpiCycleReviewPage3.clickMyTeamTab();
		utils3.waitTillShimmerDisappear2();

		kpiCycleReviewPage3.enterNameSearch(ConfigProp.UserName.getKey());
		Thread.sleep(2000);

		utils3.clickFirstRowPencilIcon(ConfigProp.KPICycleMYTeam.getKey());
		Thread.sleep(2000);

		// ======================================================
		// ====================== KRA TAB =======================
		// ======================================================

		if (utils3.displayCheck(kpiCycleReviewPage3.kraPivot)) {

			kpiCycleReviewPage3.clickKRAPivot();
			Thread.sleep(2000);

			try {
				String KRA1 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleMTeamKRA.getKey(),
						1, "KRA");
				String KRA2 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleMTeamKRA.getKey(),
						2, "KRA");
				String KRA3 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleMTeamKRA.getKey(),
						3, "KRA");
				String KRA4 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleMTeamKRA.getKey(),
						4, "KRA");
				String KRA5 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleMTeamKRA.getKey(),
						5, "KRA");

				softassert.assertEquals(KRA1, "1." + datacontainer.get("KRA1"), "KRA1 mismatch");
				softassert.assertEquals(KRA2, "2." + datacontainer.get("KRA2"), "KRA2 mismatch");
				softassert.assertEquals(KRA3, "3." + datacontainer.get("KRA3"), "KRA3 mismatch");
				softassert.assertEquals(KRA4, "4." + datacontainer.get("KRA4"), "KRA4 mismatch");
				softassert.assertEquals(KRA5, "5." + datacontainer.get("KRA5"), "KRA5 mismatch");

			} catch (Exception e) {
			}
		}

		// ======================================================
		// ====================== GOALS TAB =====================
		// ======================================================

		if (utils3.displayCheck(kpiCycleReviewPage3.goalsPivot)) {

			kpiCycleReviewPage3.clickGoalsPivot();
			Thread.sleep(2000);

			try {
				String Goal1 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 1,
						"Goal");
				String Goal2 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 2,
						"Goal");
				String Goal3 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 3,
						"Goal");
				String Goal4 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 4,
						"Goal");
				String Goal5 = detaillistreader3.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 5,
						"Goal");

				softassert.assertEquals(Goal1, "1." + datacontainer.get("Goal1"), "Goal1 mismatch");
				softassert.assertEquals(Goal2, "2." + datacontainer.get("Goal2"), "Goal2 mismatch");
				softassert.assertEquals(Goal3, "3." + datacontainer.get("Goal3"), "Goal3 mismatch");
				softassert.assertEquals(Goal4, "4." + datacontainer.get("Goal4"), "Goal4 mismatch");
				softassert.assertEquals(Goal5, "5." + datacontainer.get("Goal5"), "Goal5 mismatch");

			} catch (Exception e) {
			}
		}

		// ======================================================
		// =================== COMPETENCY TAB ===================
		// ======================================================

		if (utils3.displayCheck(kpiCycleReviewPage3.competencyPivot)) {

			kpiCycleReviewPage3.clickCompetencyPivot();
			Thread.sleep(2000);

			try {
				String Competency1 = detaillistreader3
						.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 1, "Competency");
				String Competency2 = detaillistreader3
						.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 2, "Competency");
				String Competency3 = detaillistreader3
						.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 3, "Competency");
				String Competency4 = detaillistreader3
						.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 4, "Competency");
				String Competency5 = detaillistreader3
						.getValueForGivenColumnNameAndRow2(ConfigProp.KPICycleGoal.getKey(), 5, "Competency");

				softassert.assertEquals(Competency1, "1." + datacontainer.get("Competency1"), "Competency1 mismatch");
				softassert.assertEquals(Competency2, "2." + datacontainer.get("Competency2"), "Competency2 mismatch");
				softassert.assertEquals(Competency3, "3." + datacontainer.get("Competency3"), "Competency3 mismatch");
				softassert.assertEquals(Competency4, "4." + datacontainer.get("Competency4"), "Competency4 mismatch");
				softassert.assertEquals(Competency5, "5." + datacontainer.get("Competency5"), "Competency5 mismatch");

			} catch (Exception e) {
			}
		}

		// ======================================================
		// ====================== SUMMARY TAB ===================
		// ======================================================

		kpiCycleReviewPage3.clickSummaryPivot();
		Thread.sleep(2000);

		if (utils3.displayCheck(kpiCycleReviewPage3.agreedUponGoalsTextBox)) {
			softassert.assertEquals(kpiCycleReviewPage3.getAgreedGoalsValue(), datacontainer.get("agreedGoals"),
					"Agreed Goals mismatch");
		}

		if (utils3.displayCheck(kpiCycleReviewPage3.summaryByAppraiserTextBox)) {
			softassert.assertEquals(kpiCycleReviewPage3.getSummaryByAppraiserValue(),
					datacontainer.get("summaryByAppraiser"), "Summary By Appraiser mismatch");
		}

		// ======================================================
		// ================= SIGN VALIDATION ====================
		// ======================================================

		String managerName = kpiCycleReviewPage3.getmanagerameAsPerCompanyRecords();
		softassert.assertFalse(managerName.isEmpty(), "Manager name not displayed");

		softassert.assertEquals(kpiCycleReviewPage3.getManagerSignInTextBoxValue(), ConfigProp.ManagerName.getKey(),
				"Manager Sign In value mismatch");

		softassert.assertAll();
	}

	@AfterClass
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
