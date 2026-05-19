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
import com.cubiclogics.pageobjects.LocationsPageObject;
import com.cubiclogics.pageobjects.ShowTemplatePageObject;
import com.cubiclogics.pageobjects.SideNavPanelPageObject;
import com.cubiclogics.pageobjects.UserPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

@Listeners(listeners.TestListener.class)

public class LocationsPageTest extends Base {

    Helper helper;
    Actions actions;
    Utils utils;
    LoginPageTest loginpagetest;
    LocationsPageObject locationspageobject;
    SideNavPanelPageObject sidnavpanelpageobject;
    UserPageObject userpageobject;
    DetailListReader detaillistreader;
    HashMap<String, String> locationdata;
    ShowTemplatePageObject showTemplatePage;
    

    public LocationsPageTest() throws IOException {
        super();
    }

    @BeforeClass
    public void Browser_Launch_And_Login(ITestContext context) throws IOException, InterruptedException {
        launchBrowser();
        context.setAttribute("WebDriver", getDriver());
        sidnavpanelpageobject = new SideNavPanelPageObject(getDriver());
        locationspageobject = new LocationsPageObject(getDriver());
        utils = new Utils(getDriver());
        loginpagetest = new LoginPageTest();
        userpageobject = new UserPageObject(getDriver());
        detaillistreader = new DetailListReader(getDriver());
        helper = new Helper(getDriver());
        actions = new Actions(getDriver());
        locationdata = new HashMap<String, String>();
        loginpagetest.loginToApplication(getDriver());
    	showTemplatePage = new ShowTemplatePageObject(getDriver());
    	
    	
    	helper.visitShowTemplate();
		utils.waitTillShimmerDisappear();
		Thread.sleep(2000);

		if (!showTemplatePage.isLocationEnabled()) {
			showTemplatePage.toggleLocation();
			showTemplatePage.clickSave();
			utils.waitTillAlertDisappear();
		//	softassert.assertTrue(utils.actionompletedalert(), "Action completed alert is not displayed");
		}
    	
    	
    	
    	
    	
    }

    @Test(priority = 1, description = "Fill Location Form and Validate in Location List", dataProvider = "location status")
    public void fill_Location_Validate_In_LocationList(String status) throws InterruptedException {
        utils.refresh();
        helper.visitToLocations();
        locationspageobject.clickAddLocation();
        String locationInput = RandomStringUtils.randomAlphabetic(10);
        locationspageobject.enterLocationName(locationInput);

        if (status.equalsIgnoreCase("active")) {
            if (!locationspageobject.isActiveToggleEnabled()) {
                locationspageobject.clickActiveToggle();
            }
        }
        if (status.equalsIgnoreCase("inactive")) {
            if (locationspageobject.isActiveToggleEnabled()) {
                locationspageobject.clickActiveToggle();
            }
        }
        locationspageobject.clickSaveButton();
        softassert.assertTrue(utils.actionompletedalert(), "Successful alert is not displayed successfully");
        utils.waitTillAlertDisappear();

        locationspageobject.enterNameColumnSearch(locationInput);
        String locationname = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.LocationPageId.getKey(), 1, "Name");
        softassert.assertEquals(locationname, locationInput, "Location not created successfully");

        utils.clickFirstRowPencilIcon(ConfigProp.LocationPageId.getKey());
        Thread.sleep(2000);
        if (status.equalsIgnoreCase("active")) {
            softassert.assertTrue(locationspageobject.isActiveToggleEnabledEditPage(), "Location should be active");
        }
        if (status.equalsIgnoreCase("inactive")) {
            softassert.assertFalse(locationspageobject.isActiveToggleEnabledEditPage(), "Location should be inactive");
        }

        softassert.assertAll();
    }

    @DataProvider(name = "location status")
    public Object[][] locationSyncDataProvider() {
        return new Object[][] { { "active" }, { "inactive" } };
    }

    @Test(priority = 2)
    public void edit_Location_Validate_In_LocationList() throws InterruptedException {
        utils.refresh();
        helper.visitToLocations();
        Thread.sleep(2000);
        if (utils.detailListCountofFirstPage(ConfigProp.LocationPageId.getKey()).size() <= 1) {
            try {
                locationspageobject.clickSyncFromM365();
                userpageobject.clickOk();
                softassert.assertTrue(utils.actionocmpletedalertForSyncFuntionality(), "Full sync failed");
                utils.waitTillAlertDisappear();
            } catch (Exception e) {
                throw new SkipException("Skipping this test due to no data available");
            }
        }
        String locationInput = RandomStringUtils.randomAlphabetic(10);
        utils.clickFirstRowPencilIcon(ConfigProp.LocationPageId.getKey());
        Thread.sleep(2000);
        locationspageobject.enterLocationNameEditPage(locationInput);
        locationspageobject.clickUpdateButton();
        softassert.assertTrue(utils.actionompletedalert(), "Successful alert is not displayed successfully");
        utils.waitTillAlertDisappear();
        
        locationspageobject.enterNameColumnSearch(locationInput);
        
        Thread.sleep(3000);
        
        String locationname = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.LocationPageId.getKey(), 1, "Name");
        
        softassert.assertEquals(locationname, locationInput, "Location not updated successfully");
        softassert.assertAll();
    }

    @Test(priority = 3)
    public void delete_Location_Validate_Removal() throws IOException, InterruptedException {
        helper.visitToLocations();
        Thread.sleep(4000);
        if (utils.detailListCountofFirstPage(ConfigProp.LocationPageId.getKey()).size() <= 1) {
            try {
                locationspageobject.clickSyncFromM365();
                userpageobject.clickOk();
                softassert.assertTrue(utils.actionocmpletedalertForSyncFuntionality(), "Full sync failed");
            } catch (Exception e) {
                throw new SkipException("Skipping this test due to no data available");
            }
        }
        String locationname = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.LocationPageId.getKey(), 1, "Name");
        utils.clickFirstRowDeleteIcon2(ConfigProp.LocationPageId.getKey());
        utils.clickConfirmButton();
        softassert.assertTrue(utils.actionompletedalert());
        utils.waitTillAlertDisappear();
        locationdata.put("locationname", locationname);
        locationspageobject.enterNameColumnSearch(locationdata.get("locationname"));
        Thread.sleep(2000);
        softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.LocationPageId.getKey()), "no data available");
        softassert.assertAll();
    }

    @Test(priority = 4)
    public void full_Sync_Locations() throws InterruptedException {
    	
    	Thread.sleep(2000);
        helper.visitToLocations();
        locationspageobject.clickSyncFromM365();
        utils.clickConfirmButton();
        softassert.assertTrue(utils.actionocmpletedalertForSyncFuntionality(), "Full sync failed");
        softassert.assertAll();
    }

    @AfterClass
    public void tearDown() {
        getDriver().quit();
    }
}
