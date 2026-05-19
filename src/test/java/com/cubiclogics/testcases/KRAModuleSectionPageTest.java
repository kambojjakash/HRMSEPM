package com.cubiclogics.testcases;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.CategoryPageObject;
import com.cubiclogics.pageobjects.CompetencySkillsPageObject;
import com.cubiclogics.pageobjects.GoalsPageObject;
import com.cubiclogics.pageobjects.KRAModuleSectionPageObject;
import com.cubiclogics.pageobjects.KRAPageObject;
import com.cubiclogics.pageobjects.SettingsPageObject;
import com.cubiclogics.pageobjects.SideNavPanelPageObject;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

@Listeners(listeners.TestListener.class)
public class KRAModuleSectionPageTest extends Base {

	KRAModuleSectionPageObject kRAModuleSectionPage;
	GoalsPageObject goalPage;
	CompetencySkillsPageObject compentencySkillsPage;
	SideNavPanelPageObject sideNavPanelPage;
	SettingsPageObject settingsPage;
	KRAPageObject kRAPage;
	CategoryPageObject categoryPage;
	private WebDriver driver;

	private Helper helper;
	private LoginPageTest loginpagetest;
	private Utils utils;
	private DetailListReader detaillistreader;

	public KRAModuleSectionPageTest() throws IOException {
		super();
	}

	@BeforeClass
	public void setUp(ITestContext context) throws IOException, InterruptedException {

		launchBrowser();
		loginpagetest = new LoginPageTest();
		context.setAttribute("WebDriver", getDriver());
		loginpagetest.loginToApplication(getDriver());
		utils = new Utils(getDriver());
		helper = new Helper(getDriver());
		detaillistreader = new DetailListReader(getDriver());
		kRAModuleSectionPage = new KRAModuleSectionPageObject(getDriver());
		compentencySkillsPage = new CompetencySkillsPageObject(getDriver());
		goalPage = new GoalsPageObject(getDriver());
		kRAPage = new KRAPageObject(getDriver());
		sideNavPanelPage = new SideNavPanelPageObject(getDriver());
		settingsPage = new SettingsPageObject(getDriver());
		categoryPage = new CategoryPageObject(getDriver());

	}

	@Test (priority = 1)
	public void enable_Category_Valdidate() throws InterruptedException {
		helper.visitTOKRAModuleSetting();

		utils.waitTillShimmerDisappear();
		if (!kRAModuleSectionPage.isCategoryEnabled()) {
			kRAModuleSectionPage.toggleCategory();
			kRAModuleSectionPage.clickSaveIcon();
			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		}
		helper.visitTOKRAModuleSetting();

		utils.waitTillShimmerDisappear();
		softassert.assertTrue(kRAModuleSectionPage.isCategoryEnabled());

		helper.visitToKRAs();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);
//		softassert.assertTrue(utils.displayCheck(kRAPage.categoryColumn),
//				"Category column shoud exist in KRA detail page");
		kRAPage.clickAddKRADropdown();
		kRAPage.clickAddKRA();
		softassert.assertTrue(utils.displayCheck(goalPage.categoryColumn),
				"Category dropdown should exist on Add KRA page");

		helper.visitToGoals();
		utils.waitTillShimmerDisappear();
//		softassert.assertTrue(utils.displayCheck(goalPage.categoryColumn,3),
//				"Category column shoud exist on Goal detail page");
		goalPage.clickAddGoalDropdown();
		goalPage.clickAddGoals();
		utils.waitTillShimmerDisappear();
//		softassert.assertTrue(utils.displayCheck(kRAPage.categorySelectDropdown),
//				"Category dropdown should exist on Add Goal page");

