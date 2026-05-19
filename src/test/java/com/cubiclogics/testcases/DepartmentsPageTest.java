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
import com.cubiclogics.pageobjects.DepartmentsPageObject;
import com.cubiclogics.pageobjects.SettingsPageObject;
import com.cubiclogics.pageobjects.ShowTemplatePageObject;
import com.cubiclogics.pageobjects.SideNavPanelPageObject;
import com.cubiclogics.pageobjects.UserPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

@Listeners(listeners.TestListener.class)
public class DepartmentsPageTest extends Base {

	Helper helper;
	Actions actions;
	Utils utils;
	LoginPageTest loginpagetest;
	DepartmentsPageObject departmentspageobject;
	SideNavPanelPageObject sidnavpanelpageobject;
	UserPageObject userpageobject;
	DetailListReader detaillistreader;
	SettingsPageObject projectpageobject;
	HashMap<String, String> departmentdata;
	ShowTemplatePageObject showTemplatePage;

	public DepartmentsPageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	@BeforeClass
	public void Browser_Launch_And_Login(ITestContext context) throws IOException, InterruptedException {

		launchBrowser();
		// WebDriver driver = getDriver();
		context.setAttribute("WebDriver", getDriver());
		sidnavpanelpageobject = new SideNavPanelPageObject(getDriver());
		departmentspageobject = new DepartmentsPageObject(getDriver());
		utils = new Utils(getDriver());
		loginpagetest = new LoginPageTest();
		userpageobject = new UserPageObject(getDriver());
		detaillistreader = new DetailListReader(getDriver());
		helper = new Helper(getDriver());
		actions = new Actions(getDriver());
		actions = new Actions(getDriver());
		departmentdata = new HashMap<String, String>();
		showTemplatePage = new ShowTemplatePageObject(getDriver());
		loginpagetest.loginToApplication(getDriver());

		helper.visitShowTemplate();
		Thread.sleep(2000);

		if (!showTemplatePage.isDepartmentEnabled()) {
			showTemplatePage.toggleDepartment();
			showTemplatePage.clickSave();
			utils.waitTillAlertDisappear();
		}
	}

	@Test(priority = 1, description = "Fill Department Form and Validate in Department List", dataProvider = "department status")
	public void fill_Department_Validate_In_DepartmentList(String status) throws InterruptedException {
		helper.visitToDepartment();
		utils.waitTillShimmerDisappear2();
		departmentspageobject.clickAddDepartment();
		String departmentInput = RandomStringUtils.randomAlphabetic(10);
		departmentspageobject.enterDepartmentName(departmentInput);

		if (status.equalsIgnoreCase("ative")) {
			if (departmentspageobject.isActiveToggleEnabled() == false) {
				departmentspageobject.clickActiveToggle();
			}
		}

		if (status.equalsIgnoreCase("inative")) {
			if (departmentspageobject.isActiveToggleEnabled() == true) {
				departmentspageobject.clickActiveToggle();
			}
		}
		departmentspageobject.clickSaveButton();
		softassert.assertTrue(utils.actionompletedalert(), "Successful alert is not displayedsuccessfully");
		utils.waitTillAlertDisappear();

		departmentspageobject.enterNameInSearchBox(departmentInput);
		Thread.sleep(2000);
		String departmentname = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.DepartmeentPageId.getKey(),
				1, "Name");
		softassert.assertEquals(departmentname, departmentInput, "Department not created successfully");

		utils.clickFirstRowPencilIcon(ConfigProp.DepartmeentPageId.getKey());

		if (status.equalsIgnoreCase("ative")) {
			softassert.assertTrue(departmentspageobject.isActiveToggleEnabledEditPage());
		}

		if (status.equalsIgnoreCase("inative")) {
			softassert.assertFalse(departmentspageobject.isActiveToggleEnabledEditPage());
		}

		helper.visitToUser();
		userpageobject.clickAdduserButton();
		Thread.sleep(2000);
		userpageobject.clickAddUser();
		Thread.sleep(2000);
		userpageobject.clickDepartment();

