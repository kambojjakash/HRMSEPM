package com.cubiclogics.testcases;

import java.io.IOException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.ITestContext;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.SettingsPageObject;
import com.cubiclogics.pageobjects.SideNavPanelPageObject;
import com.cubiclogics.pageobjects.UserPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.BulkUserExcelWriter;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.JsonFileReader;
import com.cubiclogics.utility.Utils;

@Listeners(listeners.TestListener.class)
public class UserPageTest extends Base {

	public UserPageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	Helper helper;
	Actions actions;
	Utils utils;
	LoginPageTest loginpagetest;
	SideNavPanelPageObject sidnavpanelpageobject;
	UserPageObject userpageobject;
	DetailListReader detaillistreader;
	
	SettingsPageObject projectpageobject;
	JsonFileReader jsonfilereader;
	BulkUserExcelWriter bulkuserexcelwriter;

	Map<String, String> userdata;
	private Map<String, String> userdatacontainer;

	@BeforeClass
	public void Browser_Launch_And_Login(ITestContext context) throws IOException, InterruptedException {

		launchBrowser();
		// WebDriver driver = getDriver();
		context.setAttribute("WebDriver", getDriver());
		sidnavpanelpageobject = new SideNavPanelPageObject(getDriver());

		utils = new Utils(getDriver());
		loginpagetest = new LoginPageTest();
		userpageobject = new UserPageObject(getDriver());
		detaillistreader = new DetailListReader(getDriver());
		helper = new Helper(getDriver());
		actions = new Actions(getDriver());
		//softassert = new SoftAssert();
		actions = new Actions(getDriver());
		jsonfilereader = new JsonFileReader();
		userdata = new HashMap<String, String>();
		userdata = jsonfilereader.getJsonData("User");
		loginpagetest.loginToApplication(getDriver());
		userdatacontainer = new HashMap<String, String>();
		bulkuserexcelwriter = new BulkUserExcelWriter();

	}


	@Test(priority = 1)
	public void TC1001_add_User_Add_Validate_On_User_Detail_List() throws InterruptedException, IOException {
		SoftAssert softassert = new SoftAssert();
		helper.visitToUser();

		utils.waitTillShimmerDisappear2();
		userpageobject.clickAdduserButton();
		Thread.sleep(2000);
		userpageobject.clickAddUser();
		userpageobject.enterName(ConfigProp.UserEmailId.getKey());

		utils.selectUserFromSuggestionDropdown(ConfigProp.UserEmailId.getKey());
		Thread.sleep(3000);
		// userpageobject.selectJobTitle("SDET");
		// userpageobject.selectDepartment("IT");
		// userpageobject.selectLocation("New York");
//		

		userpageobject.enterCompany(ConfigProp.UserCompany.getKey());
//
//		if (userpageobject.getDateOfJoining().isEmpty()) {
//
//			userpageobject.selectDateOfJoining();
//			utils.selectDate2(testuser);
//
//		}

		userpageobject.selectRole();
		utils.selectDropDownOptionType2(ConfigProp.UserRole.getKey());
		userpageobject.selectGender();
		utils.selectDropDownOptionType2(ConfigProp.UserGender.getKey());
		userpageobject.selectEmployeeType();
		utils.selectDropDownOptionType2("Full Time");
		userpageobject.selectUserStatus();
		utils.selectDropDownOptionType2("Active");
		utils.clickConfirmButton2();

		if (userdata.get("externalManagerEmail").equalsIgnoreCase("true")) {
			userpageobject.enterExternalManagerName(ConfigProp.ExternalManagerEmail.getKey());
			utils.selectUserFromSuggestionDropdown(ConfigProp.ExternalManagerEmail.getKey());
			userpageobject.enterWeightage(userdata.get("weightage"));
		}

		userpageobject.clickSave();
		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		utils.waitTillAlertDisappear();
		Thread.sleep(3000);
		userpageobject.enterNameColumnSearch(ConfigProp.UserName.getKey());
		Thread.sleep(2000);

		utils.clickFirstElipseIcon();
		utils.clickEditIcon();
		Thread.sleep(2000);

		softassert.assertEquals(userpageobject.getUserEmail(), ConfigProp.UserEmailId.getKey(),
				"Fetched Email is not macthing");

		softassert.assertEquals(userpageobject.getName(), ConfigProp.UserName.getKey(),
				"Fetched Email is not macthing");

		softassert.assertEquals(userpageobject.getJobTitle(), ConfigProp.UserTitle.getKey(),
				"Fetched title is not macthing");
		softassert.assertEquals(userpageobject.getDepartment(), ConfigProp.UserDepartment.getKey(),
				"Fetched Department is not macthing");
		softassert.assertEquals(userpageobject.getEmployeeId(), ConfigProp.UserEmployeeId.getKey(),
				"Fetched Employee Id is not macthing");
		softassert.assertEquals(userpageobject.getDateOfJoining(), ConfigProp.UserDOJ.getKey(),
				"Fetched DOJ is not macthing");
		softassert.assertEquals(userpageobject.getCompany(), ConfigProp.UserCompany.getKey(),
				"Fetched Company is not macthing");

		softassert.assertEquals(userpageobject.getManager(), ConfigProp.ManagerName.getKey(),
				"Manager name is not macthing");

		softassert.assertEquals(userpageobject.getRole(), ConfigProp.UserRole.getKey(), "Role is not macthing");
		softassert.assertEquals(userpageobject.getUserStatus(), "Active", "Status is not macthing");
		softassert.assertEquals(userpageobject.getGender(), ConfigProp.UserGender.getKey(), "Gender is not macthing");

		if (userdata.get("externalManagerEmail").equalsIgnoreCase("true")) {

			softassert.assertTrue(
					userpageobject.getExternalManagerName().equalsIgnoreCase(ConfigProp.ExternalManagerName.getKey()),
					"External Manager is not matching");

			softassert.assertEquals(userpageobject.getWeightage(), userdata.get("weightage"),
					"Weigtage is not macthing");

		}

		softassert.assertAll();

	}

