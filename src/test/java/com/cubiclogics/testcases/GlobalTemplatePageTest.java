package com.cubiclogics.testcases;

import java.io.IOException;

import org.apache.commons.lang3.RandomStringUtils;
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
import com.cubiclogics.pageobjects.AssignTemplatePageObject;
import com.cubiclogics.pageobjects.GlobalTemplatesPageObject;
import com.cubiclogics.pageobjects.KRAModuleSectionPageObject;
import com.cubiclogics.pageobjects.ModulesPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.TemplatesExcelWriter;
import com.cubiclogics.utility.Utils;

@Listeners(listeners.TestListener.class)
public class GlobalTemplatePageTest extends Base {

	GlobalTemplatesPageObject globalTemplatesPage;
	Helper helper;
	Utils utils;
	LoginPageTest loginpagetest;
	ModulesPageObject modulePage;
	private KRAModuleSectionPageObject kRAModuleSectionPage;
	private AssignTemplatePageObject assignTemplatePage;

	GlobalTemplatesPageObject globalTemplatePage;

	DetailListReader detaillistreader;

	public GlobalTemplatePageTest() throws IOException {
		super();
	}

	@BeforeClass
	public void setUp(ITestContext context) throws Exception {
		launchBrowser();
		globalTemplatesPage = new GlobalTemplatesPageObject(getDriver());
		context.setAttribute("WebDriver", getDriver());
		helper = new Helper(getDriver());
		utils = new Utils(getDriver());
		assignTemplatePage = new AssignTemplatePageObject(getDriver());
		modulePage = new ModulesPageObject(getDriver());
		loginpagetest = new LoginPageTest();
		loginpagetest.loginToApplication(getDriver());
		kRAModuleSectionPage = new KRAModuleSectionPageObject(getDriver());
		detaillistreader = new DetailListReader(getDriver());
		globalTemplatePage = new GlobalTemplatesPageObject(getDriver());

		// If there's a specific navigation for Global Templates replace above with it.
	}

