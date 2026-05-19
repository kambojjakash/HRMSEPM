package com.cubiclogics.testcases;

import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterGroups;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.AssignTemplatePageObject;
import com.cubiclogics.pageobjects.GlobalTemplatesPageObject;
import com.cubiclogics.pageobjects.HomeMainTabsPageObject;
import com.cubiclogics.pageobjects.KRAModuleSectionPageObject;
import com.cubiclogics.pageobjects.ManagerViewPageObject;
import com.cubiclogics.pageobjects.ModulesPageObject;
import com.cubiclogics.pageobjects.MyTemplatePageObject;
import com.cubiclogics.pageobjects.PraisePageObject;
import com.cubiclogics.pageobjects.ShowTemplatePageObject;
import com.cubiclogics.pageobjects.SideNavPanelPageObject;
import com.cubiclogics.pageobjects.User_SelfReviewPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

import io.github.bonigarcia.wdm.WebDriverManager;

@Listeners(listeners.TestListener.class)
public class ModulesPageTest extends Base {

	public ModulesPageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	private Helper helper;
	private LoginPageTest loginpagetest;
	private Utils utils;
	private DetailListReader detaillistreader;

	private HashMap<String, String> ratingdata;
	private ModulesPageObject modulePage;
	private SideNavPanelPageObject sideNavPanelPage;
	private GlobalTemplatesPageObject globalTemplatesPage;
	private MyTemplatePageObject myTemplatePage;
	private AssignTemplatePageObject assignTemplatePage;
	private HomeMainTabsPageObject homemaintabspage;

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
	private HomeMainTabsPageObject homemaintabspage3;

	@BeforeMethod( groups = "admin",      alwaysRun = true)
	public void setUp(ITestContext context) throws IOException, InterruptedException {

		launchBrowser();
		context.setAttribute("WebDriver", getDriver());
		loginpagetest = new LoginPageTest();

		loginpagetest.loginToApplication(getDriver());
		utils = new Utils(getDriver());
		this.helper = new Helper(getDriver());
		detaillistreader = new DetailListReader(getDriver());
		modulePage = new ModulesPageObject(getDriver());
		sideNavPanelPage = new SideNavPanelPageObject(getDriver());
		globalTemplatesPage = new GlobalTemplatesPageObject(getDriver());
		myTemplatePage = new MyTemplatePageObject(getDriver());
		assignTemplatePage = new AssignTemplatePageObject(getDriver());
		homemaintabspage = new HomeMainTabsPageObject(getDriver());
	}

	@BeforeMethod(groups = "manager")
	public void launchManager(ITestContext context) throws IOException, InterruptedException {
		this.driver3 = createDriver();
		context.setAttribute("WebDriver", driver3);
		helper3 = new Helper(driver3);
		utils3 = new Utils(driver3);
		actions3 = new Actions(driver3);
		detaillistreader3 = new DetailListReader(driver3);
		homemaintabspage3 = new HomeMainTabsPageObject(driver3);
		userselfreviewpageobject3 = new User_SelfReviewPageObject(driver3);

		managerViewPage = new ManagerViewPageObject(driver3);
		loginpagetest3 = new LoginPageTest();
		loginpagetest3.loginToApplication(driver3, ConfigProp.ManagerEmailId.getKey(),
				ConfigProp.ManagerEmailPassword.getKey());

	}

	@BeforeMethod(alwaysRun = true)
	public void setupTest(Method method, ITestResult result) {

		// ✅ Assign correct driver based on group
		if (method.isAnnotationPresent(Test.class)) {

			Test test = method.getAnnotation(Test.class);
			if (Arrays.asList(test.groups()).contains("manager")) {
				result.setAttribute("driver", driver3);
			} else {
				result.setAttribute("driver", getDriver()); // admin/default
			}
		}
	}

	// ======================= ENABLE TEST CASES =======================

	@Test( groups = "admin",             priority = 1)
	public void enable_KRA_Toggle_And_validate_With_Templates_Section() throws InterruptedException {

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);
		if (!modulePage.isKRAToggleOn()) {
			modulePage.toggleKRA();
			modulePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

		helper.visitModulePage();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);