	@Test(priority = 2)
	public void edit_User_And_Validate() throws InterruptedException {
		SoftAssert softassert = new SoftAssert();
		helper.visitToUser();
		utils.waitTillShimmerDisappear2();
		userpageobject.enterNameColumnSearch(ConfigProp.UserName.getKey());
		Thread.sleep(2000);
		utils.clickFirstElipseIcon();
		utils.clickEditIcon();
		Thread.sleep(2000);

		userpageobject.selectEmployeeType();
		utils.selectDropDownOptionType2("Contract");

		userpageobject.enterEmployeeId("1234567");

		userpageobject.selectGender();
		utils.selectDropDownOptionType2("Others");
		userpageobject.enterCompany("Microsoft");

		userpageobject.clickUpdateButton();
		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		utils.waitTillAlertDisappear();
		Thread.sleep(3000);
		userpageobject.enterNameColumnSearch(ConfigProp.UserName.getKey());
		Thread.sleep(2000);

		utils.clickFirstElipseIcon();
		utils.clickEditIcon();
		Thread.sleep(2000);
		softassert.assertEquals(userpageobject.getUserStatus(), "Active", "Status is not macthing");
		softassert.assertEquals(userpageobject.getEmployeeId(), "1234567", "Employee Id is not macthing");

		softassert.assertEquals(userpageobject.getCompany(), "Microsoft", "Fetched Company is not macthing");

		softassert.assertEquals(userpageobject.getGender(), "Others", "Gender is not macthing");

		softassert.assertAll();

	}

	@Test(priority = 3)
	public void TC1002_add_Bulk_User() throws IOException, InterruptedException {
		bulkuserexcelwriter.writeBulkUsers();
		SoftAssert softassert = new SoftAssert();
		helper.visitToUser();

		utils.waitTillShimmerDisappear2();
		userpageobject.clickAdduserButton();
		Thread.sleep(1000);
		userpageobject.clickBulkAdd();
		Thread.sleep(2000);
		utils.uploadBulkFile(ConfigProp.BulkUserFile.getKey());
		Thread.sleep(1000);
		userpageobject.clickUpload();
		softassert.assertTrue(utils.actionocmpletedalertForSyncFuntionality(), "Alert is not displayed");

		softassert.assertAll();
	}

