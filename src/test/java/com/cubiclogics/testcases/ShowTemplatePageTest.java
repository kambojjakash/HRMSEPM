package com.cubiclogics.testcases;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.AssignTemplatePageObject;
import com.cubiclogics.pageobjects.GlobalTemplatesPageObject;
import com.cubiclogics.pageobjects.MyTemplatePageObject;
import com.cubiclogics.pageobjects.PraisePageObject;
import com.cubiclogics.pageobjects.SettingsPageObject;
import com.cubiclogics.pageobjects.ShowTemplatePageObject;
import com.cubiclogics.pageobjects.SideNavPanelPageObject;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

public class ShowTemplatePageTest extends Base {

	public ShowTemplatePageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	private Helper helper;
	LoginPageTest loginpagetest;
	Utils utils;
	DetailListReader detaillistreader;
	SoftAssert softassert = new SoftAssert();
	HashMap<String, String> ratingdata;
	ShowTemplatePageObject showTemplatePage;
	SideNavPanelPageObject sideNavPanelPage;
	private GlobalTemplatesPageObject globalTemplatesPage;
	private MyTemplatePageObject myTemplatePage;
	private AssignTemplatePageObject assignTemplatePage;
	


	@BeforeClass
	public void setUp() throws IOException, InterruptedException {

		launchBrowser();
		loginpagetest = new LoginPageTest();

		loginpagetest.loginToApplication(getDriver());
		utils = new Utils(getDriver());
		this.helper = new Helper(getDriver());
		detaillistreader = new DetailListReader(getDriver());
		showTemplatePage = new ShowTemplatePageObject(getDriver());
		sideNavPanelPage = new SideNavPanelPageObject(getDriver());
		globalTemplatesPage = new GlobalTemplatesPageObject(getDriver());
		myTemplatePage = new MyTemplatePageObject(getDriver());
		assignTemplatePage = new AssignTemplatePageObject(getDriver());
		
	}

	@Test
	public void enable_JobTitle_Toggle_And_validate() throws InterruptedException {

		helper.visitShowTemplate();
		utils.waitTillShimmerDisappear();
		if (!showTemplatePage.isJobTitleEnabled()) {
			showTemplatePage.toggleJobTitle();
			showTemplatePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		}

		helper.visitShowTemplate();
		utils.waitTillShimmerDisappear();
		softassert.assertTrue(showTemplatePage.isJobTitleEnabled(), "Job title toggle is not enabled");
		helper.visitAdministration();
		Thread.sleep(2000);
//		softassert.assertTrue(utils.displayLocaterCheck(sideNavPanelPage.jobTitlesButton),
//				"Job Title is not displaying in side navigation panel");

		helper.visitToTemplates();
		utils.waitTillShimmerDisappear();
		globalTemplatesPage.clickAddTemplate();
		Thread.sleep(2000);
		softassert.assertTrue(utils.displayCheck(globalTemplatesPage.jobTitleInput),
				"Job Title is not displaying on global template page");
		helper.clickcloseSecondPanel();
		myTemplatePage.clickMyTemplateTab();
		myTemplatePage.clickAddTemplate();
		Thread.sleep(2000);
		softassert.assertTrue(utils.displayCheck(myTemplatePage.jobTitleDropdown),
				"Job Title dropdwon is not displaying on my template page");

		softassert.assertAll();

	}

	@Test
	public void enable_Department_Toggle_And_validate() throws InterruptedException {

		helper.visitShowTemplate();
		utils.waitTillShimmerDisappear();

		if (!showTemplatePage.isDepartmentEnabled()) {
			showTemplatePage.toggleDepartment();
			showTemplatePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Action completed alert is not displayed");
		}

		helper.visitShowTemplate();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);
		softassert.assertTrue(showTemplatePage.isDepartmentEnabled(), "Department toggle is not enabled");

		helper.visitAdministration();
		Thread.sleep(2000);
//		softassert.assertTrue(utils.displayLocaterCheck(sideNavPanelPage.departmentsButton),
//				"Department is not displaying in side navigation panel");