	@Test(dataProvider = "modulesAndWeigtageData")
	public void fillAndSaveGlobalTemplateForm(boolean kraModule, boolean goalModule, boolean competencyModule,
			boolean weightageTogle) throws InterruptedException {

		helper.visitModulePage();
		Thread.sleep(2000);
		if (kraModule) {
			if (!modulePage.isKRAToggleOn()) {
				modulePage.toggleKRA();
			}
		} else {
			if (modulePage.isKRAToggleOn()) {
				modulePage.toggleKRA();
			}
		}

		// Goals Module Section
		if (goalModule) {
			if (!modulePage.isGoalsToggleOn()) {
				modulePage.toggleGoals();
			}
		} else {
			if (modulePage.isGoalsToggleOn()) {
				modulePage.toggleGoals();
			}
		}

		// Competency Skills Module Section
		if (competencyModule) {
			if (!modulePage.isCompetencyToggleOn()) {
				modulePage.toggleCompetencySkills();
			}
		} else {
			if (modulePage.isCompetencyToggleOn()) {
				modulePage.toggleCompetencySkills();
			}
		}

		modulePage.clickSave();

		// Validate modules after saving
		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		utils.waitTillAlertDisappear();
		helper.visitModulePage();

		Thread.sleep(2000);

		// Validate KRA
		;
		if (kraModule) {
			Assert.assertTrue(modulePage.isKRAToggleOn(), "KRA toggle is not enabled");

		} else

		{
			Assert.assertFalse(modulePage.isKRAToggleOn(), "KRA toggle is enabled");
		}

		// Validate Goals

		if (goalModule) {
			Assert.assertTrue(modulePage.isGoalsToggleOn(), "Goals toggle is not enabled");

		} else {
			Assert.assertFalse(modulePage.isGoalsToggleOn(), "Goals toggle is  enabled");
		}

		// Validate Competency Skills

		if (competencyModule) {
			Assert.assertTrue(modulePage.isCompetencyToggleOn(), "Competency toggle is not enabled");

		}

		else {

			Assert.assertFalse(modulePage.isCompetencyToggleOn(), "Competency toggle is  enabled");

		}

		helper.visitTOKRAModuleSetting();

		if (weightageTogle) {

			if (!kRAModuleSectionPage.isWeightageEnabled()) {
				kRAModuleSectionPage.toggleWeightage();
				kRAModuleSectionPage.clickSaveIcon();
				utils.waitTillAlertDisappear();
			}

		}

		else

		{
			if (kRAModuleSectionPage.isWeightageEnabled()) {
				kRAModuleSectionPage.toggleWeightage();
				kRAModuleSectionPage.clickSaveIcon();
				utils.waitTillAlertDisappear();
			}
		}

		helper.visitToTemplates();
		// utils.waitTillShimmerDisappear();
		globalTemplatesPage.clickAddTemplate();
		Thread.sleep(3000); // wait for form to load, replace with better wait if possible
		// Fill text fields
		String templateName = "Auto Template " + System.currentTimeMillis();
		String description = "Description for " + templateName;
		String weightage = "10";

		globalTemplatesPage.enterTemplateName(templateName);
		globalTemplatesPage.enterDescription(description);

		// globalTemplatesPage.selectCloneTemplate("Global Template 1");
		// selectJobTitle accepts a value; using a broad sample like "Any" or first
		// option
		globalTemplatesPage.selectJobTitle("SDET");
		// globalTemplatesPage.selectCompany("Any");
		// globalTemplatesPage.selectDepartment("Any");
		// globalTemplatesPage.selectLocation("Any");

		// verify selected visible values (basic smoke assertions)
//		softassert.assertTrue(globalTemplatesPage.getTemplateNameValue().contains("Auto Template"),
//				"Template name not set");
//		softassert.assertEquals(globalTemplatesPage.getDescriptionValue(), description, "Description mismatch");
//		softassert.assertEquals(globalTemplatesPage.getWeightageValue(), weightage, "Weightage mismatch");

		if (utils.displayCheck(globalTemplatesPage.kraTabButton)) {

			globalTemplatesPage.clickKRATab();
			globalTemplatesPage.clickAddButton();
			Thread.sleep(2000); // wait for KRA tab to load, replace with better wait if possible
			globalTemplatesPage.selectRowsAndEnterWeightage(5, "20");

			globalTemplatesPage.clickSaveQuestionButton();
			// softassert.assertTrue(utils.actionompletedalert(), "KRA addition confirmation
			// not displayed");
			utils.waitTillAlertDisappear();

		}

		if (utils.displayCheck(globalTemplatesPage.goalsTabButton)) {

			globalTemplatesPage.clickGoalsTab();
			globalTemplatesPage.clickAddButton();
			Thread.sleep(2000); // wait for KRA tab to load, replace with better wait if possible
			globalTemplatesPage.selectRowsAndEnterWeightage(5, "20");

			globalTemplatesPage.clickSaveQuestionButton();
			// softassert.assertTrue(utils.actionompletedalert(), "Goals addition
			// confirmation not displayed");
			utils.waitTillAlertDisappear();

		}

		if (utils.displayCheck(globalTemplatesPage.competencySkillsTabButton)) {

			globalTemplatesPage.clickCompetencySkillsTab();
			globalTemplatesPage.clickAddButton();
			Thread.sleep(2000); // wait for KRA tab to load, replace with better wait if possible
			globalTemplatesPage.selectRowsAndEnterWeightage(5, "20");

			globalTemplatesPage.clickSaveQuestionButton();
			// softassert.assertTrue(utils.actionompletedalert(), "Competency/Skills
			// addition confirmation not displayed");
			utils.waitTillAlertDisappear();

		}

		enterWeightageBasedOnTabs();

		globalTemplatesPage.clickSaveButton();

		// Wait for alert/confirmation using utils if available
		softassert.assertTrue(utils.actionompletedalert(), "Save confirmation not displayed");

		utils.waitTillShimmerDisappear();

		Thread.sleep(3000);

		globalTemplatesPage.enterSearchText(templateName);

		Thread.sleep(2000);
		String addedTemplate = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.GlobalTemplatePageId.getKey(), 1, "Template(s)");
		Assert.assertEquals(addedTemplate, templateName,
				"Global Template should be present in the list after creation");
		softassert.assertAll();

	}

	@DataProvider(name = "modulesAndWeigtageData")
	public Object[][] getmodulesAndWeigtageData() {

		return new Object[][] {

				// KRA, Goal, Competency

				{ true, true, true, true }, { true, true, false, true }, { true, false, true, true },
				{ true, false, false, true },

				{ false, true, true, true }, { false, true, false, true }, { false, false, true, true },

				{ true, true, true, false }, { true, true, false, false }, { true, false, true, false },
				{ true, false, false, false },

				{ false, true, true, false }, { false, true, false, false }, { false, false, true, false }

		};
	}

	@DataProvider(name = "modulesAndWeigtageData2")
	public Object[][] getmodulesAndWeigtageData2() {

		return new Object[][] {

				// KRA, Goal, Competency

				{ true, true, false, true }

		};
	}

	// =====================================================
	@Test(priority = 2, description = "Delete Goal and validate")
	public void delete_Goal_Validate() throws InterruptedException {

		helper.visitToTemplates();
		utils.waitTillShimmerDisappear2();

		if (utils.detailListCountofFirstPage(ConfigProp.GlobalTemplatePageId.getKey()).size() <= 1) {

			throw new SkipException("Skipping this test due to no data available");

		}

		String templateToDelete = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.GlobalTemplatePageId.getKey(), 1, "Template(s)");

		utils.clickFirstElipseIcon();
		utils.clickDeleteIcon();
		utils.clickConfirmButton2();

		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		utils.waitTillAlertDisappear();

		globalTemplatesPage.enterSearchText(templateToDelete);

		Thread.sleep(2000);
		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.GlobalTemplatePageId.getKey()),
				"no data available", "Goal should be deleted and no data should be available");

		softassert.assertAll();
	}

	public void enterWeightageBasedOnTabs() {
		// Check if all three tabs are visible (KRA, Goals, and Competency Skills)
		if (utils.displayCheck(globalTemplatesPage.kraTabButton)
				&& utils.displayCheck(globalTemplatesPage.goalsTabButton)
				&& utils.displayCheck(globalTemplatesPage.competencySkillsTabButton)) {

			// Three tabs are present, enter weightage 50, 50, and 25
			globalTemplatesPage.clickKRATab();
			if (utils.displayCheck(globalTemplatesPage.KRAweightageInput)) {
				globalTemplatesPage.enterKRAWeightageInput("50");
			}

			globalTemplatesPage.clickGoalsTab();
			if (utils.displayCheck(globalTemplatesPage.GoalweightageInput)) {
				globalTemplatesPage.enterGoalWeightageInput("25");
			}

			globalTemplatesPage.clickCompetencySkillsTab();
			if (utils.displayCheck(globalTemplatesPage.SkillweightageInput)) {
				globalTemplatesPage.enterCompetencyWeightageInput("25");
			}

		}
		// Check if only two tabs are visible
		else if ((utils.displayCheck(globalTemplatesPage.kraTabButton)
				&& utils.displayCheck(globalTemplatesPage.goalsTabButton))
				|| (utils.displayCheck(globalTemplatesPage.goalsTabButton)
						&& utils.displayCheck(globalTemplatesPage.competencySkillsTabButton))
				|| (utils.displayCheck(globalTemplatesPage.kraTabButton)
						&& utils.displayCheck(globalTemplatesPage.competencySkillsTabButton))) {

			// Two tabs are present, enter weightage 50 and 50
			if (utils.displayCheck(globalTemplatesPage.kraTabButton)) {
				globalTemplatesPage.clickKRATab();
				if (utils.displayCheck(globalTemplatesPage.KRAweightageInput)) {
					globalTemplatesPage.enterKRAWeightageInput("50");
				}
			}
			if (utils.displayCheck(globalTemplatesPage.goalsTabButton)) {
				globalTemplatesPage.clickGoalsTab();
				if (utils.displayCheck(globalTemplatesPage.GoalweightageInput)) {
					globalTemplatesPage.enterGoalWeightageInput("50");
				}
			}
			if (utils.displayCheck(globalTemplatesPage.competencySkillsTabButton)) {
				globalTemplatesPage.clickCompetencySkillsTab();
				if (utils.displayCheck(globalTemplatesPage.SkillweightageInput)) {
					globalTemplatesPage.enterCompetencyWeightageInput("50");
				}
			}
		}
		// Check if only one tab is visible
		else if (utils.displayCheck(globalTemplatesPage.kraTabButton)
				|| utils.displayCheck(globalTemplatesPage.goalsTabButton)
				|| utils.displayCheck(globalTemplatesPage.competencySkillsTabButton)) {

			// One tab is present, enter weightage 100
			if (utils.displayCheck(globalTemplatesPage.kraTabButton)) {
				globalTemplatesPage.clickKRATab();
				if (utils.displayCheck(globalTemplatesPage.KRAweightageInput)) {
					globalTemplatesPage.enterKRAWeightageInput("100");
				}
			} else if (utils.displayCheck(globalTemplatesPage.goalsTabButton)) {
				globalTemplatesPage.clickGoalsTab();
				if (utils.displayCheck(globalTemplatesPage.GoalweightageInput)) {
					globalTemplatesPage.enterGoalWeightageInput("100");
				}
			} else if (utils.displayCheck(globalTemplatesPage.competencySkillsTabButton)) {
				globalTemplatesPage.clickCompetencySkillsTab();
				if (utils.displayCheck(globalTemplatesPage.SkillweightageInput)) {
					globalTemplatesPage.enterCompetencyWeightageInput("100");
				}
			}
		}
	}

	public void enterWeightageBasedOnTabs2() {
		// Check if all three tabs are visible (KRA, Goals, and Competency Skills)
		if (utils.displayCheck(globalTemplatesPage.kraTabButton)
				&& utils.displayCheck(globalTemplatesPage.goalsTabButton)
				&& utils.displayCheck(globalTemplatesPage.competencySkillsTabButton)) {

			// Three tabs are present, enter weightage 50, 50, and 25
			globalTemplatesPage.clickKRATab();
			if (utils.displayCheck(globalTemplatesPage.KRAweightageInput)) {
				globalTemplatesPage.enterKRAWeightageInput("50");
			}

			globalTemplatesPage.clickGoalsTab();
			;
			if (utils.displayCheck(globalTemplatesPage.GoalweightageInput)) {
				globalTemplatesPage.enterGoalWeightageInput("25");
			}

			globalTemplatesPage.clickCompetencySkillsTab();

			if (utils.displayCheck(globalTemplatesPage.SkillweightageInput)) {
				globalTemplatesPage.enterCompetencyWeightageInput("25");
			}

		}
		// Check if only two tabs are visible
		else if ((utils.displayCheck(globalTemplatesPage.kraTabButton)
				&& utils.displayCheck(globalTemplatesPage.goalsTabButton))
				|| (utils.displayCheck(globalTemplatesPage.goalsTabButton)
						&& utils.displayCheck(globalTemplatesPage.competencySkillsTabButton))
				|| (utils.displayCheck(globalTemplatesPage.kraTabButton)
						&& utils.displayCheck(globalTemplatesPage.competencySkillsTabButton))) {

			// Two tabs are present, enter weightage 50 and 50
			if (utils.displayCheck(globalTemplatesPage.kraTabButton)) {
				globalTemplatesPage.clickKRATab();
				globalTemplatesPage.enterKRAWeightageInput("25");
			}
			if (utils.displayCheck(globalTemplatesPage.goalsTabButton)) {
				globalTemplatesPage.clickGoalsTab();
				globalTemplatesPage.enterGoalWeightageInput("25");
			}
			if (utils.displayCheck(globalTemplatesPage.competencySkillsTabButton)) {
				globalTemplatesPage.clickCompetencySkillsTab();
				globalTemplatesPage.enterCompetencyWeightageInput("50");
			}
		}
		// Check if only one tab is visible
		else if (utils.displayCheck(globalTemplatesPage.kraTabButton)
				|| utils.displayCheck(globalTemplatesPage.goalsTabButton)
				|| utils.displayCheck(globalTemplatesPage.competencySkillsTabButton)) {

			// One tab is present, enter weightage 100
			if (utils.displayCheck(globalTemplatesPage.kraTabButton)) {
				globalTemplatesPage.clickKRATab();
				globalTemplatesPage.enterKRAWeightageInput("100");
			} else if (utils.displayCheck(globalTemplatesPage.goalsTabButton)) {
				globalTemplatesPage.clickGoalsTab();
				globalTemplatesPage.enterGoalWeightageInput("100");
			} else if (utils.displayCheck(globalTemplatesPage.competencySkillsTabButton)) {
				globalTemplatesPage.clickCompetencySkillsTab();
				globalTemplatesPage.enterCompetencyWeightageInput("100");
			}
		}
	}

	@Test(dataProvider = "kraGoalSkillWithWeightageData")
	public void add_Bulk_Template_And_Validate(boolean KRA, boolean goal, boolean skill, boolean weightage)
			throws InterruptedException {

		helper.visitModulePage();

		String templateName = "template_" + RandomStringUtils.randomAlphabetic(10);

		Thread.sleep(2000);
		Thread.sleep(2000);
		if (KRA) {
			if (!modulePage.isKRAToggleOn()) {
				modulePage.toggleKRA();
			}
		} else {
			if (modulePage.isKRAToggleOn()) {
				modulePage.toggleKRA();
			}
		}

		// Goals Module Section
		if (goal) {
			if (!modulePage.isGoalsToggleOn()) {
				modulePage.toggleGoals();
			}
		} else {
			if (modulePage.isGoalsToggleOn()) {
				modulePage.toggleGoals();
			}
		}

		// Competency Skills Module Section
		if (skill) {
			if (!modulePage.isCompetencyToggleOn()) {
				modulePage.toggleCompetencySkills();
			}
		} else {
			if (modulePage.isCompetencyToggleOn()) {
				modulePage.toggleCompetencySkills();
			}
		}

		modulePage.clickSave();

		// Validate modules after saving
		Assert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		utils.waitTillAlertDisappear();

		helper.visitTOKRAModuleSetting();
		Thread.sleep(2000);

		if (weightage) {
			if (!kRAModuleSectionPage.isWeightageEnabled()) {
				kRAModuleSectionPage.toggleWeightage();
				kRAModuleSectionPage.clickSaveIcon();
				Assert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
				utils.waitTillAlertDisappear();

			}
		}

		else

		{
			if (kRAModuleSectionPage.isWeightageEnabled()) {
				kRAModuleSectionPage.toggleWeightage();
				kRAModuleSectionPage.clickSaveIcon();
				Assert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
				utils.waitTillAlertDisappear();
			}

		}

	

		helper.visitToTemplates();
		globalTemplatePage.clickBulkAdd();

		Thread.sleep(1000);

		if (KRA && goal && skill && weightage) {

			TemplatesExcelWriter.fillExcelFromUrl(ConfigProp.KRAGoalSkillWithWeightage.getKey(), "KRA", "KRA-Detail(s)",
					templateName, "People");
			TemplatesExcelWriter.fillExcelFromUrl(ConfigProp.KRAGoalSkillWithWeightage.getKey(), "Goal",
					"Goal-Detail(s)", templateName, "People");
			TemplatesExcelWriter.fillExcelFromUrl(ConfigProp.KRAGoalSkillWithWeightage.getKey(), "Competency & Skills",
					"Competency & Skills", templateName, "People");
			TemplatesExcelWriter.fillRow(ConfigProp.KRAGoalSkillWithWeightage.getKey(), "Template", "Template Name",
					templateName, "KRA(s) Weightage", 50, "Goals Weightage", 25, "Competency & Skills Weightage", 25);
			utils.uploadBulkFile(ConfigProp.KRAGoalSkillWithWeightage.getKey());

		}

		if (KRA && goal && !skill && weightage) {

			TemplatesExcelWriter.fillExcelFromUrl(ConfigProp.KRAGoalWithWeightage.getKey(), "KRA", "KRA-Detail(s)",
					templateName, "People");
			TemplatesExcelWriter.fillExcelFromUrl(ConfigProp.KRAGoalWithWeightage.getKey(), "Goal", "Goal-Detail(s)",
					templateName, "People");
			TemplatesExcelWriter.fillRow(ConfigProp.KRAGoalWithWeightage.getKey(), "Template", "Template Name",
					templateName, "KRA(s) Weightage", 50, "Goals Weightage", 50);
			utils.uploadBulkFile(ConfigProp.KRAGoalWithWeightage.getKey());

		}

		if (KRA && !goal && skill && weightage) {

			TemplatesExcelWriter.fillExcelFromUrl(ConfigProp.KRASkillWithWeightage.getKey(), "KRA", "KRA-Detail(s)",
					templateName, "People");

			TemplatesExcelWriter.fillExcelFromUrl(ConfigProp.KRASkillWithWeightage.getKey(), "Competency & Skills",
					"Competency & Skills", templateName, "People");
			TemplatesExcelWriter.fillRow(ConfigProp.KRASkillWithWeightage.getKey(), "Template", "Template Name",
					templateName, "KRA(s) Weightage", 50, "Competency & Skills Weightage", 50);
			utils.uploadBulkFile(ConfigProp.KRASkillWithWeightage.getKey());

		}

		if (!KRA && goal && skill && weightage) {

			TemplatesExcelWriter.fillExcelFromUrl(ConfigProp.GoalSkillWithWeightage.getKey(), "Goal", "Goal-Detail(s)",
					templateName, "People");
			TemplatesExcelWriter.fillExcelFromUrl(ConfigProp.GoalSkillWithWeightage.getKey(), "Competency & Skills",
					"Competency & Skills", templateName, "People");
			TemplatesExcelWriter.fillRow(ConfigProp.GoalSkillWithWeightage.getKey(), "Template", "Template Name",
					templateName, "Goals Weightage", 50, "Competency & Skills Weightage", 50);
			utils.uploadBulkFile(ConfigProp.GoalSkillWithWeightage.getKey());
		}

		if (KRA && !goal && !skill && weightage) {

			TemplatesExcelWriter.fillExcelFromUrl(ConfigProp.KRAWithWeightage.getKey(), "KRA", "KRA-Detail(s)",
					templateName, "People");
			TemplatesExcelWriter.fillRow(ConfigProp.KRAWithWeightage.getKey(), "Template", "Template Name",
					templateName, "KRA(s) Weightage", 100);
			utils.uploadBulkFile(ConfigProp.KRAWithWeightage.getKey());
		}

		if (!KRA && goal && !skill && weightage) {

			TemplatesExcelWriter.fillExcelFromUrl(ConfigProp.GoalWithWeightage.getKey(), "Goal", "Goal-Detail(s)",
					templateName, "People");
			TemplatesExcelWriter.fillRow(ConfigProp.GoalWithWeightage.getKey(), "Template", "Template Name",
					templateName, "Goals Weightage", 100);
			utils.uploadBulkFile(ConfigProp.GoalWithWeightage.getKey());

		}

		if (!KRA && !goal && skill && weightage) {

			TemplatesExcelWriter.fillExcelFromUrl(ConfigProp.SkillWithWeightage.getKey(), "Competency & Skills",
					"Competency & Skills", templateName, "People");
			TemplatesExcelWriter.fillRow(ConfigProp.SkillWithWeightage.getKey(), "Template", "Template Name",
					templateName, "Competency & Skills Weightage", 100);
			utils.uploadBulkFile(ConfigProp.SkillWithWeightage.getKey());

		}

		///////////

		if (KRA && goal && skill && !weightage) {

			TemplatesExcelWriter.fillExcelFromUrlWithoutWeigtage(ConfigProp.KRAGoalSkill.getKey(), "KRA",
					"KRA-Detail(s)", templateName, "People");
			TemplatesExcelWriter.fillExcelFromUrlWithoutWeigtage(ConfigProp.KRAGoalSkill.getKey(), "Goal",
					"Goal-Detail(s)", templateName, "People");
			TemplatesExcelWriter.fillExcelFromUrlWithoutWeigtage(ConfigProp.KRAGoalSkill.getKey(),
					"Competency & Skills", "Competency & Skills", templateName, "People");
			TemplatesExcelWriter.fillRow(ConfigProp.KRAGoalSkill.getKey(), "Template", "Template Name", templateName);
			utils.uploadBulkFile(ConfigProp.KRAGoalSkill.getKey());

		}

		if (KRA && goal && !skill && !weightage) {

			TemplatesExcelWriter.fillExcelFromUrlWithoutWeigtage(ConfigProp.KRAGoal.getKey(), "KRA", "KRA-Detail(s)",
					templateName, "People");
			TemplatesExcelWriter.fillExcelFromUrlWithoutWeigtage(ConfigProp.KRAGoal.getKey(), "Goal", "Goal-Detail(s)",
					templateName, "People");
			TemplatesExcelWriter.fillRow(ConfigProp.KRAGoal.getKey(), "Template", "Template Name", templateName);
			utils.uploadBulkFile(ConfigProp.KRAGoalWithWeightage.getKey());

		}

		if (KRA && !goal && skill && !weightage) {

			TemplatesExcelWriter.fillExcelFromUrlWithoutWeigtage(ConfigProp.KRASkill.getKey(), "KRA", "KRA-Detail(s)",
					templateName, "People");

			TemplatesExcelWriter.fillExcelFromUrlWithoutWeigtage(ConfigProp.KRASkill.getKey(), "Competency & Skills",
					"Competency & Skills", templateName, "People");
			TemplatesExcelWriter.fillRow(ConfigProp.KRASkill.getKey(), "Template", "Template Name", templateName);
			utils.uploadBulkFile(ConfigProp.KRASkill.getKey());

		}

		if (!KRA && goal && skill && !weightage) {

			TemplatesExcelWriter.fillExcelFromUrlWithoutWeigtage(ConfigProp.GoalSkill.getKey(), "Goal",
					"Goal-Detail(s)", templateName, "People");
			TemplatesExcelWriter.fillExcelFromUrlWithoutWeigtage(ConfigProp.GoalSkill.getKey(), "Competency & Skills",
					"Competency & Skills", templateName, "People");
			TemplatesExcelWriter.fillRow(ConfigProp.GoalSkill.getKey(), "Template", "Template Name", templateName);
			utils.uploadBulkFile(ConfigProp.GoalSkill.getKey());
		}

		if (KRA && !goal && !skill && !weightage) {

			TemplatesExcelWriter.fillExcelFromUrlWithoutWeigtage(ConfigProp.KRA.getKey(), "KRA", "KRA-Detail(s)",
					templateName, "People");
			TemplatesExcelWriter.fillRow(ConfigProp.KRA.getKey(), "Template", "Template Name", templateName);
			utils.uploadBulkFile(ConfigProp.KRA.getKey());
		}

		if (!KRA && goal && !skill && !weightage) {

			TemplatesExcelWriter.fillExcelFromUrlWithoutWeigtage(ConfigProp.Goal.getKey(), "Goal", "Goal-Detail(s)",
					templateName, "People");
			TemplatesExcelWriter.fillRow(ConfigProp.Goal.getKey(), "Template", "Template Name", templateName);
			utils.uploadBulkFile(ConfigProp.Goal.getKey());

		}

		if (!KRA && !goal && skill && !weightage) {

			TemplatesExcelWriter.fillExcelFromUrlWithoutWeigtage(ConfigProp.Skill.getKey(), "Competency & Skills",
					"Competency & Skills", templateName, "People");
			TemplatesExcelWriter.fillRow(ConfigProp.Skill.getKey(), "Template", "Template Name", templateName);
			utils.uploadBulkFile(ConfigProp.Skill.getKey());

		}

		Thread.sleep(500);

		globalTemplatePage.clickUploadButton();
		Assert.assertTrue(utils.actionompletedalert(), "Alert is not displayed click on the upload button");
		utils.waitTillAlertDisappear();
//		globalTemplatePage.enterSearchText(templateName);
//		Thread.sleep(2000);
//		
//		String addedTemplateName = detaillistreader
//				.getValueForGivenColumnNameAndRow(ConfigProp.GlobalTemplatePageId.getKey(), 1, "Template(s)");
//
//		Assert.assertEquals(addedTemplateName, templateName, "Global template should be listed after creation");
		
	}

	@DataProvider(name = "kraGoalSkillWithWeightageData")
	public Object[][] kraGoalSkillData() {
		return new Object[][] {

				{ true, true, true, true }, { true, true, false, true }, { true, false, true, true },
				{ true, false, false, true },

				{ false, true, true, true }, { false, true, false, true }, { false, false, true, true },

				{ true, true, true, false }, { true, true, false, false }, { true, false, true, false },
				{ true, false, false, false },

				{ false, true, true, false }, { false, true, false, false }, { false, false, true, false },

		};
	}
	
	

	

	@AfterClass(alwaysRun = true)
	public void tearDown() {
		getDriver().quit();
	}
}
