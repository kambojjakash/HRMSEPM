package com.cubiclogics.testcases;

import java.io.IOException;

import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.CompetencySkillsPageObject;
import com.cubiclogics.pageobjects.KRAModuleSectionPageObject;
import com.cubiclogics.pageobjects.ModulesPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.AddBulkCompetencySkillsExcelWriter;
import com.cubiclogics.utility.AddBulkGoalsExcelWriter;
import com.cubiclogics.utility.BulkKRAExcelWriter;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

@Listeners(listeners.TestListener.class)
public class CompetencySkillsPageTest extends Base {

	Helper helper;
	Actions actions;
	Utils utils;
	LoginPageTest loginpagetest;
	CompetencySkillsPageObject competencyPageObject; // Changed from goalsPageObject to competencyPageObject
	DetailListReader detaillistreader;
	ModulesPageObject modulepage;
	String Competencyskillname;
	AddBulkCompetencySkillsExcelWriter excelwriter;
	KRAModuleSectionPageObject kRAModuleSectionPage;

	public CompetencySkillsPageTest() throws IOException {
		super();
	}

	@BeforeClass
	public void Browser_Launch_And_Login(ITestContext context) throws IOException, InterruptedException {
		launchBrowser();
		context.setAttribute("WebDriver", getDriver());

		competencyPageObject = new CompetencySkillsPageObject(getDriver()); // Changed from goalsPageObject to
																			// competencyPageObject
		utils = new Utils(getDriver());
		loginpagetest = new LoginPageTest();
		helper = new Helper(getDriver());
		actions = new Actions(getDriver());
		kRAModuleSectionPage = new KRAModuleSectionPageObject(getDriver());
		detaillistreader = new DetailListReader(getDriver());

		loginpagetest.loginToApplication(getDriver());

		excelwriter = new AddBulkCompetencySkillsExcelWriter();
		modulepage = new ModulesPageObject(getDriver());

		helper.visitModulePage2();
		Thread.sleep(3000);
		Competencyskillname = modulepage.getCompetencySkillsName();
	}

	// =====================================================
	// ADD GOAL
	// =====================================================