		softassert.assertTrue(modulePage.isKRAToggleOn(), "KRA toggle is not in enabled state");

		helper.visitToTemplates();
		utils.waitTillShimmerDisappear();
		globalTemplatesPage.clickAddTemplate();
		utils.waitTillShimmerDisappear();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);

		softassert.assertTrue(utils.displayCheck(globalTemplatesPage.kraTabButton),
				"KRA tab is not displaying on global template page");
		helper.clickcloseSecondPanel();
		myTemplatePage.clickMyTemplateTab();
		myTemplatePage.clickAddTemplate();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);
		softassert.assertTrue(utils.displayCheck(globalTemplatesPage.kraTabButton),
				"KRA tab is not displaying on my template page");

		helper.clickcloseSecondPanel();

		assignTemplatePage.clickAssignTemplateButton();
		assignTemplatePage.clickAddAssignTemplateButton();
		utils.waitTillShimmerDisappear();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);
		softassert.assertTrue(utils.displayCheck(assignTemplatePage.kraTab),
				"KRA tab is not displaying on assign template page");

		softassert.assertAll();

	}

	@Test(groups = "admin",priority = 2)
	public void enable_Goals_Toggle_And_validate() throws InterruptedException {

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);

		if (!modulePage.isGoalsToggleOn()) {
			modulePage.toggleGoals();
			modulePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);
		softassert.assertTrue(modulePage.isGoalsToggleOn(), "Goals toggle is not in enabled state");

		helper.visitToTemplates();
		utils.waitTillShimmerDisappear();
		globalTemplatesPage.clickAddTemplate();
		utils.waitTillShimmerDisappear();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);

		softassert.assertTrue(utils.displayCheck(globalTemplatesPage.goalsTabButton),
				"Goals tab is not displaying on global template page");

		helper.clickcloseSecondPanel();
		myTemplatePage.clickMyTemplateTab();
		myTemplatePage.clickAddTemplate();
		utils.waitTillShimmerDisappear();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);

		softassert.assertTrue(utils.displayCheck(globalTemplatesPage.goalsTabButton),
				"Goals tab is not displaying on my template page");

		helper.clickcloseSecondPanel();

		assignTemplatePage.clickAssignTemplateButton();
		assignTemplatePage.clickAddAssignTemplateButton();
		utils.waitTillShimmerDisappear();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);

		softassert.assertTrue(utils.displayCheck(assignTemplatePage.goalsTab),
				"Goals tab is not displaying on assign template page");

		softassert.assertAll();
	}

	@Test(groups = "admin",priority = 3)
	public void enable_CompetencySkills_Toggle_And_validate() throws InterruptedException {

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);

		if (!modulePage.isCompetencyToggleOn()) {
			modulePage.toggleCompetencySkills();
			modulePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		softassert.assertTrue(modulePage.isCompetencyToggleOn(), "Competency & Skills toggle is not in enabled state");

		helper.visitToTemplates();
		utils.waitTillShimmerDisappear();
		globalTemplatesPage.clickAddTemplate();
		utils.waitTillShimmerDisappear();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);

		softassert.assertTrue(utils.displayCheck(globalTemplatesPage.competencySkillsTabButton),
				"Competency & Skills tab is not displaying on global template page");

		helper.clickcloseSecondPanel();
		myTemplatePage.clickMyTemplateTab();
		myTemplatePage.clickAddTemplate();
		utils.waitTillShimmerDisappear();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);
		softassert.assertTrue(utils.displayCheck(globalTemplatesPage.competencySkillsTabButton),
				"Competency & Skills tab is not displaying on my template page");

		helper.clickcloseSecondPanel();

		assignTemplatePage.clickAssignTemplateButton();
		assignTemplatePage.clickAddAssignTemplateButton();
		utils.waitTillShimmerDisappear();
		utils.waitForSpinnerToDisappear();

		Thread.sleep(3000);

		softassert.assertTrue(utils.displayCheck(assignTemplatePage.competencyTab),
				"Competency & Skills tab is not displaying on assign template page");

		softassert.assertAll();
	}

	@Test(groups = "admin",priority = 4)
	public void enable_ThreeSixtyFeedback_And_Validate() throws InterruptedException {
		helper.visitModulePage();
		utils.waitTillShimmerDisappear();

		Thread.sleep(2000);

		if (!modulePage.is360FeedbackToggleOn()) {
			modulePage.toggle360Feedback();

			modulePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		softassert.assertTrue(modulePage.is360FeedbackToggleOn(), "Competency & Skills toggle is not in enabled state");

		helper.vistToHome();

		utils.waitTillShimmerDisappear();

		Thread.sleep(5000);
		softassert.assertTrue(utils.displayCheck(homemaintabspage.feedback360Tab),
				"360 Feedback tab is not displaying on Home page");

		softassert.assertAll();
	}

	@Test(groups = "admin",priority = 5)
	public void enable_PIP_And_Validate() throws InterruptedException {

		helper.visitModulePage();
		Thread.sleep(2000);

		if (!modulePage.isPIPToggleOn()) {
			modulePage.togglePIP();
			modulePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		softassert.assertTrue(modulePage.isPIPToggleOn(), "PIP toggle is not in enabled state");

		helper.vistToHome();
		utils.waitTillShimmerDisappear();

		Thread.sleep(5000);
		softassert.assertTrue(utils.displayCheck(homemaintabspage.pipTab), "PIP tab is not displaying on Home page");

		softassert.assertAll();
	}

	@Test(groups = "admin",priority = 6)
	public void enable_Praise_And_Validate() throws InterruptedException {

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);

		if (!modulePage.isPraiseToggleOn()) {
			modulePage.togglePraise();
			modulePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		softassert.assertTrue(modulePage.isPraiseToggleOn(), "Praise toggle is not in enabled state");

		helper.vistToHome();
		utils.waitTillShimmerDisappear();

		Thread.sleep(3000);
		softassert.assertTrue(utils.displayCheck(homemaintabspage.praiseTab),
				"Praise tab is not displaying on Home page");

		softassert.assertAll();
	}

	@Test( groups = "admin",priority = 7)
	public void enable_AdditionalReviews_From_Settings_And_Validate() throws InterruptedException, IOException {

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);

		if (!modulePage.isAdditionalReviewsToggleOn()) {
			modulePage.toggleAdditionalReviews();
			modulePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);
		softassert.assertTrue(modulePage.isAdditionalReviewsToggleOn(),
				"Additional Reviews toggle is not in enabled state");
		
		softassert.assertAll();

	}
	
	
	
	@Test (groups = "manager", dependsOnMethods = "enable_AdditionalReviews_From_Settings_And_Validate",priority = 8)
	public void validate_Enabled_AdditionalReviews_At_Manager() throws InterruptedException
	
	{

		helper3.vistToHome();
		utils3.waitTillShimmerDisappear();

		Thread.sleep(3000);
		softassert.assertTrue(utils3.displayCheck(homemaintabspage3.additionalReviewsTab),
				"Additional Reviews tab is not displaying on Home page");

		softassert.assertAll();
	}
	
	
	

	@Test(groups = "admin",priority = 9)
	public void enable_OneOnOne_And_Validate() throws InterruptedException {

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);

		if (!modulePage.isOneOnOneToggleOn()) {
			modulePage.toggleOneOnOne();
			modulePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);
		softassert.assertTrue(modulePage.isOneOnOneToggleOn(), "One-on-One toggle is not in enabled state");

		helper.vistToHome();
		utils.waitTillShimmerDisappear();

		Thread.sleep(5000);
		softassert.assertTrue(utils.displayCheck(homemaintabspage.oneOnOneTab),
				"1:1 tab is not displaying on Home page");

		softassert.assertAll();
	}

	
	
	
	
	
	
	// ======================= DISABLE TEST CASES =======================

	@Test(groups = "admin",priority = 10)

	public void disable_KRA_Toggle_And_validate_With_Templates_Section() throws InterruptedException {

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);

		if (modulePage.isKRAToggleOn()) {
			modulePage.toggleKRA();
			modulePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		softassert.assertFalse(modulePage.isKRAToggleOn(), "KRA toggle is not disabled");

		helper.visitToTemplates();
		utils.waitTillShimmerDisappear();
		globalTemplatesPage.clickAddTemplate();
		utils.waitTillShimmerDisappear();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);

		softassert.assertFalse(utils.displayCheck(globalTemplatesPage.kraTabButton),
				"KRA tab should not display on global template page");

		helper.clickcloseSecondPanel();
		myTemplatePage.clickMyTemplateTab();
		myTemplatePage.clickAddTemplate();
		utils.waitTillShimmerDisappear();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);
		softassert.assertFalse(utils.displayCheck(globalTemplatesPage.kraTabButton),
				"KRA tab should not display on my template page");

		helper.clickcloseSecondPanel();

		assignTemplatePage.clickAssignTemplateButton();
		assignTemplatePage.clickAddAssignTemplateButton();
		utils.waitTillShimmerDisappear();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);

		softassert.assertFalse(utils.displayCheck(assignTemplatePage.kraTab),
				"KRA tab should not display on assign template page");

		softassert.assertAll();
	}

	@Test(groups = "admin",priority = 11)
	public void disable_Goals_Toggle_And_validate() throws InterruptedException {

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);

		if (modulePage.isGoalsToggleOn()) {
			modulePage.toggleGoals();
			modulePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();

		softassert.assertFalse(modulePage.isGoalsToggleOn(), "Goals toggle is not disabled");

		helper.visitToTemplates();
		utils.waitTillShimmerDisappear();
		globalTemplatesPage.clickAddTemplate();
		utils.waitTillShimmerDisappear();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);

		softassert.assertFalse(utils.displayCheck(globalTemplatesPage.goalsTabButton), "Goals tab should not display");

		helper.clickcloseSecondPanel();
		myTemplatePage.clickMyTemplateTab();
		myTemplatePage.clickAddTemplate();
		utils.waitTillShimmerDisappear();

		softassert.assertFalse(utils.displayCheck(globalTemplatesPage.goalsTabButton), "Goals tab should not display");

		helper.clickcloseSecondPanel();

		assignTemplatePage.clickAssignTemplateButton();
		assignTemplatePage.clickAddAssignTemplateButton();
		utils.waitTillShimmerDisappear();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);

		softassert.assertFalse(utils.displayCheck(assignTemplatePage.goalsTab), "Goals tab should not display");

		softassert.assertAll();
	}

	@Test(groups = "admin",priority = 12)
	public void disable_CompetencySkills_Toggle_And_validate() throws InterruptedException {

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);

		if (modulePage.isCompetencyToggleOn()) {
			modulePage.toggleCompetencySkills();
			modulePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		softassert.assertFalse(modulePage.isCompetencyToggleOn(), "Competency toggle is not disabled");

		helper.visitToTemplates();
		utils.waitTillShimmerDisappear();
		globalTemplatesPage.clickAddTemplate();
		utils.waitTillShimmerDisappear();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);

		softassert.assertFalse(utils.displayCheck(globalTemplatesPage.competencySkillsTabButton),
				"Competency tab should not display");

		helper.clickcloseSecondPanel();
		myTemplatePage.clickMyTemplateTab();
		myTemplatePage.clickAddTemplate();
		utils.waitTillShimmerDisappear();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);

		softassert.assertFalse(utils.displayCheck(globalTemplatesPage.competencySkillsTabButton),
				"Competency tab should not display");

		helper.clickcloseSecondPanel();

		assignTemplatePage.clickAssignTemplateButton();
		assignTemplatePage.clickAddAssignTemplateButton();
		utils.waitTillShimmerDisappear();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);

		softassert.assertFalse(utils.displayCheck(assignTemplatePage.competencyTab),
				"Competency tab should not display");

		softassert.assertAll();
	}

	@Test(groups = "admin",priority = 13)
	public void disable_ThreeSixtyFeedback_And_Validate() throws InterruptedException {

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);

		if (modulePage.is360FeedbackToggleOn()) {
			modulePage.toggle360Feedback();
			modulePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		softassert.assertFalse(modulePage.is360FeedbackToggleOn(), "360 Feedback toggle is not disabled");

		helper.vistToHome();
		utils.waitTillShimmerDisappear();

		Thread.sleep(3000);
		softassert.assertFalse(utils.displayCheck(homemaintabspage.feedback360Tab),
				"360 Feedback tab should not display");

		softassert.assertAll();
	}

	@Test(groups = "admin",priority = 14)
	public void disable_PIP_And_Validate() throws InterruptedException {

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);

		if (modulePage.isPIPToggleOn()) {
			modulePage.togglePIP();
			modulePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		softassert.assertFalse(modulePage.isPIPToggleOn(), "PIP toggle is not disabled");

		helper.vistToHome();
		utils.waitTillShimmerDisappear();

		Thread.sleep(3000);
		softassert.assertFalse(utils.displayCheck(homemaintabspage.pipTab), "PIP tab should not display");

		softassert.assertAll();
	}

	@Test(groups = "admin",priority = 15)
	public void disable_Praise_And_Validate() throws InterruptedException {

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);

		if (modulePage.isPraiseToggleOn()) {
			modulePage.togglePraise();
			modulePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		softassert.assertFalse(modulePage.isPraiseToggleOn(), "Praise toggle is not disabled");

		helper.vistToHome();
		utils.waitTillShimmerDisappear();

		Thread.sleep(3000);
		softassert.assertFalse(utils.displayCheck(homemaintabspage.praiseTab), "Praise tab should not display");

		softassert.assertAll();
	}

	@Test(groups = "admin", priority = 16)
	public void disable_AdditionalReviews_From_Settings_And_Validate() throws InterruptedException, IOException {

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();

		Thread.sleep(2000);

		if (modulePage.isAdditionalReviewsToggleOn()) {
			modulePage.toggleAdditionalReviews();
			modulePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);
		softassert.assertFalse(modulePage.isAdditionalReviewsToggleOn(), "Additional Reviews toggle is not disabled");
		softassert.assertAll();
	}

	
	@Test (groups = "manager", dependsOnMethods = "disable_AdditionalReviews_From_Settings_And_Validate",priority = 18)
	public void validate_Disabled_AdditionalReviews_At_Manager() throws InterruptedException
	
	{
		helper3.vistToHome();
		utils3.waitTillShimmerDisappear();

		Thread.sleep(3000);
		Assert.assertFalse(utils3.displayCheck(homemaintabspage3.additionalReviewsTab),
				"Additional Reviews tab should not display");
		
	}
	
	
	
	
	
	
	@Test(groups = "admin",priority = 17)
	public void disable_OneOnOne_And_Validate() throws InterruptedException {

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);

		if (modulePage.isOneOnOneToggleOn()) {
			modulePage.toggleOneOnOne();
			modulePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

		helper.visitModulePage();
		utils.waitTillShimmerDisappear();
		softassert.assertFalse(modulePage.isOneOnOneToggleOn(), "One-on-One toggle is not disabled");

		helper.vistToHome();
		utils.waitTillShimmerDisappear();

		Thread.sleep(3000);
		softassert.assertFalse(utils.displayCheck(homemaintabspage.oneOnOneTab), "1:1 tab should not display");

		softassert.assertAll();
	}

	@AfterMethod(groups = "manager", alwaysRun = true)
	public void tearDown2() {

		if (driver3 != null) {
			driver3.quit();
			System.out.println("Manager view Driver quited");

		}

	}

	@AfterMethod( groups = "admin",      alwaysRun = true)
	public void tearDown() {

		if (getDriver() != null)
			getDriver().quit();
		System.out.println("Admin view Driver quited");

	}

}