		helper.visitToCompetencyAndSkills();
		;
		utils.waitTillShimmerDisappear();
//		softassert.assertTrue(utils.displayCheck(compentencySkillsPage.categoryColumn),
//				"Category column shoud exist in Skill detail page");
		compentencySkillsPage.clickAddSkillDropdown();
		compentencySkillsPage.clickAddSkills();
		softassert.assertTrue(utils.displayCheck(compentencySkillsPage.categoryDropdown),
				"Category dropdown should exist on Add Skill page");

		softassert.assertAll();

	}

	@Test (priority = 2)
	public void enable_Description_and_Validate_On_Category_Page() {

		helper.visitTOKRAModuleSetting();

		utils.waitTillShimmerDisappear();
		if (!kRAModuleSectionPage.isKRADescriptionEnabled()) {
			kRAModuleSectionPage.toggleKRADescription();
			;
			kRAModuleSectionPage.clickSaveIcon();
			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		}

		helper.visitTOKRAModuleSetting();

		utils.waitTillShimmerDisappear();
		softassert.assertTrue(kRAModuleSectionPage.isKRADescriptionEnabled());

		helper.visitToCategory();
		utils.waitTillShimmerDisappear();
//		softassert.assertTrue(utils.displayCheck(categoryPage.KraDescriptionColumn),
//				"Description column should exist on category detail list");
		categoryPage.clickAddCategory();

		utils.waitTillShimmerDisappear();

		softassert.assertTrue(utils.displayCheck(categoryPage.KraDescriptionInput),
				"Description text area should exist on  add category page");

		softassert.assertAll();

	}

	@Test (priority = 3)
	public void enable_Target_and_Validate_On_Goal_And_Skill_Page() throws InterruptedException {

		helper.visitTOKRAModuleSetting();

		utils.waitTillShimmerDisappear();
		if (!kRAModuleSectionPage.isTargetEnabled()) {
			kRAModuleSectionPage.toggleTarget();
			;
			kRAModuleSectionPage.clickSaveIcon();
			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		}

		helper.visitTOKRAModuleSetting();

		utils.waitTillShimmerDisappear();
		softassert.assertTrue(kRAModuleSectionPage.isTargetEnabled());

		helper.visitToGoals();
		utils.waitTillShimmerDisappear();
		Thread.sleep(1000);
	
		goalPage.clickAddGoalDropdown();
		goalPage.clickAddGoals();
		Thread.sleep(1000);
		softassert.assertTrue(kRAModuleSectionPage.isTargetInputPresent("//input[@name='targetInput']"), "Target field should exist on Add Goal page");

		helper.visitToCompetencyAndSkills();
		;
		utils.waitTillShimmerDisappear();
		Thread.sleep(500);
	
		compentencySkillsPage.clickAddSkillDropdown();
		Thread.sleep(500);
		compentencySkillsPage.clickAddSkills();
		softassert.assertTrue(kRAModuleSectionPage.isTargetInputPresent("//input[@placeholder='Please enter Target']"));

		softassert.assertAll();

	}

	@Test ( priority=4)
	public void enable_Weight_and_Validate_On_KRA_Goal_And_Skill_Page() throws InterruptedException {

		helper.visitTOKRAModuleSetting();

		utils.waitTillShimmerDisappear();
		if (!kRAModuleSectionPage.isWeightageEnabled()) {
			kRAModuleSectionPage.toggleWeightage();
			kRAModuleSectionPage.clickSaveIcon();
			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		}

		helper.visitTOKRAModuleSetting();

		utils.waitTillShimmerDisappear();
		softassert.assertTrue(kRAModuleSectionPage.isWeightageEnabled(), "Weight toggle is not in enabled state");

		helper.visitToKRAs();
		utils.waitTillShimmerDisappear();
		
//		softassert.assertTrue(utils.displayCheck(kRAPage.weightageColumn),
//				"Category column shoud exist in KRA detail page");
		kRAPage.clickAddKRADropdown();
		kRAPage.clickAddKRA();
		softassert.assertTrue(utils.displayCheck(kRAPage.weightageInput), "Weight field should exist on Add KRA page");

		helper.visitToGoals();
		utils.waitTillShimmerDisappear();
		
//		softassert.assertTrue(utils.displayCheck(goalPage.weightageColumn),
//				"Weight column shoud exist in Goal detail page");
		goalPage.clickAddGoalDropdown();
		goalPage.clickAddGoals();
		softassert.assertTrue(utils.displayCheck(goalPage.weightageInput),
				"Weight field should exist on Add Goal page");

		helper.visitToCompetencyAndSkills();
		;
		utils.waitTillShimmerDisappear();
		
//		softassert.assertTrue(utils.displayCheck(compentencySkillsPage.weightColumn),
//				"Weight column shoud exist in Skill detail page");
		compentencySkillsPage.clickAddSkillDropdown();
		compentencySkillsPage.clickAddSkills();
		softassert.assertTrue(utils.displayCheck(compentencySkillsPage.weightageInput),
				"Weight dropdown should exist on Add Skill page");

		softassert.assertAll();

	}
	
	
	// ===================== DISABLE TEST CASES =====================

	@Test(priority = 5)
	public void disable_Category_Validate() throws InterruptedException {

	    helper.visitTOKRAModuleSetting();
	    utils.waitTillShimmerDisappear();

	    if (kRAModuleSectionPage.isCategoryEnabled()) {
	        kRAModuleSectionPage.toggleCategory();
	        kRAModuleSectionPage.clickSaveIcon();
	        softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
	        utils.waitTillAlertDisappear();
	    }

	    helper.visitTOKRAModuleSetting();
	    utils.waitTillShimmerDisappear();
	    softassert.assertFalse(kRAModuleSectionPage.isCategoryEnabled(),
	            "Category toggle should be disabled");

	    helper.visitToKRAs();
	    utils.waitTillShimmerDisappear();
	    
	    softassert.assertFalse(utils.displayCheck(kRAPage.categoryColumn),
	            "Category column should NOT exist in KRA page");

	    helper.visitToGoals();
	    utils.waitTillShimmerDisappear();
	    
	    softassert.assertFalse(utils.displayCheck(goalPage.categoryColumn),
	            "Category column should NOT exist in Goals page");

	    helper.visitToCompetencyAndSkills();
	    utils.waitTillShimmerDisappear();
	
	    softassert.assertFalse(utils.displayCheck(compentencySkillsPage.categoryColumn),
	            "Category column should NOT exist in Skills page");

	    softassert.assertAll();
	}


	// ------------------------------------------------------------

	@Test(priority = 6)
	public void disable_Description_and_Validate_On_Category_Page() {

	    helper.visitTOKRAModuleSetting();
	    utils.waitTillShimmerDisappear();

	    if (kRAModuleSectionPage.isKRADescriptionEnabled()) {
	        kRAModuleSectionPage.toggleKRADescription();
	        kRAModuleSectionPage.clickSaveIcon();
	        softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
	        utils.waitTillAlertDisappear();
	    }

	    helper.visitTOKRAModuleSetting();
	    utils.waitTillShimmerDisappear();
	    softassert.assertFalse(kRAModuleSectionPage.isKRADescriptionEnabled(),
	            "Description toggle should be disabled");

	    helper.visitToCategory();
	    utils.waitTillShimmerDisappear();

	    softassert.assertFalse(utils.displayCheck(categoryPage.KraDescriptionColumn),
	            "Description column should NOT exist on category list");

	    categoryPage.clickAddCategory();
	    utils.waitTillShimmerDisappear();

	    softassert.assertFalse(utils.displayCheck(categoryPage.KraDescriptionInput),
	            "Description field should NOT exist on add category page");

	    softassert.assertAll();
	}


	// ------------------------------------------------------------

	@Test(priority = 7)
	public void disable_Target_and_Validate_On_Goal_And_Skill_Page() throws InterruptedException {

	    helper.visitTOKRAModuleSetting();
	    utils.waitTillShimmerDisappear();

	    if (kRAModuleSectionPage.isTargetEnabled()) {
	        kRAModuleSectionPage.toggleTarget();
	        kRAModuleSectionPage.clickSaveIcon();
	        softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
	        utils.waitTillAlertDisappear();
	    }

	    helper.visitTOKRAModuleSetting();
	    utils.waitTillShimmerDisappear();
	    softassert.assertFalse(kRAModuleSectionPage.isTargetEnabled(),
	            "Target toggle should be disabled");

	    helper.visitToGoals();
	    utils.waitTillShimmerDisappear();
	    

	    softassert.assertFalse(utils.displayCheck(goalPage.targetColumn),
	            "Target column should NOT exist in Goal page");

	    goalPage.clickAddGoalDropdown();
	    goalPage.clickAddGoals();

	    softassert.assertFalse(utils.displayCheck(goalPage.targetInput),
	            "Target field should NOT exist on Add Goal page");

	    helper.visitToCompetencyAndSkills();
	    utils.waitTillShimmerDisappear();
	    softassert.assertFalse(utils.displayCheck(compentencySkillsPage.targetColumn),
	            "Target column should NOT exist in Skills page");

	    compentencySkillsPage.clickAddSkillDropdown();
	    compentencySkillsPage.clickAddSkills();

	    softassert.assertFalse(utils.displayCheck(compentencySkillsPage.targetInput),
	            "Target field should NOT exist on Add Skill page");

	    softassert.assertAll();
	}


	// ------------------------------------------------------------

	@Test(priority = 8)
	public void disable_Weight_and_Validate_On_KRA_Goal_And_Skill_Page() throws InterruptedException {

	    helper.visitTOKRAModuleSetting();
	    utils.waitTillShimmerDisappear();
	    Thread.sleep(2000);

	    if (kRAModuleSectionPage.isWeightageEnabled()) {
	        kRAModuleSectionPage.toggleWeightage();
	        kRAModuleSectionPage.clickSaveIcon();
	        softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
	        utils.waitTillAlertDisappear();
	    }

	    helper.visitTOKRAModuleSetting();
	    utils.waitTillShimmerDisappear();
	    softassert.assertFalse(kRAModuleSectionPage.isWeightageEnabled(),
	            "Weightage toggle should be disabled");

	    helper.visitToKRAs();
	    utils.waitTillShimmerDisappear();

	    softassert.assertFalse(utils.displayCheck(kRAPage.weightageColumn,2),
	            "Weight column should NOT exist in KRA page");

	    kRAPage.clickAddKRADropdown();
	    kRAPage.clickAddKRA();

	    softassert.assertFalse(utils.displayCheck(kRAPage.weightageInput,2),
	            "Weight field should NOT exist on Add KRA page");

	    helper.visitToGoals();
	    utils.waitTillShimmerDisappear();

	    softassert.assertFalse(utils.displayCheck(goalPage.weightageColumn,2),
	            "Weight column should NOT exist in Goal page");

	    goalPage.clickAddGoalDropdown();
	    goalPage.clickAddGoals();

	    softassert.assertFalse(utils.displayCheck(goalPage.weightageInput,2),
	            "Weight field should NOT exist on Add Goal page");

	    helper.visitToCompetencyAndSkills();
	    utils.waitTillShimmerDisappear();
	    

	    softassert.assertFalse(utils.displayCheck(compentencySkillsPage.weightColumn,3),
	            "Weight column should NOT exist in Skills page");

	    compentencySkillsPage.clickAddSkillDropdown();
	    compentencySkillsPage.clickAddSkills();

	    softassert.assertFalse(utils.displayCheck(compentencySkillsPage.weightageInput,2),
	            "Weight field should NOT exist on Add Skill page");

	    softassert.assertAll();
	}
	
	
	


	@AfterClass(alwaysRun = true)
	public void tearDown() {
		getDriver().quit();
	}

}
