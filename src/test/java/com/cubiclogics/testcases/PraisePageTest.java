package com.cubiclogics.testcases;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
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
import com.cubiclogics.pageobjects.GeneralSettingsPageObject;
import com.cubiclogics.pageobjects.ModulesPageObject;
import com.cubiclogics.pageobjects.PraisePageObject;
import com.cubiclogics.pageobjects.UserPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;
import com.pageobjects.FeedbackPageObject;

import io.github.bonigarcia.wdm.WebDriverManager;

@Listeners(listeners.TestListener.class)
public class PraisePageTest extends Base {

	public PraisePageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	private Helper helper;
	LoginPageTest loginpagetest;
	Utils utils;
	DetailListReader detaillistreader;

	HashMap<String, String> ratingdata;
	PraisePageObject praisePage;
	private ModulesPageObject modulePage;
	private GeneralSettingsPageObject generalsettingspageobject;

	private Helper helper2;
	private LoginPageTest loginpagetest2;
	private Utils utils2;
	private DetailListReader detaillistreader2;
	private PraisePageObject praisePage2;
	private WebDriver driver2;
	String praiseComment;
	private String firstBadgeName;

	@BeforeGroups("admin")
	public void setUp() throws IOException, InterruptedException {
		softassert = new SoftAssert();
		launchBrowser();
		loginpagetest = new LoginPageTest();

		loginpagetest.loginToApplication(getDriver());
		utils = new Utils(getDriver());
		helper = new Helper(getDriver());
		detaillistreader = new DetailListReader(getDriver());
		praisePage = new PraisePageObject(getDriver());
		modulePage = new ModulesPageObject(getDriver());
		generalsettingspageobject = new GeneralSettingsPageObject(getDriver());


	}

	@BeforeMethod(alwaysRun = true)
	public void setupTest(Method method, ITestResult result) {

		// ✅ Assign correct driver based on group
		if (method.isAnnotationPresent(Test.class)) {

			Test test = method.getAnnotation(Test.class);

			if (Arrays.asList(test.groups()).contains("user")) {
				result.setAttribute("driver", driver2);
			} else {
				result.setAttribute("driver", getDriver()); // admin/default
			}
		}
	}

	@BeforeGroups("user")
	public void loginUser() throws IOException, InterruptedException {

		this.driver2 = createDriver();
		loginpagetest2 = new LoginPageTest();
		utils2 = new Utils(driver2);
		helper2 = new Helper(driver2);
		detaillistreader2 = new DetailListReader(driver2);
		praisePage2 = new PraisePageObject(driver2);
		loginpagetest2.loginToApplication(driver2, ConfigProp.UserEmailId.getKey(), ConfigProp.UserPassword.getKey());

	}

	@Test(groups = "admin", priority = 1)
	public void fill_And_Submit_PraiseForm() throws InterruptedException, IOException {
		helper.visitModulePage();
		utils.waitTillShimmerDisappear2();
		Thread.sleep(2000);

		if (!modulePage.isPIPToggleOn()) {
			modulePage.togglePIP();
			modulePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

		
		
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickDateformatDropdown();
//		utils.selectDropDownOptionType2("MM/DD/YYYY");
//
//		generalsettingspageobject.clickSaveDateFormat();
//		
		
		
		
		
		
		
		
		helper.visitPraisePage();
		
		praisePage.clickAddPraiseButton();

		praiseComment = RandomStringUtils.randomAlphabetic(10) + "Great job on delivering the feature on time!";

		;
		firstBadgeName = praisePage.getFirstBadgeName();
		String useremail = ConfigProp.UserEmailId.getKey();
		praisePage.enterPraiseToUser(useremail);
		utils.selectUserFromSuggestionDropdown(useremail);
		praisePage.clickCourageousBadge();
		praisePage.enterPraiseComments(praiseComment);
		
		praisePage.selectFirstBackground();
		praisePage.clickSubmitPraise();

		Assert.assertTrue(utils.actionompletedalert(), "Praise should be submitted successfully");

		utils.waitTillAlertDisappear();
		praisePage.clickPraiseGivenTab();
		praisePage.enterRemarksSearch(praiseComment);
		Thread.sleep(3000);

		String getcomment = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.PraiseGivenId.getKey(), 1,
				"Remarks");
		String getBadgeName = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.PraiseGivenId.getKey(), 1,
				"Badges");
		String getGivenDate = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.PraiseGivenId.getKey(), 1,
				"Given Date");
		String getPraiseTo = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.PraiseGivenId.getKey(), 1,
				"Praise To");

		softassert.assertEquals(getcomment, praiseComment, "Given Praise is not appeared in praise given detail list");
		softassert.assertEquals(getBadgeName, firstBadgeName,
				"Given badge is not matching in praise given detail list");
		softassert.assertEquals(getGivenDate, utils.getCurrentDate(),
				"Given date is not matching in praise given detail list");

		
		
		softassert.assertAll();

	}

	@Test(priority = 2, groups = "user",dependsOnMethods = "fill_And_Submit_PraiseForm")

	public void validate_Given_Praise_At_User() throws InterruptedException, IOException {

		helper2.visitPraisePage();
		praisePage2.clickPraiseReceivedTab();
		utils2.waitForSpinnerToDisappear();
		Thread.sleep(4000);
		Map<String, String> cardDetails = new HashMap<>();
		cardDetails = praisePage2.findCard(praiseComment);
		;
		System.out.println(cardDetails);
		softassert.assertEquals(cardDetails.get("badge"), firstBadgeName,
				"Badge name is not matching on the praise recieved card");
		softassert.assertEquals(cardDetails.get("SenderName"), ConfigProp.AdminName.getKey(),
				"Praise Sender's name is not matching on the praise recieved card");
//		softassert.assertEquals(cardDetails.get("SenderRole"), ConfigProp.AdminTitle.getKey(),
//				"Praise sender's title is not matching on the praise recieved card");

		softassert.assertEquals(cardDetails.get("ReceiverName"), ConfigProp.UserName.getKey(),
				"Praise Reciever's name is not matching on the praise recieved card");
		System.out.println(cardDetails.get("ReceiverName")+" "+ConfigProp.UserName.getKey());
		softassert.assertEquals(cardDetails.get("ReceiverRole"), ConfigProp.UserTitle.getKey(),
				"Praise Reciever's title is not matching on the praise recieved card");
		softassert.assertAll();

	}

	@AfterGroups({ "admin", "user" })
	public void tearDown() {
		if (getDriver() != null)
			getDriver().quit();
		System.out.println("Admin view Driver quited");

		if (driver2 != null) {
			driver2.quit();
			System.out.println("User view Driver quited");
		}

	}
}
