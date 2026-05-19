package com.cubiclogics.testcases;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import java.io.IOException;
import java.io.ObjectInputFilter.Config;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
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
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.AdditionalManagerPageObject;
import com.cubiclogics.pageobjects.AdditionalManagerSettingsPageObject;
import com.cubiclogics.pageobjects.AppraisalCyclePageObject;
import com.cubiclogics.pageobjects.AssignTemplatePageObject;
import com.cubiclogics.pageobjects.CalculationSettingsPageObject;
import com.cubiclogics.pageobjects.GeneralSettingsPageObject;
import com.cubiclogics.pageobjects.GlobalTemplatesPageObject;
import com.cubiclogics.pageobjects.GoalsPageObject;
import com.cubiclogics.pageobjects.HRReviewPageObject;
import com.cubiclogics.pageobjects.HomePageObject;
import com.cubiclogics.pageobjects.KRAModuleSectionPageObject;
import com.cubiclogics.pageobjects.ManagerViewPageObject;
import com.cubiclogics.pageobjects.ModulesPageObject;
import com.cubiclogics.pageobjects.PDFSettingsPageObject;
import com.cubiclogics.pageobjects.PraisePageObject;
import com.cubiclogics.pageobjects.RequestsPageObject;
import com.cubiclogics.pageobjects.UserPageObject;
import com.cubiclogics.pageobjects.User_SelfReviewPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;
import com.fasterxml.jackson.core.sym.Name;

import io.github.bonigarcia.wdm.WebDriverManager;


@Listeners({ listeners.TestListener.class })

public class reviewTest extends Base {

	Helper helper;
//	Actions actions;
	Utils utils;
	LoginPageTest loginpagetest;

	DetailListReader detaillistreader;
	User_SelfReviewPageObject userselfreviewpageobject;
	UserPageObject userpageobject;
	AppraisalCyclePageObject appraisalPage;
	GeneralSettingsPageObject generalPage;
	private CalculationSettingsPageObject calculationPage;
	private AssignTemplatePageObject assignTemplatePage;

	Map<String, String> kramodulesectiondata;
	private Map<String, String> datacontainer = new HashMap<String, String>(); // remove initilization
	Map<String, String> userdata;

	private Map<String, String> moduledata;
	private Map<String, String> othersdata;
	private ModulesPageObject modulePage;
	private WebDriverWait wait2;

	GeneralSettingsPageObject generalsettingspageobject;
	private PDFSettingsPageObject pdfSettings;
	private KRAModuleSectionPageObject kRAModuleSectionPage;
	private String ackText;
	private KRAModuleSectionPageObject kRAModuleSectionPage2;
	private Helper helper2;
	private Actions actions2;
	private LoginPageTest loginpagetest2;
	private Utils utils2;
	private DetailListReader detaillistreader2;
	private PraisePageObject praisePage2;
	private WebDriver driver2;
	private User_SelfReviewPageObject userselfreviewpageobject2;
	private GlobalTemplatesPageObject globalTemplatesPage;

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
	private AdditionalManagerPageObject additionalManagerPage3;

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

	private Helper helper5;
	private LoginPageTest loginpagetest5;
	private Utils utils5;
	private DetailListReader detaillistreader5;
	private WebDriver driver5;
	private User_SelfReviewPageObject userselfreviewpageobject5;
	private Actions actions5;
	private WebDriverWait wait5;
	private AdditionalManagerSettingsPageObject additionalManagerPage5;

	private RequestsPageObject requestPage;
	private Map<String, String> appraisalcycledata;
	private String appraiserCycleName;
	private String expireCycleName = "Appraisal-cycle-001";
	private double calculatedOverallKRARating = 0.00;
	private double calculatedOverallGoalRating = 0.00;
	private double calculatedOverallCompetencyRating = 0.00;

	private double actualOverallKRARating = 0.00;
	private double actualOverallGoalRating = 0.00;
	private double actualverallCompetencyRating = 0.00;

	private double calculatingOverallRating = 0.00;
	double calculatingOverallRating_Appraiser = 0.0;
	private double actualOverallRating = 0.00;

	private boolean KraWeightageFlag = false;
	private boolean KraRatingFlag = false;

	private boolean goalWeightageFlag = false;
	private boolean goalRatingFlag = false;

	private boolean competencyWeightageFlag = false;
	private boolean competencyRatingFlag = false;

	private boolean KraWeightageFlag_Appraiser = false;
	private boolean KraRatingFlag_Appraiser = false;

	private boolean goalWeightageFlag_Appraiser = false;
	private boolean goalRatingFlag_Appraiser = false;

	private boolean competencyWeightageFlag_Appraiser = false;
	private boolean competencyRatingFlag_Apparaiser = false;
	
	

	private boolean KraWeightageFlag_AddAppraiser = false;
	private boolean KraRatingFlag_AddAppraiser = false;

	private boolean goalWeightageFlag_AddAppraiser = false;
	private boolean goalRatingFlag_AddAppraiser = false;

	private boolean competencyWeightageFlag_AddAppraiser = false;
	private boolean competencyRatingFlag_AddApparaiser = false;
	
	
	
	
	
	
	
	
	
	
	
	
	

	private double actualTotalKRARating = 0.00;
	private double actualTotalGoalRating = 0.00;
	private double actualTotalCompetencyRating = 0.00;

	private double calculatedTotalKRARating;
	private double calculatedlTotalGoalRating;
	private double CalculatedTotalCompetencyRating;

	private double actualTotalKRARating_Appraiser;
	private double actualTotalGoalRating_Appraiser;
	private double actualTotalCompetencyRating_Appraiser;

	private double calculatedTotalKRARating_Appraiser;
	private double calculatedlTotalGoalRating_Appraiser;
	private double CalculatedTotalCompetencyRating_Appraiser;

	private String absoluteNumberTotalKRA;
	private String absoluteNumberTotalGoal;
	private String absoluteNumberTotalCompetency;
	private String absoluteNumberOverAll;

	private double absoluteAverageTotalKRA;
	private double absoluteAverageTotalGoal;
	private double absoluteAverageTotalCompetency;
	private double absoluteAverageOverAll;

	private String absoluteNumberTotalKRA_Appraiser;
	private String absoluteNumberTotalGoal_Appraiser;
	private String absoluteNumberTotalCompetency_Appraiser;
	private String absoluteNumberOverAll_Appraiser;

	private double absoluteAverageTotalKRA_Appraiser;
	private double absoluteAverageTotalGoal_Appraiser;
	private double absoluteAverageTotalCompetency_Appraiser;
	private double absoluteAverageTotalOverAll_Apprer;

	double calculatingOverallRating_AddAppraiser;
	private double actualTotalKRARating_AddAppraiser;
	private double actualTotalGoalRating_AddAppraiser;
	private double actualTotalCompetencyRating_AddAppraiser;

	private double calculatedTotalKRARating_AddAppraiser;
	private double calculatedlTotalGoalRating_AddAppraiser;
	private double CalculatedTotalCompetencyRating_AddAppraiser;

	private String absoluteNumberTotalKRA_AddAppraiser;
	private String absoluteNumberTotalGoal_AddAppraiser;
	private String absoluteNumberTotalCompetency_AddAppraiser;
	private String absoluteNumberOverAll_AddAppraiser;

	private double absoluteAverageTotalKRA_AddAppraiser;
	private double absoluteAverageTotalGoal_AddAppraiser;
	private double absoluteAverageTotalCompetency_AddAppraiser;
	private double absoluteAverageTotalOverAll_AddAppraiser;

	private int kraModuleWeigtage;
	private int goalModuleWeigtage;
	private int competencyModuleWeigtage;

	private int maxRating;
	///// Factory data provider variables ////////
	private boolean kraModule;
	private boolean goalModule;
	private boolean competencyModule;
	private boolean rating;
	private String calculateRating;
	private String overAllRating;

	boolean isUserReviewSubmissionReached;
	boolean isManagerReviewSubmissionReached;
	boolean isAdditionalManagerReviewSubmissionReached;
	boolean isAdditionalReviewRequestSubmission;
	public reviewTest(Boolean kraModule, boolean goalModule, boolean competencyModule, boolean rating,
			String calculateRating, String overAllRating) throws IOException {
		// super();
		userdata = new HashMap<String, String>();
		userdata = utils.getJsonData("User");
		moduledata = new HashMap<String, String>();
		moduledata = utils.getJsonData("modules");
		appraisalcycledata = new HashMap<String, String>();
		appraisalcycledata = utils.getJsonData("createAppraisalForm");
		kramodulesectiondata = new HashMap<String, String>();
		kramodulesectiondata = utils.getJsonData("KRAModuleSection");
		othersdata = new HashMap<String, String>();
		othersdata = utils.getJsonData("others");
		maxRating = Integer.parseInt(othersdata.get("maxRating").trim());
		this.kraModule = kraModule;
		this.goalModule = goalModule;
		this.competencyModule = competencyModule;
		this.rating = rating;
		this.calculateRating = calculateRating;
		this.overAllRating = overAllRating;

	}

	@BeforeGroups(value = "admin", alwaysRun = true)
	public void Browser_Launch_And_Login(ITestContext context) throws IOException, InterruptedException {
		launchBrowser();
		context.setAttribute("WebDriver", getDriver());

		userselfreviewpageobject = new User_SelfReviewPageObject(getDriver());

		calculationPage = new CalculationSettingsPageObject(getDriver());
		utils = new Utils(getDriver());
		loginpagetest = new LoginPageTest();
		helper = new Helper(getDriver());
		appraisalPage = new AppraisalCyclePageObject(getDriver());
		detaillistreader = new DetailListReader(getDriver());
		pdfSettings = new PDFSettingsPageObject(getDriver());
		generalsettingspageobject = new GeneralSettingsPageObject(getDriver());
		userpageobject = new UserPageObject(getDriver());
		modulePage = new ModulesPageObject(getDriver());
		globalTemplatesPage = new GlobalTemplatesPageObject(getDriver());
		assignTemplatePage = new AssignTemplatePageObject(getDriver());
		kRAModuleSectionPage = new KRAModuleSectionPageObject(getDriver());

		loginpagetest.loginToApplication(getDriver());

		// datacontainer = new HashMap<String, String>();

	}

	@BeforeMethod(alwaysRun = true)
	public void setupTest(Method method, ITestResult result) {

		// ✅ Assign correct driver based on group
		if (method.isAnnotationPresent(Test.class)) {

			Test test = method.getAnnotation(Test.class);

			if (Arrays.asList(test.groups()).contains("user")) {
				result.setAttribute("driver", driver2);
			} else if (Arrays.asList(test.groups()).contains("manager")) {
				result.setAttribute("driver", driver3);
			} else if (Arrays.asList(test.groups()).contains("hrHeadAdmin")) {
				result.setAttribute("driver", driver4);
			} else {
				result.setAttribute("driver", getDriver()); // admin/default
			}
		}
	}

	@BeforeGroups(value = "user", alwaysRun = true)
	public void launchUser(ITestContext context) throws IOException, InterruptedException {
//		WebDriverManager.chromedriver().setup();
//
//		ChromeOptions options = new ChromeOptions();
//		options.setExperimentalOption("debuggerAddress", "localhost:9222");
//		driver2 = new ChromeDriver(options);
//
//		driver2.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
//		driver2.manage().window().maximize();

		this.driver2 = createDriver();
		context.setAttribute("WebDriver2", driver2);
		utils2 = new Utils(driver2);
		loginpagetest2 = new LoginPageTest();

		helper2 = new Helper(driver2);
		actions2 = new Actions(driver2);
		detaillistreader2 = new DetailListReader(driver2);
		this.wait2 = new WebDriverWait(driver2, Duration.ofSeconds(30));
		userselfreviewpageobject2 = new User_SelfReviewPageObject(driver2);
		loginpagetest2.loginToApplication(driver2, ConfigProp.UserEmailId.getKey(), ConfigProp.UserPassword.getKey());

	}

	@BeforeGroups(value = "manager", alwaysRun = true)
	public void launchManager(ITestContext context) throws IOException, InterruptedException {

		this.driver3 = createDriver();
		context.setAttribute("WebDriver3", driver3);

		wait3 = new WebDriverWait(driver3, Duration.ofSeconds(30));
		helper3 = new Helper(driver3);
		utils3 = new Utils(driver3);
		actions3 = new Actions(driver3);
		// datacontainer = new HashMap<String, String>();
		detaillistreader3 = new DetailListReader(driver3);

		userselfreviewpageobject3 = new User_SelfReviewPageObject(driver3);
		additionalManagerPage3 = new AdditionalManagerPageObject(driver3);
		managerViewPage = new ManagerViewPageObject(driver3);
		loginpagetest3 = new LoginPageTest();
		loginpagetest3.loginToApplication(driver3, ConfigProp.ManagerEmailId.getKey(),
				ConfigProp.ManagerEmailPassword.getKey());

	}

	@BeforeGroups(value = "additionalmanager", alwaysRun = true)
	public void launchAdditionalManager(ITestContext context) throws IOException, InterruptedException {

		this.driver5 = createDriver();
		context.setAttribute("WebDriver5", driver5);

		wait5 = new WebDriverWait(driver5, Duration.ofSeconds(30));
		helper5 = new Helper(driver5);
		utils5 = new Utils(driver5);
		actions5 = new Actions(driver5);
		detaillistreader5 = new DetailListReader(driver5);

		userselfreviewpageobject5 = new User_SelfReviewPageObject(driver5);
		additionalManagerPage5 = new AdditionalManagerSettingsPageObject(driver5);
		loginpagetest5 = new LoginPageTest();
		loginpagetest5.loginToApplication(driver3, ConfigProp.ManagerEmailId.getKey(),
				ConfigProp.ManagerEmailPassword.getKey());

	}

	@BeforeGroups(value = "hrHeadAdmin", alwaysRun = true)

