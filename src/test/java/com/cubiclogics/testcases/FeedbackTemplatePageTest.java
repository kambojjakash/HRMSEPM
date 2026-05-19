package com.cubiclogics.testcases;

import java.io.IOException;
import java.util.HashMap;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.AppraisalCyclePageObject;
import com.cubiclogics.pageobjects.FeedbackTemplatePageObject;
import com.cubiclogics.pageobjects.ModulesPageObject;
import com.cubiclogics.pageobjects.RatingsPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;
import com.pageobjects.FeedbackPageObject;

@Listeners(listeners.TestListener.class)
public class FeedbackTemplatePageTest extends Base {

	public FeedbackTemplatePageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	private WebDriver driver;
	private FeedbackTemplatePageObject feedbackTemplatePage;
	private Helper helper;
	LoginPageTest loginpagetest;
	Utils utils;
	DetailListReader detaillistreader;
	AppraisalCyclePageObject appraisalPage;
	HashMap<String, String> ratingdata;
	ModulesPageObject modulePage;
	private FeedbackPageObject feedbackPage;

	@BeforeClass
	public void setUp() throws IOException, InterruptedException {

		launchBrowser();
		loginpagetest = new LoginPageTest();

		loginpagetest.loginToApplication(getDriver());
		utils = new Utils(getDriver());
		helper = new Helper(getDriver());
		detaillistreader = new DetailListReader(getDriver());
		feedbackTemplatePage = new FeedbackTemplatePageObject(getDriver());
		appraisalPage = new AppraisalCyclePageObject(getDriver());
		modulePage = new ModulesPageObject(getDriver());
		feedbackPage = new FeedbackPageObject(getDriver());
		ratingdata = new HashMap<String, String>();

		helper.visitModulePage();

		Thread.sleep(2000);

		if (!modulePage.is360FeedbackToggleOn()) {
			modulePage.toggle360Feedback();

			modulePage.clickSave();

			Assert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

	}

	public void visitToMyTeamFeedbackTemplateAndClickTemplateDropDown() {
		helper.visitFeedbackPage();
		feedbackPage.clickFeedbackRequestTab();
		feedbackPage.clickFeedbackDropDownButton();
		feedbackPage.clickMyTeam();
		feedbackPage.clickTemplateDropdownForMyTeam();
	}

	public void visitToSelfFeedbackPageAndClickTemplateDropDown() {
		helper.visitFeedbackPage();

		feedbackPage.clickFeedbackRequestTab();

		feedbackPage.clickFeedbackDropDownButton();
		feedbackPage.clickSelf();
		feedbackPage.clickSelfFeedbackTemplateDropdown();
	}

	@Test
	public void add_Feedback_Template_With_Category_And_Questions() throws InterruptedException {

		helper.visitFeedbackTemplatePage();

		utils.waitTillShimmerDisappear2();

		feedbackTemplatePage.clickAddTemplateButton();

		// ===============================
		// FORM 1 – BASIC TEMPLATE DETAILS
		// ===============================
//		softassert.assertTrue(feedbackTemplatePage.isFeedbackTemplatePanelDisplayed(),
//				"Feedback Template panel should open");

		String templateName = "Auto_Template_" + RandomStringUtils.randomAlphabetic(10);

		feedbackTemplatePage.enterTemplateName(templateName);
//		feedbackTemplatePage.selectCloneTemplate("Default Template");
//		feedbackTemplatePage.selectAssignTemplateTo("Department");
		feedbackTemplatePage.setAsDefaultTemplate(true);
		Thread.sleep(2000);
		if (utils.displayCheck(utils.confirmButtonWebElement)) {
			utils.clickConfirmButton2();
		}

		feedbackTemplatePage.clickAddQuestionButton();

		Thread.sleep(2000);

		feedbackTemplatePage.addFourCategoryQuestionCombinations();

		Thread.sleep(2000);
		feedbackTemplatePage.clickSaveButton();

		softassert.assertTrue(utils.actionompletedalert(), "Feedback template should be saved successfully");

		utils.waitTillAlertDisappear();

		feedbackTemplatePage.clickSaveTemplate();

		softassert.assertTrue(utils.actionompletedalert(), "Feedback template should be saved successfully");

		utils.waitTillAlertDisappear();

		feedbackTemplatePage.enterTemplateSearchText(templateName);
		Thread.sleep(2000);
		String addedTemplateName = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.FeedbackTemplatePageId.getKey(), 1, "Name");

		softassert.assertEquals(addedTemplateName, templateName, "Feedback template should be listed after creation");

		utils.clickFirstElipseIcon();
		utils.clickEditIcon();
		Thread.sleep(3000);

		softassert.assertEquals(feedbackTemplatePage.getTemplateName(), templateName,
				"Feedback template should be listed after creation");

		softassert.assertTrue(feedbackTemplatePage.isDefaultTemplateSelected(),
				"Default template check box is not selected");
		;

		visitToMyTeamFeedbackTemplateAndClickTemplateDropDown();

		softassert.assertTrue(utils.verifyDropDownListItems(templateName),
				"Created Feedback template is not exist in template dropdown for My Team Feeback page");
		
		visitToSelfFeedbackPageAndClickTemplateDropDown();
		softassert.assertTrue(utils.verifyDropDownListItems(templateName),
				"Created Feedback template is not exist in template dropdown for Self Feeback page");

		softassert.assertAll();
	}

