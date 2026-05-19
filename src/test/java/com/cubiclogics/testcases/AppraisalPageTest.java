package com.cubiclogics.testcases;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.SkipException;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.AppraisalCyclePageObject;
import com.cubiclogics.pageobjects.GeneralSettingsPageObject;
import com.cubiclogics.pageobjects.SettingsPageObject;
import com.cubiclogics.pageobjects.SideNavPanelPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;


@Listeners(listeners.TestListener.class)
public class AppraisalPageTest extends Base {

	public AppraisalPageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	private WebDriver driver;

	Helper helper;
	Actions actions;
	Utils utils;
	LoginPageTest loginpagetest;
	GeneralSettingsPageObject generalsettingspageobject;
	AppraisalCyclePageObject appraisalPage;
	SideNavPanelPageObject sidnavpanelpageobject;
	DetailListReader detaillistreader;
	
	SettingsPageObject projectpageobject;
	Map<String, String> appraisalcycledata;

	private String cycleName;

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
		appraisalcycledata = new HashMap<String, String>();
		loginpagetest.loginToApplication(getDriver());
		appraisalcycledata = utils.getJsonData("createAppraisalForm");

	}

	@Test (priority = 1)
	public void fill_AppraisalCycleForm_And_Validate() throws InterruptedException {
		helper.visitToAppraisalCyclePage();

		utils.waitTillShimmerDisappear2();
		appraisalPage.clickAddAppraisalCycleButton();

		cycleName = "Demo-Cycle" + RandomStringUtils.randomAlphabetic(8);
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
		appraisalPage.enterAppraisalCycleName(cycleName);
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
		Assert.assertTrue(utils.actionompletedalert(), "Action completed alert not shown");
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

		appraisalPage.enterColumnSearchText(cycleName);
		Thread.sleep(2000);

		String addedAppriasalCycle = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.AddAppraisalCycleDetailPageId.getKey(), 1, "Name");

		softassert.assertEquals(addedAppriasalCycle, cycleName, "Appraisal Cycle Name is not matching in detail list");

		utils.clickFirstElipseIcon();
		utils.clickEditIcon();

		Thread.sleep(2000);
		softassert.assertEquals(appraisalPage.getAppraisalCycleName(), cycleName,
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

	@Test(dependsOnMethods = "fill_AppraisalCycleForm_And_Validate",priority = 2)
	public void Edit_AppraisalCycleForm_And_Validate() throws InterruptedException {
		String editedcycleName = "Edited" + RandomStringUtils.randomAlphabetic(8);

		appraisalPage.enterAppraisalCycleName(editedcycleName);
		appraisalPage.editEnterSelfReviewDays("15");
		appraisalPage.editEnterAppraiserReviewDays("15");
		appraisalPage.editEnterCollaborationDays("15");
		appraisalPage.editEnterReviewConclusionDays("15");
		appraisalPage.clickUpdateButton();
		softassert.assertTrue(utils.actionompletedalert(), "Action completed alert not shown");
		utils.waitTillAlertDisappear();

		Thread.sleep(2000);

		appraisalPage.enterColumnSearchText(editedcycleName);
		Thread.sleep(2000);

		String editedAppriasalCycle = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.AddAppraisalCycleDetailPageId.getKey(), 1, "Name");

		softassert.assertEquals(editedAppriasalCycle, editedcycleName,
				"Appraisal Cycle Name is not matching in detail list");

		utils.clickFirstElipseIcon();
		utils.clickEditIcon();

		Thread.sleep(2000);
		softassert.assertEquals(appraisalPage.getAppraisalCycleName(), editedcycleName,
				"Appraisal Cycle Name is not matching");

		softassert.assertEquals(appraisalPage.getSelfReviewDays(), "15", "Self Review Days is not matching");
		softassert.assertEquals(appraisalPage.getAppraiserReviewDays(), "15", "Appraiser Review Days is not matching");
		softassert.assertEquals(appraisalPage.getCollaborationDays(), "15", "Collaboration Days is not matching");
		softassert.assertEquals(appraisalPage.getReviewConclusionDays(), "15",
				"Review Conclusion Days is not matching");
		
		softassert.assertAll();

	}

//dependsOnMethods ="fill_AppraisalCycleForm_And_Validate"

	@Test(priority = 3)
	public void delete_AppraisalCyle_And_Validate() throws InterruptedException {
		helper.visitToAppraisalCyclePage();
		utils.waitTillShimmerDisappear2();
	//	Thread.sleep(2000);
		
		
		if (utils.detailListCountofFirstPage(ConfigProp.AddAppraisalCycleDetailPageId.getKey()).size() == 0) {
			throw new SkipException("Skipping this test due no data available");
			
		}
		
		String deleteAppraisalcycle = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.AddAppraisalCycleDetailPageId.getKey(), 1, "Name");
		
		//appraisalPage.enterColumnSearchText(cycleName + Keys.ENTER);

	//	Thread.sleep(2000);

		utils.clickFirstElipseIcon();
		utils.clickDeleteIcon();
		utils.clickConfirmButton2();
		softassert.assertTrue(utils.actionompletedalert(), "Alert  should be display successfully");
		utils.waitTillAlertDisappear();

		//Thread.sleep(3000);
		appraisalPage.enterColumnSearchText(deleteAppraisalcycle);
		Thread.sleep(2000);

		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.AddAppraisalCycleDetailPageId.getKey()),
				"no data available", "Appraisal cylce should be deleted and no data should be available");

		softassert.assertAll();
	}
	
	
	@AfterClass
	public void quitDriver() {
		if (getDriver() != null) {
			getDriver().quit();
		}
	}
	
}