	public void launchHRHeadAdmin(ITestContext context) throws IOException, InterruptedException {

//		WebDriverManager.chromedriver().setup();
//		ChromeOptions options = new ChromeOptions();
//		options.setExperimentalOption("debuggerAddress", "localhost:9222");
//		driver4 = new ChromeDriver(options);
//		driver4.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
//		driver4.manage().window().maximize();

		this.driver4 = createDriver();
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

	@DataProvider(name = "modulesAndRatingData")
	public static Object[][] getData() {

		return new Object[][] { { true, true, true, false, "NA", "NA" },

				{ true, true, false, false, "NA", "NA" }, { true, false, true, false, "NA", "NA" },
				{ true, false, true, false, "NA", "NA" }, { true, false, false, false, "NA", "NA" },
				{ false, true, false, false, "NA", "NA" } };
	}

	@DataProvider(name = "modulesAndRatingData2")
	public static Object[][] getData2() {

		return new Object[][] { { true, true, true, true, "Question", "Absolute Rating" } };
	}

	@Factory(dataProvider = "modulesAndRatingData2")
	public static Object[] factoryMethod(Boolean kraModule, boolean goalModule, boolean competencyModule,
			boolean rating, String calculateRating, String overAllRating) throws IOException {

		return new Object[] {
				new reviewTest(kraModule, goalModule, competencyModule, rating, calculateRating, overAllRating) };
	}

	@Test(groups = "admin", priority = 1)
	public void KRA_Modules_Section_And_Modules_And_Validation_At_Admin() throws InterruptedException {

		helper.visitTOKRAModuleSetting();

		Thread.sleep(3000);

		String achievement = "Acheivement" + RandomStringUtils.randomAlphanumeric(10);
		String selfReflection = "Self Reflection-" + RandomStringUtils.randomAlphanumeric(8);
		String actionPlan = "Action Plan-" + RandomStringUtils.randomAlphanumeric(8);
		String summaryEmployee = "Summary Employee-" + RandomStringUtils.randomAlphanumeric(8);
		String summaryAppraiser = "Summary Appraiser-" + RandomStringUtils.randomAlphanumeric(8);
		String agreedGoals = "Agreed Goals-" + RandomStringUtils.randomAlphanumeric(8);
		datacontainer.put("achievement", achievement);

		datacontainer.put("achievement", achievement);
		datacontainer.put("selfReflection", selfReflection);
		datacontainer.put("actionPlan", actionPlan);
		datacontainer.put("summaryEmployee", summaryEmployee);
		datacontainer.put("summaryAppraiser", summaryAppraiser);
		datacontainer.put("agreedGoals", agreedGoals);

		// Achievements
		if (kramodulesectiondata.get("achievements").equalsIgnoreCase("true")) {
			if (!kRAModuleSectionPage.isAchievementsEnabled()) {
				kRAModuleSectionPage.toggleAchievements();
			}
			kRAModuleSectionPage.enterAchievementsName(achievement);
		} else {
			if (kRAModuleSectionPage.isAchievementsEnabled()) {
				kRAModuleSectionPage.toggleAchievements();
			}
		}

		// Self Reflections
		if (kramodulesectiondata.get("selfReflections").equalsIgnoreCase("true")) {
			if (!kRAModuleSectionPage.isSelfReflectionsEnabled()) {
				kRAModuleSectionPage.toggleSelfReflections();
			}
			kRAModuleSectionPage.enterSelfReflectionsName(selfReflection);
		} else {
			if (kRAModuleSectionPage.isSelfReflectionsEnabled()) {
				kRAModuleSectionPage.toggleSelfReflections();
			}
		}

		// Employee Action Plan
		if (kramodulesectiondata.get("employeesActionPlan").equalsIgnoreCase("true")) {
			if (!kRAModuleSectionPage.isEmployeeActionPlanEnabled()) {
				kRAModuleSectionPage.toggleEmployeeActionPlan();
			}
			kRAModuleSectionPage.enterEmployeeActionPlanName(actionPlan);
		} else {
			if (kRAModuleSectionPage.isEmployeeActionPlanEnabled()) {
				kRAModuleSectionPage.toggleEmployeeActionPlan();
			}
		}

		// Summary by Employee
		if (kramodulesectiondata.get("summaryByEmployee").equalsIgnoreCase("true")) {
			if (!kRAModuleSectionPage.isSummaryByEmployeeEnabled()) {
				kRAModuleSectionPage.toggleSummaryByEmployee();
			}
			kRAModuleSectionPage.enterSummaryByEmployeeName(summaryEmployee);
		} else {
			if (kRAModuleSectionPage.isSummaryByEmployeeEnabled()) {
				kRAModuleSectionPage.toggleSummaryByEmployee();
			}
		}

		// Summary by Appraiser
		if (kramodulesectiondata.get("summaryByAppraiser").equalsIgnoreCase("true")) {
			if (!kRAModuleSectionPage.isSummaryByAppraiserEnabled()) {
				kRAModuleSectionPage.toggleSummaryByAppraiser();
			}
			kRAModuleSectionPage.enterSummaryByAppraiserName(summaryAppraiser);
		} else {
			if (kRAModuleSectionPage.isSummaryByAppraiserEnabled()) {
				kRAModuleSectionPage.toggleSummaryByAppraiser();
			}
		}

		// Agreed Upon Goals
		if (kramodulesectiondata.get("agreedUponGoals").equalsIgnoreCase("true")) {
			if (!kRAModuleSectionPage.isAgreedGoalsEnabled()) {
				kRAModuleSectionPage.toggleAgreedGoals();
			}
			kRAModuleSectionPage.enterAgreedGoalsName(agreedGoals);
		} else {
			if (kRAModuleSectionPage.isAgreedGoalsEnabled()) {
				kRAModuleSectionPage.toggleAgreedGoals();
			}
		}

		kRAModuleSectionPage.clickSaveIcon();

		softassert.assertTrue(utils.actionompletedalert(), "Al toggle is not enabled");

		utils.waitTillAlertDisappear();
		helper.visitTOKRAModuleSetting();

		Thread.sleep(2000);
		softassert.assertTrue(kRAModuleSectionPage.isAchievementsEnabled(), "Achievements toggle is not enabled");

		utils.waitTillShimmerDisappear();

		// Validation after saving
		if (kramodulesectiondata.get("achievements").equalsIgnoreCase("true")) {
			softassert.assertTrue(kRAModuleSectionPage.isAchievementsEnabled(),
					"Achievements toggle is not enabled when it should be");
			softassert.assertEquals(kRAModuleSectionPage.getAchievementsName(), achievement,
					"Entered Achievement name is mismatched in KRA Module section setting");
		} else {
			softassert.assertFalse(kRAModuleSectionPage.isAchievementsEnabled(),
					"Achievements toggle is enabled when it shouldn't be");
		}

		if (kramodulesectiondata.get("selfReflections").equalsIgnoreCase("true")) {
			softassert.assertTrue(kRAModuleSectionPage.isSelfReflectionsEnabled(),
					"Self Reflection toggle is not enabled when it should be");
			softassert.assertEquals(kRAModuleSectionPage.getSelfReflectionsName(), selfReflection,
					"Entered Self Reflection name is mismatched in KRA Module section setting");
		} else {
			softassert.assertFalse(kRAModuleSectionPage.isSelfReflectionsEnabled(),
					"Self Reflection toggle is enabled when it shouldn't be");
		}

		if (kramodulesectiondata.get("employeesActionPlan").equalsIgnoreCase("true")) {
			softassert.assertTrue(kRAModuleSectionPage.isEmployeeActionPlanEnabled(),
					"Employee Action Plan toggle is not enabled when it should be");
			softassert.assertEquals(kRAModuleSectionPage.getEmployeeActionPlanName(), actionPlan,
					"Entered Employee Action Plan name is mismatched in KRA Module section setting");
		} else {
			softassert.assertFalse(kRAModuleSectionPage.isEmployeeActionPlanEnabled(),
					"Employee Action Plan toggle is enabled when it shouldn't be");
		}

		if (kramodulesectiondata.get("summaryByEmployee").equalsIgnoreCase("true")) {
			softassert.assertTrue(kRAModuleSectionPage.isSummaryByEmployeeEnabled(),
					"Summary by Employee toggle is not enabled when it should be");
			softassert.assertEquals(kRAModuleSectionPage.getSummaryByEmployeeName(), summaryEmployee,
					"Entered Summary by Employee name is mismatched in KRA Module section setting");
		} else {
			softassert.assertFalse(kRAModuleSectionPage.isSummaryByEmployeeEnabled(),
					"Summary by Employee toggle is enabled when it shouldn't be");
		}

		if (kramodulesectiondata.get("summaryByAppraiser").equalsIgnoreCase("true")) {
			softassert.assertTrue(kRAModuleSectionPage.isSummaryByAppraiserEnabled(),
					"Summary by Appraiser toggle is not enabled when it should be");
			softassert.assertEquals(kRAModuleSectionPage.getSummaryByAppraiserName(), summaryAppraiser,
					"Entered Summary by Appraiser name is mismatched in KRA Module section setting");
		} else {
			softassert.assertFalse(kRAModuleSectionPage.isSummaryByAppraiserEnabled(),
					"Summary by Appraiser toggle is enabled when it shouldn't be");
		}

		if (kramodulesectiondata.get("agreedUponGoals").equalsIgnoreCase("true")) {
			softassert.assertTrue(kRAModuleSectionPage.isAgreedGoalsEnabled(),
					"Agreed Goals toggle is not enabled when it should be");
			softassert.assertEquals(kRAModuleSectionPage.getAgreedGoalsName(), agreedGoals,
					"Entered Agreed Goals name is mismatched in KRA Module section setting");
		} else {
			softassert.assertFalse(kRAModuleSectionPage.isAgreedGoalsEnabled(),
					"Agreed Goals toggle is enabled when it shouldn't be");
		}

	}

	@Test(groups = "admin", priority = 2)
	public void modules_Buttons_And_Name_Validation_At_Admin() throws InterruptedException {

		helper.visitModulePage();
		Thread.sleep(3000);

		// Define module names with random suffixes
		String kraName = "KRA-" + RandomStringUtils.randomAlphanumeric(10);
		String goalsName = "Goals-" + RandomStringUtils.randomAlphanumeric(8);
		String competencyName = "Competency-" + RandomStringUtils.randomAlphanumeric(8);

		// Populate data container
		datacontainer.put("kra", kraName);
		datacontainer.put("goals", goalsName);
		datacontainer.put("competency", competencyName);

		// KRA Module Section
		if (kraModule) {
			if (!modulePage.isKRAToggleOn()) {
				modulePage.toggleKRA();
			}
			modulePage.enterKRAName(kraName);
		}

		else {
			if (modulePage.isKRAToggleOn()) {
				modulePage.toggleKRA();
			}

		}

		// Goals Module Section
		if (goalModule) {
			if (!modulePage.isGoalsToggleOn()) {
				modulePage.toggleGoals();
			}
			modulePage.enterGoalsName(goalsName);
		} else {
			if (modulePage.isGoalsToggleOn()) {
				modulePage.toggleGoals();
			}
		}

		// Competency Skills Module Section
		if (competencyModule) {
			if (!modulePage.isCompetencyToggleOn()) {
				modulePage.toggleCompetencySkills();
			}
			modulePage.enterCompetencySkillsName(competencyName);
		} else {
			if (modulePage.isCompetencyToggleOn()) {
				modulePage.toggleCompetencySkills();
			}
		}

		modulePage.clickSave();

		// Validate modules after saving
		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		utils.waitTillAlertDisappear();
		helper.visitModulePage();

		Thread.sleep(2000);

		// Validate KRA
		;
		if (kraModule) {
			softassert.assertTrue(modulePage.isKRAToggleOn(), "KRA toggle is not enabled");
			softassert.assertEquals(modulePage.getKRAName(), kraName, "KRA name is mismatched in Module Settings");
		} else

		{
			softassert.assertFalse(modulePage.isKRAToggleOn(), "KRA toggle is enabled");
		}

		// Validate Goals

		if (goalModule) {
			softassert.assertTrue(modulePage.isGoalsToggleOn(), "Goals toggle is not enabled");
			softassert.assertEquals(modulePage.getGoalsName(), goalsName,
					"Goals name is mismatched in Module Settings");
		} else {
			softassert.assertFalse(modulePage.isGoalsToggleOn(), "Goals toggle is  enabled");
		}

		// Validate Competency Skills

		if (competencyModule) {
			softassert.assertTrue(modulePage.isCompetencyToggleOn(), "Competency toggle is not enabled");
			softassert.assertEquals(modulePage.getCompetencySkillsName(), competencyName,
					"Competency name is mismatched in Module Settings");
		}

		else {

			softassert.assertFalse(modulePage.isCompetencyToggleOn(), "Competency toggle is  enabled");

		}

		softassert.assertAll();
	}

	@Test(groups = "admin", priority = 3)
	public void getUserDetailsFrom_UserList() throws InterruptedException {

		helper.visitToGeneralSettings();
		Thread.sleep(2000);
		generalsettingspageobject.clickDateformatDropdown();
		utils.selectDropDownOptionType2("MM/DD/YYYY");

		generalsettingspageobject.clickSaveDateFormat();
		Thread.sleep(2000);
		helper.visitToUser();
		userpageobject.enterNameColumnSearch(ConfigProp.UserName.getKey());
		Thread.sleep(2000);
		if (utils.isNoDataAvailableDisplayed(ConfigProp.UserPageId.getKey()))

		{

			userpageobject.clickAdduserButton();
			Thread.sleep(2000);
			userpageobject.clickAddUser();
			userpageobject.enterName(ConfigProp.UserEmailId.getKey());

			utils.selectUserFromSuggestionDropdown(ConfigProp.UserEmailId.getKey());
			Thread.sleep(3000);

			userpageobject.selectRole();
			utils.selectDropDownOptionType2(ConfigProp.UserRole.getKey());
			userpageobject.selectGender();
			utils.selectDropDownOptionType2(ConfigProp.UserGender.getKey());
			userpageobject.selectEmployeeType();
			utils.selectDropDownOptionType2("Full Time");
			userpageobject.selectUserStatus();
			utils.selectDropDownOptionType2("Active");
			utils.clickConfirmButton2();

			if (userdata.get("externalManagerEmail").equalsIgnoreCase("true")) {
				userpageobject.enterExternalManagerName(ConfigProp.ExternalManagerEmail.getKey());
				utils.selectUserFromSuggestionDropdown(ConfigProp.ExternalManagerEmail.getKey());
				userpageobject.enterWeightage(userdata.get("weightage"));
			}

			userpageobject.clickSave();
			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
			Thread.sleep(3000);
			userpageobject.enterNameColumnSearch(ConfigProp.UserName.getKey());
			Thread.sleep(2000);

			utils.clickFirstElipseIcon();
			utils.clickEditIcon();
			Thread.sleep(2000);

			datacontainer.put("jobTitle", userpageobject.getJobTitle());
			datacontainer.put("department", userpageobject.getDepartment());

			datacontainer.put("dateOfJoining", userpageobject.getDateOfJoining());
			datacontainer.put("managerName", userpageobject.getManager());

			if (userdata.get("externalManagerEmail").equalsIgnoreCase("true")) {

			}

			datacontainer.put("externalManagerName", userpageobject.getExternalManagerName());

		}

		else

		{
			utils.clickFirstElipseIcon();
			utils.clickEditIcon();
			Thread.sleep(2000);

			datacontainer.put("jobTitle", userpageobject.getJobTitle());
			datacontainer.put("department", userpageobject.getDepartment());

			datacontainer.put("dateOfJoining", userpageobject.getDateOfJoining());
			datacontainer.put("managerName", userpageobject.getManager());

		}

		System.out.println(datacontainer.get("jobTitle"));
		System.out.println(datacontainer.get("department"));
		System.out.println(datacontainer.get("dateOfJoining"));
		System.out.println(datacontainer.get("managerName"));
	}

	@Test(groups = "admin", priority = 4)
	public void others_Settings__For_Appraisal_Cycle() throws InterruptedException {

		try {

			if (rating) {
				helper.visitToGeneralSettings();

				utils.waitForSpinnerToDisappear();
				Thread.sleep(2000);
				if (!generalsettingspageobject.isRatingTypeSelected(overAllRating)) {
					generalsettingspageobject.selectRatingType(overAllRating);
					softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed1");
					utils.waitTillAlertDisappear();
				}

				helper.visitToCalculationSettings();
				Thread.sleep(2000);

				if (!calculationPage.isRatingCalculationTypeSelected(calculateRating)) {
					calculationPage.selectRatingCalculationType(calculateRating);
					calculationPage.clickSaveButton();
					softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed2");
					utils.waitTillAlertDisappear();
				}

				helper.visitTOKRAModuleSetting();
				Thread.sleep(2000);
				if (!kRAModuleSectionPage.isWeightageEnabled()) {
					kRAModuleSectionPage.toggleWeightage();
					kRAModuleSectionPage.clickSaveIcon();
					utils.waitTillAlertDisappear();

				}

			}

			else {

				helper.visitTOKRAModuleSetting();
				Thread.sleep(2000);
				if (kRAModuleSectionPage.isWeightageEnabled()) {
					kRAModuleSectionPage.toggleWeightage();
					kRAModuleSectionPage.clickSaveIcon();
					softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed3");
					utils.waitTillAlertDisappear();

				}

			}

			ackText = RandomStringUtils.randomAlphabetic(100);
			helper.visitToGeneralSettings();
			Thread.sleep(2000);
			generalsettingspageobject.clickAcknowledgementAccordion();
			generalsettingspageobject.enterAcknowledgementText(ackText);
			generalsettingspageobject.clickSaveAcknowledgementButton();

			softassert.assertTrue(utils.actionompletedalert(),
					"Successful alert is not displayed after click on the Save Acknowledgement button");
			utils.waitTillAlertDisappear();

			helper.visitModulePage();
			utils.waitTillShimmerDisappear();
			Thread.sleep(2000);

			if (othersdata.get("additionalReview").equalsIgnoreCase("true")) {
				if (!modulePage.isAdditionalReviewsToggleOn()) {
					modulePage.toggleAdditionalReviews();
					modulePage.clickSave();

					softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
					utils.waitTillAlertDisappear();
				}

			} else

			{
				if (modulePage.isAdditionalReviewsToggleOn()) {
					modulePage.toggleAdditionalReviews();
					modulePage.clickSave();

					softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
					utils.waitTillAlertDisappear();
				}

			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		softassert.assertAll();

	}

	@Test(groups = "admin", priority = 5)
	public void fill_AppraisalCycleForm_And_Validate() throws InterruptedException {
		helper.visitToAppraisalCyclePage();

		utils.waitTillShimmerDisappear2();
		appraisalPage.clickAddAppraisalCycleButton();

		appraiserCycleName = "Demo-Cycle" + RandomStringUtils.randomAlphabetic(8);
		String duration = appraisalcycledata.get("appraisalCycleDuration");

		String selfReviewDays = appraisalcycledata.get("selfReviewDays");
		String appraiserReviewDays = appraisalcycledata.get("appraiserReviewDays");
		String collaborationDays = appraisalcycledata.get("collaborationDays");
		String reviewConclusionDays = appraisalcycledata.get("reviewConclusionDays");

		String cyclestartdate;
		String reviewstartdate;
		if (appraisalcycledata.get("appraisalCycleStartDate").equalsIgnoreCase("Current")) {

			cyclestartdate = utils.getCurrentDate();
		}

		else {
			cyclestartdate = appraisalcycledata.get("appraisalCycleStartDate");
		}

		if (appraisalcycledata.get("reviewStartDate").equalsIgnoreCase("Current")) {

			reviewstartdate = utils.getCurrentDate();
		}

		else {

			reviewstartdate = appraisalcycledata.get("reviewStartDate");
		}

		System.out.println(reviewstartdate);
		String endDate = utils.generateRandomFutureDate(15);
		appraisalPage.enterAppraisalCycleName(appraiserCycleName);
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

		if (rating) {
			appraisalPage.clickToggleRating();
		}

		if (appraisalcycledata.get("category").equalsIgnoreCase("true")) {
			appraisalPage.clickToggleCategory();
		}

		if (rating) {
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
		Thread.sleep(2000);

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

		appraisalPage.enterColumnSearchText(appraiserCycleName);
		Thread.sleep(2000);

		String addedAppriasalCycle = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.AddAppraisalCycleDetailPageId.getKey(), 1, "Name");

		softassert.assertEquals(addedAppriasalCycle, appraiserCycleName,
				"Appraisal Cycle Name is not matching in detail list");

		utils.clickFirstElipseIcon();
		utils.clickEditIcon();

		Thread.sleep(2000);
		softassert.assertEquals(appraisalPage.getAppraisalCycleName(), appraiserCycleName,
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

		softassert.assertEquals(Boolean.parseBoolean(appraisalPage.isRatingEnabled()), rating,
				"Rating toggle state is not matching");
		softassert.assertEquals(appraisalPage.isCategoryEnabled(), appraisalcycledata.get("category").toLowerCase(),
				"Category toggle state is not matching");
		softassert.assertEquals(Boolean.parseBoolean(appraisalPage.isWeightageEnabled()), rating,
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

	@Test(groups = "admin", priority = 6)
	public void createTemplate_And_Assign_To_User() throws InterruptedException {

		helper.visitToTemplates();
		// utils.waitTillShimmerDisappear();
		globalTemplatesPage.clickAddTemplate();
		Thread.sleep(3000); // wait for form to load, replace with better wait if possible
		// Fill text fields
		String templateName = "Auto Template " + System.currentTimeMillis();
		String description = "Description for " + templateName;
		String weightage = "10";

		globalTemplatesPage.enterTemplateName(templateName);
		globalTemplatesPage.enterDescription(description);

		// globalTemplatesPage.selectCloneTemplate("Global Template 1");
		// selectJobTitle accepts a value; using a broad sample like "Any" or first
		// option
		globalTemplatesPage.selectJobTitle("SDET");
		// globalTemplatesPage.selectCompany("Any");
		// globalTemplatesPage.selectDepartment("Any");
		// globalTemplatesPage.selectLocation("Any");

		// verify selected visible values (basic smoke assertions)
//		softassert.assertTrue(globalTemplatesPage.getTemplateNameValue().contains("Auto Template"),
//				"Template name not set");
//		softassert.assertEquals(globalTemplatesPage.getDescriptionValue(), description, "Description mismatch");
//		softassert.assertEquals(globalTemplatesPage.getWeightageValue(), weightage, "Weightage mismatch");

		if (utils.displayCheck(globalTemplatesPage.kraTabButton)) {

			globalTemplatesPage.clickKRATab();
			globalTemplatesPage.clickAddButton();
			Thread.sleep(2000); // wait for KRA tab to load, replace with better wait if possible
			globalTemplatesPage.selectRowsAndEnterWeightage(5, "20");

			globalTemplatesPage.clickSaveQuestionButton();
			// softassert.assertTrue(utils.actionompletedalert(), "KRA addition confirmation
			// not displayed");
			utils.waitTillAlertDisappear();

		}

		if (utils.displayCheck(globalTemplatesPage.goalsTabButton)) {

			globalTemplatesPage.clickGoalsTab();
			globalTemplatesPage.clickAddButton();
			Thread.sleep(2000); // wait for KRA tab to load, replace with better wait if possible
			globalTemplatesPage.selectRowsAndEnterWeightage(5, "20");

			globalTemplatesPage.clickSaveQuestionButton();
			// softassert.assertTrue(utils.actionompletedalert(), "Goals addition
			// confirmation not displayed");
			utils.waitTillAlertDisappear();
			Thread.sleep(6000);
		}

		if (utils.displayCheck(globalTemplatesPage.competencySkillsTabButton)) {

			globalTemplatesPage.clickCompetencySkillsTab();
			globalTemplatesPage.clickAddButton();
			Thread.sleep(2000); // wait for KRA tab to load, replace with better wait if possible
			globalTemplatesPage.selectRowsAndEnterWeightage(5, "20");

			globalTemplatesPage.clickSaveQuestionButton();
			// softassert.assertTrue(utils.actionompletedalert(), "Competency/Skills
			// addition confirmation not displayed");
			utils.waitTillAlertDisappear();

		}

		enterWeightageBasedOnTabs();

		globalTemplatesPage.clickSaveButton();

		// Wait for alert/confirmation using utils if available
		softassert.assertTrue(utils.actionompletedalert(), "Save confirmation not displayed");

		utils.waitTillShimmerDisappear();

		Thread.sleep(3000);

		globalTemplatesPage.enterSearchText(templateName);

		Thread.sleep(2000);
		String addedTemplate = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.GlobalTemplatePageId.getKey(), 1, "Template(s)");
		Assert.assertEquals(addedTemplate, templateName,
				"Global Template should be present in the list after creation");

		assignTemplatePage.clickAssignTemplateButton();
		Thread.sleep(1000);
		assignTemplatePage.clickAddAssignTemplateButton();
		Thread.sleep(1000);
		assignTemplatePage.selectTemplate(templateName);

		assignTemplatePage.selectAssignTemplateBy("Appraisal Cycle");
		assignTemplatePage.SelectAppraisalCycleDropdown(appraiserCycleName);
		Thread.sleep(1000);
		assignTemplatePage.clickSaveButton();
		utils.clickConfirmButton();
		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		utils.waitTillAlertDisappear();

	}

	public void enterWeightageBasedOnTabs() {
		// Check if all three tabs are visible (KRA, Goals, and Competency Skills)

		if (utils.displayCheck(globalTemplatesPage.kraTabButton)
				&& utils.displayCheck(globalTemplatesPage.goalsTabButton)
				&& utils.displayCheck(globalTemplatesPage.competencySkillsTabButton)) {

			// Three tabs are present, enter weightage 50, 50, and 25
			globalTemplatesPage.clickKRATab();
			if (utils.displayCheck(globalTemplatesPage.KRAweightageInput)) {
				globalTemplatesPage.enterKRAWeightageInput("50");
				kraModuleWeigtage = 50;
			}

			globalTemplatesPage.clickGoalsTab();
			if (utils.displayCheck(globalTemplatesPage.GoalweightageInput)) {
				globalTemplatesPage.enterGoalWeightageInput("25");
				goalModuleWeigtage = 25;
			}

			globalTemplatesPage.clickCompetencySkillsTab();
			if (utils.displayCheck(globalTemplatesPage.SkillweightageInput)) {
				globalTemplatesPage.enterCompetencyWeightageInput("25");
				competencyModuleWeigtage = 25;
			}

		}
		// Check if only two tabs are visible
		else if ((utils.displayCheck(globalTemplatesPage.kraTabButton)
				&& utils.displayCheck(globalTemplatesPage.goalsTabButton))
				|| (utils.displayCheck(globalTemplatesPage.goalsTabButton)
						&& utils.displayCheck(globalTemplatesPage.competencySkillsTabButton))
				|| (utils.displayCheck(globalTemplatesPage.kraTabButton)
						&& utils.displayCheck(globalTemplatesPage.competencySkillsTabButton))) {

			// Two tabs are present, enter weightage 50 and 50
			if (utils.displayCheck(globalTemplatesPage.kraTabButton)) {
				globalTemplatesPage.clickKRATab();
				if (utils.displayCheck(globalTemplatesPage.KRAweightageInput)) {
					globalTemplatesPage.enterKRAWeightageInput("50");
					kraModuleWeigtage = 50;
				}
			}
			if (utils.displayCheck(globalTemplatesPage.goalsTabButton)) {
				globalTemplatesPage.clickGoalsTab();
				if (utils.displayCheck(globalTemplatesPage.GoalweightageInput)) {
					globalTemplatesPage.enterGoalWeightageInput("50");
					goalModuleWeigtage = 50;
				}
			}
			if (utils.displayCheck(globalTemplatesPage.competencySkillsTabButton)) {
				globalTemplatesPage.clickCompetencySkillsTab();
				if (utils.displayCheck(globalTemplatesPage.SkillweightageInput)) {
					globalTemplatesPage.enterCompetencyWeightageInput("50");
					competencyModuleWeigtage = 50;
				}
			}
		}
		// Check if only one tab is visible
		else if (utils.displayCheck(globalTemplatesPage.kraTabButton)
				|| utils.displayCheck(globalTemplatesPage.goalsTabButton)
				|| utils.displayCheck(globalTemplatesPage.competencySkillsTabButton)) {

			// One tab is present, enter weightage 100
			if (utils.displayCheck(globalTemplatesPage.kraTabButton)) {
				globalTemplatesPage.clickKRATab();
				if (utils.displayCheck(globalTemplatesPage.KRAweightageInput)) {
					globalTemplatesPage.enterKRAWeightageInput("100");
					kraModuleWeigtage = 100;
				}
			} else if (utils.displayCheck(globalTemplatesPage.goalsTabButton)) {
				globalTemplatesPage.clickGoalsTab();
				if (utils.displayCheck(globalTemplatesPage.GoalweightageInput)) {
					globalTemplatesPage.enterGoalWeightageInput("100");
					goalModuleWeigtage = 100;
				}
			} else if (utils.displayCheck(globalTemplatesPage.competencySkillsTabButton)) {
				globalTemplatesPage.clickCompetencySkillsTab();
				if (utils.displayCheck(globalTemplatesPage.SkillweightageInput)) {
					globalTemplatesPage.enterCompetencyWeightageInput("100");
					competencyModuleWeigtage = 100;
				}
			}
		}
	}

	public void selectAppraisalCycleAtUserSelfReview() throws InterruptedException {

		helper2.visitSelfReview();
		utils2.waitTillShimmerDisappear2();
		Thread.sleep(2000);
		userselfreviewpageobject2.selectAppraisalDropdown(appraiserCycleName);
		Thread.sleep(5000);

	}

	@Test(groups = "user", priority = 7)
	public void acknowedgement_Text_Validate_On_User_Self_Review() throws InterruptedException {

		selectAppraisalCycleAtUserSelfReview();

		userselfreviewpageobject2.clickSummaryButton();

		Thread.sleep(2000);
		softassert.assertEquals(userselfreviewpageobject2.getTermsConditionText(), ackText,
				"Summary by Employee label is not matching");
		;

	}

	@Test(groups = "user", priority = 8)
	public void kra_Module_Section_Validation_At_User() throws InterruptedException {

		selectAppraisalCycleAtUserSelfReview();

		userselfreviewpageobject2.clickSummaryButton();

		if (kramodulesectiondata.get("achievements").equalsIgnoreCase("true")) {
			softassert.assertTrue(utils.displayCheck(userselfreviewpageobject2.achievementsTab),
					"Achievement tab is not present");
			softassert.assertEquals(userselfreviewpageobject2.getAchievementsTabName(),
					datacontainer.get("achievement"), "Achievement tab name is not matching");
		} else {
			softassert.assertFalse(utils.displayCheck(userselfreviewpageobject2.achievementsTab),
					"Achievement tab should not present");
		}

		if (kramodulesectiondata.get("selfReflections").equalsIgnoreCase("true")) {
			softassert.assertTrue(utils.displayCheck(userselfreviewpageobject2.selfReflectionsTab),
					"Self Reflections tab is not present");
			softassert.assertEquals(userselfreviewpageobject2.getSelfReflectionsTabName(),
					datacontainer.get("selfReflection"), "Self Reflections tab name is not matching");
		} else {
			softassert.assertFalse(utils.displayCheck(userselfreviewpageobject2.selfReflectionsTab),
					"Self Reflections tab should not present");
		}

		if (kramodulesectiondata.get("employeesActionPlan").equalsIgnoreCase("true")) {
			softassert.assertTrue(utils.displayCheck(userselfreviewpageobject2.employeeActionPlanTab),
					"Employee Action Plan tab is not present");
			softassert.assertEquals(userselfreviewpageobject2.getEmployeeActionPlanTabName(),
					datacontainer.get("actionPlan"), "Employee Action Plan tab name is not matching");
		} else {
			softassert.assertFalse(utils.displayCheck(userselfreviewpageobject2.employeeActionPlanTab),
					"Employee Action Plan tab should not present");
		}

		if (kramodulesectiondata.get("summaryByEmployee").equalsIgnoreCase("true")) {
			softassert.assertTrue(utils.displayCheck(userselfreviewpageobject2.summaryByEmployeeTab),
					"Summary by Employee tab is not present");
			softassert.assertEquals(userselfreviewpageobject2.getSummaryByEmployeeTabName(),
					datacontainer.get("summaryEmployee"), "Summary by Employee tab name is not matching");
		} else {
			softassert.assertFalse(utils.displayCheck(userselfreviewpageobject2.summaryByEmployeeTab),
					"Summary by Employee tab should not present");
		}

		softassert.assertAll();

	}

	@Test(groups = "user", priority = 9)
	public void add_attachements_Option_Exist_Validation_At_User_SelfReview() throws InterruptedException

	{
		selectAppraisalCycleAtUserSelfReview();

		if (utils2.displayCheck(userselfreviewpageobject2.kraButton))

		{
			userselfreviewpageobject2.clickKRAButton();
			Thread.sleep(2000);

			if (kramodulesectiondata.get("disableAttachment").equalsIgnoreCase("false"))

			{

				List<WebElement> rows = driver2.findElements(By.cssSelector(".ms-DetailsRow"));
				userselfreviewpageobject2.getAttachmentButtonCount();

				softassert.assertEquals(userselfreviewpageobject2.getAttachmentButtonCount(), rows.size(),
						"Attachment icons count is not matching with the KRA rows count");
			}

			else {

				List<WebElement> rows = driver2.findElements(By.cssSelector(".ms-DetailsRow"));

				softassert.assertEquals(rows.size(), 0, "Attachment icons should not present");
			}

		}

		if (utils2.displayCheck(userselfreviewpageobject2.goalsButton)) {

			userselfreviewpageobject2.clickGoalsButton();
			Thread.sleep(2000);
			if (kramodulesectiondata.get("disableAttachment").equalsIgnoreCase("false"))

			{

				List<WebElement> rows = driver2.findElements(By.cssSelector(".ms-DetailsRow"));

				softassert.assertEquals(userselfreviewpageobject2.getGoalattachmentButtons(), rows.size(),
						"Attachment icons count is not matching with the Goals rows count");
			}

			else {

				List<WebElement> rows = driver2.findElements(By.cssSelector(".ms-DetailsRow"));

				softassert.assertEquals(rows.size(), 0, "Attachment icons should not present");
			}

		}

		if (utils2.displayCheck(userselfreviewpageobject2.competencyButton))

		{

			userselfreviewpageobject2.clickCompetencyButton();
			Thread.sleep(2000);
			if (kramodulesectiondata.get("disableAttachment").equalsIgnoreCase("false"))

			{

				List<WebElement> rows = driver2.findElements(By.cssSelector(".ms-DetailsRow"));

				softassert.assertEquals(userselfreviewpageobject2.getSkillAttachmentButtons(), rows.size(),
						"Attachment icons count is not matching with the Competency rows count");
			}

			else {

				List<WebElement> rows = driver2.findElements(By.cssSelector(".ms-DetailsRow"));

				softassert.assertEquals(rows.size(), 0, "Attachment icons should not present");
			}

		}

	}

	@Test(groups = "user", priority = 10)
	public void validate_Insruction() throws InterruptedException {
		selectAppraisalCycleAtUserSelfReview();

		if (appraisalcycledata.get("attachment").equalsIgnoreCase("true"))

		{
			Thread.sleep(3000);
			Assert.assertTrue(utils2.displayCheck(userselfreviewpageobject2.instructionsButton),
					"Instruction Tab is not displaying");
			userselfreviewpageobject2.clickInstructionsButton();
			Thread.sleep(3000);
			softassert.assertTrue(utils2.displayCheck(userselfreviewpageobject2.instructionView),
					"Instuction view is not appeared under instruction");
//			softassert.assertTrue(utils2.displayCheck(userselfreviewpageobject2.instructionCenterView),
//					"Instuction center view is not appeared under instruction");
		}

		else {
			softassert.assertFalse(utils2.displayCheck(userselfreviewpageobject2.instructionsButton),
					"Instruction Tab should not display");

		}

		softassert.assertAll();

	}

	@Test(groups = "user", priority = 11, dependsOnMethods = "getUserDetailsFrom_UserList")
	public void user_details_Validatation_On_SelfReview() throws InterruptedException, IOException

	{

		selectAppraisalCycleAtUserSelfReview();

		softassert.assertEquals(userselfreviewpageobject2.getEmployeeName(), ConfigProp.UserName.getKey(),
				"Name is not matching");

		String[] titledept = (userselfreviewpageobject2.getEmployeeDesignation()).split("\\|");

		String employeetitle = titledept[0].trim();
		String employeedept = titledept[1].trim();

		softassert.assertEquals(employeetitle, datacontainer.get("jobTitle"), "Title is not matching");

		softassert.assertEquals(employeedept, datacontainer.get("department"), "Department is not matching");

		softassert.assertEquals(userselfreviewpageobject2.getReportingManagerName(), datacontainer.get("managerName"),
				"Manager name is not matching");

		String actualdoj = userselfreviewpageobject2.getDOJText();

		String onlyDate = actualdoj.split("DOJ: ")[1];

		softassert.assertEquals(onlyDate, datacontainer.get("dateOfJoining"), "DOJ is not matching");

		softassert.assertEquals(userselfreviewpageobject2.getEmployeeStatus(), "Status: Pending");
		softassert.assertAll();

	}

	@Test(groups = "user", priority = 12, dependsOnMethods = "createTemplate_And_Assign_To_User")
	public void modules_Buttons_And_Name_Validation_Columns_At_User_SelfReview() throws InterruptedException

	{

		selectAppraisalCycleAtUserSelfReview();

		if (utils2.displayCheck(userselfreviewpageobject2.kraButton))

		{
			userselfreviewpageobject2.clickKRAButton();
			Thread.sleep(2000);
			softassert.assertEquals(userselfreviewpageobject2.getKrasColumnHeaderText(), datacontainer.get("kra"),
					"KRA Column name is not matching");

		}

		if (utils2.displayCheck(userselfreviewpageobject2.goalsButton)) {

			userselfreviewpageobject2.clickGoalsButton();
			Thread.sleep(2000);
			softassert.assertEquals(userselfreviewpageobject2.getGoalColumnHeaderText(), datacontainer.get("goals"),
					"Goal Column name is not matching");

		}

		if (utils2.displayCheck(userselfreviewpageobject2.competencyButton))

		{

			userselfreviewpageobject2.clickCompetencyButton();
			Thread.sleep(2000);
			softassert.assertEquals(userselfreviewpageobject2.getSkillColumnHeaderText(),
					datacontainer.get("competency"), "Competency & Skills Column name is not matching");

		}

		// KRA Button Check
		if (kraModule) {
			softassert.assertTrue(utils.displayCheck(userselfreviewpageobject2.kraButton), "KRA button is not present");
			softassert.assertEquals(userselfreviewpageobject2.getKRAButtonName(), datacontainer.get("kra"),
					"KRA button name is not matching");
		} else {
			softassert.assertFalse(utils.displayCheck(userselfreviewpageobject2.kraButton),
					"KRA button should not be present");
		}

		// Competency & Skills Button Check
		if (competencyModule) {
			softassert.assertTrue(utils.displayCheck(userselfreviewpageobject2.competencyButton),
					"Competency & Skills button is not present");
			softassert.assertEquals(userselfreviewpageobject2.getCompetencyButtonName(),
					datacontainer.get("competency"), "Competency & Skills button name is not matching");
		} else {
			softassert.assertFalse(utils.displayCheck(userselfreviewpageobject2.competencyButton),
					"Competency & Skills button should not be present");
		}

		// Goals Button Check
		if (moduledata.get("goals").equalsIgnoreCase("true")) {
			softassert.assertTrue(utils.displayCheck(userselfreviewpageobject2.goalsButton),
					"Goals button is not present");
			softassert.assertEquals(userselfreviewpageobject2.getGoalsButtonName(), datacontainer.get("goals"),
					"Goals button name is not matching");
		} else {
			softassert.assertFalse(utils.displayCheck(userselfreviewpageobject2.goalsButton),
					"Goals button should not be present");
		}

		softassert.assertAll();

	}

//	@Test(groups = "user", priority = 13)
	public void user_Self_Review_Submit_And_Ratings_Validation2() throws InterruptedException, IOException {

		JavascriptExecutor js = (JavascriptExecutor) driver2;
		selectAppraisalCycleAtUserSelfReview();

		// ========================= KRA =========================
		if (utils2.displayCheck(userselfreviewpageobject2.kraButton)) {

			userselfreviewpageobject2.clickKRAButton();

			boolean isSelfRatingPresent = utils2.displayCheck(userselfreviewpageobject2.kraselfRatingColumnHeader);
			boolean isWeightagePresent = utils2.displayCheck(userselfreviewpageobject2.KRAWeightageColumn);
			boolean hasAttachment = userselfreviewpageobject2.getAttachmentButtonCount() != 0;

			List<WebElement> rows = driver2.findElements(By.cssSelector(".ms-DetailsRow"));

			for (int i = 0; i < rows.size() - 1; i++) {

				// 🔁 Re-fetch row every iteration (IMPORTANT)
				rows = driver2.findElements(By.cssSelector(".ms-DetailsRow"));
				WebElement row = rows.get(i);

				try {
					if (isSelfRatingPresent) {

						WebElement ratingDropdown = row
								.findElement(By.cssSelector(".empviewselfratingRatingOnly .ms-Dropdown-title"));

						utils2.scrollToElement(ratingDropdown);
						// wait2.until(ExpectedConditions.elementToBeClickable(ratingDropdown));

						int autoGenNum = utils2.getRandomNumber(3, 5);

						if (overAllRating.equalsIgnoreCase("absolute rating")
								|| overAllRating.equalsIgnoreCase("absolute average rating")) {

							KraRatingFlag = true;
							calculatedTotalKRARating += autoGenNum;
						}

						if (isWeightagePresent && overAllRating.equalsIgnoreCase("average rating")) {

							KraRatingFlag = true;
							KraWeightageFlag = true;

							int pvalue = Integer.parseInt(
									row.findElement(By.id("EPMEmployeeViewDiv30")).getText().replace("%", "").trim());

							calculatedTotalKRARating += ((double) autoGenNum / maxRating) * pvalue;
						}

						js.executeScript("arguments[0].click()", ratingDropdown);
						// ratingDropdown.click();
						Thread.sleep(500);
						userselfreviewpageobject2.selectRatingOption(autoGenNum, driver2, ratingDropdown);
					}

				} catch (Exception e) {
					System.out.println("Rating issue row: " + i);
				}

				// ===== Remarks =====
				try {
					WebElement remarks = row.findElement(By.name("self_rating_remarks"));
					utils2.scrollToElement(remarks);
					wait2.until(ExpectedConditions.visibilityOf(remarks));
					remarks.sendKeys("Remark " + i);
				} catch (Exception ignored) {
				}

				// ===== Attachment =====
				if (hasAttachment) {
					try {
						WebElement attach = row
								.findElement(By.xpath(".//button[contains(@name,'DownloadAttachmentButton2')]"));
						wait2.until(ExpectedConditions.elementToBeClickable(attach));

						attach.click();
						Thread.sleep(1000);

						utils2.uploadBulkFile(ConfigProp.SampleExcelFile.getKey());

						Thread.sleep(500);
						userselfreviewpageobject2.clickSaveAttachmentButton();

						softassert.assertTrue(utils2.actionompletedalert(),
								"Alert is not displayed for the attachment in KRA at" + i + "line");
						utils2.waitTillAlertDisappear();

					} catch (Exception e) {
						System.out.println("Attachment issue row: " + i);
					}
				}

				Thread.sleep(800);
			}

			// ===== KRA Validation =====
			if (isSelfRatingPresent && isWeightagePresent && overAllRating.equalsIgnoreCase("average rating")) {

				actualTotalKRARating = Double
						.parseDouble(userselfreviewpageobject2.getkraTotalRating().replace("%", "").trim());

				softassert.assertEquals(calculatedTotalKRARating, actualTotalKRARating, 0.01);
			}
		}

		// ========================= GOALS =========================
		if (utils2.displayCheck(userselfreviewpageobject2.goalsButton)) {

			userselfreviewpageobject2.clickGoalsButton();
			Thread.sleep(2000);

			List<WebElement> rows = driver2.findElements(By.cssSelector(".ms-DetailsRow"));

			for (int i = 0; i < rows.size() - 1; i++) {

				rows = driver2.findElements(By.cssSelector(".ms-DetailsRow"));
				WebElement row = rows.get(i);

				try {
					WebElement rating = row.findElement(By.cssSelector(".empviewselfratingRatingOnly"));

					int num = utils2.getRandomNumber(3, 5);

					actions2.moveToElement(rating).click().perform();
					Thread.sleep(500);

					userselfreviewpageobject2.selectGoalRatingOption(num, driver2, rating);

				} catch (Exception ignored) {
				}

				try {
					WebElement remarks = row.findElement(By.name("self_goal_rating_remarks"));
					remarks.sendKeys("Goal Remark " + i);
				} catch (Exception ignored) {
				}

				Thread.sleep(800);
			}
		}

		// ========================= COMPETENCY =========================
		if (utils2.displayCheck(userselfreviewpageobject2.competencyButton)) {

			userselfreviewpageobject2.clickCompetencyButton();
			Thread.sleep(2000);

			List<WebElement> rows = driver2.findElements(By.cssSelector(".ms-DetailsRow"));

			for (int i = 0; i < rows.size() - 1; i++) {

				rows = driver2.findElements(By.cssSelector(".ms-DetailsRow"));
				WebElement row = rows.get(i);

				try {
					WebElement ratingDropdown = row
							.findElement(By.cssSelector(".empviewselfratingRatingOnly .ms-Dropdown-title"));

					int num = utils2.getRandomNumber(3, 5);

					ratingDropdown.click();
					Thread.sleep(500);

					userselfreviewpageobject2.selecCompetenctyRatingOption(num, driver2, ratingDropdown);

				} catch (Exception ignored) {
				}

				try {
					WebElement remarks = row.findElement(By.name("self_objectives_rating_remarks"));
					remarks.sendKeys("Comp Remark " + i);
				} catch (Exception ignored) {
				}

				Thread.sleep(800);
			}
		}

		// ========================= SUMMARY =========================
		userselfreviewpageobject2.clickSummaryButton();
		Thread.sleep(3000);

		if (utils2.displayCheck(userselfreviewpageobject2.acheivementTextBox)) {
			String txt = "Achievement_" + RandomStringUtils.randomAlphabetic(5);
			userselfreviewpageobject2.enterAcheivementTextBox(txt);
		}

		if (utils2.displayCheck(userselfreviewpageobject2.selfReflectionTextBox)) {
			userselfreviewpageobject2.enterSelfReflectionText("Reflection");
		}

		if (utils2.displayCheck(userselfreviewpageobject2.actionPlanTextBox)) {
			userselfreviewpageobject2.enterActionPlanText("Plan");
		}

		if (utils2.displayCheck(userselfreviewpageobject2.summaryByEmployeeTextBox)) {
			userselfreviewpageobject2.enterSummaryByEmployeeText("Summary");
		}

		userselfreviewpageobject2.selectCheckbox();

		String name = userselfreviewpageobject2.getNamePercompanyRecord();
		userselfreviewpageobject2.enterSignText(name);

		softassert.assertEquals(name.toLowerCase(), ConfigProp.UserName.getKey().toLowerCase());

		userselfreviewpageobject2.clickSubmitAndSignButton();
		utils2.clickConfirmButton2();

		Assert.assertTrue(utils2.actionompletedalert());

		utils2.waitTillAlertDisappear();
		Thread.sleep(2000);

		softassert.assertAll();
	}

	@Test(groups = "user", priority = 13)
	public void user_Self_Review_Submit_And_Ratings_Validation() throws InterruptedException, IOException {
		selectAppraisalCycleAtUserSelfReview();

		if (!isUserReviewSubmissionReached)
		{
		
		calculatedOverallKRARating = 0.00;
		calculatedOverallGoalRating = 0.00;
		calculatedOverallCompetencyRating = 0.00;

		actualOverallKRARating = 0.00;
		actualOverallGoalRating = 0.00;
		actualverallCompetencyRating = 0.00;

		calculatingOverallRating = 0.00;
		calculatingOverallRating_Appraiser = 0.0;
		actualOverallRating = 0.00;

		actualTotalKRARating = 0.00;
		actualTotalGoalRating = 0.00;
		actualTotalCompetencyRating = 0.00;

		calculatedTotalKRARating = 0.00;
		calculatedlTotalGoalRating = 0.00;
		CalculatedTotalCompetencyRating = 0.00;

		String absoluteNumberTotalKRA = null;
		String absoluteNumberTotalGoal = null;
		String absoluteNumberTotalCompetency = null;
		String absoluteNumberOverAll = null;

		absoluteAverageTotalKRA = 0.00;
		absoluteAverageTotalGoal = 0.00;
		absoluteAverageTotalCompetency = 0.00;
		absoluteAverageOverAll = 0.00;
		isUserReviewSubmissionReached = false;

		
		if (utils2.displayCheck(userselfreviewpageobject2.kraButton))

		{

			userselfreviewpageobject2.clickKRAButton();

			
			boolean isSelfRatingPresent = utils2.displayCheck(userselfreviewpageobject2.kraselfRatingColumnHeader);
			boolean isWeightagePresent = utils2.displayCheck(userselfreviewpageobject2.KRAWeightageColumn);
			boolean hasAttachment = userselfreviewpageobject2.getAttachmentButtonCount() != 0;

			List<WebElement> rows = driver2.findElements(By.cssSelector(".ms-DetailsRow"));
			List<WebElement> rows1;
			for (int i = 0; i < rows.size() - 1; i++) {
				rows1 = driver2.findElements(By.cssSelector(".ms-DetailsRow"));
				// re-fetch fresh row
				WebElement row = rows1.get(i);

				// ============================================
				// Check and click on Self Rating if present
				// ============================================

				if (isSelfRatingPresent) {

					try {
						WebElement selfRatingColumn = row
								.findElement(By.xpath(".//div[contains(@class, 'empviewselfratingRatingOnly')]"));
						WebElement ratingDropdown = selfRatingColumn
								.findElement(By.xpath(".//span[contains(@class, 'ms-Dropdown-title')]"));

						utils2.scrollToElement(ratingDropdown);
						wait2.until(
								ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(ratingDropdown)));

						int autoGenNum = utils2.getRandomNumber(3, 5);

						if (overAllRating.equalsIgnoreCase("absolute rating"))

						{
							KraRatingFlag = true;
							calculatedTotalKRARating += autoGenNum;
						}

						if (overAllRating.equalsIgnoreCase("absolute average rating"))

						{
							KraRatingFlag = true;
							calculatedTotalKRARating += autoGenNum;
						}

						if (isWeightagePresent && overAllRating.equalsIgnoreCase("average rating"))

						{
							KraRatingFlag = true;
							KraWeightageFlag = true;
							WebElement weitageColumn = row.findElement(By.xpath(".//div[@id='EPMEmployeeViewDiv30']"));

							String percentage = weitageColumn.getText();
							int pvalue = Integer.parseInt(percentage.replace("%", "").trim());
							double singleWeightage = (((double) autoGenNum / maxRating) * pvalue);
							calculatedTotalKRARating += singleWeightage;

						}

						wait2.until(ExpectedConditions.elementToBeClickable(ratingDropdown)).click();
						// actions2.moveToElement(ratingDropdown).click(ratingDropdown).build().perform();
						// ratingDropdown.click();
						Thread.sleep(1000);
						userselfreviewpageobject2.selectRatingOption(autoGenNum, driver2, ratingDropdown);

					} catch (NoSuchElementException e) {
						System.out.println("Self Rating column not found for row: " + i);
					}
				}
				// ============================================
				// Enter Remarks in the Remarks column
				// ============================================
				try {
					WebElement remarksColumn = row
							.findElement(By.xpath(".//div[contains(@class, 'self_rating_remarks')]"));
					WebElement remarksTextArea = remarksColumn
							.findElement(By.xpath(".//textarea[@name='self_rating_remarks']"));

					utils2.scrollToElement(remarksTextArea);

					// Explicit wait for remarks text area to be visible (with refreshed condition)
					wait2.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(remarksTextArea)));

					actions2.click(remarksTextArea).sendKeys("This is a test remark for row " + (i + 1)).build()
							.perform();
					// remarksTextArea.sendKeys("This is a test remark for row " + (i + 1));
				} catch (NoSuchElementException e) {
					System.out.println("Remarks section not found for row: " + i);
				}

				// ============================================
				// Click on Attachment button if present
				// ============================================

				if (hasAttachment) {
					try {
						WebElement attachmentIcon = row
								.findElement(By.xpath(".//button[contains(@name, 'DownloadAttachmentButton2')]"));

						// Explicit wait for attachment button to be clickable (with refreshed
						// condition)
						wait2.until(
								ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(attachmentIcon)));

						attachmentIcon.click();
						// Thread.sleep(1000); // Wait for attachment to open or be processed
						utils2.uploadBulkFile(ConfigProp.SampleExcelFile.getKey());

						Thread.sleep(500);
						userselfreviewpageobject2.clickSaveAttachmentButton();
						softassert.assertTrue(utils2.actionompletedalert(),
								"Alert is not displayed for the attachment in KRA at" + i + "line");

						utils2.waitTillAlertDisappear();
						// Thread.sleep(2000);

					} catch (NoSuchElementException e) {
						System.out.println("Attachment icon not found for row: " + i);
					}

				}

				// Wait between each action to ensure smooth operation
				Thread.sleep(1000); // Add appropriate wait time as needed
			}

			// KRA rating calulation
			if (isSelfRatingPresent && isWeightagePresent && overAllRating.equalsIgnoreCase("average rating")) {

				actualTotalKRARating = Double
						.parseDouble(userselfreviewpageobject2.getkraTotalRating().replace("%", "").trim());

				System.out.println("Calculated Total KRA Rating: " + calculatedTotalKRARating);
				System.out.println("Actual Total KRA Rating: " + actualTotalKRARating);

				softassert.assertEquals(calculatedTotalKRARating, actualTotalKRARating, 0.01,
						"KRA Total Rating is not matching");
			}

			if (overAllRating.equalsIgnoreCase("absolute rating") && isSelfRatingPresent) {

				String actualTotalKRARating = userselfreviewpageobject2.getAbsoluteNumberTotalKRARating();

				int total = (rows.size() - 1) * maxRating;

				absoluteNumberTotalKRA = (int) calculatedTotalKRARating + "/" + total;

				System.out.println("Expected Total KRA Rating: " + absoluteNumberTotalKRA);
				System.out.println("Actual Total KRA Rating: " + actualTotalKRARating);

				softassert.assertEquals(actualTotalKRARating, absoluteNumberTotalKRA,
						"KRA Total Rating is not matching");
			}

			if (overAllRating.equalsIgnoreCase("absolute average rating") && isSelfRatingPresent && isWeightagePresent)

			{

				double actualTotalKRARating = userselfreviewpageobject2.getAbsoluteAverageTotalKRARating();

				double total = (rows.size() - 1);

				absoluteAverageTotalKRA = calculatedTotalKRARating / total;

				System.out.println("Expected Total KRA Rating: " + absoluteAverageTotalKRA);
				System.out.println("Actual Total KRA Rating: " + actualTotalKRARating);

				softassert.assertEquals(actualTotalKRARating, absoluteAverageTotalKRA,
						"KRA Total Rating is not matching");

			}

		}

		if (utils2.displayCheck(userselfreviewpageobject2.goalsButton)) {

			userselfreviewpageobject2.clickGoalsButton();
			Thread.sleep(2000);

			boolean isSelfRatingPresent = utils2.displayCheck(userselfreviewpageobject2.goalSelfRatingColumnHeader);
			boolean isWeightagePresent = utils2.displayCheck(userselfreviewpageobject2.goalWeightageColumn);
			boolean hasAttachment = userselfreviewpageobject2.getGoalattachmentButtons() != 0;
			boolean isAchivedPresent = utils2.displayCheck(userselfreviewpageobject2.goalachievedColumnHeader);

			List<WebElement> goalrows = driver2.findElements(By.cssSelector(".ms-DetailsRow"));

			for (int i = 0; i < (goalrows.size() - 1); i++) {

				WebElement row = goalrows.get(i);

				if (isSelfRatingPresent) {

					try {
						WebElement selfRatingColumn = row
								.findElement(By.xpath(".//div[@class='empviewselfratingRatingOnly']"));
						WebElement ratingDropdown = selfRatingColumn
								.findElement(By.xpath(".//span[contains(@class, 'ms-Dropdown-title')]"));

						int autoGenNum = utils2.getRandomNumber(3, 5);

						if (overAllRating.equalsIgnoreCase("absolute rating"))

						{
							calculatedlTotalGoalRating += autoGenNum;
						}

						if (overAllRating.equalsIgnoreCase("absolute average rating"))

						{
							calculatedlTotalGoalRating += autoGenNum;
						}

						if (isWeightagePresent && overAllRating.equalsIgnoreCase("average rating"))

						{

							WebElement weitageColumn = row.findElement(By.xpath(".//div[@id='EPMEmployeeViewDiv73']"));

							String percentage = weitageColumn.getText();
							int pvalue = Integer.parseInt(percentage.replace("%", "").trim());

							double singleWeightage = (((double) autoGenNum / maxRating) * pvalue);
							calculatedlTotalGoalRating += singleWeightage;

						}

						utils2.scrollToElement(ratingDropdown);

						wait2.until(ExpectedConditions
								.refreshed(ExpectedConditions.elementToBeClickable(selfRatingColumn)));
						System.out.println("Opened rating pan " + i);
						actions2.moveToElement(selfRatingColumn).pause(Duration.ofSeconds(1)).click().build().perform();
						Thread.sleep(500);

						userselfreviewpageobject2.selectGoalRatingOption(autoGenNum, driver2, selfRatingColumn);

					} catch (NoSuchElementException e) {
						System.out.println("Self Rating column not found for row: " + i);
					}

				} else {

					if (isAchivedPresent) {

						try {
							WebElement achievedColumn = row
									.findElement(By.xpath(".//div[contains(@class, 'NumberAlignRight')]"));
							WebElement achievedTextBox = achievedColumn
									.findElement(By.xpath(".//input[@type='number']"));
							utils2.scrollToElement(achievedTextBox);
							wait2.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(achievedTextBox)));

							achievedTextBox.sendKeys("8");

						} catch (NoSuchElementException e) {
							System.out.println("Achieved column not found for row: " + i);
						}
					}
				}

				// ===== Remarks =====

				try {
					WebElement remarksColumn = row
							.findElement(By.xpath(".//div[contains(@class, 'self_rating_remarks')]"));
					WebElement remarksTextArea = remarksColumn
							.findElement(By.xpath(".//textarea[@name='self_goal_rating_remarks']"));
					utils2.scrollToElement(remarksTextArea);
					wait2.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(remarksTextArea)));

					remarksTextArea.sendKeys("This is a test remark for row " + (i + 1));

				} catch (NoSuchElementException e) {
					System.out.println("Remarks section not found for row: " + i);
				}

				// ===== Attachment =====
				if (hasAttachment) {

					try {
						WebElement attachmentIcon = row
								.findElement(By.xpath(".//button[contains(@name, 'DownloadAttachmentButton6')]"));

						wait2.until(
								ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(attachmentIcon)));

						attachmentIcon.click();
						Thread.sleep(1000);

						utils2.uploadBulkFile(ConfigProp.SampleExcelFile.getKey());

						Thread.sleep(500);
						userselfreviewpageobject2.clickSaveAttachmentButton();

						softassert.assertTrue(utils2.actionompletedalert(),
								"Alert is not displayed for the attachment in Goals at" + i + "line");

						utils2.waitTillAlertDisappear();
						// Thread.sleep(2000);

					} catch (NoSuchElementException e) {
						System.out.println("Attachment icon not found for row: " + i);
					}
				}