		if (status.equalsIgnoreCase("ative")) {
			softassert.assertTrue(utils.verifyDropDownListItems(departmentInput),
					"Added department is not found in  the department dropdown of user page");
		}

		if (status.equalsIgnoreCase("inative")) {
			softassert.assertFalse(utils.verifyDropDownListItems(departmentInput),
					"Added inactive department is found in the department dropdown of user page");
		}

		softassert.assertAll();

	}

	@DataProvider(name = "department status")
	public Object[][] departmentSyncDataProvider() {
		return new Object[][] { { "active" }, { "inative" } };
	}

	@Test(priority = 2)
	public void full_Sync_Departments() {
		helper.visitToDepartment();
		utils.waitTillShimmerDisappear2();
		departmentspageobject.clickFullSyncFromM365();
		utils.clickConfirmButton();
		softassert.assertTrue(utils.actionocmpletedalertForSyncFuntionality(), "Full sync failed");
		softassert.assertAll();
	}

	@Test(priority = 3)
	public void TC1005_delete_department() throws IOException, InterruptedException {

		helper.visitToDepartment();

		utils.waitTillShimmerDisappear2();
		Thread.sleep(2000);

		if (utils.detailListCountofFirstPage(ConfigProp.DepartmeentPageId.getKey()).size() <= 2) {

			throw new SkipException("Skipping this test due no data available");

		}

		String departmentname = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.DepartmeentPageId.getKey(),
				1, "Name");

		utils.clickFirstRowDeleteIcon2(ConfigProp.DepartmeentPageId.getKey());
		utils.clickConfirmButton();
		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed clicked on delete icon");
		utils.waitTillAlertDisappear();

		departmentspageobject.enterNameInSearchBox(departmentname);

		Thread.sleep(2000);
		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.DepartmeentPageId.getKey()),
				"no data available");

		helper.visitToDepartment();

		utils.waitTillShimmerDisappear2();
		Thread.sleep(2000);

		String departmentname2 = detaillistreader
				.getValueForGivenColumnNameAndRow(ConfigProp.DepartmeentPageId.getKey(), 1, "Name");

		utils.clickCircleIconGivenRowAndPage(ConfigProp.DepartmeentPageId.getKey(), 1);
		departmentspageobject.clickDeleteDepartment();
		utils.clickConfirmButton2();
		softassert.assertTrue(utils.actionompletedalert(),
				"Successful alert is not displayed after clicked on the delete button");
		utils.waitTillAlertDisappear();
		departmentspageobject.enterNameInSearchBox(departmentname2);

		Thread.sleep(2000);
		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.DepartmeentPageId.getKey()),
				"no data available");

		softassert.assertAll();
	}

	@Test(priority = 4)
	public void edit_Department_Validate_In_DepartmentList() throws InterruptedException {

		helper.visitToDepartment();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);
		if (utils.detailListCountofFirstPage(ConfigProp.DepartmeentPageId.getKey()).size() <= 1) {

			try {
				departmentspageobject.clickFullSyncFromM365();
				utils.clickConfirmButton();
				softassert.assertTrue(utils.actionocmpletedalertForSyncFuntionality(), "Full sync failed");
				utils.waitTillAlertDisappear();
			} catch (Exception e) {
				throw new SkipException("Skipping this test due no data available");
			}

		}

		String departmentInput = RandomStringUtils.randomAlphabetic(10);
		utils.clickFirstRowPencilIcon(ConfigProp.DepartmeentPageId.getKey());
		departmentspageobject.enterEditDepartmentName(departmentInput);
		departmentspageobject.updateAddDepartment();
		softassert.assertTrue(utils.actionompletedalert(), "Successful alert is not displayedsuccessfully");
		utils.waitTillAlertDisappear();
		String departmentname = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.DepartmeentPageId.getKey(),
				1, "Name");
		softassert.assertEquals(departmentname, departmentInput, "Department not created successfully");
		softassert.assertAll();

	}

	@AfterClass
	public void tearDown() {
		getDriver().quit();
	}
}