	@Test(priority = 2)
	public void edit_Feedback_Template_With_Category_And_Questions() throws InterruptedException {

		helper.visitFeedbackTemplatePage();
		utils.waitTillShimmerDisappear();

		Thread.sleep(2000);
		if (utils.detailListCountofFirstPage(ConfigProp.FeedbackTemplatePageId.getKey()).size() <= 0) {
			throw new SkipException("Skipping this test case");
		}

		utils.clickFirstElipseIcon();
		utils.clickEditIcon();
		Thread.sleep(3000);

		String updatedTemplateName = "Edited_" + RandomStringUtils.randomAlphabetic(10);

		// ===============================
		// FORM 1 – UPDATE TEMPLATE DETAILS
		// ===============================
		feedbackTemplatePage.enterTemplateName(updatedTemplateName);

		feedbackTemplatePage.clickUpdateTemplate();

		softassert.assertTrue(utils.actionompletedalert(), "Feedback Template should be updated successfully");

		utils.waitTillShimmerDisappear();

		feedbackTemplatePage.enterTemplateSearchText(updatedTemplateName);
		Thread.sleep(2000);
		String addedTemplateName = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.FeedbackTemplatePageId.getKey(), 1, "Name");

		softassert.assertEquals(addedTemplateName, updatedTemplateName,
				"Feedback template should be listed after creation");

		utils.clickFirstElipseIcon();
		utils.clickEditIcon();
		Thread.sleep(3000);

		softassert.assertEquals(feedbackTemplatePage.getTemplateName(), updatedTemplateName,
				"Feedback template should be listed after creation");

//		softassert.assertTrue(feedbackTemplatePage.isDefaultTemplateSelected(),"Default template check box is not selected");

		visitToMyTeamFeedbackTemplateAndClickTemplateDropDown();

		softassert.assertTrue(utils.verifyDropDownListItems(updatedTemplateName),
				"Edited Feedback template is not exist in template dropdown for My Team Feeback page");
		
		visitToSelfFeedbackPageAndClickTemplateDropDown();
		softassert.assertTrue(utils.verifyDropDownListItems(updatedTemplateName),
				"Edited Feedback template is not exist in template dropdown for Self Feeback page");

		softassert.assertAll();

	}

	@Test(priority = 3)
	public void delete_Feedback_Template_And_Validate() throws InterruptedException {

		helper.visitFeedbackTemplatePage();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);
		if (utils.detailListCountofFirstPage(ConfigProp.FeedbackTemplatePageId.getKey()).size() <= 0) {
			throw new SkipException("Skipping this test case");
		}

		// Get first template name
		String deleteTemplateName = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.FeedbackTemplatePageId.getKey(), 1, "Name");

		// ===============================
		// DELETE TEMPLATE
		// ===============================
		utils.clickFirstElipseIcon();
		utils.clickDeleteIcon();
		utils.clickConfirmButton2();

		softassert.assertTrue(utils.actionompletedalert(), "Feedback Template should be deleted successfully");

		utils.waitTillAlertDisappear();

		// ===============================
		// VALIDATE DELETION
		// ===============================
		feedbackTemplatePage.enterTemplateSearchText(deleteTemplateName);
		Thread.sleep(2000);

		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.FeedbackTemplatePageId.getKey()),
				"no data available", "Deleted feedback template should not be listed");

		visitToMyTeamFeedbackTemplateAndClickTemplateDropDown();

		softassert.assertFalse(utils.verifyDropDownListItems(deleteTemplateName),
				"Deleted Feedback template is exist in template dropdown for My Team Feeback page");
		
		visitToSelfFeedbackPageAndClickTemplateDropDown();
		softassert.assertFalse(utils.verifyDropDownListItems(deleteTemplateName),
				"Deleted Feedback template is not exist in template dropdown for Self Feeback page");

		softassert.assertAll();
	}

	@AfterClass
	public void tearDown() {
		if (getDriver() != null)
			getDriver().quit();
	}

}