				Thread.sleep(1000);
			}

			/// goal total rating calculation

			if (isSelfRatingPresent && isWeightagePresent && overAllRating.equalsIgnoreCase("average rating")) {

				goalWeightageFlag = true;
				goalRatingFlag = true;

				actualTotalGoalRating = Double
						.parseDouble(userselfreviewpageobject2.getgoalTotalRating().replace("%", "").trim());

				System.out.println("Calculated Total Goal Rating: " + calculatedlTotalGoalRating);
				System.out.println("Actual Total Goal Rating: " + actualTotalGoalRating);

				softassert.assertEquals(calculatedlTotalGoalRating, actualTotalGoalRating, 0.01,
						"Goals Total Rating is not matching");
			}

			if (overAllRating.equalsIgnoreCase("absolute rating") && isSelfRatingPresent) {

				String actualTotalGoalRating = userselfreviewpageobject2.getAbsoluteNumberTotalGoalRating();

				int total = (goalrows.size() - 1) * maxRating;

				absoluteNumberTotalGoal = (int) calculatedlTotalGoalRating + "/" + total;

				System.out.println("Expected Total Goal Rating: " + absoluteNumberTotalGoal);
				System.out.println("Actual Total Goal Rating: " + actualTotalKRARating);

				softassert.assertEquals(actualTotalGoalRating, absoluteNumberTotalGoal,
						"Goal Total Rating is not matching");
			}

			if (overAllRating.equalsIgnoreCase("absolute average rating") && isSelfRatingPresent)

			{

				actualTotalGoalRating = userselfreviewpageobject2.getAbsoluteAverageTotalGoalRating();

				int total = (goalrows.size() - 1);

				absoluteAverageTotalGoal = calculatedTotalKRARating / total;

				System.out.println("Expected Total Goal Rating: " + absoluteAverageTotalGoal);
				System.out.println("Actual Total Goal Rating: " + actualTotalKRARating);

				softassert.assertEquals(actualTotalGoalRating, absoluteAverageTotalGoal,
						"Goal Total Rating is not matching");

			}

		}

		if (utils2.displayCheck(userselfreviewpageobject2.competencyButton))

		{

			userselfreviewpageobject2.clickCompetencyButton();
			Thread.sleep(2000);

			boolean isSelfRatingPresent = utils2
					.displayCheck(userselfreviewpageobject2.competencySelfRatingColumn4Header);
			boolean isWeightagePresent = utils2.displayCheck(userselfreviewpageobject2.competencyweightageColumnHeader);
			boolean hasAttachment = userselfreviewpageobject2.getSkillAttachmentButtons() != 0;
			boolean isAchivedPresent = utils2.displayCheck(userselfreviewpageobject2.competencyachievedColumnHeader);

			List<WebElement> comprows = driver2.findElements(By.cssSelector(".ms-DetailsRow"));

			for (int i = 0; i < (comprows.size() - 1); i++) {
				WebElement row = comprows.get(i);

				if (isSelfRatingPresent) {

					WebElement selfRatingColumn = row
							.findElement(By.xpath(".//div[contains(@class, 'empviewselfratingRatingOnly')]"));
					WebElement ratingDropdown = selfRatingColumn
							.findElement(By.xpath(".//span[contains(@class, 'ms-Dropdown-title')]"));

					int autoGenNum = utils2.getRandomNumber(3, 5);

					if (overAllRating.equalsIgnoreCase("absolute rating"))

					{
						CalculatedTotalCompetencyRating += autoGenNum;
					}

					if (overAllRating.equalsIgnoreCase("absolute average rating"))

					{
						CalculatedTotalCompetencyRating += autoGenNum;
					}

					if (isWeightagePresent)

					{

						WebElement weitageColumn = row.findElement(By.xpath(".//div[@id='EPMEmployeeViewDiv108']"));

						String percentage = weitageColumn.getText();
						int pvalue = Integer.parseInt(percentage.replace("%", "").trim());
						double singleWeightage = (((double) autoGenNum / maxRating) * pvalue);
						CalculatedTotalCompetencyRating += singleWeightage;

					}

					utils2.scrollToElement(ratingDropdown);
					// Explicit wait for rating dropdown to be clickable (with refreshed condition)
					wait2.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(ratingDropdown)));

					actions2.moveToElement(ratingDropdown).click(ratingDropdown).build().perform();
					// ratingDropdown.click();
					Thread.sleep(1000);
					userselfreviewpageobject2.selecCompetenctyRatingOption(autoGenNum, driver2, ratingDropdown);

				}

				else

				{
					if (isAchivedPresent) {

						// ============================================
						// Check and enter value in the Achieved column if present
						// ==========================================
						try {
							WebElement achievedColumn = row
									.findElement(By.xpath(".//div[contains(@class, 'NumberAlignRight')]"));
							WebElement achievedTextBox = achievedColumn
									.findElement(By.xpath(".//input[@type='number']"));
							utils2.scrollToElement(achievedTextBox);
							// Explicit wait for achieved text box to be visible (with refreshed condition)
							wait2.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(achievedTextBox)));

							// Enter value into Achieved text box if present

							achievedTextBox.sendKeys("8"); // Enter a sample number, adjust as needed

						} catch (NoSuchElementException e) {
							System.out.println("Achieved column not found for row: " + i);
						}

					}

				}

				// ============================================
				// Enter Remarks in the Remarks column if present
				// ============================================
				try {
					WebElement remarksColumn = row
							.findElement(By.xpath(".//div[contains(@class, 'self_rating_remarks')]"));
					WebElement remarksTextArea = remarksColumn
							.findElement(By.xpath(".//textarea[@name='self_objectives_rating_remarks']"));
					utils2.scrollToElement(remarksTextArea);
					// Explicit wait for remarks text area to be visible (with refreshed condition)
					wait2.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(remarksTextArea)));

					// Enter remarks if the remarks text area is present

					remarksTextArea.sendKeys("This is a test remark for row " + (i + 1));

				} catch (NoSuchElementException e) {
					System.out.println("Remarks section not found for row: " + i);
				}

				// ============================================
				// Click on Attachment button if present
				// ============================================

				if (hasAttachment) {
					try {
						WebElement attachmentIcon = row
								.findElement(By.xpath(".//button[contains(@name, 'DownloadAttachmentButton8')]"));

						// Explicit wait for attachment button to be clickable (with refreshed
						// condition)
						wait2.until(
								ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(attachmentIcon)));

						// Click on the attachment icon if present

						attachmentIcon.click();
						Thread.sleep(1000); // Wait for attachment to open or be processed
						utils2.uploadBulkFile(ConfigProp.SampleExcelFile.getKey());

						Thread.sleep(500);
						userselfreviewpageobject2.clickSaveAttachmentButton();
						softassert.assertTrue(utils2.actionompletedalert(),
								"Alert is not displayed for the attachment in Competency at" + i + "line");

						utils2.waitTillAlertDisappear();
						// Thread.sleep(2000);

					} catch (NoSuchElementException e) {
						System.out.println("Attachment icon not found for row: " + i);
					}

					// Wait between each action to ensure smooth operation
					Thread.sleep(1000); // Add appropriate wait time as needed
				}

			}

			if (isSelfRatingPresent && isWeightagePresent && overAllRating.equalsIgnoreCase("average rating")) {

				competencyRatingFlag = true;
				competencyWeightageFlag = true;

				actualTotalCompetencyRating = Double
						.parseDouble(userselfreviewpageobject2.getCompetecyTotalRating().replace("%", "").trim());

				System.out.println("Calculated Total Competency Rating: " + CalculatedTotalCompetencyRating);
				System.out.println("Actual Total Competency Rating: " + actualTotalCompetencyRating);

				softassert.assertEquals(CalculatedTotalCompetencyRating, actualTotalCompetencyRating, 0.01,
						"Competency Total Rating is not matching");
			}

			if (overAllRating.equalsIgnoreCase("absolute rating") && isSelfRatingPresent) {

				String actualTotalCompetencyRating = userselfreviewpageobject2.getAbsoluteNumberTotalCompetencyRating();

				int total = (comprows.size() - 1) * maxRating;

				absoluteNumberTotalCompetency = (int) CalculatedTotalCompetencyRating + "/" + total;

				System.out.println("Expected Total Goal Rating: " + absoluteNumberTotalCompetency);
				System.out.println("Actual Total Goal Rating: " + actualTotalKRARating);

				softassert.assertEquals(actualTotalCompetencyRating, absoluteNumberTotalCompetency,
						"Competency Total Rating is not matching");
			}

			if (overAllRating.equalsIgnoreCase("absolute average rating") && isSelfRatingPresent)

			{

				actualTotalCompetencyRating = userselfreviewpageobject2.getAbsoluteAverageTotalCompetencyRating();

				int total = (comprows.size() - 1);

				absoluteAverageTotalCompetency = CalculatedTotalCompetencyRating / total;

				System.out.println("Expected Total Goal Rating: " + absoluteAverageTotalCompetency);
				System.out.println("Actual Total Goal Rating: " + actualTotalKRARating);

				softassert.assertEquals(actualTotalCompetencyRating, absoluteAverageTotalCompetency,
						"Competency Total Rating is not matching");

			}

		}

		userselfreviewpageobject2.clickSummaryButton();
		Thread.sleep(3000);
		if (utils2.displayCheck(userselfreviewpageobject2.acheivementTextBox)) {
			// Generate a random achievement detail
			String achievmentdetail = "My Achievement Detail_" + RandomStringUtils.randomAlphabetic(10);

			datacontainer.put("achievmentdetail", achievmentdetail); // Store the achievement in the data map
			userselfreviewpageobject2.enterAcheivementTextBox(achievmentdetail); // Enter the achievement
		}

		if (utils2.displayCheck(userselfreviewpageobject2.selfReflectionTextBox)) {
			// Generate a random self reflection
			String selfReflectionDetail = "My Self Reflection_" + RandomStringUtils.randomAlphabetic(10);
			datacontainer.put("selfReflectionDetail", selfReflectionDetail); // Store the self reflection in the data
																				// map
			userselfreviewpageobject2.enterSelfReflectionText(selfReflectionDetail); // Enter the self reflection
		}

		if (utils2.displayCheck(userselfreviewpageobject2.actionPlanTextBox)) {
			// Generate a random action plan
			String actionPlanDetail = "My Action Plan_" + RandomStringUtils.randomAlphabetic(10);
			datacontainer.put("actionPlanDetail", actionPlanDetail); // Store the action plan in the data map
			userselfreviewpageobject2.enterActionPlanText(actionPlanDetail); // Enter the action plan
		}

		if (utils2.displayCheck(userselfreviewpageobject2.summaryByEmployeeTextBox)) {
			// Generate a random summary by employee
			String summaryDetail = "My Summary By Employee_" + RandomStringUtils.randomAlphabetic(10);
			datacontainer.put("summaryDetail", summaryDetail); // Store the summary in the data map
			userselfreviewpageobject2.enterSummaryByEmployeeText(summaryDetail); // Enter the summary
		}

		userselfreviewpageobject2.selectCheckbox();
		String name = userselfreviewpageobject2.getNamePercompanyRecord();

		userselfreviewpageobject2.enterSignText(name);

		softassert.assertEquals(name.toLowerCase(), ConfigProp.UserName.getKey().toLowerCase(),
				"User's name is not matching as per company records");

		userselfreviewpageobject2.enterSignText(name);
		userselfreviewpageobject2.clickSubmitAndSignButton();
		utils2.clickConfirmButton2();
		Assert.assertTrue(utils2.actionompletedalert(),
				"Alert is not displayed after clicking on the sign submit button");

		isUserReviewSubmissionReached = true;
		utils2.waitTillAlertDisappear();
		Thread.sleep(2000);
		
	}

		if (KraRatingFlag && KraWeightageFlag || goalRatingFlag && goalWeightageFlag
				|| competencyRatingFlag && competencyWeightageFlag || KraRatingFlag || goalRatingFlag
				|| competencyRatingFlag) {

			user_Self_Review_Overall_Rating_Validation();
		}

		softassert.assertAll();

	}

	@Test(groups = "user", priority = 15)
	public void verifySummary_At_User() throws InterruptedException {

		if (isUserReviewSubmissionReached) {
			selectAppraisalCycleAtUserSelfReview();

			userselfreviewpageobject2.clickSummaryButton();
			Thread.sleep(2000);

			// Check if the Achievement text box is displayed and perform the assertion
			if (utils2.displayCheck(userselfreviewpageobject2.acheivementTextBox)) {
				softassert.assertEquals(userselfreviewpageobject2.getAcheivementText(),
						datacontainer.get("achievmentdetail"), "Achievement text does not match");
			}

			// Check if the Self Reflection text box is displayed and perform the assertion
			if (utils2.displayCheck(userselfreviewpageobject2.selfReflectionTextBox)) {
				softassert.assertEquals(userselfreviewpageobject2.getSelfReflectionText(),
						datacontainer.get("selfReflectionDetail"), "Self Reflection text does not match");
			}

			// Check if the Action Plan text box is displayed and perform the assertion
			if (utils2.displayCheck(userselfreviewpageobject2.actionPlanTextBox)) {
				softassert.assertEquals(userselfreviewpageobject2.getActionPlanText(),
						datacontainer.get("actionPlanDetail"), "Action Plan text does not match");
			}

			// Check if the Summary By Employee text box is displayed and perform the
			// assertion
			if (utils2.displayCheck(userselfreviewpageobject2.summaryByEmployeeTextBox)) {
				softassert.assertEquals(userselfreviewpageobject2.getSummaryByEmployeeText(),
						datacontainer.get("summaryDetail"), "Summary By Employee text does not match");
			}

			// Additional assertions for checking sign text
			String name = userselfreviewpageobject2.getNamePercompanyRecord();
			softassert.assertEquals(userselfreviewpageobject2.getSignText(), name, "Sign text does not match");

			// Final assertion to check if the checkbox was selected
			// softassert.assertTrue(userselfreviewpageobject2.isCheckboxSelected(),
			// "Checkbox is not selected"); The selected checbox dodnt exist after the
			// review submittion

			softassert.assertAll();
		}

		else {
			throw new SkipException("Skipping as user review submission not completed");
		}
	}

	public void visistToManagerView() throws InterruptedException {

		helper3.visitMyTeam();
		utils3.waitTillShimmerDisappear2();
		managerViewPage.clickDirectReporteesTab();
		Thread.sleep(2000);
		managerViewPage.enterTextInAppraisalCycleSearchBox(appraiserCycleName);
		Thread.sleep(2000);
		managerViewPage.enterTextInNameSearchBox(ConfigProp.UserName.getKey());
		Thread.sleep(2000);
		utils3.waitTillShimmerDisappear2();
		utils3.clickFirstRowPencilIcon(ConfigProp.MyTeamDirectReporteeId.getKey());
		utils3.waitTillShimmerDisappear2();
	}

	public void visistToAddtionalManagerView() throws InterruptedException {

		helper5.visitMyTeam();
		utils5.waitTillShimmerDisappear2();
		managerViewPage.clickDirectReporteesTab();
		Thread.sleep(2000);
		managerViewPage.enterTextInAppraisalCycleSearchBox(appraiserCycleName);
		Thread.sleep(2000);
		managerViewPage.enterTextInNameSearchBox(ConfigProp.UserName.getKey());
		Thread.sleep(2000);
		utils5.waitTillShimmerDisappear2();
		utils5.clickFirstRowPencilIcon(ConfigProp.MyTeamDirectReporteeId.getKey());
		utils5.waitTillShimmerDisappear2();
	}

	@Test(groups = "manager", priority = 16)
	public void kra_Module_Section_Validation_At_Manager() throws InterruptedException {

		visistToManagerView();

		managerViewPage.clickSummaryButton();
		Thread.sleep(2000);

		if (kramodulesectiondata.get("summaryByAppraiser").equalsIgnoreCase("true")) {
			softassert.assertTrue(utils.displayCheck(managerViewPage.summaryByAppraiserTextBox),
					"Summary by Appraiser tab is not present");
//			softassert.assertEquals(managerViewPage.getSummaryByAppraiserButtonName(),
//					datacontainer.get("summaryAppraiser"), "Summary by Appraiser tab name is not matching");
			softassert.assertEquals(managerViewPage.getSummaryByAppraiserLabelText(),
					datacontainer.get("summaryAppraiser"), "Summary by Appraiser tab name is not matching");
		} else {
			softassert.assertFalse(utils.displayCheck(managerViewPage.summaryByAppraiserTextBox),
					"Summary by Appraiser tab should not present");
		}

		if (kramodulesectiondata.get("agreedUponGoals").equalsIgnoreCase("true")) {
//			softassert.assertTrue(utils.displayCheck(managerViewPage.agreedUponGoalsButton),
//					"Agreed Goals button is not present");
			softassert.assertTrue(utils.displayCheck(managerViewPage.agreedUponGoalsTextBox),
					"Agreed Goals text box is not present");
			softassert.assertEquals(managerViewPage.getAgreedUponGoalsLabelText(), datacontainer.get("agreedGoals"),
					"Agreed Goals text box label is not matching");
		} else {
			softassert.assertFalse(utils.displayCheck(managerViewPage.agreedUponGoalsButton),
					"Agreed Goals tab should not present");
		}

	}

	@Test(groups = "manager", priority = 17)
	public void modules_Buttons_And_Name_Validation_And_Column_Name_At_Appraiser() throws InterruptedException {

		visistToManagerView();

		Thread.sleep(3000);

		if (utils3.displayCheck(managerViewPage.kraButton)) {
			managerViewPage.clickKRAButton();
			Thread.sleep(2000);
			softassert.assertEquals(managerViewPage.getKracolumnname(), datacontainer.get("kra"),
					"KRA Column name is not matching");
		}

		if (utils3.displayCheck(managerViewPage.goalsButton)) {
			managerViewPage.clickGoalsButton();

			Thread.sleep(2000);
			softassert.assertEquals(managerViewPage.getgoalcolumnname(), datacontainer.get("goals"),
					"Goals Column name is not matching");
		}

		if (utils3.displayCheck(managerViewPage.competencyButton)) {
			managerViewPage.clickCompetencyButton();

			Thread.sleep(2000);

			softassert.assertEquals(managerViewPage.getcompetencycolumnname(), datacontainer.get("competency"),
					"Competency Column name is not matching");

		}

		// KRA Button Check
		if (kraModule) {
			softassert.assertTrue(utils3.displayCheck(managerViewPage.kraButton), "KRA button is not present");
			softassert.assertEquals(managerViewPage.getKRAButtonName(), datacontainer.get("kra"),
					"KRA button name is not matching");
		} else {
			softassert.assertFalse(utils3.displayCheck(managerViewPage.kraButton), "KRA button should not be present");
		}

		// Goals Button Check
		if (goalModule) {
			softassert.assertTrue(utils3.displayCheck(managerViewPage.goalsButton), "Goals button is not present");
			softassert.assertEquals(managerViewPage.getGoalsButtonName(), datacontainer.get("goals"),
					"Goals button name is not matching");
		} else {
			softassert.assertFalse(utils3.displayCheck(managerViewPage.goalsButton),
					"Goals button should not be present");
		}

		// Competency & Skills Button Check
		if (competencyModule) {
			softassert.assertTrue(utils3.displayCheck(managerViewPage.competencyButton),
					"Competency & Skills button is not present");
			softassert.assertEquals(managerViewPage.getCompetencyButtonName(), datacontainer.get("competency"),
					"Competency & Skills button name is not matching");
		} else {
			softassert.assertFalse(utils3.displayCheck(managerViewPage.competencyButton),
					"Competency & Skills button should not be present");
		}

		softassert.assertAll();
	}

	@Test(groups = "manager", priority = 18, dependsOnMethods = "getUserDetailsFrom_UserList")

	public void user_Details_Validation_At_Appraiser_View() throws IOException, InterruptedException {

		visistToManagerView();
		Thread.sleep(3000);
		softassert.assertEquals(managerViewPage.getEmployeeName(), ConfigProp.UserName.getKey(),
				"Name is not matching");

		String[] titledept = (managerViewPage.getEmployeeDesignation()).split("\\|");

		String employeetitle = titledept[0].trim();
		String employeedept = titledept[1].trim();

		softassert.assertEquals(employeetitle, datacontainer.get("jobTitle"), "Title is not matching");

		softassert.assertEquals(employeedept, datacontainer.get("department"), "Department is not matching");

		softassert.assertEquals(managerViewPage.getReportingManagerName(), datacontainer.get("managerName"),
				"Manager name is not matching");

		softassert.assertEquals(managerViewPage.getEmployeeDOJ(), datacontainer.get("dateOfJoining"),
				"DOJ name is not matching");
		softassert.assertAll();

	}

	@Test(groups = "manager", priority = 19, dependsOnMethods = "user_Self_Review_Submit_And_Ratings_Validation")
	public void appraiser_Review_Submit_And_Ratings_Validation() throws InterruptedException, IOException

	{

		calculatingOverallRating_Appraiser = 0.0;

		actualTotalKRARating_Appraiser = 0.00;
		actualTotalGoalRating_Appraiser = 0.00;
		actualTotalCompetencyRating_Appraiser = 0.00;

		calculatedTotalKRARating_Appraiser = 0.00;
		calculatedlTotalGoalRating_Appraiser = 0.00;
		CalculatedTotalCompetencyRating_Appraiser = 0.00;

		absoluteNumberTotalKRA_Appraiser = null;
		absoluteNumberTotalGoal_Appraiser = null;
		absoluteNumberTotalCompetency_Appraiser = null;
		absoluteNumberOverAll_Appraiser = null;

		absoluteAverageTotalKRA_Appraiser = 0.00;
		absoluteAverageTotalGoal_Appraiser = 0.00;
		absoluteAverageTotalCompetency_Appraiser = 0.00;
		absoluteAverageTotalOverAll_Apprer = 0.00;

		visistToManagerView();

		Thread.sleep(2000);

		String selfReviewStatus = detaillistreader3
				.getValueForGivenColumnNameAndRow(ConfigProp.MyTeamDirectReporteeId.getKey(), 1, "Self Review Status");

		softassert.assertTrue(selfReviewStatus.equalsIgnoreCase("Completed"), "Status should be Completed");
		utils3.waitTillShimmerDisappear2();
		Thread.sleep(2000);
		utils3.clickFirstRowPencilIcon(ConfigProp.MyTeamDirectReporteeId.getKey());
		utils3.waitTillShimmerDisappear2();

		Thread.sleep(3000);

		if (utils3.displayCheck(managerViewPage.kraButton)) {
			managerViewPage.clickKRAButton();

			Thread.sleep(2000);
			List<WebElement> krarows = driver3
					.findElements(By.xpath("//div[@id='EPMManagerViewDiv209']//div[@class='ms-List-cell']"));

			for (int i = 0; i < krarows.size(); i++) {

				WebElement row = krarows.get(i);

				// ============================
				// Select Manager Rating
				// ============================

				if (utils3.displayCheck(managerViewPage.kraRatingColumn)) {
					try {

						wait3.until(ExpectedConditions
								.elementToBeClickable(By.xpath(".//div[contains(@class,'ms-Dropdown')]")));

						WebElement ratingDropdown = row
								.findElement((By.xpath(".//div[contains(@class,'ms-Dropdown')]")));

						wait3.until(ExpectedConditions.elementToBeClickable(ratingDropdown));
						utils3.scrollToElement(ratingDropdown);

						int autoGenNum = utils2.getRandomNumber(3, 5);

						if (overAllRating.equalsIgnoreCase("absolute rating")
								|| overAllRating.equalsIgnoreCase("absolute average rating"))

						{
							KraRatingFlag_Appraiser = true;
							calculatedTotalKRARating_Appraiser += autoGenNum;
						}

						if (utils2.displayCheck(managerViewPage.kraWeightageColumn)
								|| overAllRating.equalsIgnoreCase("average rating"))

						{
							KraRatingFlag_Appraiser = true;
							KraWeightageFlag_Appraiser = true;
							WebElement weitageColumn = row.findElement(By.xpath(".//div[@id='EPMManagerViewDiv61']"));

							String percentage = weitageColumn.getText();
							int pvalue = Integer.parseInt(percentage.replace("%", "").trim());
							double singleWeightage = (((double) autoGenNum / maxRating) * pvalue);
							calculatedTotalKRARating_Appraiser += singleWeightage;

						}

						actions3.moveToElement(ratingDropdown).click().build().perform();
						Thread.sleep(1000);
						managerViewPage.selectRatingOption(autoGenNum, ratingDropdown);
					}

					catch (NoSuchElementException e) {
						System.out.println("Manager Rating not found for row: " + i);
					}

				}

				// ============================
				// Enter Manager Remarks
				// ============================
				try {
					WebElement remarksCell = row.findElement(By.xpath(".//textarea[@name='manager_rating_remarks']"));

					wait3.until(ExpectedConditions.visibilityOf(remarksCell));
					remarksCell.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
					remarksCell.sendKeys("Manager remarks for row " + (i + 1));

				} catch (NoSuchElementException e) {
					System.out.println("Manager Remarks not found for row: " + i);
				}

				Thread.sleep(1000);
			}

			if (KraWeightageFlag && KraRatingFlag)

			{

				softassert.assertEquals(calculatedTotalKRARating, managerViewPage.getselfTotalKRARating(), 0.01,
						"Self Review KRA Total Rating is not matching At Appraiser Review");
			}

			if (KraWeightageFlag_Appraiser && KraRatingFlag_Appraiser
					&& overAllRating.equalsIgnoreCase("absolute average")) {

				softassert.assertEquals(calculatedTotalKRARating_Appraiser,
						managerViewPage.getappraiserTotalKRARatingValue(), 0.01,
						"Self Review KRA Total Rating is not matching At Appraiser Review");
			}

			if (overAllRating.equalsIgnoreCase("absolute rating")
					&& utils3.displayCheck(managerViewPage.kraRatingColumn)) {

				String actualTotalKRARating = managerViewPage.getAbsoluteNumberAppraiserReviewTotalKRARating();

				int total = (krarows.size() - 1) * maxRating;

				absoluteNumberTotalKRA_Appraiser = (int) calculatedTotalKRARating_Appraiser + "/" + total;

				System.out.println("Expected Total KRA Rating: " + absoluteNumberTotalKRA_Appraiser);
				System.out.println("Actual Total KRA Rating: " + actualTotalKRARating);

				softassert.assertEquals(actualTotalKRARating, absoluteNumberTotalKRA_Appraiser,
						"Appraiser KRA Total Rating is not matching At Appraiser view");

				softassert.assertEquals(absoluteNumberTotalKRA,
						managerViewPage.getAbsoluteNumberSelfReviewTotalKRARating(),
						"Self Review KRA Total Rating is not matching At Appraiser Review");
			}

			if (overAllRating.equalsIgnoreCase("absolute average rating")
					&& utils2.displayCheck(managerViewPage.kraRatingColumn))

			{

				double actualTotalKRARating = managerViewPage.getAbsoluteAverageAppraiserReviewTotalKRARating();

				double total = (krarows.size() - 1);

				absoluteAverageTotalKRA_Appraiser = calculatedTotalKRARating_Appraiser / total;

				System.out.println("Expected Total KRA Rating: " + absoluteAverageTotalKRA_Appraiser);
				System.out.println("Actual Total KRA Rating: " + actualTotalKRARating);

				softassert.assertEquals(actualTotalKRARating, absoluteAverageTotalKRA_Appraiser,
						"KRA Total Rating is not matching");

				softassert.assertEquals(absoluteAverageTotalKRA,
						managerViewPage.getAbsoluteAverageSelfReviewTotalKRARating(),
						"Self Review KRA Total Rating is not matching At Appraiser Review");

			}

		}

		// ============================
		// Click Next Button
		// ============================
//			WebElement nextButton = wait3
//					.until(ExpectedConditions.elementToBeClickable(By.id("EPMManagerView-PrimaryButton0")));
//			nextButton.click();

		Thread.sleep(2000);

		if (utils3.displayCheck(managerViewPage.goalsButton)) {
			managerViewPage.clickGoalsButton();

			Thread.sleep(5000);

			List<WebElement> goalsrows = driver3
					.findElements(By.xpath("//div[@id='EPMManagerViewDiv209']//div[@class='ms-List-cell']"));

			for (int i = 0; i < goalsrows.size(); i++) {
				WebElement row = goalsrows.get(i);

				if (utils3.displayCheck(managerViewPage.goalRatingColumn)) {
					// ============================================
					// Select Appraiser Rating
					// ============================================

					int autoGenNum = utils2.getRandomNumber(3, 5);

					if (overAllRating.equalsIgnoreCase("absolute rating")
							|| overAllRating.equalsIgnoreCase("absolute average rating"))

					{
						calculatedlTotalGoalRating += autoGenNum;
					}

					if (utils2.displayCheck(managerViewPage.goalWeightageColumn)
							&& overAllRating.equalsIgnoreCase("average rating"))

					{
						goalRatingFlag_Appraiser = true;
						goalWeightageFlag_Appraiser = true;
						WebElement weitageColumn = row.findElement(By.xpath(".//div[@id='EPMManagerViewDiv111']"));

						String percentage = weitageColumn.getText();
						int pvalue = Integer.parseInt(percentage.replace("%", "").trim());
						double singleWeightage = (((double) autoGenNum / maxRating) * pvalue);
						calculatedlTotalGoalRating_Appraiser += singleWeightage;

					}

					wait3.until(ExpectedConditions.elementToBeClickable(By.xpath(".//span[contains(@id,'Dropdown')]")));

					WebElement ratingDropdown = row.findElement((By.xpath(".//span[contains(@id,'Dropdown')]")));
					utils3.scrollToElement(ratingDropdown);

					actions3.moveToElement(ratingDropdown).click().build().perform();
					Thread.sleep(1000);
					managerViewPage.selectRatingOption(autoGenNum, ratingDropdown);

				}

				// ============================================
				// Enter Appraiser Remarks
				// ============================================
				WebElement remarksTextArea = row
						.findElement(By.xpath(".//textarea[@name='manager_goal_rating_remarks']"));
				wait3.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(remarksTextArea)));
				remarksTextArea.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
				remarksTextArea.sendKeys("Manager competency remarks for row " + (i + 1));

			}

			if (goalWeightageFlag && goalRatingFlag)

			{

				softassert.assertEquals(calculatedlTotalGoalRating, managerViewPage.getSelfTotalGoalRating(), 0.01,
						"Self Review Goal Total Rating is not matching ");
			}

			if (goalWeightageFlag_Appraiser && goalRatingFlag_Appraiser
					&& overAllRating.equalsIgnoreCase("absolute average")) {

				softassert.assertEquals(calculatedlTotalGoalRating_Appraiser,
						managerViewPage.getappraiserTotalGoalRating(), 0.01,
						"Appraiser Review KRA Total Rating is not matching");
			}

			if (overAllRating.equalsIgnoreCase("absolute rating")
					&& utils3.displayCheck(managerViewPage.goalRatingColumn)) {

				String actualTotalGoalRating = managerViewPage.getAbsoluteNumberAppraiserReviewTotalGoalRating();

				int total = (goalsrows.size() - 1) * maxRating;

				absoluteNumberTotalGoal_Appraiser = (int) calculatedlTotalGoalRating_Appraiser + "/" + total;

				System.out.println("Expected Total Goal Rating: " + absoluteNumberTotalGoal_Appraiser);
				System.out.println("Actual Total Goal Rating: " + actualTotalGoalRating);

				softassert.assertEquals(actualTotalGoalRating, absoluteNumberTotalGoal_Appraiser,
						"Goal Total Rating is not matching ");

				softassert.assertEquals(absoluteNumberTotalGoal,
						managerViewPage.getAbsoluteNumberSelfReviewTotalGoalRating(),
						"Self Review Goal Total Rating is not matching At Appraiser Review");
			}

			if (overAllRating.equalsIgnoreCase("absolute average rating")
					&& utils3.displayCheck(managerViewPage.goalRatingColumn))

			{

				actualTotalGoalRating = managerViewPage.getAbsoluteAverageAppraiserReviewTotalGoalRating();

				int total = (goalsrows.size() - 1);

				absoluteAverageTotalGoal_Appraiser = calculatedTotalKRARating / total;

				System.out.println("Expected Total Goal Rating: " + absoluteAverageTotalGoal_Appraiser);
				System.out.println("Actual Total Goal Rating: " + actualTotalGoalRating);

				softassert.assertEquals(actualTotalGoalRating, absoluteAverageTotalGoal,
						"Appraiser Goal Total Rating is not matching At Appraiser view");
				softassert.assertEquals(absoluteAverageTotalGoal,
						managerViewPage.getAbsoluteAverageSelfReviewTotalGoalRating(),
						"Self Review Goal Total Rating is not matching At Appraiser Review");

			}

		}

		if (utils3.displayCheck(managerViewPage.competencyButton)) {
			managerViewPage.clickCompetencyButton();

			Thread.sleep(3000);

			List<WebElement> comrows = driver3
					.findElements(By.xpath("//div[@id='EPMManagerViewDiv209']//div[@class='ms-List-cell']"));

			for (int i = 0; i < comrows.size(); i++) {
				WebElement row = comrows.get(i);

				if (utils3.displayCheck(managerViewPage.competencyRatingColumn)) {
					// ============================================
					// Select Appraiser Rating
					// ============================================

					int autoGenNum = utils2.getRandomNumber(3, 5);

					if (overAllRating.equalsIgnoreCase("absolute rating")
							|| overAllRating.equalsIgnoreCase("absolute average rating"))

					{
						calculatedlTotalGoalRating_Appraiser += autoGenNum;
					}

					if (utils2.displayCheck(managerViewPage.competencyWeightageColumn)
							&& overAllRating.equalsIgnoreCase("average rating"))

					{
						competencyRatingFlag_Apparaiser = true;
						competencyWeightageFlag_Appraiser = true;
						WebElement weitageColumn = row.findElement(By.xpath(".//div[@id='EPMManagerViewDiv139']"));

						String percentage = weitageColumn.getText();
						int pvalue = Integer.parseInt(percentage.replace("%", "").trim());
						double singleWeightage = (((double) autoGenNum / maxRating) * pvalue);
						calculatedlTotalGoalRating_Appraiser += singleWeightage;
					}

					wait3.until(ExpectedConditions.elementToBeClickable(By.xpath(".//span[contains(@id,'Dropdown')]")));

					WebElement ratingDropdown = row.findElement((By.xpath(".//span[contains(@id,'Dropdown')]")));
					utils3.scrollToElement(ratingDropdown);
					// wait3.until(ExpectedConditions.elementToBeClickable(ratingDropdown));
					actions3.moveToElement(ratingDropdown).click().build().perform();
					Thread.sleep(1000);
					managerViewPage.selectRatingOption(autoGenNum, ratingDropdown);

				}

				// ============================================
				// Enter Appraiser Remarks
				// ============================================
				WebElement remarksTextArea = row
						.findElement(By.xpath(".//textarea[@name='manager_objectives_rating_remarks']"));
				wait3.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(remarksTextArea)));
				remarksTextArea.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
				remarksTextArea.sendKeys("Manager competency remarks for row " + (i + 1));

			}

			if (competencyWeightageFlag && competencyRatingFlag)

			{

				softassert.assertEquals(calculatedlTotalGoalRating, managerViewPage.getSelfTotalGoalRating(), 0.01,
						"Self Review Competency Total Rating is not matching ");
			}

			if (competencyWeightageFlag_Appraiser && competencyRatingFlag_Apparaiser) {

				softassert.assertEquals(calculatedlTotalGoalRating_Appraiser,
						managerViewPage.getappraiserTotalGoalRating(), 0.01,
						"Appraiser Review Competency Total Rating is not matching ");
			}

			if (overAllRating.equalsIgnoreCase("absolute rating")
					&& utils3.displayCheck(managerViewPage.competencyRatingColumn)) {

				String actualTotalCompetencyRating = managerViewPage
						.getAbsoluteNumberAppraiserReviewTotalCompetencyRating();

				int total = (comrows.size() - 1) * maxRating;

				absoluteNumberTotalCompetency_Appraiser = (int) CalculatedTotalCompetencyRating_Appraiser + "/" + total;

				System.out.println("Expected Total Goal Rating: " + absoluteNumberTotalCompetency_Appraiser);
				System.out.println("Actual Total Goal Rating: " + actualTotalCompetencyRating);

				softassert.assertEquals(actualTotalCompetencyRating, absoluteNumberTotalCompetency_Appraiser,
						"Competency Total Rating is not matching");
				softassert.assertEquals(absoluteNumberTotalCompetency,
						managerViewPage.getAbsoluteNumberSelfReviewTotalCompetencyRating(),
						"Self Review Goal Total Rating is not matching At Appraiser Review");
			}

			if (overAllRating.equalsIgnoreCase("absolute average rating")
					&& utils2.displayCheck(managerViewPage.competencyRatingColumn))

			{

				actualTotalCompetencyRating = managerViewPage.getAbsoluteAverageAppraiserReviewTotalCompetencyRating();

				int total = (comrows.size() - 1);

				absoluteAverageTotalCompetency_Appraiser = CalculatedTotalCompetencyRating_Appraiser / total;

				System.out.println("Expected Total Goal Rating: " + absoluteAverageTotalCompetency_Appraiser);
				System.out.println("Actual Total Goal Rating: " + actualTotalCompetencyRating);

				softassert.assertEquals(actualTotalCompetencyRating, absoluteAverageTotalCompetency_Appraiser,
						"Competency Total Rating is not matching");

				softassert.assertEquals(absoluteAverageTotalCompetency,
						managerViewPage.getAbsoluteAverageSelfReviewTotalCompetencyRating(),
						"Self Review Goal Total Rating is not matching At Appraiser Review");

			}

		}

		managerViewPage.clickSummaryButton();

		Thread.sleep(2000);

		if (utils3.displayCheck(managerViewPage.agreedUponGoalsButton)) {
			String agreedUponGoals = "Agreed Goals-" + RandomStringUtils.randomAlphanumeric(8);
			datacontainer.put("agreedUponGoals", agreedUponGoals);
			managerViewPage.enterAgreedUponGoalsText(agreedUponGoals);
		}

		if (utils3.displayCheck(managerViewPage.summaryByAppraiserButton)) {
			String summaryByAppraiser = "Summary by Appraiser-" + RandomStringUtils.randomAlphanumeric(8);
			datacontainer.put("Summary by Appraiser", summaryByAppraiser);
			managerViewPage.enterSummaryByAppraiserText(summaryByAppraiser);
		}

		String name = managerViewPage.getComp();

		softassert.assertEquals(managerViewPage.getComp().toLowerCase(), ConfigProp.ManagerName.getKey().toLowerCase());

		managerViewPage.enterTextInSignatureField(ConfigProp.ManagerName.getKey());
		managerViewPage.clickSubmitAndSignButton();
		utils3.clickConfirmButton2();

		Assert.assertTrue(utils3.actionompletedalert(), "Alert  should be display successfully");
		isManagerReviewSubmissionReached = true;

		utils3.waitTillAlertDisappear();

		String appraiserStatus = detaillistreader3.getValueForGivenColumnNameAndRow(
				ConfigProp.MyTeamDirectReporteeId.getKey(), 1, "Appraiser's Review Status");

		softassert.assertTrue(appraiserStatus.equalsIgnoreCase("Completed"),
				"Status should be Completed after the submition of the Manager review on the My team detail list");

		utils3.clickFirstRowPencilIcon(ConfigProp.MyTeamDirectReporteeId.getKey());

		Thread.sleep(3000);

		if (KraWeightageFlag_Appraiser && KraRatingFlag_Appraiser
				|| goalRatingFlag_Appraiser && goalWeightageFlag_Appraiser
				|| competencyRatingFlag_Apparaiser && competencyWeightageFlag_Appraiser || KraRatingFlag_Appraiser
				|| goalRatingFlag_Appraiser || competencyRatingFlag_Apparaiser) {

			manager_Appraiser_Review_Overall_Rating_Validation();
		}

		if (KraRatingFlag && KraWeightageFlag || goalRatingFlag && goalWeightageFlag
				|| competencyRatingFlag && competencyWeightageFlag || KraRatingFlag || goalRatingFlag
				|| competencyRatingFlag) {

			at_manager_Self_Review_Overall_Rating_Validation();
		}

		softassert.assertAll();

	}

	@Test(groups = "manager", priority = 20)
	public void validate_Release_Manager_Review() throws InterruptedException {

		if (isManagerReviewSubmissionReached) {

			visistToManagerView();

			if (appraisalcycledata.get("releaseByManager").equalsIgnoreCase("true"))

			{

				softassert.assertTrue(utils3.displayCheck(managerViewPage.releaseButton),
						"Manager release button should display");

				if (utils3.displayCheck(managerViewPage.releaseButton)) {
					managerViewPage.clickReleaseButton();

					utils3.clickConfirmButton2();
					softassert.assertTrue(utils3.actionompletedalert(), "Alert  should be display successfully");
					utils3.waitTillAlertDisappear();
					Thread.sleep(2000);

					softassert.assertTrue(managerViewPage.releaseButton.getAttribute("aria-disabled").equals("true"),
							"Release but is not disabled");

				}

			}

			else {

				throw new SkipException(
						"Skipping this test case beacuse manager review release is not enabled for the appraisal cycle");
			}
		}

		else {
			throw new SkipException("Skipping as Manager submission not completed");
		}

	}

	public void manager_Appraiser_Review_Overall_Rating_Validation() {

		managerViewPage.clickOverallRatingButton();
		utils3.waitForSpinnerToDisappear();

		// ==========================
		// KRA Appraiser Overall
		// ==========================
		if (KraWeightageFlag_Appraiser && KraRatingFlag_Appraiser && overAllRating.equalsIgnoreCase("average rating")) {

			double actualKRA = managerViewPage.getKraOverAllAppraiserRating();
			double expectedKRA = (actualTotalKRARating_Appraiser * kraModuleWeigtage) / 100;

			calculatingOverallRating_Appraiser += expectedKRA;

			softassert.assertEquals(actualKRA, expectedKRA, 0.01, "Appraiser KRA Overall Rating is not matching");
			softassert.assertEquals(managerViewPage.topGetKraRating(), expectedKRA, 0.01,
					"Top Appraiser KRA Overall Rating status is not matching");
		}

		// ==========================
		// Goal Appraiser Overall
		// ==========================
		if (goalWeightageFlag_Appraiser && goalRatingFlag_Appraiser
				&& overAllRating.equalsIgnoreCase("average rating")) {

			double actualGoal = managerViewPage.getGoalsOverAllAppraiserRating();
			double expectedGoal = (actualTotalGoalRating_Appraiser * goalModuleWeigtage) / 100;

			calculatingOverallRating_Appraiser += expectedGoal;

			softassert.assertEquals(actualGoal, expectedGoal, 0.01, "Appraiser Goal Overall Rating is not matching");
			softassert.assertEquals(managerViewPage.topGetGoalsRating(), expectedGoal, 0.01,
					"Top Appraiser Goal Overall Rating status is not matching");

		}

		// ==========================
		// Competency Appraiser Overall
		// ==========================
		if (competencyWeightageFlag_Appraiser && competencyRatingFlag_Apparaiser
				&& overAllRating.equalsIgnoreCase("average rating")) {

			double actualCompetency = managerViewPage.getCompetencyOverAllAppraiserRating();

			double expectedCompetency = (actualTotalCompetencyRating_Appraiser * competencyModuleWeigtage) / 100;

			calculatingOverallRating_Appraiser += expectedCompetency;

			softassert.assertEquals(actualCompetency, expectedCompetency, 0.01,
					"Appraiser Competency Overall Rating is not matching");

			softassert.assertEquals(managerViewPage.topGetCompetencyRating(), expectedCompetency, 0.01,
					"Top Appraiser Competency Overall Rating status is not matching");
		}

		// ==========================
		// Final Appraiser Overall
		// ==========================
		if (KraWeightageFlag_Appraiser && KraRatingFlag_Appraiser
				|| goalWeightageFlag_Appraiser && goalRatingFlag_Appraiser
				|| competencyRatingFlag_Apparaiser && competencyWeightageFlag_Appraiser) {

			double actualOverall = managerViewPage.getOverallAppraiserRating();

			softassert.assertEquals(actualOverall, calculatingOverallRating_Appraiser, 0.01,
					"Appraiser Final Overall Rating is not matching");

			softassert.assertEquals(managerViewPage.topGetOverallRating(), calculatingOverallRating_Appraiser, 0.01,
					"Appraiser Final Overall Rating top status is not matching");
		}

		///////////////////////// Absolute Number - Appraiser /////////////////////////

		// ==========================
		// KRA Appraiser Overall
		// ==========================
		if (KraRatingFlag_Appraiser && overAllRating.equalsIgnoreCase("absolute rating")) {

			String actualKRA = managerViewPage.getAbsoluteNumberKraOverAllAppraiserRating();

			softassert.assertEquals(actualKRA, absoluteNumberTotalKRA_Appraiser,
					"Appraiser KRA Overall Rating is not matching");

			softassert.assertEquals(String.valueOf(managerViewPage.topGetKraRating()), actualKRA,
					"Top Appraiser KRA Overall Rating status is not matching");
		}

		// ==========================
		// Goal Appraiser Overall
		// ==========================
		if (goalRatingFlag_Appraiser && overAllRating.equalsIgnoreCase("absolute rating")) {

			String actualGoal = managerViewPage.getAbsoluteNumberGoalsOverAllAppraiserRating();

			softassert.assertEquals(actualGoal, absoluteNumberTotalGoal_Appraiser,
					"Appraiser Goal Overall Rating is not matching");

			softassert.assertEquals(String.valueOf(managerViewPage.topGetGoalsRating()), actualGoal,
					"Top Appraiser Goal Overall Rating status is not matching");
		}

		// ==========================
		// Competency Appraiser Overall
		// ==========================
		if (competencyRatingFlag_Apparaiser && overAllRating.equalsIgnoreCase("absolute rating")) {

			String actualCompetency = managerViewPage.getAbsoluteNumberCompetencyOverAllAppraiserRating();

			softassert.assertEquals(actualCompetency, absoluteNumberTotalCompetency_Appraiser,
					"Appraiser Competency Overall Rating is not matching");

			softassert.assertEquals(String.valueOf(managerViewPage.topGetCompetencyRating()), actualCompetency,
					"Top Appraiser Competency Overall Rating status is not matching");
		}

		// ==========================
		// Final Appraiser Overall
		// ==========================
//			if ((KraRatingFlag_Appraiser || goalRatingFlag_Appraiser || competencyRatingFlag_Apparaiser)
//					&& overAllRating.equalsIgnoreCase("absolute rating")) {
		//
//				String actualOverall = managerViewPage.getAbsoluteNumberAppraiserReviewTotalKRARating();
		//
//				softassert.assertEquals(actualOverall, absoluteNumberOverall_Appraiser,
//						"Appraiser Final Overall Rating is not matching");
		//
//				softassert.assertEquals(String.valueOf(managerViewPage.topGetOverallRating()), actualOverall,
//						"Appraiser Final Overall Rating top status is not matching");
//			}

		//////////////////// Absolute average ////////////

		///////////////////////// Absolute Average Rating /////////////////////////

		// ==========================
		// KRA Appraiser Overall (Absolute Average)
		// ==========================
		if (KraRatingFlag_Appraiser && overAllRating.equalsIgnoreCase("absolute average rating")) {

			double actualKRA = managerViewPage.getKraOverAllAppraiserRating();

			softassert.assertEquals(actualKRA, absoluteAverageTotalKRA, 0.01,
					"Appraiser KRA Overall Rating is not matching on appraiser review page");
		}

		// ==========================
		// Goal Appraiser Overall (Absolute Average)
		// ==========================
		if (goalRatingFlag_Appraiser && overAllRating.equalsIgnoreCase("absolute average rating")) {

			double actualGoal = managerViewPage.getGoalsOverAllAppraiserRating();

			softassert.assertEquals(actualGoal, absoluteAverageTotalGoal, 0.01,
					"Appraiser Goal Overall Rating is not matching on appraiser review page");
		}

		// ==========================
		// Competency Appraiser Overall (Absolute Average)
		// ==========================
		if (competencyRatingFlag_Apparaiser && overAllRating.equalsIgnoreCase("absolute average rating")) {

			double actualCompetency = managerViewPage.getCompetencyOverAllSelfRating();

			softassert.assertEquals(actualCompetency, absoluteAverageTotalCompetency, 0.01,
					"Appraiser Competency Overall Rating is not matching");
		}

		// ==========================
		// Final Appraiser Overall (Absolute Average)
		// ==========================
//			if ((KraRatingFlag_Appraiser || goalRatingFlag_Appraiser || competencyRatingFlag_Apparaiser)
//					&& overAllRating.equalsIgnoreCase("absolute average rating")) {
		//
//				double actualOverall = managerViewPage.getAbsoluteAverageAppraiserReviewTotalKRARating();
		//
//				softassert.assertEquals(actualOverall, calculatingOverallRating, 0.01,
//						"Appraiser Final Overall Rating is not matching");
//			}

	}

	public void at_manager_Self_Review_Overall_Rating_Validation() {

		managerViewPage.clickOverallRatingButton();

		// ==========================
		// KRA Self Overall
		// ==========================
		if (KraWeightageFlag && KraRatingFlag && overAllRating.equalsIgnoreCase("average rating")) {

			double actualKRA = managerViewPage.getKraOverAllSelfRating();
			double expectedKRA = (calculatedTotalKRARating * kraModuleWeigtage) / 100;

			// calculatingOverallRating += expectedKRA;

			softassert.assertEquals(actualKRA, expectedKRA, 0.01, "Self KRA Overall Rating is not matching");
		}

		// ==========================
		// Goal Self Overall
		// ==========================
		if (goalWeightageFlag && goalRatingFlag && overAllRating.equalsIgnoreCase("average rating")) {

			double actualGoal = managerViewPage.getGoalsOverAllSelfRating();
			double expectedGoal = (calculatedlTotalGoalRating * goalModuleWeigtage) / 100;

			// calculatingOverallRating += expectedGoal;

			softassert.assertEquals(actualGoal, expectedGoal, 0.01, "Self Goal Overall Rating is not matching");
		}

		// ==========================
		// Competency Self Overall
		// ==========================
		if (competencyWeightageFlag && competencyRatingFlag && overAllRating.equalsIgnoreCase("average rating")) {

			double actualCompetency = managerViewPage.getCompetencyOverAllSelfRating();
			double expectedCompetency = (CalculatedTotalCompetencyRating * competencyModuleWeigtage) / 100;

			// calculatingOverallRating += expectedCompetency;

			softassert.assertEquals(actualCompetency, expectedCompetency, 0.01,
					"Self Competency Overall Rating is not matching");
		}

		// ==========================
		// Final Self Overall
		// ==========================
		if (KraWeightageFlag && KraRatingFlag || goalWeightageFlag && goalRatingFlag || competencyWeightageFlag
				&& competencyRatingFlag && overAllRating.equalsIgnoreCase("average rating")) {

			double actualOverall = managerViewPage.getOverallSelfRating();

			softassert.assertEquals(actualOverall, calculatingOverallRating, 0.01,
					"Self Final Overall Rating is not matching");
		}

		///////////////////////// Abosulte Nuumber //////////////

		// ==========================
		// KRA Self Overall (Absolute)
		// ==========================
		if (KraRatingFlag && overAllRating.equalsIgnoreCase("absolute rating")) {

			String actualKRA = managerViewPage.getAbsoluteNumberKraOverAllSelfRating();

			softassert.assertEquals(actualKRA, absoluteNumberTotalKRA,
					"Self KRA Overall Rating is not matching on appraiser review page");
		}

		// ==========================
		// Goal Self Overall (Absolute)
		// ==========================
		if (goalRatingFlag && overAllRating.equalsIgnoreCase("absolute rating")) {

			String actualGoal = managerViewPage.getAbsoluteNumberGoalsOverAllSelfRating();

			softassert.assertEquals(actualGoal, absoluteNumberTotalGoal,
					"Self Goal Overall Rating is not matching on appraiser review page");
		}

		// ==========================
		// Competency Self Overall (Absolute)
		// ==========================
		if (competencyRatingFlag && overAllRating.equalsIgnoreCase("absolute rating")) {

			String actualCompetency = managerViewPage.getAbsoluteNumberCompetencyOverAllSelfRating();

			softassert.assertEquals(actualCompetency, absoluteNumberTotalCompetency,
					"Self Competency Overall Rating is not matching");
		}

		// ==========================
		// Final Self Overall (Absolute)
		// ==========================
//			if (KraRatingFlag || goalRatingFlag && competencyRatingFlag
//					&& overAllRating.equalsIgnoreCase("absolute rating")) {
		//
//				String actualOverall = managerViewPage.getAbsoluteNumberSelfReviewTotalKRARating();
		//
//				softassert.assertEquals(actualOverall, calculatingOverallRating, 0.01,
//						"Self Final Overall Rating is not matching");
//			}

		///////////////////////// Absolute Average Rating /////////////////////////

		// ==========================
		// KRA Self Overall (Absolute Average)
		// ==========================
		if (KraRatingFlag && overAllRating.equalsIgnoreCase("absolute average rating")) {

			double actualKRA = managerViewPage.getKraOverAllSelfRating();

			softassert.assertEquals(actualKRA, absoluteAverageTotalKRA, 0.01,
					"Self KRA Overall Rating is not matching on appraiser review page");
		}

		// ==========================
		// Goal Self Overall (Absolute Average)
		// ==========================
		if (goalRatingFlag && overAllRating.equalsIgnoreCase("absolute average rating")) {

			double actualGoal = managerViewPage.getGoalsOverAllSelfRating();

			softassert.assertEquals(actualGoal, absoluteAverageTotalGoal, 0.01,
					"Self Goal Overall Rating is not matching on appraiser review page");
		}

		// ==========================
		// Competency Self Overall (Absolute Average)
		// ==========================
		if (competencyRatingFlag && overAllRating.equalsIgnoreCase("absolute average rating")) {

			double actualCompetency = managerViewPage.getCompetencyOverAllSelfRating();

			softassert.assertEquals(actualCompetency, absoluteAverageTotalCompetency, 0.01,
					"Self Competency Overall Rating is not matching");
		}

		// ==========================
		// Final Self Overall (Absolute Average)
		// ==========================
//			if ((KraRatingFlag || goalRatingFlag || competencyRatingFlag)
//					&& overAllRating.equalsIgnoreCase("absolute average rating")) {
		//
//				double actualOverall = managerViewPage.getOverallAppraiserRating();
		//
//				softassert.assertEquals(actualOverall, calculatingOverallRating, 0.01,
//						"Self Final Overall Rating is not matching");
//			}

	}

	
	
	
	
	
	
	public void at_AdditionalManager_Self_Review_Overall_Rating_Validation() {

		additionalManagerPage5.clickOverallRatingButton();

		// ==========================
		// KRA Self Overall
		// ==========================
		if (KraWeightageFlag && KraRatingFlag && overAllRating.equalsIgnoreCase("average rating")) {

			double actualKRA = additionalManagerPage5.getKraOverAllSelfRating();
			double expectedKRA = (calculatedTotalKRARating * kraModuleWeigtage) / 100;

			// calculatingOverallRating += expectedKRA;

			softassert.assertEquals(actualKRA, expectedKRA, 0.01, "Self KRA Overall Rating is not matching");
		}

		// ==========================
		// Goal Self Overall
		// ==========================
		if (goalWeightageFlag && goalRatingFlag && overAllRating.equalsIgnoreCase("average rating")) {

			double actualGoal = additionalManagerPage5.getGoalsOverAllSelfRating();
			double expectedGoal = (calculatedlTotalGoalRating * goalModuleWeigtage) / 100;

			// calculatingOverallRating += expectedGoal;

			softassert.assertEquals(actualGoal, expectedGoal, 0.01, "Self Goal Overall Rating is not matching");
		}

		// ==========================
		// Competency Self Overall
		// ==========================
		if (competencyWeightageFlag && competencyRatingFlag && overAllRating.equalsIgnoreCase("average rating")) {

			double actualCompetency = additionalManagerPage5.getCompetencyOverAllSelfRating();
			double expectedCompetency = (CalculatedTotalCompetencyRating * competencyModuleWeigtage) / 100;

			// calculatingOverallRating += expectedCompetency;

			softassert.assertEquals(actualCompetency, expectedCompetency, 0.01,
					"Self Competency Overall Rating is not matching");
		}

		// ==========================
		// Final Self Overall
		// ==========================
		if (KraWeightageFlag && KraRatingFlag || goalWeightageFlag && goalRatingFlag || competencyWeightageFlag
				&& competencyRatingFlag && overAllRating.equalsIgnoreCase("average rating")) {

			double actualOverall = additionalManagerPage5.getOverallSelfRating();

			softassert.assertEquals(actualOverall, calculatingOverallRating, 0.01,
					"Self Final Overall Rating is not matching");
		}

		///////////////////////// Abosulte Nuumber //////////////

		// ==========================
		// KRA Self Overall (Absolute)
		// ==========================
		if (KraRatingFlag && overAllRating.equalsIgnoreCase("absolute rating")) {

			String actualKRA = additionalManagerPage5.getAbsoluteNumberKraOverAllSelfRating();

			softassert.assertEquals(actualKRA, absoluteNumberTotalKRA,
					"Self KRA Overall Rating is not matching on appraiser review page");
		}

		// ==========================
		// Goal Self Overall (Absolute)
		// ==========================
		if (goalRatingFlag && overAllRating.equalsIgnoreCase("absolute rating")) {

			String actualGoal = additionalManagerPage5.getAbsoluteNumberGoalsOverAllSelfRating();

			softassert.assertEquals(actualGoal, absoluteNumberTotalGoal,
					"Self Goal Overall Rating is not matching on appraiser review page");
		}

		// ==========================
		// Competency Self Overall (Absolute)
		// ==========================
		if (competencyRatingFlag && overAllRating.equalsIgnoreCase("absolute rating")) {

			String actualCompetency = additionalManagerPage5.getAbsoluteNumberCompetencyOverAllSelfRating();

			softassert.assertEquals(actualCompetency, absoluteNumberTotalCompetency,
					"Self Competency Overall Rating is not matching");
		}

		// ==========================
		// Final Self Overall (Absolute)
		// ==========================
//			if (KraRatingFlag || goalRatingFlag && competencyRatingFlag
//					&& overAllRating.equalsIgnoreCase("absolute rating")) {
		//
//				String actualOverall = managerViewPage.getAbsoluteNumberSelfReviewTotalKRARating();
		//
//				softassert.assertEquals(actualOverall, calculatingOverallRating, 0.01,
//						"Self Final Overall Rating is not matching");
//			}

		///////////////////////// Absolute Average Rating /////////////////////////

		// ==========================
		// KRA Self Overall (Absolute Average)
		// ==========================
		if (KraRatingFlag && overAllRating.equalsIgnoreCase("absolute average rating")) {

			double actualKRA = additionalManagerPage5.getKraOverAllSelfRating();

			softassert.assertEquals(actualKRA, absoluteAverageTotalKRA, 0.01,
					"Self KRA Overall Rating is not matching on appraiser review page");
		}

		// ==========================
		// Goal Self Overall (Absolute Average)
		// ==========================
		if (goalRatingFlag && overAllRating.equalsIgnoreCase("absolute average rating")) {

			double actualGoal = additionalManagerPage5.getGoalsOverAllSelfRating();

			softassert.assertEquals(actualGoal, absoluteAverageTotalGoal, 0.01,
					"Self Goal Overall Rating is not matching on appraiser review page");
		}

		// ==========================
		// Competency Self Overall (Absolute Average)
		// ==========================
		if (competencyRatingFlag && overAllRating.equalsIgnoreCase("absolute average rating")) {

			double actualCompetency = additionalManagerPage5.getCompetencyOverAllSelfRating();

			softassert.assertEquals(actualCompetency, absoluteAverageTotalCompetency, 0.01,
					"Self Competency Overall Rating is not matching");
		}

		// ==========================
		// Final Self Overall (Absolute Average)
		// ==========================
//			if ((KraRatingFlag || goalRatingFlag || competencyRatingFlag)
//					&& overAllRating.equalsIgnoreCase("absolute average rating")) {
		//
//				double actualOverall = managerViewPage.getOverallAppraiserRating();
		//
//				softassert.assertEquals(actualOverall, calculatingOverallRating, 0.01,
//						"Self Final Overall Rating is not matching");
//			}

	}
	
	
	
	
	
	public void additionalManager_Appraiser_Review_Overall_Rating_Validation() {

		additionalManagerPage5.clickOverallRatingButton();
		utils5.waitForSpinnerToDisappear();

		// ==========================
		// KRA Appraiser Overall
		// ==========================
		if (KraWeightageFlag_AddAppraiser && KraRatingFlag_AddAppraiser && overAllRating.equalsIgnoreCase("average rating")) {

			double actualKRA = additionalManagerPage5.getKraOverAllAppraiserRating();
			double expectedKRA = (actualTotalKRARating_AddAppraiser * kraModuleWeigtage) / 100;

			calculatingOverallRating_AddAppraiser += expectedKRA;

			softassert.assertEquals(actualKRA, expectedKRA, 0.01, "Appraiser KRA Overall Rating is not matching");
//			softassert.assertEquals(additionalManagerPage5.topGetKraRating(), expectedKRA, 0.01,
//					"Top Appraiser KRA Overall Rating status is not matching");
		}

		// ==========================
		// Goal Appraiser Overall
		// ==========================
		if (goalWeightageFlag_AddAppraiser && goalRatingFlag_AddAppraiser
				&& overAllRating.equalsIgnoreCase("average rating")) {

			double actualGoal = additionalManagerPage5.getGoalsOverAllAppraiserRating();
			double expectedGoal = (actualTotalGoalRating_AddAppraiser * goalModuleWeigtage) / 100;

			calculatingOverallRating_AddAppraiser += expectedGoal;

			softassert.assertEquals(actualGoal, expectedGoal, 0.01, "Appraiser Goal Overall Rating is not matching");
//			softassert.assertEquals(additionalManagerPage5.topGetGoalsRating(), expectedGoal, 0.01,
//					"Top Appraiser Goal Overall Rating status is not matching");

		}

		// ==========================
		// Competency Appraiser Overall
		// ==========================
		if (competencyWeightageFlag_AddAppraiser && competencyRatingFlag_AddApparaiser
				&& overAllRating.equalsIgnoreCase("average rating")) {

			double actualCompetency = additionalManagerPage5.getCompetencyOverAllAppraiserRating();

			double expectedCompetency = (actualTotalCompetencyRating_AddAppraiser * competencyModuleWeigtage) / 100;

			calculatingOverallRating_AddAppraiser += expectedCompetency;

			softassert.assertEquals(actualCompetency, expectedCompetency, 0.01,
					"Appraiser Competency Overall Rating is not matching");

//			softassert.assertEquals(additionalManagerPage5.topGetCompetencyRating(), expectedCompetency, 0.01,
//					"Top Appraiser Competency Overall Rating status is not matching");
		}

		// ==========================
		// Final Appraiser Overall
		// ==========================
		if (KraWeightageFlag_AddAppraiser && KraRatingFlag_AddAppraiser
				|| goalWeightageFlag_AddAppraiser && goalRatingFlag_AddAppraiser
				|| competencyRatingFlag_AddApparaiser && competencyWeightageFlag_AddAppraiser) {

			double actualOverall = additionalManagerPage5.getOverallAppraiserRating();

			softassert.assertEquals(actualOverall, calculatingOverallRating_AddAppraiser, 0.01,
					"Appraiser Final Overall Rating is not matching");

//			softassert.assertEquals(additionalManagerPage5.topGetOverallRating(), calculatingOverallRating_AddAppraiser, 0.01,
//					"Appraiser Final Overall Rating top status is not matching");
		}

		///////////////////////// Absolute Number - Appraiser /////////////////////////

		// ==========================
		// KRA Appraiser Overall
		// ==========================
		if (KraRatingFlag_AddAppraiser && overAllRating.equalsIgnoreCase("absolute rating")) {

			String actualKRA = additionalManagerPage5.getAbsoluteNumberKraOverAllAdditionalAppraiserRating();

			softassert.assertEquals(actualKRA, absoluteNumberTotalKRA_AddAppraiser,
					"Appraiser KRA Overall Rating is not matching");

//			softassert.assertEquals(String.valueOf(additionalManagerPage5.topGetKraRating()), actualKRA,
//					"Top Appraiser KRA Overall Rating status is not matching");
		}

		// ==========================
		// Goal Appraiser Overall
		// ==========================
		if (goalRatingFlag_AddAppraiser && overAllRating.equalsIgnoreCase("absolute rating")) {

			String actualGoal = additionalManagerPage5.getAbsoluteNumberGoalsOverAllAdditionalAppraiserRating();

			softassert.assertEquals(actualGoal, absoluteNumberTotalGoal_AddAppraiser,
					"Appraiser Goal Overall Rating is not matching");

//			softassert.assertEquals(String.valueOf(additionalManagerPage5.topGetGoalsRating()), actualGoal,
//					"Top Appraiser Goal Overall Rating status is not matching");
		}

		// ==========================
		// Competency Appraiser Overall
		// ==========================
		if (competencyRatingFlag_AddApparaiser && overAllRating.equalsIgnoreCase("absolute rating")) {

			String actualCompetency = additionalManagerPage5.getAbsoluteNumberCompetencyOverAllAdditionalAppraiserRating();

			softassert.assertEquals(actualCompetency, absoluteNumberTotalCompetency_AddAppraiser,
					"Appraiser Competency Overall Rating is not matching");

//			softassert.assertEquals(String.valueOf(additionalManagerPage5.topGetCompetencyRating()), actualCompetency,
//					"Top Appraiser Competency Overall Rating status is not matching");
		}

		// ==========================
		// Final Appraiser Overall
		// ==========================
//			if ((KraRatingFlag_Appraiser || goalRatingFlag_Appraiser || competencyRatingFlag_Apparaiser)
//					&& overAllRating.equalsIgnoreCase("absolute rating")) {
		//
//				String actualOverall = managerViewPage.getAbsoluteNumberAppraiserReviewTotalKRARating();
		//
//				softassert.assertEquals(actualOverall, absoluteNumberOverall_Appraiser,
//						"Appraiser Final Overall Rating is not matching");
		//
//				softassert.assertEquals(String.valueOf(managerViewPage.topGetOverallRating()), actualOverall,
//						"Appraiser Final Overall Rating top status is not matching");
//			}

		//////////////////// Absolute average ////////////

		///////////////////////// Absolute Average Rating /////////////////////////

		// ==========================
		// KRA Appraiser Overall (Absolute Average)
		// ==========================
		if (KraRatingFlag_AddAppraiser && overAllRating.equalsIgnoreCase("absolute average rating")) {

			double actualKRA = additionalManagerPage5.getKraOverAllAppraiserRating();

			softassert.assertEquals(actualKRA, absoluteAverageTotalKRA, 0.01,
					"Appraiser KRA Overall Rating is not matching on appraiser review page");
		}

		// ==========================
		// Goal Appraiser Overall (Absolute Average)
		// ==========================
		if (goalRatingFlag_AddAppraiser && overAllRating.equalsIgnoreCase("absolute average rating")) {

			double actualGoal = additionalManagerPage5.getGoalsOverAllAppraiserRating();

			softassert.assertEquals(actualGoal, absoluteAverageTotalGoal, 0.01,
					"Appraiser Goal Overall Rating is not matching on appraiser review page");
		}

		// ==========================
		// Competency Appraiser Overall (Absolute Average)
		// ==========================
		if (competencyRatingFlag_AddApparaiser && overAllRating.equalsIgnoreCase("absolute average rating")) {

			double actualCompetency = additionalManagerPage5.getCompetencyOverAllSelfRating();

			softassert.assertEquals(actualCompetency, absoluteAverageTotalCompetency, 0.01,
					"Appraiser Competency Overall Rating is not matching");
		}

		// ==========================
		// Final Appraiser Overall (Absolute Average)
		// ==========================
//			if ((KraRatingFlag_Appraiser || goalRatingFlag_Appraiser || competencyRatingFlag_Apparaiser)
//					&& overAllRating.equalsIgnoreCase("absolute average rating")) {
		//
//				double actualOverall = managerViewPage.getAbsoluteAverageAppraiserReviewTotalKRARating();
		//
//				softassert.assertEquals(actualOverall, calculatingOverallRating, 0.01,
//						"Appraiser Final Overall Rating is not matching");
//			}

	}
	
	
	
	
	
	
	
	
	
	@Test(groups = "manager", priority = 21)
	public void user_Summary_Validation_At_Manager() throws InterruptedException

	{
		if (isUserReviewSubmissionReached)

		{
			visistToManagerView();
			managerViewPage.clickSummaryButton();

			if (utils3.displayCheck(managerViewPage.achievementsButton)) {
				softassert.assertEquals(datacontainer.get("achievmentdetail"),
						managerViewPage.getAchievementsParagraphText(), "Achievement text is not matching");
			}

			// Assert for Self Reflections
			if (utils3.displayCheck(managerViewPage.selfReflectionsButton)) {
				softassert.assertEquals(datacontainer.get("selfreflectiondetail"),
						managerViewPage.getSelfReflectionsParagraphText(), "Self Reflections text is not matching");
			}

			// Assert for Employee's Action Plan
			if (utils3.displayCheck(managerViewPage.employeeActionPlanButton)) {
				softassert.assertEquals(datacontainer.get("employeeactionplandetail"),
						managerViewPage.getEmployeeActionPlanParagraphText(),
						"Employee's Action Plan text is not matching");
			}

			// Assert for Summary by Employee
			if (utils3.displayCheck(managerViewPage.summaryByEmployeeButton)) {
				softassert.assertEquals(datacontainer.get("summarybyemployeedetail"),
						managerViewPage.getSummaryByEmployeeParagraphText(),
						"Summary by Employee text is not matching");
			}

			softassert.assertAll();
		}

		else {
			throw new SkipException("Skipping as  user review submission not completed");
		}
	}

	@Test(groups = "manager", priority = 22)
	public void manager_Summary_Validation_At_Manager() throws InterruptedException

	{
		if (isManagerReviewSubmissionReached) {

			visistToManagerView();
			managerViewPage.clickSummaryButton();
			// Assert for Summary by Appraiser
			if (utils3.displayCheck(managerViewPage.summaryByAppraiserButton)) {
				softassert.assertEquals(datacontainer.get("summarybyappraiserdetail"),
						managerViewPage.getSummaryByAppraiserParagraphText(),
						"Summary by Appraiser text is not matching");
			}

			// Assert for Agreed Upon Goals
			if (utils3.displayCheck(managerViewPage.agreedUponGoalsButton)) {
				softassert.assertEquals(datacontainer.get("agreedupongoalsdetail"),
						managerViewPage.getAgreedUponGoalsParagraphText(), "Agreed Upon Goals text is not matching");
			}

		}

		else

		{
			throw new SkipException("Skipping as Manager submission not completed");
		}

	}

	/*
	 * @Test(enabled = false) public void
	 * extend_Review_Request_By_User_Approve_BY_HR_And_Validation() throws
	 * InterruptedException, IOException {
	 * 
	 * launchUser(); helper2.visitSelfReview(); Thread.sleep(5000);
	 * 
	 * String expiredMesage =
	 * "Looks like you did not complete your self review within the time given to you, in case you wish to complete, please click here to raise your request."
	 * ;
	 * 
	 * userselfreviewpageobject2.selectAppraisalDropdown(expireCycleName);
	 * Thread.sleep(5000);
	 * 
	 * softassert.assertEquals(userselfreviewpageobject2.getExpiredMessage(),
	 * expiredMesage, "Expired message is not matching");
	 * 
	 * userselfreviewpageobject2.clickclickhereButton(); String justification =
	 * "Please extend the self review day till tomorrow";
	 * userselfreviewpageobject2.enterJusyification(justification);
	 * 
	 * userselfreviewpageobject2.clickSubmitButton();
	 * 
	 * softassert.assertTrue(utils2.actionompletedalert(),
	 * "Alert is not displayed");
	 * 
	 * String requestedMesage =
	 * "The request for a review period extension has been submitted. Please wait for the HR approval"
	 * ;
	 * 
	 * softassert.assertEquals(userselfreviewpageobject2.getRequestedmessage(),
	 * requestedMesage, "Requested message is not matching");
	 * 
	 * launchHRHeadAdmin(); utils4.waitTillShimmerDisappear2();
	 * helper4.visitRequest(); requestPage.clickAppraisalCycleButton();
	 * requestPage.enterappraisalCycleSearch("Appraisal-cycle-001");
	 * Thread.sleep(2000);
	 * requestPage.enterEmployeeNameText(ConfigProp.UserName.getKey());
	 * Thread.sleep(2000); String userjustification = detaillistreader4
	 * .getValueForGivenColumnNameAndRow(ConfigProp.ExtendAppraisalCyclePageId.
	 * getKey(), 1, "Justification");
	 * 
	 * softassert.assertEquals(userjustification, justification,
	 * "Jutification message is not matching");
	 * 
	 * utils4.clickCircleIconGivenRowAndPage(ConfigProp.ExtendAppraisalCyclePageId.
	 * getKey(), 1); requestPage.clickExtendButton(); utils4.clickConfirmButton2();
	 * softassert.assertTrue(utils4.actionompletedalert(),
	 * "Alert is not displayed"); Thread.sleep(2000); String status =
	 * detaillistreader4
	 * .getValueForGivenColumnNameAndRow(ConfigProp.ExtendAppraisalCyclePageId.
	 * getKey(), 1, "Status");
	 * 
	 * softassert.assertEquals(status, "Approved",
	 * "Requested message is not matching");
	 * 
	 * utils2.refresh(); helper2.visitSelfReview();
	 * 
	 * userselfreviewpageobject2.selectAppraisalDropdown(expireCycleName);
	 * Thread.sleep(5000);
	 * 
	 * softassert.assertTrue(utils2.displayCheck(userselfreviewpageobject2.
	 * liveCycleMessageBar), "Live Appraisal cycle message not appeared");
	 * softassert.assertTrue(utils2.displayCheck(userselfreviewpageobject2.
	 * selfReviewTabs), "Self-review tabs are not appeared");
	 * 
	 * softassert.assertAll(); }
	 */

	public void user_Self_Review_Overall_Rating_Validation() throws InterruptedException, IOException {

		userselfreviewpageobject2.clickOverallRatingButton();
		Thread.sleep(2000);

		calculatingOverallRating = 0; // Reset before calculation

		///////////////////////////////////// Average Rating ///////////////////////////
		// ==========================
		// KRA Overall
		// ==========================
		if (KraWeightageFlag && KraRatingFlag && overAllRating.equalsIgnoreCase("average rating")) {

			actualOverallKRARating = Double
					.parseDouble(userselfreviewpageobject2.getKraOverallRating().replace("%", "").trim());

			double expectedKRAOverall = (calculatedTotalKRARating * kraModuleWeigtage) / 100;

			calculatingOverallRating += expectedKRAOverall;

			softassert.assertEquals(expectedKRAOverall, actualOverallKRARating, 0.01,
					"KRA Overall Rating is not matching");

			softassert.assertEquals(expectedKRAOverall, userselfreviewpageobject2.topGetKraRatingText(), 0.01,
					"Top KRA Overall Rating Status is not matching");

		}

		if (KraRatingFlag && overAllRating.equalsIgnoreCase("absolute rating"))

		{

			String actual = userselfreviewpageobject2.getabsoluteNumberOverAllKraRating();

			softassert.assertEquals(absoluteNumberTotalKRA, actual, "KRA Overall Rating is not matching");

			softassert.assertEquals(absoluteNumberTotalKRA,
					userselfreviewpageobject2.absoluteNumberTopGetKraRatingText(),
					"Top KRA Overall Rating Status is not matching");

		}

		if (KraRatingFlag && overAllRating.equalsIgnoreCase("absolute average rating")) {

			{

				double actual = userselfreviewpageobject2.getabsoluteAverageOverallKraRating();
				calculatingOverallRating += absoluteAverageTotalKRA;
				softassert.assertEquals(actual, absoluteAverageTotalKRA, "KRA Overall Rating is not matching");

				softassert.assertEquals(userselfreviewpageobject2.topGetKraRatingText(), absoluteAverageTotalKRA, 0.01,
						"Top KRA Overall Rating Status is not matching");

			}

			// ==========================
			// Goal Overall
			// ==========================
			if (goalWeightageFlag && goalRatingFlag && overAllRating.equalsIgnoreCase("average rating")) {

				actualOverallGoalRating = Double
						.parseDouble(userselfreviewpageobject2.getGoalsOverallRating().replace("%", "").trim());

				double expectedGoalOverall = (calculatedlTotalGoalRating * goalModuleWeigtage) / 100;

				calculatingOverallRating += expectedGoalOverall;

				softassert.assertEquals(expectedGoalOverall, actualOverallGoalRating, 0.01,
						"Goal Overall Rating is not matching");

				softassert.assertEquals(expectedGoalOverall, userselfreviewpageobject2.topGetGoalsRatingText(), 0.01,
						"Top Goal Overall Rating Status is not matching");

			}

			if (goalRatingFlag && overAllRating.equalsIgnoreCase("absolute rating"))

			{

				String actual = userselfreviewpageobject2.getabsoluteNumberOverAllGoalsRating();

				softassert.assertEquals(actual, absoluteNumberTotalGoal, "Goal Overall Rating is not matching");

				softassert.assertEquals(absoluteNumberTotalGoal,
						userselfreviewpageobject2.absoluteNumberTopGetGoalsRatingText(),
						"Top Goal Overall Rating Status is not matching");

			}

			if (goalRatingFlag && overAllRating.equalsIgnoreCase("absolute average rating"))

			{

				double actual = userselfreviewpageobject2.getabsoluteAverageOverallGoalsRating();
				calculatingOverallRating += absoluteAverageTotalGoal;

				softassert.assertEquals(actual, absoluteAverageTotalGoal, "Goal Overall Rating is not matching");

				softassert.assertEquals(userselfreviewpageobject2.topGetGoalsRatingText(), absoluteNumberTotalGoal,
						"Top Goal Overall Rating Status is not matching");

			}

			// ==========================
			// Competency Overall
			// ==========================
			if (competencyWeightageFlag && competencyRatingFlag) {

				actualverallCompetencyRating = Double
						.parseDouble(userselfreviewpageobject2.getCompetencyOverallRating().replace("%", "").trim());

				double expectedCompetencyOverall = (CalculatedTotalCompetencyRating * competencyModuleWeigtage) / 100;

				calculatingOverallRating += expectedCompetencyOverall;

				softassert.assertEquals(expectedCompetencyOverall, actualverallCompetencyRating, 0.01,
						"Competency Overall Rating is not matching");

				softassert.assertEquals(expectedCompetencyOverall,
						userselfreviewpageobject2.topGetCompetencySkillsRatingText(), 0.01,
						"Top Competency Overall Rating Status is not matching");

			}

			if (competencyRatingFlag && overAllRating.equalsIgnoreCase("absolute rating"))

			{

				String actual = userselfreviewpageobject2.getabsoluteNumberOverAllCompetencyRating();

				softassert.assertEquals(actual, absoluteNumberTotalCompetency,
						"Competency Overall Rating is not matching");

				softassert.assertEquals(absoluteNumberTotalCompetency,
						userselfreviewpageobject2.absoluteNumberTopGetCompetencySkillsRatingText(),
						"Top Competency Overall Rating Status is not matching");

			}

			if (goalRatingFlag && overAllRating.equalsIgnoreCase("absolute average rating"))

			{

				double actual = userselfreviewpageobject2.getabsoluteAverageOverallCompetencyRating();

				softassert.assertEquals(actual, absoluteAverageTotalCompetency,
						"Competency Overall Rating is not matching");

				calculatingOverallRating += absoluteAverageTotalCompetency;

				softassert.assertEquals(userselfreviewpageobject2.topGetCompetencySkillsRatingText(),
						absoluteAverageTotalCompetency, "Top Competency Overall Rating Status is not matching");

			}

			// ==========================
			// Final Overall Rating
			// ==========================
			if (KraWeightageFlag && KraRatingFlag || goalWeightageFlag && goalRatingFlag || competencyWeightageFlag
					&& competencyRatingFlag && overAllRating.equalsIgnoreCase("average rating")) {

				actualOverallRating = Double
						.parseDouble(userselfreviewpageobject2.getOverallRating().replace("%", "").trim());

				softassert.assertEquals(actualOverallRating, calculatingOverallRating, 0.01,
						"Overall Rating is not matching");
			}

//				if (KraRatingFlag || goalRatingFlag
//						|| competencyRatingFlag && overAllRating.equalsIgnoreCase("absolute rating")) {
			//
//					String actualOverallRating = userselfreviewpageobject2.getabsoluteNumberOverallRating();
			//
//					softassert.assertEquals(actualOverallRating, calculatingOverallRating, 0.01,
//							"Overall Rating is not matching");
//				}

		}
	}

	public void visitToHRReview() throws InterruptedException {
		helper4.visitAppraisalsPage();
		utils4.waitTillShimmerDisappear2();
		Thread.sleep(1000);

		if (utils4.isElementDisplayed(hrreviewpageobject4.appraisalCycleDropdownIndicator)) {
			hrreviewpageobject4.clickAppraisalCycleDropdown();

		}
		Thread.sleep(1000);
		hrreviewpageobject4.enterAppraisalCycleSearch(appraiserCycleName);
		utils4.waitTillShimmerDisappear2();
		Thread.sleep(1000);
		hrreviewpageobject4.enterNameSearch(ConfigProp.UserName.getKey());
		Thread.sleep(2000);
		utils4.clickFirstRowPencilIcon(ConfigProp.HRHeadAdminViewDetailPageId.getKey());
		utils4.waitTillShimmerDisappear2();
	}

	// @Test(groups = "manager", priority = 19, dependsOnMethods =
	// "user_Self_Review_Submit_And_Ratings_Validation")
	public void addditonalManagers_Review_Submit_And_Ratings_Validation() throws InterruptedException, IOException

	{

		if (isAdditionalManagerReviewSubmissionReached)
			
		{
		
		calculatingOverallRating_AddAppraiser = 0.0;

		actualTotalKRARating_AddAppraiser = 0.00;
		actualTotalGoalRating_AddAppraiser = 0.00;
		actualTotalCompetencyRating_AddAppraiser = 0.00;

		calculatedTotalKRARating_AddAppraiser = 0.00;
		calculatedlTotalGoalRating_AddAppraiser = 0.00;
		CalculatedTotalCompetencyRating_AddAppraiser = 0.00;

		absoluteNumberTotalKRA_AddAppraiser = null;
		absoluteNumberTotalGoal_AddAppraiser = null;
		absoluteNumberTotalCompetency_AddAppraiser = null;
		absoluteNumberOverAll_AddAppraiser = null;

		absoluteAverageTotalKRA_AddAppraiser = 0.00;
		absoluteAverageTotalGoal_AddAppraiser = 0.00;
		absoluteAverageTotalCompetency_AddAppraiser = 0.00;
		absoluteAverageTotalOverAll_AddAppraiser = 0.00;

		visistToAddtionalManagerView();

		Thread.sleep(2000);

		String selfReviewStatus = detaillistreader5
				.getValueForGivenColumnNameAndRow(ConfigProp.AdditionalReviewPageId.getKey(), 1, "Review Status");

		softassert.assertTrue(selfReviewStatus.equalsIgnoreCase("Not Started"), "Status should be Completed");
		utils5.waitTillShimmerDisappear2();
		Thread.sleep(2000);
		utils5.clickFirstRowPencilIcon(ConfigProp.AdditionalReviewPageId.getKey());
		utils5.waitTillShimmerDisappear2();

		Thread.sleep(3000);

		if (utils5.displayCheck(additionalManagerPage5.kraButton)) {
			additionalManagerPage5.clickKRAButton();

			Thread.sleep(2000);
			List<WebElement> krarows = driver5
					.findElements(By.xpath("//div[@id='EPMManagerAdditionalReviewDiv111']//div[@class='ms-List-cell']"));

			for (int i = 0; i < krarows.size(); i++) {

				WebElement row = krarows.get(i);

				// ============================
				// Select Manager Rating
				// ============================

				if (utils5.displayCheck(additionalManagerPage5.kraRatingColumn)) {
					try {

						wait5.until(ExpectedConditions
								.elementToBeClickable(By.xpath(".//div[contains(@class,'ms-Dropdown')]")));

						WebElement ratingDropdown = row
								.findElement((By.xpath(".//div[contains(@class,'ms-Dropdown')]")));

						wait5.until(ExpectedConditions.elementToBeClickable(ratingDropdown));
						utils5.scrollToElement(ratingDropdown);

						int autoGenNum = utils5.getRandomNumber(3, 5);

						if (overAllRating.equalsIgnoreCase("absolute rating")
								|| overAllRating.equalsIgnoreCase("absolute average rating"))

						{
							KraRatingFlag_AddAppraiser = true;
							calculatedTotalKRARating_AddAppraiser += autoGenNum;
						}

						if (utils5.displayCheck(additionalManagerPage5.kraWeightageColumn)
								|| overAllRating.equalsIgnoreCase("average rating"))

						{
							KraRatingFlag_AddAppraiser = true;
							KraWeightageFlag_AddAppraiser = true;
							WebElement weitageColumn = row.findElement(By.xpath(".//div[@id='EPMManagerAdditionalReviewDiv26']"));

							String percentage = weitageColumn.getText();
							int pvalue = Integer.parseInt(percentage.replace("%", "").trim());
							double singleWeightage = (((double) autoGenNum / maxRating) * pvalue);
							calculatedTotalKRARating_AddAppraiser += singleWeightage;

						}

						actions5.moveToElement(ratingDropdown).click().build().perform();
						Thread.sleep(1000);
						additionalManagerPage5.selectRatingOption(autoGenNum, ratingDropdown);
					}

					catch (NoSuchElementException e) {
						System.out.println("Manager Rating not found for row: " + i);
					}

				}

				// ============================
				// Enter Manager Remarks
				// ============================
				try {
					WebElement remarksCell = row.findElement(By.xpath(".//textarea[contains(@name,'additional_manager_rating_remarks')]"));

					wait3.until(ExpectedConditions.visibilityOf(remarksCell));
					remarksCell.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
					remarksCell.sendKeys("Manager remarks for row " + (i + 1));

				} catch (NoSuchElementException e) {
					System.out.println("Additional Manager Remarks not found for row: " + i);
				}

				Thread.sleep(1000);
			}

			if (KraWeightageFlag && KraRatingFlag)

			{

				softassert.assertEquals(calculatedTotalKRARating, additionalManagerPage5.getselfTotalKRARating(), 0.01,
						"Self Review KRA Total Rating is not matching At Additional Reviews");
			}

			if (KraWeightageFlag_AddAppraiser && KraRatingFlag_AddAppraiser
					&& overAllRating.equalsIgnoreCase("absolute average")) {

				softassert.assertEquals(calculatedTotalKRARating_Appraiser,
						additionalManagerPage5.getappraiserTotalKRARatingValue(), 0.01,
						"Self Review KRA Total Rating is not matching At Appraiser Review");
			}

			if (overAllRating.equalsIgnoreCase("absolute rating")
					&& utils3.displayCheck(additionalManagerPage5.kraRatingColumn)) {

				String actualTotalKRARating = additionalManagerPage5.getAbsoluteNumberAdditionalAppraiserReviewTotalKRARating();

				int total = (krarows.size() - 1) * maxRating;

				absoluteNumberTotalKRA_AddAppraiser = (int) calculatedTotalKRARating_AddAppraiser + "/" + total;

				System.out.println("Expected Total KRA Rating: " + absoluteNumberTotalKRA_AddAppraiser);
				System.out.println("Actual Total KRA Rating: " + actualTotalKRARating);

				softassert.assertEquals(actualTotalKRARating, absoluteNumberTotalKRA_AddAppraiser,
						"Appraiser KRA Total Rating is not matching At Appraiser view");

				softassert.assertEquals(absoluteNumberTotalKRA,
						additionalManagerPage5.getAbsoluteNumberSelfReviewTotalKRARating(),
						"Self Review KRA Total Rating is not matching At Appraiser Review");
			}

			if (overAllRating.equalsIgnoreCase("absolute average rating")
					&& utils5.displayCheck(additionalManagerPage5.kraRatingColumn))

			{

				double actualTotalKRARating = additionalManagerPage5.getAbsoluteAverageAdditionalAppraiserReviewTotalKRARating();

				double total = (krarows.size() - 1);

				absoluteAverageTotalKRA_AddAppraiser = calculatedTotalKRARating_AddAppraiser / total;

				System.out.println("Expected Total KRA Rating: " + absoluteAverageTotalKRA_AddAppraiser);
				System.out.println("Actual Total KRA Rating: " + actualTotalKRARating);

				softassert.assertEquals(actualTotalKRARating, absoluteAverageTotalKRA_Appraiser,
						"KRA Total Rating is not matching");

				softassert.assertEquals(absoluteAverageTotalKRA,
						additionalManagerPage5.getAbsoluteAverageSelfReviewTotalKRARating(),
						"Self Review KRA Total Rating is not matching At Appraiser Review");

			}

		}

		// ============================
		// Click Next Button
		// ============================
//			WebElement nextButton = wait3
//					.until(ExpectedConditions.elementToBeClickable(By.id("EPMManagerView-PrimaryButton0")));
//			nextButton.click();

		Thread.sleep(2000);

		if (utils5.displayCheck(additionalManagerPage5.goalsButton)) {
			additionalManagerPage5.clickGoalsButton();

			Thread.sleep(5000);

			List<WebElement> goalsrows = driver5
					.findElements(By.xpath("//div[@id='EPMManagerAdditionalReview-pivotitem3']//div[@class='ms-List-cell']"));

			for (int i = 0; i < goalsrows.size(); i++) {
				WebElement row = goalsrows.get(i);

				if (utils5.displayCheck(additionalManagerPage5.goalRatingColumn)) {
					// ============================================
					// Select Appraiser Rating
					// ============================================

					int autoGenNum = utils5.getRandomNumber(3, 5);

					if (overAllRating.equalsIgnoreCase("absolute rating")
							|| overAllRating.equalsIgnoreCase("absolute average rating"))

					{
						calculatedlTotalGoalRating += autoGenNum;
					}

					if (utils5.displayCheck(additionalManagerPage5.goalWeightageColumn)
							&& overAllRating.equalsIgnoreCase("average rating"))

					{
						goalRatingFlag_AddAppraiser = true;
						goalWeightageFlag_AddAppraiser = true;
						WebElement weitageColumn = row.findElement(By.xpath(".//div[@id='EPMManagerAdditionalReviewDiv39']"));

						String percentage = weitageColumn.getText();
						int pvalue = Integer.parseInt(percentage.replace("%", "").trim());
						double singleWeightage = (((double) autoGenNum / maxRating) * pvalue);
						calculatedlTotalGoalRating_AddAppraiser += singleWeightage;

					}

					wait5.until(ExpectedConditions.elementToBeClickable(By.xpath(".//span[contains(@class,'Dropdown')]")));

					WebElement ratingDropdown = row.findElement((By.xpath(".//span[contains(@class,'Dropdown')]")));
					utils5.scrollToElement(ratingDropdown);

					actions5.moveToElement(ratingDropdown).click().build().perform();
					Thread.sleep(1000);
					additionalManagerPage5.selectRatingOption(autoGenNum, ratingDropdown);

				}

				// ============================================
				// Enter Appraiser Remarks
				// ============================================
				WebElement remarksTextArea = row
						.findElement(By.xpath(".//textarea[contains(@name,'additional_goal_manager_rating_remarks')]"));
				wait3.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(remarksTextArea)));
				remarksTextArea.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
				remarksTextArea.sendKeys("Manager competency remarks for row " + (i + 1));

			}

			if (goalWeightageFlag && goalRatingFlag)

			{

				softassert.assertEquals(calculatedlTotalGoalRating, additionalManagerPage5.getSelfTotalGoalRating(), 0.01,
						"Self Review Goal Total Rating is not matching ");
			}

			if (goalWeightageFlag_AddAppraiser && goalRatingFlag_AddAppraiser
					&& overAllRating.equalsIgnoreCase("absolute average")) {

				softassert.assertEquals(calculatedlTotalGoalRating_AddAppraiser,
						additionalManagerPage5.getappraiserTotalGoalRating(), 0.01,
						"Appraiser Review KRA Total Rating is not matching");
			}

			if (overAllRating.equalsIgnoreCase("absolute rating")
					&& utils5.displayCheck(additionalManagerPage5.goalRatingColumn)) {

				String actualTotalGoalRating = additionalManagerPage5.getAbsoluteNumberAdditionalAppraiserReviewTotalGoalRating();

				int total = (goalsrows.size() - 1) * maxRating;

				absoluteNumberTotalGoal_AddAppraiser = (int) calculatedlTotalGoalRating_AddAppraiser + "/" + total;

				System.out.println("Expected Total Goal Rating: " + absoluteNumberTotalGoal_AddAppraiser);
				System.out.println("Actual Total Goal Rating: " + actualTotalGoalRating);

				softassert.assertEquals(actualTotalGoalRating, absoluteNumberTotalGoal_Appraiser,
						"Goal Total Rating is not matching ");

				softassert.assertEquals(absoluteNumberTotalGoal,
						additionalManagerPage5.getAbsoluteNumberSelfReviewTotalGoalRating(),
						"Self Review Goal Total Rating is not matching At Appraiser Review");
			}

			if (overAllRating.equalsIgnoreCase("absolute average rating")
					&& utils5.displayCheck(additionalManagerPage5.goalRatingColumn))

			{

				actualTotalGoalRating = additionalManagerPage5.getAbsoluteAverageAdditionalAppraiserReviewTotalGoalRating();

				int total = (goalsrows.size() - 1);

				absoluteAverageTotalGoal_AddAppraiser = calculatedTotalKRARating / total;

				System.out.println("Expected Total Goal Rating: " + absoluteAverageTotalGoal_AddAppraiser);
				System.out.println("Actual Total Goal Rating: " + actualTotalGoalRating);

				softassert.assertEquals(actualTotalGoalRating, absoluteAverageTotalGoal,
						"Appraiser Goal Total Rating is not matching At Appraiser view");
				softassert.assertEquals(absoluteAverageTotalGoal,
						additionalManagerPage5.getAbsoluteAverageSelfReviewTotalGoalRating(),
						"Self Review Goal Total Rating is not matching At Appraiser Review");

			}

		}

		if (utils5.displayCheck(additionalManagerPage5.competencyButton)) {
			additionalManagerPage5.clickCompetencyButton();

			Thread.sleep(3000);

			List<WebElement> comrows = driver5
					.findElements(By.xpath("//div[@id='EPMManagerAdditionalReviewDiv130']//div[@class='ms-List-cell']"));

			for (int i = 0; i < comrows.size(); i++) {
				WebElement row = comrows.get(i);

				if (utils5.displayCheck(additionalManagerPage5.competencyRatingColumn)) {
					// ============================================
					// Select Appraiser Rating
					// ============================================

					int autoGenNum = utils2.getRandomNumber(3, 5);

					if (overAllRating.equalsIgnoreCase("absolute rating")
							|| overAllRating.equalsIgnoreCase("absolute average rating"))

					{
						calculatedlTotalGoalRating_AddAppraiser += autoGenNum;
					}

					if (utils5.displayCheck(additionalManagerPage5.competencyWeightageColumn)
							&& overAllRating.equalsIgnoreCase("average rating"))

					{
						competencyRatingFlag_AddApparaiser = true;
						competencyWeightageFlag_AddAppraiser = true;
						WebElement weitageColumn = row.findElement(By.xpath(".//div[@id='EPMManagerAdditionalReviewDiv56']"));

						String percentage = weitageColumn.getText();
						int pvalue = Integer.parseInt(percentage.replace("%", "").trim());
						double singleWeightage = (((double) autoGenNum / maxRating) * pvalue);
						calculatedlTotalGoalRating_AddAppraiser += singleWeightage;
					}

					wait5.until(ExpectedConditions.elementToBeClickable(By.xpath(".//span[contains(@class,'Dropdown')]")));

					WebElement ratingDropdown = row.findElement((By.xpath(".//span[contains(@class,'Dropdown')]")));
					utils5.scrollToElement(ratingDropdown);
					// wait3.until(ExpectedConditions.elementToBeClickable(ratingDropdown));
					actions5.moveToElement(ratingDropdown).click().build().perform();
					Thread.sleep(1000);
					additionalManagerPage5.selectRatingOption(autoGenNum, ratingDropdown);

				}

				// ============================================
				// Enter Appraiser Remarks
				// ============================================
				WebElement remarksTextArea = row
						.findElement(By.xpath(".//textarea[contains(@name,'additional_manager_objectives_rating_remarks')]"));
				wait3.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(remarksTextArea)));
				remarksTextArea.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
				remarksTextArea.sendKeys("Manager competency remarks for row " + (i + 1));

			}

			if (competencyWeightageFlag && competencyRatingFlag)

			{

				softassert.assertEquals(calculatedlTotalGoalRating, additionalManagerPage5.getSelfTotalGoalRating(), 0.01,
						"Self Review Competency Total Rating is not matching ");
			}

			if (competencyWeightageFlag_AddAppraiser && competencyRatingFlag_AddApparaiser) {

				softassert.assertEquals(calculatedlTotalGoalRating_AddAppraiser,
						additionalManagerPage5.getappraiserTotalGoalRating(), 0.01,
						"Appraiser Review Competency Total Rating is not matching ");
			}

			if (overAllRating.equalsIgnoreCase("absolute rating")
					&& utils5.displayCheck(additionalManagerPage5.competencyRatingColumn)) {

				String actualTotalCompetencyRating = additionalManagerPage5
						.getAbsoluteNumberAdditionalAppraiserReviewTotalCompetencyRating();

				int total = (comrows.size() - 1) * maxRating;

				absoluteNumberTotalCompetency_AddAppraiser = (int) CalculatedTotalCompetencyRating_AddAppraiser + "/" + total;

				System.out.println("Expected Total Goal Rating: " + absoluteNumberTotalCompetency_AddAppraiser);
				System.out.println("Actual Total Goal Rating: " + actualTotalCompetencyRating);

				softassert.assertEquals(actualTotalCompetencyRating, absoluteNumberTotalCompetency_AddAppraiser,
						"Competency Total Rating is not matching");
				softassert.assertEquals(absoluteNumberTotalCompetency,
						additionalManagerPage5.getAbsoluteNumberSelfReviewTotalCompetencyRating(),
						"Self Review Goal Total Rating is not matching At Appraiser Review");
			}

			if (overAllRating.equalsIgnoreCase("absolute average rating")
					&& utils2.displayCheck(additionalManagerPage5.competencyRatingColumn))

			{

				actualTotalCompetencyRating = additionalManagerPage5.getAbsoluteAverageAdditionalAppraiserReviewTotalCompetencyRating();

				int total = (comrows.size() - 1);

				absoluteAverageTotalCompetency_AddAppraiser = CalculatedTotalCompetencyRating_AddAppraiser / total;

				System.out.println("Expected Total Goal Rating: " + absoluteAverageTotalCompetency_AddAppraiser);
				System.out.println("Actual Total Goal Rating: " + actualTotalCompetencyRating);

				softassert.assertEquals(actualTotalCompetencyRating, absoluteAverageTotalCompetency_AddAppraiser,
						"Competency Total Rating is not matching");

				softassert.assertEquals(absoluteAverageTotalCompetency,
						additionalManagerPage5.getAbsoluteAverageSelfReviewTotalCompetencyRating(),
						"Self Review Goal Total Rating is not matching At Appraiser Review");

			}

		}

		additionalManagerPage5.clickSummaryButton();

		Thread.sleep(2000);

		if (utils5.displayCheck(additionalManagerPage5.agreedUponGoalsButton)) {
			String agreedUponGoals = "Agreed Goals-" + RandomStringUtils.randomAlphanumeric(8);
			datacontainer.put("agreedUponGoals", agreedUponGoals);
			additionalManagerPage5.enterAgreedUponGoalsText(agreedUponGoals);
		}

		if (utils5.displayCheck(additionalManagerPage5.summaryByAppraiserButton)) {
			String summaryByAppraiser = "Summary by Appraiser-" + RandomStringUtils.randomAlphanumeric(8);
			datacontainer.put("Summary by Appraiser", summaryByAppraiser);
			additionalManagerPage5.enterSummaryByAppraiserText(summaryByAppraiser);
		}

		String name = additionalManagerPage5.getComp();

		softassert.assertEquals(additionalManagerPage5.getComp().toLowerCase(), ConfigProp.AdditionalManagerName.getKey().toLowerCase());

		additionalManagerPage5.enterTextInSignatureField(ConfigProp.AdditionalManagerName.getKey());
		additionalManagerPage5.clickSubmitAndSignButton();
		utils5.clickConfirmButton2();

		Assert.assertTrue(utils5.actionompletedalert(), "Alert  should be display successfully");
		isAdditionalManagerReviewSubmissionReached = true;

		utils5.waitTillAlertDisappear();

		String appraiserStatus = detaillistreader5.getValueForGivenColumnNameAndRow(
				ConfigProp.AdditionalReviewPageId.getKey(), 1, "Review Status");

		softassert.assertTrue(appraiserStatus.equalsIgnoreCase("Completed"),
				"Status should be Completed after the submition of the Manager review on the My team detail list");

		utils5.clickFirstRowPencilIcon(ConfigProp.AdditionalReviewPageId.getKey());

		Thread.sleep(3000);

		if (KraWeightageFlag_AddAppraiser && KraRatingFlag_AddAppraiser
				|| goalRatingFlag_AddAppraiser && goalWeightageFlag_AddAppraiser
				|| competencyRatingFlag_AddApparaiser && competencyWeightageFlag_AddAppraiser || KraRatingFlag_AddAppraiser
				|| goalRatingFlag_AddAppraiser || competencyRatingFlag_AddApparaiser) {

			additionalManager_Appraiser_Review_Overall_Rating_Validation();
		}

		if (KraRatingFlag && KraWeightageFlag || goalRatingFlag && goalWeightageFlag
				|| competencyRatingFlag && competencyWeightageFlag || KraRatingFlag || goalRatingFlag
				|| competencyRatingFlag) {

			at_AdditionalManager_Self_Review_Overall_Rating_Validation();
		}

		softassert.assertAll();
		
		}
		

		else {
			throw new SkipException("Skipping as request Additional Manager review submission not completed");
		}

	}

	@Test(groups = "hrHeadAdmin", priority = 23)
	public void user_Details_Validation_At_HR_View() throws InterruptedException, IOException {

		visitToHRReview();

		Thread.sleep(1000);

		// ==========================
		// USER DETAILS VALIDATION
		// ==========================

		softassert.assertEquals(hrreviewpageobject4.getUserName(), ConfigProp.UserName.getKey(),
				"User Name is not matching");

		String[] titleDept4 = hrreviewpageobject4.getUserDesignation().split("\\|");

		String userTitle4 = titleDept4[0].trim();
		String userDept4 = titleDept4[1].trim();

		softassert.assertEquals(userTitle4, datacontainer.get("jobTitle"), "User Title is not matching");

		softassert.assertEquals(userDept4, datacontainer.get("department"), "User Department is not matching");

		softassert.assertEquals(hrreviewpageobject4.getUserManager(), datacontainer.get("managerName"),
				"Manager Name is not matching");
		String actualdoj = hrreviewpageobject4.getUserDOJ();
		String onlyDate = actualdoj.split("DOJ: ")[1];

		softassert.assertEquals(onlyDate, datacontainer.get("dateOfJoining"), "DOJ is not matching");

		String actualstatus = hrreviewpageobject4.getUserStatus();

		String onlyStatus = actualstatus.split("Status: ")[1];

		softassert.assertEquals(onlyStatus, "Pending", "User Review Status be Pending");

		softassert.assertAll();
	}

	@Test(groups = "hrHeadAdmin", priority = 24)
	public void kra_Module_Section_Validation_At_HR() throws InterruptedException {

		visitToHRReview();

		Thread.sleep(1000);

		hrreviewpageobject4.clickSummaryTab();

		// =====================================================
		// 1️⃣ ACHIEVEMENTS
		// =====================================================

		if (kramodulesectiondata.get("achievements").equalsIgnoreCase("true")) {

			softassert.assertEquals(hrreviewpageobject4.getAchievementsPivotText(), datacontainer.get("achievement"),
					"Achievements pivot text is not matching");

			softassert.assertEquals(hrreviewpageobject4.getAchievementsTitle(), datacontainer.get("achievement"),
					"Achievements title is not matching");

		} else {
			softassert.assertTrue(hrreviewpageobject4.getAchievementsPivotText().isEmpty(),
					"Achievements pivot should not be present");
		}

		// =====================================================
		// 2️⃣ SELF REFLECTIONS
		// =====================================================

		if (kramodulesectiondata.get("selfReflections").equalsIgnoreCase("true")) {

			softassert.assertEquals(hrreviewpageobject4.getSelfReflectionsPivotText(),
					datacontainer.get("selfReflection"), "Self Reflections pivot text is not matching");

			softassert.assertEquals(hrreviewpageobject4.getSelfReflectionsTitle(), datacontainer.get("selfReflection"),
					"Self Reflections title is not matching");

		} else {
			softassert.assertTrue(hrreviewpageobject4.getSelfReflectionsPivotText().isEmpty(),
					"Self Reflections pivot should not be present");
		}

		// =====================================================
		// 3️⃣ EMPLOYEE ACTION PLAN
		// =====================================================

		if (kramodulesectiondata.get("employeesActionPlan").equalsIgnoreCase("true")) {

			softassert.assertEquals(hrreviewpageobject4.getActionPlanPivotText(), datacontainer.get("actionPlan"),
					"Action Plan pivot text is not matching");

			softassert.assertEquals(hrreviewpageobject4.getActionPlanTitle(), datacontainer.get("actionPlan"),
					"Action Plan title is not matching");

		} else {
			softassert.assertTrue(hrreviewpageobject4.getActionPlanPivotText().isEmpty(),
					"Action Plan pivot should not be present");
		}

		// =====================================================
		// 4️⃣ HR USER DETAILS VALIDATION
		// =====================================================

//		softassert.assertEquals(hrreviewpageobject4.getUserName(), datacontainer.get("userName"),
//				"HR User Name is not matching");
//
//		softassert.assertEquals(hrreviewpageobject4.getUserDesignation(), datacontainer.get("userDesignation"),
//				"HR User Designation is not matching");
//
//		softassert.assertEquals(hrreviewpageobject4.getUserManager(), datacontainer.get("userManager"),
//				"HR User Manager is not matching");
//
//		softassert.assertEquals(hrreviewpageobject4.getUserDOJ(), datacontainer.get("userDOJ"),
//				"HR User DOJ is not matching");
//
//		softassert.assertEquals(hrreviewpageobject4.getUserStatus(), datacontainer.get("userStatus"),
//				"HR User Status is not matching");

		// =====================================================
		// 5️⃣ SUMMARY BY EMPLOYEE
		// =====================================================

		if (kramodulesectiondata.get("summaryByEmployee").equalsIgnoreCase("true")) {

			softassert.assertEquals(hrreviewpageobject4.getSummaryByEmployeePivotText(),
					datacontainer.get("summaryEmployee"), "Summary by Employee pivot text is not matching");

			softassert.assertEquals(hrreviewpageobject4.getSummaryByEmployeeTitle(),
					datacontainer.get("summaryEmployee"), "Summary by Employee title is not matching");

		} else {
			softassert.assertTrue(hrreviewpageobject4.getSummaryByEmployeePivotText().isEmpty(),
					"Summary by Employee pivot should not be present");
		}

		// =====================================================
		// 6️⃣ SUMMARY BY APPRAISER
		// =====================================================

		if (kramodulesectiondata.get("summaryByAppraiser").equalsIgnoreCase("true")) {

			softassert.assertEquals(hrreviewpageobject4.getSummaryByAppraiserPivotText(),
					datacontainer.get("summaryAppraiser"), "Summary by Appraiser pivot text is not matching");

			softassert.assertEquals(hrreviewpageobject4.getSummaryByAppraiserTitle(),
					datacontainer.get("summaryAppraiser"), "Summary by Appraiser title is not matching");

		} else {
			softassert.assertTrue(hrreviewpageobject4.getSummaryByAppraiserPivotText().isEmpty(),
					"Summary by Appraiser pivot should not be present");
		}

		// =====================================================
		// 7️⃣ AGREED UPON GOALS
		// =====================================================

		if (kramodulesectiondata.get("agreedUponGoals").equalsIgnoreCase("true")) {

			softassert.assertEquals(hrreviewpageobject4.getAgreedGoalsPivotText(), datacontainer.get("agreedGoals"),
					"Agreed Upon Goals pivot text is not matching");

			softassert.assertEquals(hrreviewpageobject4.getAgreedUponGoalsTitle(), datacontainer.get("agreedGoals"),
					"Agreed Upon Goals title is not matching");

		} else {
			softassert.assertTrue(hrreviewpageobject4.getAgreedGoalsPivotText().isEmpty(),
					"Agreed Upon Goals pivot should not be present");
		}

		softassert.assertAll();
	}

	@Test(groups = "hrHeadAdmin", priority = 25)

	public void modules_Tabs_And_Column_Validation_At_HRReview() throws InterruptedException {

		visitToHRReview();

		Thread.sleep(1000);

		// ==========================
		// KRA TAB & COLUMN VALIDATION
		// ==========================
		if (utils4.displayCheck(hrreviewpageobject4.kraTab)) {

			hrreviewpageobject4.clickKraTab();
			Thread.sleep(2000);

			softassert.assertEquals(hrreviewpageobject4.getKraColumnHeaderText(), datacontainer.get("kra"),
					"KRA Column name is not matching");
		}

		// ==========================
		// GOALS TAB & COLUMN VALIDATION
		// ==========================
		if (utils4.displayCheck(hrreviewpageobject4.goalsTab)) {

			hrreviewpageobject4.clickGoalsTab();
			Thread.sleep(2000);

			softassert.assertEquals(hrreviewpageobject4.getGoalsColumnHeaderText(), datacontainer.get("goals"),
					"Goals Column name is not matching");
		}

		// ==========================
		// COMPETENCY TAB & COLUMN VALIDATION
		// ==========================
		if (utils4.displayCheck(hrreviewpageobject4.competencyTab)) {

			hrreviewpageobject4.clickCompetencyTab();
			Thread.sleep(2000);

			softassert.assertEquals(hrreviewpageobject4.getCompetencyColumnHeaderText(),
					datacontainer.get("competency"), "Competency & Skills Column name is not matching");
		}

		// ==========================
		// MODULE VISIBILITY VALIDATION
		// ==========================

		// KRA Tab Check
		if (kraModule) {
			softassert.assertTrue(utils4.displayCheck(hrreviewpageobject4.kraTab), "KRA tab is not present");
			softassert.assertEquals(hrreviewpageobject4.getKraTabText(), datacontainer.get("kra"),
					"KRA tab name is not matching");
		} else {
			softassert.assertFalse(utils4.displayCheck(hrreviewpageobject4.kraTab), "KRA tab should not be present");
		}

		// Goals Tab Check
		if (goalModule) {
			softassert.assertTrue(utils4.displayCheck(hrreviewpageobject4.goalsTab), "Goals tab is not present");
			softassert.assertEquals(hrreviewpageobject4.getGoalsTabText(), datacontainer.get("goals"),
					"Goals tab name is not matching");
		} else {
			softassert.assertFalse(utils4.displayCheck(hrreviewpageobject4.goalsTab),
					"Goals tab should not be present");
		}

		// Competency Tab Check
		if (competencyModule) {
			softassert.assertTrue(utils4.displayCheck(hrreviewpageobject4.competencyTab),
					"Competency tab is not present");
			softassert.assertEquals(hrreviewpageobject4.getCompetencyTabText(), datacontainer.get("competency"),
					"Competency tab name is not matching");
		} else {
			softassert.assertFalse(utils4.displayCheck(hrreviewpageobject4.competencyTab),
					"Competency tab should not be present");
		}

		softassert.assertAll();
	}

	@Test(groups = "hrHeadAdmin", priority = 26)
	public void verifyHRSummarySection() throws InterruptedException {

		visitToHRReview();
		Thread.sleep(1000);

		hrreviewpageobject4.clickSummaryTab();
		Thread.sleep(2000);

		// Achievements Validation
		if (utils4.displayCheck(hrreviewpageobject4.achievementsValue)) {

			softassert.assertEquals(hrreviewpageobject4.getAchievementsValue(), datacontainer.get("achievement"),
					"Achievement text does not match");
		}

		// Self Reflection Validation
		if (utils4.displayCheck(hrreviewpageobject4.selfReflectionsValue)) {

			softassert.assertEquals(hrreviewpageobject4.getSelfReflectionsValue(), datacontainer.get("selfReflection"),
					"Self Reflection text does not match");
		}

		// Action Plan Validation
		if (utils4.displayCheck(hrreviewpageobject4.actionPlanValue)) {

			softassert.assertEquals(hrreviewpageobject4.getActionPlanValue(), datacontainer.get("actionPlan"),
					"Action Plan text does not match");
		}

		// Summary By Employee Validation
		if (utils4.displayCheck(hrreviewpageobject4.summaryByEmployeeValue)) {

			softassert.assertEquals(hrreviewpageobject4.getSummaryByEmployeeValue(),
					datacontainer.get("summaryByEmployee"), "Summary By Employee text does not match");
		}

		// Summary By Appraiser Validation
		if (utils4.displayCheck(hrreviewpageobject4.summaryByAppraiserValue)) {

			softassert.assertEquals(hrreviewpageobject4.getSummaryByAppraiserValue(),
					datacontainer.get("summaryByAppraiser"), "Summary By Appraiser text does not match");
		}

		softassert.assertAll();
	}

	@Test(groups = "hrHeadAdmin", priority = 27, dependsOnMethods = "appraiser_Review_Submit_And_Ratings_Validation")
	public void hR_Reviews_Submit_Ratings_Validation() throws InterruptedException

	{

		if (isManagerReviewSubmissionReached)

		{

			helper4.visitAppraisalsPage();
			utils4.waitTillShimmerDisappear2();
			Thread.sleep(1000);
			if (utils.isElementDisplayed(hrreviewpageobject4.appraisalCycleDropdownIndicator)) {
				hrreviewpageobject4.clickAppraisalCycleDropdown();

			}

			hrreviewpageobject4.enterAppraisalCycleSearch(appraiserCycleName);
			utils4.waitTillShimmerDisappear2();
			Thread.sleep(1000);
			hrreviewpageobject4.enterNameSearch(ConfigProp.UserName.getKey());
			Thread.sleep(2000);

			String selfReviewStatus = detaillistreader4.getValueForGivenColumnNameAndRow(
					ConfigProp.HRHeadAdminViewDetailPageId.getKey(), 1, "Self Review Status");

			String appraiserReviewStatus = detaillistreader4.getValueForGivenColumnNameAndRow(
					ConfigProp.HRHeadAdminViewDetailPageId.getKey(), 1, "Appraiser's Review Status");

			softassert.assertTrue(selfReviewStatus.equalsIgnoreCase("Completed"),
					"Self Review Status should be Completed");
			softassert.assertTrue(appraiserReviewStatus.equalsIgnoreCase("Completed"),
					"Appraiser Review Status should be Completed");
			utils3.waitTillShimmerDisappear2();

			utils4.clickFirstRowPencilIcon(ConfigProp.HRHeadAdminViewDetailPageId.getKey());
			utils4.waitTillShimmerDisappear2();

			Thread.sleep(1000);

			hrreviewpageobject4.clickSummaryTab();

			hrreviewpageobject4.clickSubmitButton();
			softassert.assertTrue(utils4.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
			softassert.assertFalse(utils4.displayCheck(hrreviewpageobject4.submitButton),
					"Submit button should appear after the HR review Submit");

			softassert.assertFalse(utils4.displayCheck(hrreviewpageobject4.sendBackButton),
					"Send back button should not appear after the HR review Submit");
		}

		else {
			throw new SkipException("Skipping as Manager submission not completed");
		}

	}

	@Test(groups = "manager", priority = 28)
	public void request_Single_Additional_Manager_Review_And_Delete() throws InterruptedException

	{

		if (othersdata.get("additionalReview").equalsIgnoreCase("true"))

		{
			visistToManagerView();

			Assert.assertTrue(utils3.displayCheck(additionalManagerPage3.requestAdditionalReviewer),
					"Request review option is missing on Manager review page");
			additionalManagerPage3.clickrequestAdditionalReviewer();

			// Step 1: Select Name
			additionalManagerPage3.selectName(ConfigProp.AdditionalManagerName.getKey());

			additionalManagerPage3.enterWeightage("50");
			// Step 4: Click Save
			additionalManagerPage3.clickSave();

			softassert.assertTrue(utils3.actionompletedalert(),
					"Successful alert is not dispalyed click on the save button");
			utils3.waitTillAlertDisappear();
			additionalManagerPage3.clickrequestAdditionalReviewer();

			utils3.clickFirstRowDeleteIcon(ConfigProp.AddAdditionalReviewerPageId.getKey());
			utils3.clickConfirmButton();
			softassert.assertTrue(utils3.actionompletedalert(),
					"Successful alert is not dispalyed click on the confirm button");
			utils3.waitTillAlertDisappear();

			softassert.assertAll();

		}

		else {
			throw new SkipException("Skipping this test case additional review is not enabled");
		}

	}

	@Test(groups = "manager", dependsOnMethods = "appraiser_Review_Submit_And_Ratings_Validation", priority = 29)
	public void request_Single_Additional_Manager_Review() throws InterruptedException

	{

		if (othersdata.get("additionalReview").equalsIgnoreCase("true"))

		{

			if (isManagerReviewSubmissionReached) {
				visistToManagerView();

				Assert.assertTrue(utils3.displayCheck(additionalManagerPage3.requestAdditionalReviewer),
						"Request review option is missing on Manager review page");

				additionalManagerPage3.clickrequestAdditionalReviewer();

				if (utils3.detailListCountofFirstPage(ConfigProp.AddAdditionalReviewerPageId.getKey()).size() >= 2) {

					throw new SkipException("Skipping this test since already addtional reviewer already exist");
				}

				// Step 1: Select Name
				additionalManagerPage3.selectName(ConfigProp.AdditionalManagerName.getKey());

				additionalManagerPage3.enterWeightage("50");
				// Step 4: Click Save
				additionalManagerPage3.clickSave();

				softassert.assertTrue(utils3.actionompletedalert(),
						"Successful alert is not dispalyed click on the save button");
				
				isAdditionalManagerReviewSubmissionReached=true;

				visistToManagerView();
				String additionalReviewStatus = detaillistreader3.getValueForGivenColumnNameAndRow(
						ConfigProp.MyTeamDirectReporteeId.getKey(), 1, "Additional Reviews");
				softassert.assertTrue(additionalReviewStatus.equalsIgnoreCase("Not Started"),
						"Initially status should be Not Started for addtional reviewer");

				softassert.assertAll();
			}

			else

			{
				throw new SkipException("Skipping as Manager submission not completed");
			}

		}

		else {
			throw new SkipException("Skipping this test case additional review is not enabled");
		}

	}

	@AfterGroups(value = { "admin", "user", "manager", "hrHeadAdmin" }, alwaysRun = true)
	public void tearDown() {
		if (getDriver() != null)
			getDriver().quit();
		System.out.println("Admin view Driver quited");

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