	@Test(priority = 4)
	public void TC1003_Inactive_User() throws IOException, InterruptedException {
		SoftAssert softassert = new SoftAssert();
		helper.visitToUser();
		utils.waitTillShimmerDisappear2();
		userpageobject.enterNameColumnSearch(ConfigProp.UserName.getKey());
		Thread.sleep(2000);
		try {
			utils.clickFirstElipseIcon();
			utils.clickEditIcon();
		} catch (Exception e) {

		}

		Thread.sleep(2000);

		userpageobject.selectUserStatus();
		utils.selectDropDownOptionType2("Inactive");
		utils.clickConfirmButton2();
		userpageobject.clickUpdateButton();
		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		utils.waitTillAlertDisappear();
		Thread.sleep(5000);
		userpageobject.enterNameColumnSearch(ConfigProp.UserName.getKey());
		Thread.sleep(3000);
		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.UserPageId.getKey()), "no data available",
				"User Should not present");

		userpageobject.clickInactiveTab();

		utils.waitTillShimmerDisappear2();

		Thread.sleep(8000);

		userpageobject.enterNameColumnSearch(ConfigProp.UserName.getKey());

		Thread.sleep(3000);
		String Name = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.UserPageId.getKey(), 1, "Name");

		System.out.println(Name);

		softassert.assertTrue(Name.contains(ConfigProp.UserName.getKey()), "Name is not matching in detail list");

		softassert.assertAll();
	}

	@Test(dependsOnMethods = "TC1003_Inactive_User", priority = 5)
	public void TC1004_active_User() throws IOException, InterruptedException {
		SoftAssert softassert = new SoftAssert();
		helper.visitToUser();
		utils.waitTillShimmerDisappear2();

		userpageobject.clickInactiveTab();

		utils.waitTillShimmerDisappear2();

		Thread.sleep(5000);

		userpageobject.enterNameColumnSearch(ConfigProp.UserName.getKey());

		Thread.sleep(2000);
		utils.clickFirstElipseIcon();
		utils.clickEditIcon();

		userpageobject.selectUserStatus();
		utils.selectDropDownOptionType2("Active");
		utils.clickConfirmButton2();
		userpageobject.clickUpdateButton();
		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		utils.waitTillAlertDisappear();
		Thread.sleep(3000);
		userpageobject.enterNameColumnSearch(ConfigProp.UserName.getKey());
		Thread.sleep(2000);
		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.UserPageId.getKey()), "no data available",
				"User Should not present");

		userpageobject.clickActiveTab();

		utils.waitTillShimmerDisappear2();

		Thread.sleep(8000);

		userpageobject.enterNameColumnSearch(ConfigProp.UserName.getKey());

		Thread.sleep(3000);
		String Name = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.UserPageId.getKey(), 1, "Name");

		softassert.assertTrue(Name.contains(ConfigProp.UserName.getKey()), "User is not Present");

		softassert.assertAll();

	}

	@Test(priority = 5)
	public void TC1005_delete_User() throws IOException, InterruptedException {
		SoftAssert softassert = new SoftAssert();
		helper.visitToUser();

		Thread.sleep(3000);

		if (utils.detailListCountofFirstPage(ConfigProp.UserPageId.getKey()).size() <= 1) {

			try {
				userpageobject.clickFullSyncFromM365Button();
				userpageobject.clickOk();
				softassert.assertTrue(utils.actionocmpletedalertForSyncFuntionality(), "Full sync failed");
			} catch (Exception e) {
				throw new SkipException("Skipping this test due no data available");
			}

		}

		String addedname = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.UserPageId.getKey(), 1, "Name");
		if (!addedname.toLowerCase().contains(ConfigProp.UserName.getKey().toLowerCase())) {
			utils.clickVerticalIconGivenRowAndPage(ConfigProp.UserPageId.getKey(), 1);
		}

		else

		{
			utils.clickVerticalIconGivenRowAndPage(ConfigProp.UserPageId.getKey(), 2);
		}

		// utils.clickFirstElipseIcon();
		utils.clickEditIcon();
		Thread.sleep(3000);
		String username = userpageobject.getName();
		System.out.println("Username to be deleted: " + username);
		userpageobject.clickCloseUserPage();
		userdata.put("username", username);
		utils.clickVerticalIconGivenRowAndPage(ConfigProp.UserPageId.getKey(), 1);
		utils.clickDeleteIcon();
		utils.clickConfirmButton2();
		softassert.assertTrue(utils.actionompletedalert());
		utils.waitTillAlertDisappear();

		userpageobject.enterNameColumnSearch(userdata.get("username"));

		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.UserPageId.getKey()).toLowerCase(),
				"no data available");
	}

	@Test(priority = 6)
	public void TC1006_full_Sync_Users() {
		helper.visitToUser();
		SoftAssert softassert = new SoftAssert();
		userpageobject.clickFullSyncFromM365Button();
		userpageobject.clickOk();
		softassert.assertTrue(utils.actionocmpletedalertForSyncFuntionality(), "Full sync failed");
		softassert.assertAll();
	}

	@Test(priority = 7)
	public void TC1007_Update_Sync_Users() {
		SoftAssert softassert = new SoftAssert();
		helper.visitToUser();
		userpageobject.clickSyncFrom365Button();
		softassert.assertTrue(utils.actionocmpletedalertForSyncFuntionality(), "Update sync failed");
		softassert.assertAll();
	}

	@AfterClass
	public void quitDriver() {
		if (getDriver() != null) {
			getDriver().quit();
		}
	}
}