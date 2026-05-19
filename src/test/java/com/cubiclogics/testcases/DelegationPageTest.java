package com.cubiclogics.testcases;

import java.io.IOException;
import java.util.HashMap;

import org.openqa.selenium.interactions.Actions;
import org.testng.ITestContext;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.DelegationPageObject;
import com.cubiclogics.pageobjects.LocationsPageObject;
import com.cubiclogics.pageobjects.SideNavPanelPageObject;
import com.cubiclogics.pageobjects.UserPageObject;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

public class DelegationPageTest extends Base {

	Helper helper;
	Actions actions;
	Utils utils;
	LoginPageTest loginpagetest;
	DelegationPageObject delegationPage;
	SideNavPanelPageObject sidnavpanelpageobject;
	UserPageObject userpageobject;
	DetailListReader detaillistreader;
	HashMap<String, String> locationdata;

	@BeforeClass
	public void Browser_Launch_And_Login(ITestContext context) throws IOException, InterruptedException {
		launchBrowser();
		context.setAttribute("WebDriver", getDriver());
		sidnavpanelpageobject = new SideNavPanelPageObject(getDriver());
		delegationPage = new DelegationPageObject(getDriver());
		utils = new Utils(getDriver());
		loginpagetest = new LoginPageTest();
		userpageobject = new UserPageObject(getDriver());
		detaillistreader = new DetailListReader(getDriver());
		helper = new Helper(getDriver());
		actions = new Actions(getDriver());
		locationdata = new HashMap<String, String>();
		loginpagetest.loginToApplication(getDriver());
	}

	public DelegationPageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	@Test(priority = 1)
	public void createDelegationTest() {

		
		helper.visitToDelegation();
		delegationPage.clickAddButton();
		delegationPage.selectDelegator("John Doe");

		// Select Delegatee
		delegationPage.selectDelegatee("Jane Smith");

		String startdate =utils.generateRandomFutureDate(10);
		String enddate =utils.generateRandomFutureDate(10);
		
		delegationPage.enterStartDate(startdate);
		delegationPage.enterEndDate(enddate);

		// Select Status
		delegationPage.selectStatus(true); // Active

		// Enter Reason
		delegationPage.enterReason("Delegation for leave");

		// Click Save
		delegationPage.clickSave();

		// Optional: validation
		// softassert.assertTrue(utils.actionompletedalert(), "Delegation not saved");
	}

}