	@Test(priority = 1, description = "Add Competency Skill and validate", dataProvider = "weightTargetCategoryData")
	public void add_Edit_CompetencySkill_And_Validate(boolean weight, boolean target, boolean category)
			throws InterruptedException {

		helper.visitTOKRAModuleSetting();
		Thread.sleep(3000);

		// =========================
		// TOGGLE SETTINGS
		// =========================
		if (category) {
			if (!kRAModuleSectionPage.isCategoryEnabled()) {
				kRAModuleSectionPage.toggleCategory();
			}
		} else {
			if (kRAModuleSectionPage.isCategoryEnabled()) {
				kRAModuleSectionPage.toggleCategory();
			}
		}

		if (weight) {
			if (!kRAModuleSectionPage.isWeightageEnabled()) {
				kRAModuleSectionPage.toggleWeightage();
			}
		} else {
			if (kRAModuleSectionPage.isWeightageEnabled()) {
				kRAModuleSectionPage.toggleWeightage();
			}
		}

		if (target) {
			if (!kRAModuleSectionPage.isTargetEnabled()) {
				kRAModuleSectionPage.toggleTarget();
			}
		} else {
			if (kRAModuleSectionPage.isTargetEnabled()) {
				kRAModuleSectionPage.toggleTarget();
			}
		}

		kRAModuleSectionPage.clickSaveIcon();
		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		utils.waitTillAlertDisappear();

		// =========================
		// ADD COMPETENCY SKILL
		// =========================
		helper.visitToCompetencyAndSkills();

		competencyPageObject.clickAddSkillDropdown();
		competencyPageObject.clickAddSkills();
		Thread.sleep(2000);

		String competencyName = "Competency Skills " + System.currentTimeMillis();
		String targetValue = String.valueOf(utils.getRandomNumber(10, 50));
		String weightage = String.valueOf(utils.getRandomNumber(5, 10));

		String selectedCategory = null;

		competencyPageObject.enterCompetencySkills(competencyName);

		if (category) {
			Assert.assertTrue(utils.displayCheck(competencyPageObject.categoryDropdown),
					"Category dropdown is not showing");

			competencyPageObject.clickCategoryDropdown();
			selectedCategory = utils.getDropDownOptionByIndex(1);
			utils.selectDropDownOptionByIndex(1);
		} else {
			Assert.assertFalse(utils.displayCheck(competencyPageObject.categoryDropdown),
					"Category dropdown is showing");
		}

		if (target) {
			Assert.assertTrue(utils.displayCheck(competencyPageObject.targetInput), "Target field is not showing");
			competencyPageObject.enterTarget(targetValue);
		} else {
			Assert.assertFalse(utils.displayCheck(competencyPageObject.targetInput), "Target field is showing");
		}

		if (weight) {
			Assert.assertTrue(utils.displayCheck(competencyPageObject.weightageInput),
					"Weightage field is not showing");
			competencyPageObject.enterWeightage(weightage);
		} else {
			Assert.assertFalse(utils.displayCheck(competencyPageObject.weightageInput), "Weightage field is showing");
		}

		competencyPageObject.selectFrequency("Daily");

		utils.uploadBulkFile(ConfigProp.SampleExcelFile.getKey());

		competencyPageObject.clickSave();

		softassert.assertTrue(utils.actionompletedalert(), "Save alert not displayed");
		utils.waitTillAlertDisappear();

		// =========================
		// VALIDATE AFTER SAVE
		// =========================
		competencyPageObject.enterSearchText(competencyName);
		Thread.sleep(2000);

		utils.clickFirstElipseIcon();
		utils.clickEditIcon();
		Thread.sleep(2000);

		softassert.assertEquals(competencyPageObject.getCompetencySkillsValue(), competencyName,
				"Competency name mismatch");

		if (category) {
			softassert.assertEquals(competencyPageObject.getcategoryDropDownValue(), selectedCategory,
					"Category mismatch");
		}

		if (target) {
			softassert.assertEquals(competencyPageObject.getTargetValue(), targetValue, "Target mismatch");
		}

		if (weight) {
			softassert.assertEquals(competencyPageObject.getWeightageValue(), weightage, "Weightage mismatch");
		}

		softassert.assertEquals(competencyPageObject.getFrequency(), "Daily", "Frequency mismatch");

		// =========================
		// EDIT FLOW
		// =========================
		String editName = "Competency Skills " + System.currentTimeMillis();
		String editTarget = String.valueOf(utils.getRandomNumber(10, 50));
		String editWeight = String.valueOf(utils.getRandomNumber(5, 10));

		competencyPageObject.enterCompetencySkills(editName);

		String editselectedCategory = null;

		if (category) {

			competencyPageObject.clearCategoryDropDown();
			competencyPageObject.clickCategoryDropdown();
			editselectedCategory = utils.getDropDownOptionByIndex(2);
			utils.selectDropDownOptionByIndex(2);
		}

		if (target) {
			competencyPageObject.enterTarget(editTarget);
		}

		if (weight) {
			competencyPageObject.enterWeightage(editWeight);
		}

		competencyPageObject.selectFrequency("Weekly");

		competencyPageObject.clickUpdateButton();

		softassert.assertTrue(utils.actionompletedalert(), "Update alert not displayed");
		utils.waitTillAlertDisappear();

		// =========================
		// VALIDATE AFTER EDIT
		// =========================
		competencyPageObject.enterSearchText(editName);
		Thread.sleep(2000);

		utils.clickFirstElipseIcon();
		utils.clickEditIcon();
		Thread.sleep(2000);

		softassert.assertEquals(competencyPageObject.getCompetencySkillsValue(), editName, "Edited name mismatch");

		if (category) {
			softassert.assertEquals(competencyPageObject.getcategoryDropDownValue(), editselectedCategory,
					"Edited Category mismatch");
		}

		if (target) {
			softassert.assertEquals(competencyPageObject.getTargetValue(), editTarget, "Edited target mismatch");
		}

		if (weight) {
			softassert.assertEquals(competencyPageObject.getWeightageValue(), editWeight, "Edited weight mismatch");
		}

		softassert.assertEquals(competencyPageObject.getFrequency(), "Weekly", "Edited Frequency mismatch");

		softassert.assertAll();
	}

	@DataProvider(name = "weightTargetCategoryData")
	public Object[][] getData() {

		return new Object[][] {

				{ true, true, true }, { true, true, false }, { true, false, true }, { true, false, false },

				{ false, true, true }, { false, true, false }, { false, false, true }, { false, false, false } };
	}

