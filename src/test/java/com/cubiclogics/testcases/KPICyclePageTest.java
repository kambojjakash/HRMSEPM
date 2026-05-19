package com.cubiclogics.testcases;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.AppraisalCyclePageObject;
import com.cubiclogics.pageobjects.KPICyclePageObject;
import com.cubiclogics.pageobjects.RatingsPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.SkipException;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.io.IOException;
import java.util.HashMap;


@Listeners(listeners.TestListener.class)
public class KPICyclePageTest extends Base {
	public KPICyclePageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	private WebDriver driver;
	private KPICyclePageObject kpiCyclePage;

	private RatingsPageObject ratingsPage;
	private Helper helper;
	LoginPageTest loginpagetest;
	Utils utils;
	DetailListReader detaillistreader;
	AppraisalCyclePageObject appraisalPage;
	HashMap<String, String> ratingdata;

	@BeforeClass 
	public void setUp(ITestContext context) throws IOException, InterruptedException {

		launchBrowser();
		
		loginpagetest = new LoginPageTest();

		loginpagetest.loginToApplication(getDriver());
		context.setAttribute("WebDriver", getDriver());
		utils = new Utils(getDriver());
		helper = new Helper(getDriver());
		detaillistreader = new DetailListReader(getDriver());
		ratingsPage = new RatingsPageObject(getDriver());
		appraisalPage = new AppraisalCyclePageObject(getDriver());
		kpiCyclePage = new KPICyclePageObject(getDriver());
		ratingdata = new HashMap<String, String>();

	}

	@Test(priority = 1)
	public void fill_KPICycle_Form_And_validate_Details_Persistance_On_EditPage() throws InterruptedException {
		helper.visitToKPICyclePage();
		kpiCyclePage.clickAddKPICycleButton();

		String cycleStartDate = utils.getCurrentDate();

		int finalizeKPIDays = utils.getRandomNumber(7, 15);
		int addKPIDays = utils.getRandomNumber(7, 15);
		int addManagerKPIDays = utils.getRandomNumber(7, 15);

		String cycleName = RandomStringUtils.randomAlphabetic(10);
		kpiCyclePage.enterKPICycleName(cycleName);
		kpiCyclePage.clickCycleDurationDropdown();
		// Thread.sleep(3000);
		utils.selectDropDownOptionType2("Yearly");
		kpiCyclePage.clickCycleStartDate();
		utils.selectDate2(cycleStartDate);

//        Thread.sleep(2000);
//        utils.selectDate2(cycleEndDate);
		kpiCyclePage.clickReviewStartDate();
		Thread.sleep(2000);
		utils.selectDate2(cycleStartDate);
		kpiCyclePage.enterFinalizeKPIDays(finalizeKPIDays);
		kpiCyclePage.enterAddKPIDays(addKPIDays);
		kpiCyclePage.enterAddManagerKPIDays(addManagerKPIDays);

		String addedGetCycleStartDate = kpiCyclePage.addedGetCycleStartDate();
		String addedGetCycleEndDate = kpiCyclePage.addedGetCycleEndDate();
		String addedGetReviewStartDate = kpiCyclePage.addedGetReviewStartDate();

		kpiCyclePage.clickSave();

		Assert.assertTrue(utils.actionompletedalert(), "Action completed alert not shown");
		Thread.sleep(2000);

//		softassert.assertTrue(utils.isPageDisplayed(ConfigProp.AppraisalCycleUserDetailPageId.getKey()),
//				"Add User or Employee Detail list is not displayed");
		utils.waitTillShimmerDisappear2();
		appraisalPage.clickAddUserMenuButton();
		Thread.sleep(1000);
		appraisalPage.clickAddUserOption();
		utils.waitTillShimmerDisappear2();

		kpiCyclePage.enterEmployeeNameSearch(ConfigProp.UserName.getKey());
		Thread.sleep(2000);

		if (utils.isNoDataAvailableDisplayed(ConfigProp.KPICycleAddUserPageId.getKey()))

		{
			appraisalPage.clickCancelEmployeeButton();
			utils.closePage(2);

		}

		else {

			utils.clickCircleIconGivenRowAndPage(ConfigProp.KPICycleAddUserPageId.getKey(), 1);
			appraisalPage.clickSelectedUsersSaveButton();

			softassert.assertTrue(utils.actionompletedalert(), "Action completed alert not shown");
			utils.waitTillAlertDisappear();
			utils.closePage(2);

		}

		Thread.sleep(3000);

		kpiCyclePage.enterSearchText(cycleName);
		Thread.sleep(2000);

		String addedAppriasalCycle = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.KPICyclePageId.getKey(), 1, "Name");

		softassert.assertEquals(addedAppriasalCycle, cycleName, "Appraisal Cycle Name is not matching in detail list");

