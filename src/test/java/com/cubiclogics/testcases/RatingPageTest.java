package com.cubiclogics.testcases;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.AppraisalCyclePageObject;
import com.cubiclogics.pageobjects.RatingsPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

import java.io.IOException;
import java.util.HashMap;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

@Listeners(listeners.TestListener.class)
public class RatingPageTest extends Base {
	public RatingPageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	private WebDriver driver;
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
		context.setAttribute("WebDriver", getDriver());
		loginpagetest.loginToApplication(getDriver());
		utils = new Utils(getDriver());
		helper = new Helper(getDriver());
		detaillistreader = new DetailListReader(getDriver());
		ratingsPage = new RatingsPageObject(getDriver());
		appraisalPage = new AppraisalCyclePageObject(getDriver());
		ratingdata = new HashMap<String, String>();

	}

	@Test(priority = 1)
	public void add_rating_And_Validate_Prepoluting() throws InterruptedException {

		helper.visitRatingsPage();
		ratingsPage.clickAddButton();
		String ratingName = RandomStringUtils.randomAlphabetic(10);

		ratingsPage.enterRatingName(ratingName);

		ratingsPage.selectScaleOption(5);

		ratingsPage.clickSaveButton();

		softassert.assertTrue(utils.actionompletedalert(), "Rating form should be displayed");

		utils.waitTillAlertDisappear();
		Thread.sleep(2000);
		ratingsPage.enterSearchText(ratingName);

		Thread.sleep(2000);
		String addedRating = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.RatingPageId.getKey(), 1,
				"Rating Name");
		Assert.assertEquals(addedRating, ratingName, "Rating record should be present in the list after creation");
		utils.clickFirstRowPencilIcon(ConfigProp.RatingPageId.getKey());

		Thread.sleep(2000);

		softassert.assertEquals(ratingsPage.getRatingName(), ratingName, "Rating name should match after creation");
		softassert.assertEquals(ratingsPage.getSelectedScaleValue(), "5", "Scale value should match after creation");
		helper.visitToAppraisalCyclePage();
		appraisalPage.clickAddAppraisalCycleButton();
		appraisalPage.clickToggleRating();

		appraisalPage.cickRatingDropdown();
		softassert.assertTrue(utils.verifyDropDownListItems(ratingName), "Rating should be present in the dropdown");

		softassert.assertAll();
	}

	@Test(priority = 2)
	public void testEditRatingForm() throws InterruptedException {

		helper.visitRatingsPage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);
		utils.clickFirstRowPencilIcon(ConfigProp.RatingPageId.getKey());

		String originalName = ratingsPage.getRatingName();

		String updatedName = "Edited" + originalName;
		ratingsPage.enterRatingName(updatedName);
		ratingsPage.selectScaleOption(7); // Change scale

		ratingsPage.clickUpdateButton();
		softassert.assertTrue(utils.actionompletedalert(), "Rating should be updated successfully");
		utils.waitTillAlertDisappear();
		ratingsPage.enterSearchText(updatedName);
		Thread.sleep(2000);
		String UpdatedRating = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.RatingPageId.getKey(), 1,
				"Rating Name");
		softassert.assertEquals(UpdatedRating, updatedName, "Rating record should be present in the list after update");

		Thread.sleep(2000);
		ratingsPage.enterSearchText(originalName);
		Thread.sleep(2000);
//		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.RatingPageId.getKey()), "no data available",
//		"Rating should be deleted and no data should be available");
		helper.visitToAppraisalCyclePage();
		appraisalPage.clickAddAppraisalCycleButton();
		Thread.sleep(2000);

		appraisalPage.clickToggleRating();

		appraisalPage.cickRatingDropdown();
		Thread.sleep(500);
		softassert.assertFalse(utils.verifyDropDownListItems(originalName),
				"Original Rating after edition should not be present in the dropdown of add appraisal cycle page");
		softassert.assertTrue(utils.verifyDropDownListItems(updatedName),
				"Edited Rating should be present in the rating dropdown of add appraisal cycle page");

		softassert.assertAll();

	}

	@Test(priority = 3)
	public void delete_Rating_And_Validate() throws InterruptedException {
		helper.visitRatingsPage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);
		String ratingNameToDelete = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.RatingPageId.getKey(),
				1, "Rating Name");
		utils.clickFirstRowDeleteIcon(ConfigProp.RatingPageId.getKey());
		utils.clickConfirmButton();
		softassert.assertTrue(utils.actionompletedalert(), "Rating should be deleted successfully");
		utils.waitTillAlertDisappear();
		ratingsPage.enterSearchText(ratingNameToDelete);
		Thread.sleep(2000);

		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.RatingPageId.getKey()), "no data available",
				"Rating should be deleted and no data should be available");

		helper.visitToAppraisalCyclePage();
		appraisalPage.clickAddAppraisalCycleButton();

		appraisalPage.clickToggleRating();
		Thread.sleep(2000);
		appraisalPage.cickRatingDropdown();
		softassert.assertFalse(utils.verifyDropDownListItems(ratingNameToDelete),
				"Rating should not be present in the dropdown");

		softassert.assertAll();
	}

	@AfterClass
	public void tearDown() {
		if (getDriver() != null)
			getDriver().quit();
	}

}