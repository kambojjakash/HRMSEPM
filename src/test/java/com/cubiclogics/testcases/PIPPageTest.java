package com.cubiclogics.testcases;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterGroups;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.GeneralSettingsPageObject;
import com.cubiclogics.pageobjects.GoalsPageObject;
import com.cubiclogics.pageobjects.KRAModuleSectionPageObject;
import com.cubiclogics.pageobjects.ModulesPageObject;
import com.cubiclogics.pageobjects.PDFSettingsPageObject;
import com.cubiclogics.pageobjects.PIPPageObject;
import com.cubiclogics.pageobjects.PraisePageObject;
import com.cubiclogics.pageobjects.UserPageObject;
import com.cubiclogics.pageobjects.User_SelfReviewPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;
import com.github.dockerjava.api.model.Config;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PIPPageTest extends Base{

	public PIPPageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	Helper helper;
	Actions actions;
	Utils utils;
	WebDriver driver;
	LoginPageTest loginpagetest;
	GoalsPageObject goalsPageObject;
	DetailListReader detaillistreader;
	User_SelfReviewPageObject userselfreviewpageobject;
	UserPageObject userpageobject;
	Actions actions2;
	Map<String, String> kramodulesectiondata;
	private Map<String, String> datacontainer = new HashMap<String, String>(); // remove initilization
	Map<String, String> userdata;

	private Map<String, String> moduledata;
	private ModulesPageObject modulePage;
	private PIPPageObject pipPage;

	private WebDriverWait wait2;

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
	private User_SelfReviewPageObject userselfreviewpageobject2;

	
	@BeforeClass
	public void Browser_Launch_And_Login(ITestContext context) throws IOException, InterruptedException {

		launchBrowser();
		this.driver=getDriver();
		context.setAttribute("WebDriver", driver);

		userselfreviewpageobject = new User_SelfReviewPageObject(driver);

		goalsPageObject = new GoalsPageObject(driver);
		utils = new Utils(driver);
		loginpagetest = new LoginPageTest();
		loginpagetest.loginToApplication(driver, ConfigProp.HRHeadAdminEmailId.getKey(),
				ConfigProp.HRHeadAdminEmailPassword.getKey());
		helper = new Helper(driver);
		actions = new Actions(driver);
		softassert = new SoftAssert();
		detaillistreader = new DetailListReader(driver);
		pdfSettings = new PDFSettingsPageObject(driver);
		generalsettingspageobject = new GeneralSettingsPageObject(driver);
		userpageobject = new UserPageObject(driver);
		modulePage = new ModulesPageObject(driver);
		pipPage = new PIPPageObject(driver);

		kRAModuleSectionPage = new KRAModuleSectionPageObject(driver);
		kramodulesectiondata = new HashMap<String, String>();

		helper.visitModulePage();
		Thread.sleep(2000);

		if (!modulePage.isPIPToggleOn()) {
			modulePage.togglePIP();
			modulePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		}

	}

	@Test

	public void submitForm() throws InterruptedException {

		String reason = "Reason" + RandomStringUtils.randomAlphabetic(10);
		;
		String startdate = utils.getCurrentDate();
		String enddate = utils.generateRandomFutureDate(60);
		String activities = "Activity" + RandomStringUtils.randomAlphabetic(10);

		helper.visitPipPage();
		pipPage.clickInProgressTab();
		pipPage.clickAdd();
		pipPage.enterEmployeeName(ConfigProp.UserEmailId.getKey());
		utils.selectUserFromSuggestionDropdown(ConfigProp.UserEmailId.getKey());
		pipPage.enterReason(reason);

		pipPage.clickStartDate();

		utils.selectDate(startdate);

		pipPage.clickEndDate();

		utils.selectDate(enddate);

		pipPage.enterPlannedActivities(activities);

		// pipPage.clickAddTask();

		pipPage.enterDetailsAndAdd(2);

		pipPage.clickSave();

		if (utils.actionNotCompletedAlert())

		{
			throw new SkipException("Skipping this test user already under performance");
		}


		try {

		}

		catch (Exception e)

		{

		}

		softassert.assertEquals(pipPage.getEmployeeName(), "Chris Lynn", "Employee Name doesn't match!");
		softassert.assertEquals(pipPage.getReason(), "Test Plan 1", "Reason doesn't match!");
		softassert.assertEquals(pipPage.getStartDate(), startdate, "Start Date doesn't match!");
		softassert.assertEquals(pipPage.getEndDate(), enddate, "End Date doesn't match!");
		softassert.assertEquals(pipPage.getTaskDescription1(), "Task1", "Task 1 Description doesn't match!");
		softassert.assertEquals(pipPage.getTaskStartDate1(), "02/23/2026", "Task 1 Start Date doesn't match!");
		softassert.assertEquals(pipPage.getTaskDescription2(), "Task2", "Task 2 Description doesn't match!");
		softassert.assertEquals(pipPage.getTaskStartDate2(), "02/26/2026", "Task 2 Start Date doesn't match!");
		softassert.assertEquals(pipPage.getTaskDescription3(), "Task3", "Task 3 Description doesn't match!");
		softassert.assertEquals(pipPage.getTaskStartDate3(), "02/27/2026", "Task 3 Start Date doesn't match!");

	}
	
	
	
	@AfterClass()
	public void tearDown() {
		if (getDriver() != null)
			getDriver().quit();
		System.out.println("Admin view Driver quited");

		if (driver != null) {
			driver.quit();
			System.out.println("User view Driver quited");
		}

	}

}