		utils.clickFirstElipseIcon();
		utils.clickEditIcon();

		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);

		softassert.assertEquals(kpiCyclePage.getKPICycleName(), cycleName, "Cycle name should match");
//		softassert.assertEquals(kpiCyclePage.getKPICycleDuration(), "Yearly", "KPI cycle duration should match");
//
//		softassert.assertEquals(kpiCyclePage.getCycleStartDateValue(), addedGetCycleStartDate,
//				"Cycle start date should match");
//		softassert.assertEquals(kpiCyclePage.getCycleEndDateValue(), addedGetCycleEndDate,
//				"Cycle end date should match");
//		softassert.assertEquals(kpiCyclePage.getReviewStartDateValue(), addedGetReviewStartDate,
//				"Review start date should match");

//		softassert.assertEquals(kpiCyclePage.getFinalizeKPIDays(), String.valueOf(finalizeKPIDays),
//				"Finalize KPI days should match");
//		softassert.assertEquals(kpiCyclePage.getAddKPIDays(), String.valueOf(addKPIDays), "Add KPI days should match");
//		softassert.assertEquals(kpiCyclePage.getAddManagerKPIDays(), String.valueOf(addManagerKPIDays),
//				"Add Manager KPI days should match");

		softassert.assertAll();

	}

//	@Test(priority = 2, description = "Webelements in Edit page are not same as in add page, need correction")
	public void edit_KPI_Cycle_Form_Validate_Details_Persistance() throws InterruptedException {

		helper.visitToKPICyclePage();

		utils.waitTillShimmerDisappear2();
		
		Thread.sleep(2000);

		if (utils.detailListCountofFirstPage(ConfigProp.KPICyclePageId.getKey()).size() == 0) {
			throw new SkipException("Skipping this test due no data available");

		}

		utils.clickFirstElipseIcon();

		utils.clickEditIcon();

		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);
		String originalName = kpiCyclePage.getKPICycleName();

		String updatedName = RandomStringUtils.randomAlphabetic(10);
		kpiCyclePage.enterKPICycleName(updatedName);

		kpiCyclePage.clickCycleDurationDropdown();
		// Thread.sleep(3000);
		utils.selectDropDownOptionType2("Half Yearly");

		kpiCyclePage.enterFinalizeKPIDays(10);
		kpiCyclePage.enterAddKPIDays(10);
		kpiCyclePage.enterAddManagerKPIDays(10);
		kpiCyclePage.clickSave();

		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");

		utils.waitTillAlertDisappear();

		////////

		kpiCyclePage.enterSearchText(updatedName);
		Thread.sleep(2000);
		String UpdatedRating = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.RatingPageId.getKey(), 1,
				"Rating Name");

		utils.clickFirstElipseIcon();
		utils.clickEditIcon();

		utils.waitForSpinnerToDisappear();
		Thread.sleep(3000);

		softassert.assertEquals(UpdatedRating, updatedName, "Rating record should be present in the list after update");

		softassert.assertEquals(kpiCyclePage.getKPICycleName(), updatedName, "KPI Cycle name is not updated");
		softassert.assertEquals(kpiCyclePage.getKPICycleDuration(), "Half Yearly", "KPI Cycle Duration is not updated");
		softassert.assertEquals(kpiCyclePage.getFinalizeKPIDays(), "10", "No. of Days for Finalize KPI is not updated");
		softassert.assertEquals(kpiCyclePage.getAddKPIDays(), "10", "No. of Days for Add KPI Days is not updated");
		softassert.assertEquals(kpiCyclePage.getAddManagerKPIDays(), "10",
				"No. of Days for Add Manager's KPI is not updated");

		softassert.assertAll();
	}

	@Test(priority = 3)
public void testDeleteKPICycleForm() throws InterruptedException {

		helper.visitToKPICyclePage();

		utils.waitTillShimmerDisappear2();
		Thread.sleep(2000);

		if (utils.detailListCountofFirstPage(ConfigProp.KPICyclePageId.getKey()).size() == 0) {
			throw new SkipException("Skipping this test due no data available");

		}

		String ratingNameToDelete = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.KPICyclePageId.getKey(), 1, "Name");
		utils.clickFirstElipseIcon();
		utils.clickDeleteIcon();
		utils.clickConfirmButton();
		softassert.assertTrue(utils.actionompletedalert(), "KPI cycle should be deleted successfully");
		utils.waitTillAlertDisappear();
		kpiCyclePage.enterSearchText(ratingNameToDelete);
		Thread.sleep(2000);

		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.KPICyclePageId.getKey()), "no data available",
				"Rating should be deleted and no data should be available");

	}

	@AfterClass
	public void tearDown() {
		if (getDriver() != null)
			getDriver().quit();
	}
}