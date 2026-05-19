package com.cubiclogics.testcases;

import java.io.IOException;

import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.GoalsPageObject;
import com.cubiclogics.pageobjects.KRAModuleSectionPageObject;
import com.cubiclogics.pageobjects.ModulesPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.AddBulkGoalsExcelWriter;
import com.cubiclogics.utility.BulkKRAExcelWriter;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

@Listeners(listeners.TestListener.class)
public class GoalsPageTest extends Base {

	Helper helper;
	Actions actions;
	Utils utils;
	LoginPageTest loginpagetest;
	GoalsPageObject goalsPageObject;

	DetailListReader detaillistreader;
	ModulesPageObject modulepage;
	KRAModuleSectionPageObject kRAModuleSectionPage;
	String Goalname;
	AddBulkGoalsExcelWriter excelwriter;

	public GoalsPageTest() throws IOException {
		super();
	}

	@BeforeClass
	public void Browser_Launch_And_Login(ITestContext context) throws IOException, InterruptedException {
		launchBrowser();
		context.setAttribute("WebDriver", getDriver());

		goalsPageObject = new GoalsPageObject(getDriver());
		kRAModuleSectionPage = new KRAModuleSectionPageObject(getDriver());
		utils = new Utils(getDriver());
		loginpagetest = new LoginPageTest();
		helper = new Helper(getDriver());
		actions = new Actions(getDriver());
		detaillistreader = new DetailListReader(getDriver());

		loginpagetest.loginToApplication(getDriver());

		excelwriter = new AddBulkGoalsExcelWriter();
		modulepage = new ModulesPageObject(getDriver());
		

		helper.visitModulePage2();
		Thread.sleep(3000);
		Goalname = modulepage.getGoalsName();

		}

