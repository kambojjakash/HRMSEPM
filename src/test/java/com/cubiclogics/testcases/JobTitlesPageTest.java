package com.cubiclogics.testcases;

import java.io.IOException;
import java.util.HashMap;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.interactions.Actions;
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
import com.cubiclogics.pageobjects.JobTitlesPageObject;
import com.cubiclogics.pageobjects.ShowTemplatePageObject;
import com.cubiclogics.pageobjects.SideNavPanelPageObject;
import com.cubiclogics.pageobjects.UserPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

@Listeners(listeners.TestListener.class)
public class JobTitlesPageTest extends Base {

	Helper helper;
	Actions actions;
	Utils utils;
	LoginPageTest loginpagetest;
	JobTitlesPageObject jobtitlespageobject;
	SideNavPanelPageObject sidnavpanelpageobject;
	UserPageObject userpageobject;
	DetailListReader detaillistreader;
	ShowTemplatePageObject showTemplatePage;

	HashMap<String, String> titledata;

	public JobTitlesPageTest() throws IOException {
		super();
	}

	@BeforeClass
	public void Browser_Launch_And_Login(ITestContext context) throws IOException, InterruptedException {
		launchBrowser();
		context.setAttribute("WebDriver", getDriver());
		sidnavpanelpageobject = new SideNavPanelPageObject(getDriver());
		jobtitlespageobject = new JobTitlesPageObject(getDriver());
		utils = new Utils(getDriver());
		loginpagetest = new LoginPageTest();
		userpageobject = new UserPageObject(getDriver());
		detaillistreader = new DetailListReader(getDriver());
		helper = new Helper(getDriver());
		actions = new Actions(getDriver());
		showTemplatePage = new ShowTemplatePageObject(getDriver());

		titledata = new HashMap<String, String>();
		loginpagetest.loginToApplication(getDriver());
		
		
		helper.visitShowTemplate();
		Thread.sleep(2000);
		if (!showTemplatePage.isJobTitleEnabled()) {
			showTemplatePage.toggleJobTitle();
			showTemplatePage.clickSave();
		//	softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}
		
		
		
		
	}

	@Test(priority = 1, description = "Fill Job Title Form and Validate in Title List", dataProvider = "title status")
	public void fill_Title_Validate_In_TitleList(String status) throws InterruptedException {

		helper.visitToJobTitles();
		utils.waitTillShimmerDisappear2();
		jobtitlespageobject.clickAddTitle();
		String titleInput = RandomStringUtils.randomAlphabetic(10);
		jobtitlespageobject.enterTitle(titleInput);

		if (status.equalsIgnoreCase("active")) {
			if (!jobtitlespageobject.isActiveToggleEnabled()) {
				jobtitlespageobject.clickActiveToggle();
			}
		}
		if (status.equalsIgnoreCase("inactive")) {
			if (jobtitlespageobject.isActiveToggleEnabled()) {
				jobtitlespageobject.clickActiveToggle();
			}
		}
		jobtitlespageobject.clickSave();
		softassert.assertTrue(utils.actionompletedalert(), "Successful alert is not displayed successfully");
		utils.waitTillAlertDisappear();

		jobtitlespageobject.enterNameColumnSearch(titleInput);
		Thread.sleep(2000);
		String titlename = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.JobTitlePageId.getKey(), 1,
				"Name");
		softassert.assertEquals(titlename, titleInput, "Title not created successfully");

		utils.clickFirstRowPencilIcon(ConfigProp.JobTitlePageId.getKey());
		Thread.sleep(2000);
		if (status.equalsIgnoreCase("active")) {
			softassert.assertTrue(jobtitlespageobject.isActiveToggleEnabledEditPage(), "Title should be active");
		}
		if (status.equalsIgnoreCase("inactive")) {
			softassert.assertFalse(jobtitlespageobject.isActiveToggleEnabledEditPage(), "Title should be inactive");
		}
		softassert.assertAll();
	}

	@DataProvider(name = "title status")
	public Object[][] titleSyncDataProvider() {
		return new Object[][] { { "active" }, { "inactive" } };
	}

	@Test(priority = 2)
	public void edit_Title_Validate_In_TitleList() throws InterruptedException {
		helper.visitToJobTitles();
		utils.waitTillShimmerDisappear2();
		if (utils.detailListCountofFirstPage(ConfigProp.JobTitlePageId.getKey()).size() <= 1) {
			try {
				jobtitlespageobject.clickSyncFromM365();
				userpageobject.clickOk();
				softassert.assertTrue(utils.actionocmpletedalertForSyncFuntionality(), "Full sync failed");
				utils.waitTillAlertDisappear();
			} catch (Exception e) {
				throw new SkipException("Skipping this test due to no data available");
			}
		}
		String titleInput = RandomStringUtils.randomAlphabetic(10);
		utils.clickFirstRowPencilIcon(ConfigProp.JobTitlePageId.getKey());
		jobtitlespageobject.enterEditTitle(titleInput);

		Thread.sleep(2000);
		jobtitlespageobject.clickUpdate();
		softassert.assertTrue(utils.actionompletedalert(), "Successful alert is not displayed successfully");
		utils.waitTillAlertDisappear();

		jobtitlespageobject.enterNameColumnSearch(titleInput);
		Thread.sleep(2000);

		String titlename = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.JobTitlePageId.getKey(), 1,
				"Name");
		softassert.assertEquals(titlename, titleInput, "Title not updated successfully");
		softassert.assertAll();
	}

	@Test(priority = 3)
	public void delete_Title_Validate_Removal() throws IOException, InterruptedException {
		helper.visitToJobTitles();
		utils.waitTillShimmerDisappear2();
		if (utils.detailListCountofFirstPage(ConfigProp.JobTitlePageId.getKey()).size() <= 1) {
			try {
				jobtitlespageobject.clickSyncFromM365();
				userpageobject.clickOk();
				softassert.assertTrue(utils.actionocmpletedalertForSyncFuntionality(), "Full sync failed");
			} catch (Exception e) {
				throw new SkipException("Skipping this test due to no data available");
			}
		}
		String titlename = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.JobTitlePageId.getKey(), 1,
				"Name");
		utils.clickFirstRowDeleteIcon2(ConfigProp.JobTitlePageId.getKey());
		utils.clickConfirmButton();
		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		utils.waitTillAlertDisappear();
		titledata.put("titlename", titlename);
		jobtitlespageobject.enterNameColumnSearch(titledata.get("titlename"));
		Thread.sleep(2000);
		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.JobTitlePageId.getKey()), "no data available");
		softassert.assertAll();
	}

	@Test(priority = 4)
	public void full_Sync_Titles() {
		helper.visitToJobTitles();

		utils.waitTillAlertDisappear();
		jobtitlespageobject.clickSyncFromM365();
		userpageobject.clickOk();
		softassert.assertTrue(utils.actionocmpletedalertForSyncFuntionality(), "Full sync failed");
		softassert.assertAll();
	}

	@AfterClass
	public void tearDown() {
		getDriver().quit();
	}
}