		helper.visitToTemplates();
		utils.waitTillShimmerDisappear();
		globalTemplatesPage.clickAddTemplate();
		Thread.sleep(2000);
		softassert.assertTrue(utils.displayCheck(globalTemplatesPage.departmentInput),
				"Department is not displaying on global template page");

		helper.clickcloseSecondPanel();
		myTemplatePage.clickMyTemplateTab();
		myTemplatePage.clickAddTemplate();
		Thread.sleep(2000);
		softassert.assertTrue(utils.displayCheck(myTemplatePage.departmentDropdown),
				"Department dropdown is not displaying on my template page");

		softassert.assertAll();
	}

	@Test
	public void enable_Location_Toggle_And_validate() throws InterruptedException {

		helper.visitShowTemplate();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);

		if (!showTemplatePage.isLocationEnabled()) {
			showTemplatePage.toggleLocation();
			showTemplatePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Action completed alert is not displayed");
		}

		helper.visitShowTemplate();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);
		softassert.assertTrue(showTemplatePage.isLocationEnabled(), "Location toggle is not enabled");

		helper.visitAdministration();
		Thread.sleep(2000);
//		softassert.assertTrue(utils.displayLocaterCheck(sideNavPanelPage.locationsButton),
//				"Location is not displaying in side navigation panel");

		helper.visitToTemplates();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);
		globalTemplatesPage.clickAddTemplate();
		softassert.assertTrue(utils.displayCheck(globalTemplatesPage.locationInput),
				"Location is not displaying on global template page");

		helper.clickcloseSecondPanel();
		myTemplatePage.clickMyTemplateTab();
		myTemplatePage.clickAddTemplate();
		Thread.sleep(2000);
		softassert.assertTrue(utils.displayCheck(myTemplatePage.locationDropdown),
				"Location dropdown is not displaying on my template page");

		softassert.assertAll();
	}

	@Test
	public void enable_Company_Toggle_And_validate() throws InterruptedException {

		helper.visitShowTemplate();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);

		if (!showTemplatePage.isCompanyEnabled()) {
			showTemplatePage.toggleCompany();
			showTemplatePage.clickSave();

			softassert.assertTrue(utils.actionompletedalert(), "Action completed alert is not displayed");
		}

		helper.visitShowTemplate();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);
		softassert.assertTrue(showTemplatePage.isCompanyEnabled(), "Company toggle is not enabled");

		helper.visitToTemplates();
		utils.waitTillShimmerDisappear();
		globalTemplatesPage.clickAddTemplate();
		Thread.sleep(2000);
		softassert.assertTrue(utils.displayCheck(globalTemplatesPage.companyInput),
				"Company is not displaying on global template page");

		helper.clickcloseSecondPanel();
		myTemplatePage.clickMyTemplateTab();
		myTemplatePage.clickAddTemplate();
		Thread.sleep(2000);
		softassert.assertTrue(utils.displayCheck(myTemplatePage.companyDropdown),
				"Company dropdown is not displaying on my template page");

		softassert.assertAll();
	}

	@Test
	public void disable_JobTitle_Toggle_And_validate() throws InterruptedException {

		helper.visitShowTemplate();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);

		if (showTemplatePage.isJobTitleEnabled()) {
			showTemplatePage.toggleJobTitle();
			showTemplatePage.clickSave();
			softassert.assertTrue(utils.actionompletedalert(), "Action completed alert is not displayed");
		}

		helper.visitShowTemplate();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);
		softassert.assertFalse(showTemplatePage.isJobTitleEnabled(), "Job Title toggle is still enabled");

		helper.visitAdministration();
//		softassert.assertFalse(utils.displayLocaterCheck(sideNavPanelPage.jobTitlesButton),
//				"Job Title is still displaying in side navigation panel");

		helper.visitToTemplates();
		utils.waitTillShimmerDisappear();
		globalTemplatesPage.clickAddTemplate();
		Thread.sleep(2000);
		softassert.assertFalse(utils.displayCheck(globalTemplatesPage.jobTitleInput),
				"Job Title is still displaying on global template page");

		helper.clickcloseSecondPanel();
		myTemplatePage.clickMyTemplateTab();
		myTemplatePage.clickAddTemplate();
		Thread.sleep(2000);
		softassert.assertFalse(utils.displayCheck(myTemplatePage.jobTitleDropdown),
				"Job Title dropdown is still displaying on my template page");

		softassert.assertAll();
	}

	@Test
	public void disable_Department_Toggle_And_validate() throws InterruptedException {

		helper.visitShowTemplate();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);
		if (showTemplatePage.isDepartmentEnabled()) {
			showTemplatePage.toggleDepartment();
			showTemplatePage.clickSave();
			softassert.assertTrue(utils.actionompletedalert(), "Action completed alert is not displayed");
		}

		helper.visitShowTemplate();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);
		softassert.assertFalse(showTemplatePage.isDepartmentEnabled(), "Department toggle is still enabled");

		helper.visitAdministration();
		Thread.sleep(2000);
