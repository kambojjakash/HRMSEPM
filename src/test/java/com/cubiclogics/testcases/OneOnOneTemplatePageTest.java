package com.cubiclogics.testcases;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.AppraisalCyclePageObject;
import com.cubiclogics.pageobjects.GeneralSettingsPageObject;
import com.cubiclogics.pageobjects.ModulesPageObject;
import com.cubiclogics.pageobjects.OneOnOnePageObject;
import com.cubiclogics.pageobjects.OneOnOneTemplatePageObject;
import com.cubiclogics.pageobjects.SettingsPageObject;
import com.cubiclogics.pageobjects.SideNavPanelPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

@Listeners(listeners.TestListener.class)
public class OneOnOneTemplatePageTest extends Base {

	public OneOnOneTemplatePageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	OneOnOneTemplatePageObject templatePage;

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
	ModulesPageObject modulePage;
	private OneOnOnePageObject oneOnOnePage;
	String oneOnOneTemplateName;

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
		modulePage = new ModulesPageObject(getDriver());
		templatePage = new OneOnOneTemplatePageObject(getDriver());
		appraisalcycledata = new HashMap<String, String>();
		loginpagetest.loginToApplication(getDriver());
		oneOnOnePage = new OneOnOnePageObject(getDriver());

		helper.visitModulePage();

		Thread.sleep(3000);

		if (!modulePage.isOneOnOneToggleOn()) {
			modulePage.toggleOneOnOne();
			modulePage.clickSave();

			Assert.assertTrue(utils.actionompletedalert(), "Action completed alert not shown");
			utils.waitTillAlertDisappear();
		}

	}

