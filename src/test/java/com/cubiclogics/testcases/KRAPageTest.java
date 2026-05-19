package com.cubiclogics.testcases;

import java.io.IOException;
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
import com.cubiclogics.pageobjects.KRAModuleSectionPageObject;
import com.cubiclogics.pageobjects.KRAPageObject;
import com.cubiclogics.pageobjects.ModulesPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.BulkKRAExcelWriter;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

@Listeners(listeners.TestListener.class)
public class KRAPageTest extends Base {

	Helper helper;
	Actions actions;
	Utils utils;
	LoginPageTest loginpagetest;
	KRAPageObject kraPageObject;
	DetailListReader detaillistreader;
	KRAModuleSectionPageObject kRAModuleSectionPage;
	String selectedcategory;
	ModulesPageObject modulepage;
	String KRAname;
	BulkKRAExcelWriter  excelwriter;

	public KRAPageTest() throws IOException {
		super();
	}

	@BeforeClass
	public void Browser_Launch_And_Login(ITestContext context) throws IOException, InterruptedException {
		launchBrowser();
		context.setAttribute("WebDriver", getDriver());
		kraPageObject = new KRAPageObject(getDriver());
		kRAModuleSectionPage = new KRAModuleSectionPageObject(getDriver());
		utils = new Utils(getDriver());
		loginpagetest = new LoginPageTest();
		helper = new Helper(getDriver());
		detaillistreader = new DetailListReader(getDriver());
		actions = new Actions(getDriver());
		loginpagetest.loginToApplication(getDriver());
		modulepage = new ModulesPageObject(getDriver());
		excelwriter = new BulkKRAExcelWriter();

		helper.visitModulePage2();
		Thread.sleep(3000);
		KRAname = modulepage.getKRAName();
//		helper.visitTOKRAModuleSetting();
//
//		Thread.sleep(2000);
//		if (!kRAModuleSectionPage.isCategoryEnabled()) {
//			kRAModuleSectionPage.toggleCategory();
//			kRAModuleSectionPage.clickSaveIcon();
//			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
//		}
	}

	@Test(priority = 1, description = "Add KRA and validate", dataProvider = "KRA_Fields")
	public void add_KRA_Validate(String categoryOption, String weightageOption) throws InterruptedException {

		helper.visitTOKRAModuleSetting();
		Thread.sleep(3000);
		if (categoryOption.equalsIgnoreCase("Category_Yes")) {
			if (!kRAModuleSectionPage.isCategoryEnabled()) {
				kRAModuleSectionPage.toggleCategory();

			}

		}

		if (weightageOption.equalsIgnoreCase("Weightage_Yes"))

		{
			if (!kRAModuleSectionPage.isWeightageEnabled()) {
				kRAModuleSectionPage.toggleWeightage();
			}

		}

		if (categoryOption.equalsIgnoreCase("Category_No")) {
			if (kRAModuleSectionPage.isCategoryEnabled()) {
				kRAModuleSectionPage.toggleCategory();

			}

		}

		if (weightageOption.equalsIgnoreCase("Weightage_No"))

		{
			if (kRAModuleSectionPage.isWeightageEnabled()) {
				kRAModuleSectionPage.toggleWeightage();
			}

		}

		kRAModuleSectionPage.clickSaveIcon();
		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
		utils.waitTillAlertDisappear();

		helper.visitToKRAs();
		utils.waitTillShimmerDisappear();
		kraPageObject.clickAddKRADropdown();
		kraPageObject.clickAddKRA();
		utils.waitTillShimmerDisappear();

		String kraText = "KRA Test " + System.currentTimeMillis();
		String reference = "Reference" + System.currentTimeMillis();

		String weight = String.valueOf(utils.getRandomNumber(5, 10));
		kraPageObject.enterKRA(kraText);
		kraPageObject.enterReference(reference);

		if (categoryOption.equalsIgnoreCase("Category_Yes"))

		{
			kraPageObject.selectCategoryDropDown();
			selectedcategory = utils.getDropDownOptionByIndex(1);
			utils.selectDropDownOptionByIndex(1);

		}

		if (weightageOption.equalsIgnoreCase("Weightage_Yes"))

		{
			kraPageObject.enterWeightage(weight);
		}

		if (categoryOption.equalsIgnoreCase("Category_No"))

		{

			softassert.assertFalse(utils.displayCheck(kraPageObject.categoryColumn),
					"Category Dropdown shoud not display in KRA detail page");

		}

		if (weightageOption.equalsIgnoreCase("Weightage_No"))

		{

			softassert.assertFalse(utils.displayCheck(kraPageObject.weightageInput),
					"Weigtage Dropdown shoud not display in KRA detail page");

		}

		utils.uploadBulkFile(ConfigProp.SampleExcelFile.getKey());
		kraPageObject.clickSave();

		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");

		utils.waitTillAlertDisappear();

		kraPageObject.enterSearchText(kraText);
		Thread.sleep(2000);
		utils.clickFirstElipseIcon();
		utils.clickEditIcon();
		Thread.sleep(2000);

		softassert.assertEquals(kraPageObject.getKRAValue(), kraText, "KRA value mismatch after save");
		softassert.assertEquals(kraPageObject.getReferenceValue(), reference, "reference value mismatch after save");

		if (categoryOption.equalsIgnoreCase("Category_Yes"))

		{
			softassert.assertEquals(kraPageObject.getcategoryDropDownValue(), selectedcategory,
					"category value mismatch after save");
		}

		if (weightageOption.equalsIgnoreCase("Weightage_Yes"))

		{
			softassert.assertEquals(kraPageObject.getWeightageValue(), weight, "Weight value mismatch after save");
		}

		// kraPageObject.getAttachment();
		softassert.assertAll();
	}

