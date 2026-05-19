package com.cubiclogics.testcases;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.properties.ConfigProp;
import com.pageobjects.ThreeSixtyFeedbackPageObject;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import java.io.IOException;
import java.util.HashMap;

@Listeners(listeners.TestListener.class)
public class ThreeSixtyRatingPageTest extends Base {
	private WebDriver driver;
	private ThreeSixtyFeedbackPageObject threeSixtyPage;
	private Helper helper;
	private LoginPageTest loginpagetest;
	private Utils utils;
	private DetailListReader detaillistreader;

	public ThreeSixtyRatingPageTest() throws IOException {
		super();
	}

	@BeforeClass
	public void setUp( ITestContext context) throws IOException, InterruptedException {
		launchBrowser();
		context.setAttribute("WebDriver", getDriver());

		utils = new Utils(getDriver());
		helper = new Helper(getDriver());
		detaillistreader = new DetailListReader(getDriver());
		threeSixtyPage = new ThreeSixtyFeedbackPageObject(getDriver());
		loginpagetest = new LoginPageTest();
		loginpagetest.loginToApplication(getDriver());
		
	}

	@Test(priority = 1)
	public void add_ThreeSixtyRating_And_Validate_Prepopulating() throws InterruptedException {
		helper.visit360RatingPage();
		threeSixtyPage.clickAddButton();
		String feedbackName = RandomStringUtils.randomAlphabetic(10);
		threeSixtyPage.setFeedbackName(feedbackName);
		threeSixtyPage.selectScaleOption(5);
		threeSixtyPage.setFeedbackPeriod("7");
		threeSixtyPage.setFeedbackReminders("3");
		threeSixtyPage.clickLastDayFeedbackReminderToggle();
//		threeSixtyPage.clickSelectDefaultRatingToggle();
		threeSixtyPage.clickSaveButton();
		softassert.assertTrue(utils.actionompletedalert(), "Alert should be displayed");
		Thread.sleep(5000);
		threeSixtyPage.enterSearchText(feedbackName);
		Thread.sleep(2000);
		String addedFeedback = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.ThreeSixtyRatingPageId.getKey(), 1, "Feedback Name");
		System.out.println(addedFeedback + "__Printed Name");
		softassert.assertEquals(addedFeedback, feedbackName,
				"Feedback record should be present in the list after creation");
		utils.clickFirstElipseIcon();
		utils.clickEditIcon();
		Thread.sleep(2000);
		softassert.assertEquals(threeSixtyPage.getFeedbackName(), feedbackName,
				"Feedback name should match after creation");
		softassert.assertEquals(threeSixtyPage.getSelectedScale(), 5, "Scale value should match after creation");
		softassert.assertEquals(threeSixtyPage.getFeedbackPeriod(), "7", "Feedback Period should match after creation");
		softassert.assertEquals(threeSixtyPage.getFeedbackReminders(), "3",
				"Feedback Reminders should match after creation");
		softassert.assertTrue(threeSixtyPage.isLastDayFeedbackReminderEnabled(),
				"Last Day Feedback Reminder toggle should be enabled");
//		softassert.assertTrue(threeSixtyPage.isSelectDefaultRatingEnabled(),
//				"Select Default Rating toggle should be enabled");
		softassert.assertAll();
	}

	@Test(priority = 2)
	public void testEditThreeSixtyRatingForm() throws InterruptedException {
		helper.visit360RatingPage();
		utils.waitTillShimmerDisappear2();
		
		Thread.sleep(2000);
		utils.clickFirstElipseIcon();
		utils.clickEditIcon();
		Thread.sleep(3000);
		String originalName = threeSixtyPage.getFeedbackName();
		String updatedName = "Edited" + originalName;

		threeSixtyPage.setFeedbackName(updatedName);
		threeSixtyPage.selectScaleOption(10);
		threeSixtyPage.setFeedbackPeriod("5");
		threeSixtyPage.setFeedbackReminders("2");
		
		threeSixtyPage.clickSelectDefaultRatingToggle();
		threeSixtyPage.clickUpdateButton();
		softassert.assertTrue(utils.actionompletedalert(), "Feedback 360 form should be displayed");
		utils.waitTillAlertDisappear();
		utils.waitTillShimmerDisappear();
		threeSixtyPage.enterSearchText(updatedName);
		Thread.sleep(2000);

		utils.clickFirstElipseIcon();
		utils.clickEditIcon();
		Thread.sleep(2000);
		softassert.assertEquals(threeSixtyPage.getFeedbackName(), updatedName,
				"Updated Feedback name should match after Updation");
		softassert.assertEquals(threeSixtyPage.getSelectedScale(), 10, "Scale value should match after creation");
		softassert.assertEquals(threeSixtyPage.getFeedbackPeriod(), "5", "Feedback Period should match after creation");
		softassert.assertEquals(threeSixtyPage.getFeedbackReminders(), "2",
				"Feedback Reminders should match after creation");
//		softassert.assertTrue(threeSixtyPage.isLastDayFeedbackReminderEnabled(),
//				"Last Day Feedback Reminder toggle should be enabled");
		softassert.assertTrue(threeSixtyPage.isSelectDefaultRatingEnabled(),
				"Select Default Rating toggle should be enabled");
		softassert.assertAll();
	}
	
	

	@Test(priority = 3)
	public void delete_ThreeSixtyRating_And_Validate() throws InterruptedException {
		helper.visit360RatingPage();
		utils.waitTillShimmerDisappear2();
		// Thread.sleep(3000);
		String deleteFeedback = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.ThreeSixtyRatingPageId.getKey(), 1, "Feedback Name");
		utils.clickFirstElipseIcon();
		utils.clickDeleteIcon();
		utils.clickConfirmButton2();
		softassert.assertTrue(utils.actionompletedalert(), "Feedback should be deleted successfully");
		utils.waitTillAlertDisappear();
		threeSixtyPage.enterSearchText(deleteFeedback);
		Thread.sleep(2000);
		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.ThreeSixtyRatingPageId.getKey()),
				"no data available", "Feedback should be deleted and no data should be available");
		softassert.assertAll();
	}

	@AfterClass
	public void tearDown() {
		if (getDriver() != null)
			getDriver().quit();
	}
	
}