	// =====================================================
	// ADD GOAL
	// =====================================================
	@Test(priority = 1, description = "Add Goal and validate", dataProvider = "weightTargetCategoryData")
	public void add_And_Edit_Goals_And_Validate(boolean weight, boolean target, boolean category)
			throws InterruptedException {

		helper.visitTOKRAModuleSetting();
		Thread.sleep(3000);
		if (category) {
			if (!kRAModuleSectionPage.isCategoryEnabled()) {
				kRAModuleSectionPage.toggleCategory();

			}

		}

		else {
			if (kRAModuleSectionPage.isCategoryEnabled()) {
				kRAModuleSectionPage.toggleCategory();

			}

		}

		if (weight)

		{
			if (!kRAModuleSectionPage.isWeightageEnabled()) {
				kRAModuleSectionPage.toggleWeightage();
			}

		}

		else

		{
			if (kRAModuleSectionPage.isWeightageEnabled()) {
				kRAModuleSectionPage.toggleWeightage();
			}

		}

		if (target)

		{
			if (!kRAModuleSectionPage.isTargetEnabled()) {
				kRAModuleSectionPage.toggleTarget();
			}

		}

		else

		{
			if (kRAModuleSectionPage.isTargetEnabled()) {
				kRAModuleSectionPage.toggleTarget();
			}
		}

		kRAModuleSectionPage.clickSaveIcon();
		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		utils.waitTillAlertDisappear();

		helper.visitToGoals();
		goalsPageObject.clickAddGoalDropdown();
		goalsPageObject.clickAddGoals();
		Thread.sleep(2000);

		String goalName = "Goal Test " + System.currentTimeMillis();
		String targetValue = String.valueOf(utils.getRandomNumber(10, 50));
		String weightage = String.valueOf(utils.getRandomNumber(5, 10));

		String selectedCategory = null;

		goalsPageObject.enterGoals(goalName);

		if (category) {
			Assert.assertTrue(utils.displayCheck(goalsPageObject.categorySelectDropdown),
					"Category dropdown is not showing on add goal page");
			goalsPageObject.selectCategory();
			selectedCategory = utils.getDropDownOptionByIndex(1);
			utils.selectDropDownOptionByIndex(1);
		}

		else

		{
			Assert.assertFalse(utils.displayCheck(goalsPageObject.categorySelectDropdown),
					"Category dropdown is showing on add goal page");
		}

		if (target) {
			Assert.assertTrue(utils.displayCheck(goalsPageObject.targetInput),
					"target field is not showing on add goal page");
			goalsPageObject.enterTarget(targetValue);
		}

		else

		{
			Assert.assertFalse(utils.displayCheck(goalsPageObject.targetInput),
					"target field is showing on add goal page");
		}

		if (weight) {
			Assert.assertTrue(utils.displayCheck(goalsPageObject.weightageInput),
					"Weightage field is not showing on add goal page");
			goalsPageObject.enterWeightage(weightage);
		}

		else

		{
			Assert.assertFalse(utils.displayCheck(goalsPageObject.weightageInput),
					"Weightage field is showing on add goal page");
		}

		// goalsPageObject.selectAbsoluteNumberTargetUnit();

		goalsPageObject.selectFrequency("Weekly");
		// utils.selectDropDownOptionByIndex(5);

		utils.uploadBulkFile(ConfigProp.SampleExcelFile.getKey());

		goalsPageObject.clickSave();

		softassert.assertTrue(utils.actionompletedalert(), "Goal save alert is not displayed");
		utils.waitTillAlertDisappear();

		goalsPageObject.enterSearchText(goalName);
		Thread.sleep(2000);

		utils.clickFirstElipseIcon();
		utils.clickEditIcon();
		Thread.sleep(2000);

		softassert.assertEquals(goalsPageObject.getGoalsValue(), goalName, "Goal name mismatch after save");

		if (category) {
			softassert.assertEquals(goalsPageObject.getCategorySelectDropdown(), selectedCategory, "category mismatch");
		}

		if (target) {
			softassert.assertEquals(goalsPageObject.getTargetValue(), targetValue, "Target value mismatch");
		}
		if (weight) {
			softassert.assertEquals(goalsPageObject.getWeightageValue(), weightage, "Weightage mismatch");
		}

		softassert.assertEquals(goalsPageObject.getFrequency(), "Weekly", "Frequency value mismatch");
		softassert.assertEquals(goalsPageObject.getSelectedDuration(), "Frequency", "Duration radio button mismatch");

		String editgoalName = "Goal Test " + System.currentTimeMillis();
		String edittargetValue = String.valueOf(utils.getRandomNumber(10, 50));
		String editweightage = String.valueOf(utils.getRandomNumber(5, 10));

		String editselectedCategory = null;

		goalsPageObject.enterGoals(editgoalName);

		if (category) {
			Assert.assertTrue(utils.displayCheck(goalsPageObject.categorySelectDropdown),
					"Category dropdown is not showing on add goal page");
//			goalsPageObject.selectCategory();
//			editselectedCategory = utils.getDropDownOptionByIndex(1);
//			utils.selectDropDownOptionByIndex(1);
		}

		else

		{
			Assert.assertFalse(utils.displayCheck(goalsPageObject.categorySelectDropdown),
					"Category dropdown is showing on add goal page");
		}

		if (target) {
			Assert.assertTrue(utils.displayCheck(goalsPageObject.targetInput),
					"target field is not showing on add goal page");
			goalsPageObject.enterTarget(edittargetValue);
		}

		else

		{
			Assert.assertFalse(utils.displayCheck(goalsPageObject.targetInput),
					"target field is showing on edit goal page");
		}

		if (weight) {
			Assert.assertTrue(utils.displayCheck(goalsPageObject.weightageInput),
					"Weightage field is not showing on edit goal page");
			goalsPageObject.enterWeightage(editweightage);
		}

		else

		{
			Assert.assertFalse(utils.displayCheck(goalsPageObject.weightageInput),
					"Weightage field is showing on edit goal page");
		}

		// goalsPageObject.selectAbsoluteNumberTargetUnit();

		goalsPageObject.selectFrequency("Daily");

		goalsPageObject.clickUpdateButton();

		softassert.assertTrue(utils.actionompletedalert(), "Goal save alert is not displayed");
		utils.waitTillAlertDisappear();

		goalsPageObject.enterSearchText(editgoalName);
		Thread.sleep(2000);

		utils.clickFirstElipseIcon();
		utils.clickEditIcon();
		Thread.sleep(2000);

		softassert.assertEquals(goalsPageObject.getGoalsValue(), editgoalName, "Goal name mismatch after save");

		if (category) {
//			softassert.assertEquals(goalsPageObject.getCategorySelectDropdown(), editselectedCategory, "category mismatch");
		}

		if (target) {
			softassert.assertEquals(goalsPageObject.getTargetValue(), edittargetValue, "Target value mismatch");
		}
		if (weight) {
			softassert.assertEquals(goalsPageObject.getWeightageValue(), editweightage, "Weightage mismatch");
		}

		softassert.assertEquals(goalsPageObject.getFrequency(), "Daily", "Frequency value mismatch");
		softassert.assertEquals(goalsPageObject.getSelectedDuration(), "Frequency", "Duration radio button mismatch");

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
	@Test(priority = 3, description = "Delete Goal and validate")
	public void delete_Goal_Validate() throws InterruptedException {

		helper.visitToGoals();
		Thread.sleep(2000);

		String columnname = goalsPageObject.getGoalColumnLabelText();

		String goalToDelete = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.KRAPageId.getKey(), 1,
				columnname);

		utils.clickFirstElipseIcon();
		utils.clickDeleteIcon();
		utils.clickConfirmButton2();

		softassert.assertTrue(utils.actionompletedalert(), "Goal delete alert not displayed");
		utils.waitTillAlertDisappear();

		goalsPageObject.enterSearchText(goalToDelete);

		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.GoalPageId.getKey()), "no data available",
				"Goal should be deleted and no data should be available");

		softassert.assertAll();
	}

	// =====================================================
	// EXPORT GOALS
	// =====================================================

	@Test(priority = 4)
	public void add_Bulk_Goals() throws InterruptedException {
		
		
		helper.visitTOKRAModuleSetting();
		Thread.sleep(3000);
			if (!kRAModuleSectionPage.isCategoryEnabled()) {
				kRAModuleSectionPage.toggleCategory();
				kRAModuleSectionPage.clickSaveIcon();
				softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
				utils.waitTillAlertDisappear();
			}

		helper.visitToGoals();
		utils.waitTillShimmerDisappear();

		Thread.sleep(5000);
		String category = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.GoalPageId.getKey(), 1,
				"Category");

		goalsPageObject.clickAddGoalDropdown();
		goalsPageObject.clickBulkAddGoals();

		excelwriter.fillGoalsExcel(5, Goalname, "Performance", "Absolute Number", "10", "10", "Monthly", "01/15/2026",
				"12/31/2026");

		utils.uploadBulkFile(ConfigProp.BulkGoalsExcelFile.getKey());

		goalsPageObject.uploadButton();

		softassert.assertTrue(utils.actionompletedalert(), "Successful alert is not displayed");

	}
	

	

	@AfterClass
	public void tearDown() {
		getDriver().quit();
	}
}