	@DataProvider(name = "KRA_Fields")
	public Object[][] kraFieldsDataProvider() {
		return new Object[][] { { "Category_Yes", "Weightage_Yes" }, { "Category_No", "Weightage_No" },{ "Category_Yes", "Weightage_No" },{ "Category_No", "Weightage_Yes" } };
	}

	@Test(priority = 2, description = "Edit KRA and validate")
	public void edit_KRA_Validate() throws InterruptedException {

		helper.visitToKRAs();

		utils.waitTillShimmerDisappear2();
		Thread.sleep(2000);
		utils.clickFirstElipseIcon();
		Thread.sleep(2000);
		utils.clickEditIcon();
		Thread.sleep(2000);

		String newKraText = "Edited KRA Test " + System.currentTimeMillis();
		String reference = "Reference" + System.currentTimeMillis();
		String weight = String.valueOf(Utils.getRandomNumber(5, 10));
		kraPageObject.enterKRA(newKraText);
		kraPageObject.enterReference(reference);
		
		
		kraPageObject.enterWeightage(weight);
		utils.uploadBulkFile(ConfigProp.SampleExcelFile.getKey());
		kraPageObject.clickUpdate();

		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");

		utils.waitTillAlertDisappear();

		kraPageObject.enterSearchText(newKraText);
		Thread.sleep(2000);
		utils.clickFirstElipseIcon();
		utils.clickEditIcon();
		Thread.sleep(2000);

		softassert.assertEquals(kraPageObject.getKRAValue(), newKraText, "KRA value mismatch after save");
		softassert.assertEquals(kraPageObject.getReferenceValue(), reference, "reference value mismatch after save");
		softassert.assertEquals(kraPageObject.getWeightageValue(), weight, "Weight value mismatch after save");
		// kraPageObject.getAttachment();
		softassert.assertAll();
	}

	@Test(priority = 4, description = "Delete KRA and validate")
	public void delete_KRA_Validate() throws InterruptedException {
		helper.visitToKRAs();

		Thread.sleep(2000);
		String kRAToDelete = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.KRAPageId.getKey(), 1,
				"KRA(s)");
		utils.clickFirstElipseIcon();
		Thread.sleep(1000);
		utils.clickDeleteIcon();
		Thread.sleep(1000);
		utils.clickConfirmButton2();
		softassert.assertTrue(utils.actionompletedalert(), "KRA should be deleted successfully");
       utils.waitTillAlertDisappear();
		kraPageObject.enterSearchText(kRAToDelete);
		Thread.sleep(2000);
		softassert.assertEquals(utils.getTextNoDataAvailable(ConfigProp.KRAPageId.getKey()), "no data available",
				"Rating should be deleted and no data should be available");

		softassert.assertAll();
	}

	
	@Test (priority = 5)
	public void add_Bulk_KRAs() throws InterruptedException {
		
		helper.visitTOKRAModuleSetting();
		Thread.sleep(3000);
			if (!kRAModuleSectionPage.isCategoryEnabled()) {
				kRAModuleSectionPage.toggleCategory();
				kRAModuleSectionPage.clickSaveIcon();
				softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
				utils.waitTillAlertDisappear();


			}

		
		helper.visitToKRAs();
		utils.waitTillShimmerDisappear();
		
		Thread.sleep(3000);
		
		
		
		String category = detaillistreader.getValueForGivenColumnNameAndRow(ConfigProp.KRAPageId.getKey(),
				1, "Category");
		kraPageObject.clickAddKRADropdown();
		kraPageObject.clickBulkAddKRA();

		
		
		excelwriter.fillKRAExcel(5, KRAname, category, "Working Code Book", "10");
		
		utils.uploadBulkFile(ConfigProp.BulkKRAExcelFile.getKey());
		
		kraPageObject.clickUploadButton();

		softassert.assertTrue(utils.actionompletedalert(), "Successful alert is not displayed");

	}

	@AfterClass (alwaysRun = true)
	public void tearDown() {
		getDriver().quit();
	}
}