	@DataProvider(name = "weightTargetCategoryData2")
	public Object[][] getData2() {

		return new Object[][] {

				{ true, true, true } };
	}

	// =====================================================
	// DELETE GOAL
	// =====================================================
	@Test(priority = 2, description = "Delete Goal and validate")
	public void delete_CompetencySkill_Validate() throws InterruptedException {

		helper.visitToCompetencyAndSkills();
		utils.waitTillShimmerDisappear2();

		String columnname = competencyPageObject.getCompetencyColumnLabelText(); // Changed from goalsPageObject to
																					// competencyPageObject

		String competencyToDelete = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.CompetencyPageId.getKey(), 1, columnname);

		utils.clickFirstElipseIcon();
		utils.clickDeleteIcon();
		utils.clickConfirmButton2();

		softassert.assertTrue(utils.actionompletedalert(), "Goal delete alert not displayed");

		utils.waitTillAlertDisappear();

		competencyPageObject.enterSearchText(competencyToDelete); // Changed from goalsPageObject to
																	// competencyPageObject

		Thread.sleep(2000);

		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.CompetencyPageId.getKey()), "no data available",
				"Goal should be deleted and no data should be available");

		softassert.assertAll();
	}

	@Test(priority = 3, description = "Delete Multi Competency and validate")
	public void multi_Delete_CompetencySkill_And_Validate() throws InterruptedException {

		helper.visitToCompetencyAndSkills();
		utils.waitTillShimmerDisappear2();
		Thread.sleep(2000);

		if (utils.detailListCountofFirstPage(ConfigProp.CompetencyPageId.getKey()).size() < 2) {

			throw new SkipException("Skipping this test minimum 2 items is required to peform action");

		}

		String columnname = competencyPageObject.getCompetencyColumnLabelText(); // Changed from goalsPageObject to
																					// competencyPageObject

		String competencyToDelete1 = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.CompetencyPageId.getKey(), 1, columnname);
		String competencyToDelete2 = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.CompetencyPageId.getKey(), 2, columnname);
		
		utils.clickCircleIconGivenRowAndPage(ConfigProp.CompetencyPageId.getKey(), 1);
		utils.clickCircleIconGivenRowAndPage(ConfigProp.CompetencyPageId.getKey(), 2);
		

		competencyPageObject.clickDelete();
		utils.clickConfirmButton2();
		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");

		utils.waitTillAlertDisappear();

		competencyPageObject.enterSearchText(competencyToDelete1); // Changed from goalsPageObject to
																	// competencyPageObject

		Thread.sleep(2000);

		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.CompetencyPageId.getKey()), "no data available",
				"Competency should be deleted and no data should be available");

		competencyPageObject.enterSearchText(competencyToDelete2); // Changed from goalsPageObject to
		// competencyPageObject

		Thread.sleep(2000);

		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.CompetencyPageId.getKey()), "no data available",
				"Competency should be deleted and no data should be available");

		softassert.assertAll();
	}

	@Test (priority = 4)
	public void add_Bulk_CompetencySkills() throws InterruptedException {
		helper.visitTOKRAModuleSetting();
		Thread.sleep(3000);
			if (!kRAModuleSectionPage.isCategoryEnabled()) {
				kRAModuleSectionPage.toggleCategory();
				kRAModuleSectionPage.clickSaveIcon();
				softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
				utils.waitTillAlertDisappear();
			}
		helper.visitToCompetencyAndSkills();
		utils.waitTillShimmerDisappear();

		Thread.sleep(3000);
		String category = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.CompetencyPageId.getKey(), 1,
				"Category");

		competencyPageObject.clickAddSkillDropdown();
		; // Changed from goalsPageObject to competencyPageObject
		
		Thread.sleep(2000);
		competencyPageObject.clickAddBulkSkills(); // Changed from goalsPageObject to competencyPageObject

		excelwriter.fillSkillsExcel(5, Competencyskillname, "Performance", "Absolute Number", "10", "10", "Monthly",
				"01/15/2026", "12/31/2026");

		utils.uploadBulkFile(ConfigProp.BulkSkillsExcelFile.getKey());

		competencyPageObject.uploadButton(); // Changed from goalsPageObject to competencyPageObject

		softassert.assertTrue(utils.actionompletedalert(), "Successful alert is not displayed");
		

	}

	@AfterClass
	public void tearDown() {
		getDriver().quit();
	}
}