//		softassert.assertFalse(utils.displayLocaterCheck(sideNavPanelPage.departmentsButton),
//				"Department is still displaying in side navigation panel");

		helper.visitToTemplates();
		utils.waitTillShimmerDisappear();
		globalTemplatesPage.clickAddTemplate();
		Thread.sleep(2000);
		softassert.assertFalse(utils.displayCheck(globalTemplatesPage.departmentInput),
				"Department is still displaying on global template page");

		helper.clickcloseSecondPanel();
		myTemplatePage.clickMyTemplateTab();
		myTemplatePage.clickAddTemplate();
		Thread.sleep(2000);
		softassert.assertFalse(utils.displayCheck(myTemplatePage.departmentDropdown),
				"Department dropdown is still displaying on my template page");

		softassert.assertAll();
	}

	@Test
	public void disable_Location_Toggle_And_validate() throws InterruptedException {

		helper.visitShowTemplate();
		
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);

		if (showTemplatePage.isLocationEnabled()) {
			showTemplatePage.toggleLocation();
			showTemplatePage.clickSave();
			softassert.assertTrue(utils.actionompletedalert(), "Action completed alert is not displayed");
		}

		helper.visitShowTemplate();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);
		softassert.assertFalse(showTemplatePage.isLocationEnabled(), "Location toggle is still enabled");

		helper.visitAdministration();
		Thread.sleep(2000);
//		softassert.assertFalse(utils.displayLocaterCheck(sideNavPanelPage.locationsButton),
//				"Location is still displaying in side navigation panel");

		helper.visitToTemplates();
		utils.waitTillShimmerDisappear();
		globalTemplatesPage.clickAddTemplate();
		Thread.sleep(2000);
		softassert.assertFalse(utils.displayCheck(globalTemplatesPage.locationInput),
				"Location is still displaying on global template page");

		helper.clickcloseSecondPanel();
		myTemplatePage.clickMyTemplateTab();
		myTemplatePage.clickAddTemplate();
		Thread.sleep(2000);
		softassert.assertFalse(utils.displayCheck(myTemplatePage.locationDropdown),
				"Location dropdown is still displaying on my template page");

		softassert.assertAll();
	}

	@Test
	public void disable_Company_Toggle_And_validate() throws InterruptedException {

		helper.visitShowTemplate();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);

		if (showTemplatePage.isCompanyEnabled()) {
			showTemplatePage.toggleCompany();
			showTemplatePage.clickSave();
			softassert.assertTrue(utils.actionompletedalert(), "Action completed alert is not displayed");
		}

		helper.visitShowTemplate();
		utils.waitTillShimmerDisappear();
		softassert.assertFalse(showTemplatePage.isCompanyEnabled(), "Company toggle is still enabled");

		helper.visitToTemplates();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);
		globalTemplatesPage.clickAddTemplate();
		softassert.assertFalse(utils.displayCheck(globalTemplatesPage.companyInput),
				"Company is still displaying on global template page");

		helper.clickcloseSecondPanel();
		myTemplatePage.clickMyTemplateTab();
		myTemplatePage.clickAddTemplate();
		Thread.sleep(2000);
		softassert.assertFalse(utils.displayCheck(myTemplatePage.companyDropdown),
				"Company dropdown is still displaying on my template page");

		softassert.assertAll();
	}
	
	
	@AfterClass (alwaysRun = true)
	public void tearDown() {

		if (getDriver() != null)
			getDriver().quit();
		System.out.println("Admin view Driver quited");}

	
}