//	@Test
//	public void fillOneOnOneTemplateForm() throws InterruptedException {
//		helper.visitToOneOnOneTemplate();
//		templatePage.clickCreateNewTemplateButton();
//		String oneOnOneTemplateName = "1:1 Template" + RandomStringUtils.randomAlphabetic(10);
//		String talkingpointText = "Talking Point" + RandomStringUtils.randomAlphabetic(10);
//		String actionpointText = "Action Point" + RandomStringUtils.randomAlphabetic(10);
//		String sectionpointText = "New action Point" + RandomStringUtils.randomAlphabetic(10);
//		String notesText = "Notes" + RandomStringUtils.randomAlphabetic(10);
//
//		templatePage.enterTemplateName(oneOnOneTemplateName);
//
//		// Fill Talking Point(s)
//		templatePage.enterTalkingPointtext(talkingpointText);
//
//		// Fill Action Point(s)
//		templatePage.enterActionPointtext(actionpointText);
//
//		// Fill New Section Talking Point(s)
//		templatePage.clickNewPointSectionPointPlusIcon();
//		templatePage.enterNewSectionTalkingPointtext(sectionpointText);
//
//		// Fill Notes\
//		Thread.sleep(2000);
//		templatePage.enterNotes(notesText);
//
//		// Click on the 'Create' button to submit the form
//		templatePage.clickCreateButton();
//
//		softassert.assertTrue(utils.actionompletedalert(), "Action completed alert not shown");
//		utils.waitTillAlertDisappear();
//		Thread.sleep(2000);
//		templatePage.enterSearchTemplateName(oneOnOneTemplateName);
//		Thread.sleep(2000);
//
//		String addedTemplateName = detaillistreader
//				.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneTemplatePageId.getKey(), 1, "Name");
//
//		softassert.assertEquals(addedTemplateName, oneOnOneTemplateName,
//				"One on One Template Name is not matching in detail list");
//		Thread.sleep(2000);
//
//		utils.clickFirstRowPencilIcon2(ConfigProp.OneonOneTemplatePageId.getKey());// Wait for the action to complete
//																					// (use appropriate wait conditions
//		Thread.sleep(2000); // in production)
//
//		softassert.assertEquals(templatePage.getUpdateTemplateName(), oneOnOneTemplateName);
//
//		softassert.assertEquals(templatePage.getTalkingPointValue(), talkingpointText);
//
//		softassert.assertEquals(templatePage.getActionPointValue(), actionpointText);
//
//		softassert.assertEquals(templatePage.getSectionTalkingPointValue(), sectionpointText);
//
//		softassert.assertEquals(templatePage.getUpdateNotesText(), notesText);
//
//		softassert.assertAll();
//
//	}

	@Test(priority = 1)
	public void fill_OneOnOneTemplateForm_And_Validate_On_OneOnOne_ScheduleMeetingPage() throws InterruptedException {
		helper.visitToOneOnOneTemplate();
		templatePage.clickCreateNewTemplateButton();
		oneOnOneTemplateName = "1:1 Template" + RandomStringUtils.randomAlphabetic(10);
		String talkingpointText = "Talking Point" + RandomStringUtils.randomAlphabetic(10);
		String actionpointText = "Action Point" + RandomStringUtils.randomAlphabetic(10);
		String sectionpointText = "New action Point" + RandomStringUtils.randomAlphabetic(10);
		String notesText = "Notes" + RandomStringUtils.randomAlphabetic(10);

		templatePage.enterTemplateName(oneOnOneTemplateName);

		// Fill Talking Point(s)
		templatePage.enterTalkingPointtext(talkingpointText);

		// Fill Action Point(s)
		templatePage.enterActionPointtext(actionpointText);

		// Fill New Section Talking Point(s)
		templatePage.clickNewPointSectionPointPlusIcon();
		templatePage.enterNewSectionTalkingPointtext(sectionpointText);

		// Fill Notes\
		Thread.sleep(2000);
		templatePage.enterNotes(notesText);

		// Click on the 'Create' button to submit the form
		templatePage.clickCreateButton();

		softassert.assertTrue(utils.actionompletedalert(), "Action completed alert not shown");
		utils.waitTillAlertDisappear();
		Thread.sleep(2000);
		templatePage.enterSearchTemplateName(oneOnOneTemplateName);
		Thread.sleep(2000);

		String addedTemplateName = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneTemplatePageId.getKey(), 1, "Name");

		softassert.assertEquals(addedTemplateName, oneOnOneTemplateName,
				"One on One Template Name is not matching in detail list");
		Thread.sleep(2000);

		utils.clickFirstRowPencilIcon2(ConfigProp.OneonOneTemplatePageId.getKey());// Wait for the action to complete
																					// (use appropriate wait conditions
		Thread.sleep(2000); // in production)

		softassert.assertEquals(templatePage.getUpdateTemplateName(), oneOnOneTemplateName);

		softassert.assertEquals(templatePage.getTalkingPointValue(), talkingpointText);

		softassert.assertEquals(templatePage.getActionPointValue(), actionpointText);

		softassert.assertEquals(templatePage.getSectionTalkingPointValue(), sectionpointText);

		softassert.assertEquals(templatePage.getUpdateNotesText(), notesText);

		helper.visitToOneOnOneMeetings();

		utils.waitTillShimmerDisappear2();
		oneOnOnePage.clickNewMeetingButton();
		Thread.sleep(2000);
		oneOnOnePage.clickMeetingTemplateDropdown();
		softassert.assertTrue(utils.verifyDropDownListItems(addedTemplateName),
				"Added 1:1 template is not appeared on the Schedule 1:1 page");

		softassert.assertAll();

	}

	@Test(dependsOnMethods = "fill_OneOnOneTemplateForm_And_Validate_On_OneOnOne_ScheduleMeetingPage", priority = 2)
	public void 
	Edit_OneOnOne_Template_And_Validate_On_OneOnOne_ScheduleMeetingPage() throws InterruptedException {

		helper.visitToOneOnOneTemplate();
		templatePage.clickCreateNewTemplateButton();
		utils.waitTillShimmerDisappear2();
		templatePage.enterSearchTemplateName(oneOnOneTemplateName);
		Thread.sleep(2000);
		utils.clickFirstRowPencilIcon2(ConfigProp.OneonOneTemplatePageId.getKey());// Wait for the action to complete
		// (use appropriate wait conditions
		Thread.sleep(2000); // in production)

//		if (utils.detailListCountofFirstPage(ConfigProp.OneonOneTemplatePageId.getKey()).size()<=0) {
//			throw new SkipException("Skipping this test case");
//		}
//
//		helper.visitToOneOnOneTemplate();
//		templatePage.clickCreateNewTemplateButton();
		String editedoneOnOneTemplateName = "Edit 1:1 Template" + RandomStringUtils.randomAlphabetic(10);
		String talkingpointText = "Edit Talking Point" + RandomStringUtils.randomAlphabetic(10);
		String actionpointText = "Edit  Action Point" + RandomStringUtils.randomAlphabetic(10);
		String sectionpointText = "Edit New action Point" + RandomStringUtils.randomAlphabetic(10);
		String notesText = "Edit Notes" + RandomStringUtils.randomAlphabetic(10);

		templatePage.editUpdateTemplateName(editedoneOnOneTemplateName);

		// Fill Talking Point(s)
		templatePage.editTalkingPointValue(talkingpointText);

		// Fill Action Point(s)
		templatePage.editActionPointValue(actionpointText);

		// Fill New Section Talking Point(s)
		// templatePage.clickNewPointSectionPointPlusIcon();
		templatePage.editSectionTalkingPointValue(sectionpointText);

		// Fill Notes\
		Thread.sleep(2000);
		templatePage.editUpdateNotes(notesText);

		// Click on the 'Create' button to submit the form
		templatePage.clickUpdateButton();

		softassert.assertTrue(utils.actionompletedalert(), "Action completed alert not shown");
		utils.waitTillAlertDisappear();
		Thread.sleep(2000);
		templatePage.enterSearchTemplateName(editedoneOnOneTemplateName);
		Thread.sleep(2000);

		String addedTemplateName = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneTemplatePageId.getKey(), 1, "Name");

		softassert.assertEquals(addedTemplateName, editedoneOnOneTemplateName,
				"One on One Template Name is not matching in detail list");
		Thread.sleep(2000);

		utils.clickFirstRowPencilIcon2(ConfigProp.OneonOneTemplatePageId.getKey());// Wait for the action to complete
																					// (use appropriate wait conditions
		Thread.sleep(2000); // in production)

		softassert.assertEquals(templatePage.getUpdateTemplateName(), editedoneOnOneTemplateName,"Edited template is not matching on edit template page");

		softassert.assertEquals(templatePage.getTalkingPointValue(), talkingpointText,"Edited Talking point  is not matching on edit template page");

		softassert.assertEquals(templatePage.getActionPointValue(), actionpointText,"Edited Action point is not matching on edit template page");

		softassert.assertEquals(templatePage.getSectionTalkingPointValue(), sectionpointText,"Edited section point is not matching on edit template page");

		softassert.assertEquals(templatePage.getUpdateNotesText(), notesText,"Edited notes are not matching on edit template page");

		helper.visitToOneOnOneMeetings();

		utils.waitTillShimmerDisappear2();
		oneOnOnePage.clickNewMeetingButton();
		Thread.sleep(2000);
		oneOnOnePage.clickMeetingTemplateDropdown();
		softassert.assertTrue(utils.verifyDropDownListItems(editedoneOnOneTemplateName),
				"Edit 1:1 template is not appeared on the Schedule 1:1 meeting page");

		softassert.assertAll();

	}

	@Test(priority = 3)
	public void delete_One_On_One_Template_And_Validate() throws InterruptedException {
		helper.visitToOneOnOneTemplate();
		utils.waitTillShimmerDisappear2();

		Thread.sleep(2000);
		if (utils.detailListCountofFirstPage(ConfigProp.OneonOneTemplatePageId.getKey()).size() <= 0) {
			throw new SkipException("Skipping this test case");
		}

		String deleteOneonOneTemplate = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.OneonOneTemplatePageId.getKey(), 1, "Name");
		utils.clickFirstRowDeleteIcon(ConfigProp.OneonOneTemplatePageId.getKey());
		utils.clickConfirmButton2();
		softassert.assertTrue(utils.actionompletedalert(), "One on One template should be deleted successfully");
		utils.waitTillAlertDisappear();
		templatePage.enterSearchTemplateName(deleteOneonOneTemplate);
		Thread.sleep(2000);
		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.OneonOneTemplatePageId.getKey()), "no data available",
				"Template should be deleted");
		
		helper.visitToOneOnOneMeetings();

		utils.waitTillShimmerDisappear2();
		oneOnOnePage.clickNewMeetingButton();
		Thread.sleep(2000);
		oneOnOnePage.clickMeetingTemplateDropdown();
		softassert.assertFalse(utils.verifyDropDownListItems(deleteOneonOneTemplate),
				"Deleted 1:1 template is exist on the Schedule 1:1 meeting page");

		softassert.assertAll();

	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@AfterClass
	public void tearDown() {
		getDriver().quit();
	}

}
