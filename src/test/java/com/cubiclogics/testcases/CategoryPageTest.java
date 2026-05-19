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
import com.cubiclogics.pageobjects.CategoryPageObject;
import com.cubiclogics.pageobjects.SideNavPanelPageObject;
import com.cubiclogics.pageobjects.UserPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

@Listeners(listeners.TestListener.class)
public class CategoryPageTest extends Base {

    Helper helper;
    Actions actions;
    Utils utils;
    LoginPageTest loginpagetest;
    CategoryPageObject categorypageobject;
    SideNavPanelPageObject sidnavpanelpageobject;
    UserPageObject userpageobject;
    DetailListReader detaillistreader;
  //  SoftAssert softassert;
    HashMap<String, String> categorydata;

    public CategoryPageTest() throws IOException {
        super();
    }

    @BeforeClass
    public void Browser_Launch_And_Login(ITestContext context) throws IOException, InterruptedException {
        launchBrowser();
        context.setAttribute("WebDriver", getDriver());
        sidnavpanelpageobject = new SideNavPanelPageObject(getDriver());
        categorypageobject = new CategoryPageObject(getDriver());
        utils = new Utils(getDriver());
        loginpagetest = new LoginPageTest();
        userpageobject = new UserPageObject(getDriver());
        detaillistreader = new DetailListReader(getDriver());
        helper = new Helper(getDriver());
        actions = new Actions(getDriver());
   //     softassert = new SoftAssert();
        categorydata = new HashMap<String, String>();
        loginpagetest.loginToApplication(getDriver());
    }

    @Test(priority = 1, description = "Fill Category Form and Validate in Category List")
    public void fill_Category_Validate_In_CategoryList() {
  
        helper.visitToCategory();
        utils.waitTillShimmerDisappear2();
        categorypageobject.clickAddCategory();
        String categoryInput = RandomStringUtils.randomAlphabetic(10);
        categorypageobject.enterCategoryName(categoryInput);
        categorypageobject.clickSave();
        softassert.assertTrue(utils.actionompletedalert(), "Successful alert is not displayed successfully");
        utils.waitTillAlertDisappear();

        categorypageobject.enterGlobalSearchText(categoryInput);
        String categoryname = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.CategoryPageId.getKey(), 1, "Category");
        softassert.assertEquals(categoryname, categoryInput, "Category not created successfully");

        utils.clickFirstRowPencilIcon(ConfigProp.CategoryPageId.getKey());
        softassert.assertEquals(categorypageobject.getCategoryValue(), categoryInput, "Category name not matching in edit");
        softassert.assertAll();
    }

    
    @Test(priority = 2)
    public void edit_Category_Validate_In_CategoryList() throws InterruptedException {
        helper.visitToCategory();
        
        utils.waitTillShimmerDisappear2();
      
        if (utils.detailListCountofFirstPage(ConfigProp.CategoryPageId.getKey()).size() <= 1) {
            try {
                // Sync logic if available for categories
                // categorypageobject.clickSyncFromM365();
                // userpageobject.clickOk();
                // softassert.assertTrue(utils.actionocmpletedalertForSyncFuntionality(), "Full sync failed");
                throw new SkipException("Skipping this test due to no data available");
            } catch (Exception e) {
                throw new SkipException("Skipping this test due to no data available");
            }
        }
        String categoryInput = RandomStringUtils.randomAlphabetic(10);
        utils.clickFirstRowPencilIcon(ConfigProp.CategoryPageId.getKey());
        categorypageobject.enterCategoryName(categoryInput);
        categorypageobject.clickUpdate();
        softassert.assertTrue(utils.actionompletedalert(), "Successful alert is not displayed successfully");
        utils.waitTillAlertDisappear();
        
        categorypageobject.enterGlobalSearchText(categoryInput);
        Thread.sleep(2000);
        String categoryname = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.CategoryPageId.getKey(), 1, "Category");
        softassert.assertEquals(categoryname, categoryInput, "Category not updated successfully");
        softassert.assertAll();
    }

    @Test(priority = 3)
    public void delete_Category_Validate_Removal() throws IOException, InterruptedException {
        helper.visitToCategory();
        utils.waitTillShimmerDisappear2();
        if (utils.detailListCountofFirstPage(ConfigProp.CategoryPageId.getKey()).size() <= 1) {
            try {
                // Sync logic if available for categories
                // categorypageobject.clickSyncFromM365();
                // userpageobject.clickOk();
                // softassert.assertTrue(utils.actionocmpletedalertForSyncFuntionality(), "Full sync failed");
                throw new SkipException("Skipping this test due to no data available");
            } catch (Exception e) {
                throw new SkipException("Skipping this test due to no data available");
            }
        }
        String categoryname = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.CategoryPageId.getKey(), 1, "Category");
        utils.clickFirstRowDeleteIcon(ConfigProp.CategoryPageId.getKey());
        utils.clickConfirmButton2();
        softassert.assertTrue(utils.actionompletedalert());
        utils.waitTillAlertDisappear();
        categorydata.put("categoryname", categoryname);
        categorypageobject.enterGlobalSearchText(categorydata.get("categoryname"));
        Thread.sleep(2000);
        softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.CategoryPageId.getKey()), "no data available");
        softassert.assertAll();
    }


    @AfterClass
    public void tearDown() {
        getDriver().quit();
    }
}
