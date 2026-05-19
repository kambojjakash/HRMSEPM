package com.cubiclogics.testcases;

import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.SkipException;
import org.testng.annotations.AfterGroups;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.AdditionalManagerPageObject;
import com.cubiclogics.pageobjects.AppraisalCyclePageObject;
import com.cubiclogics.pageobjects.AssignTemplatePageObject;
import com.cubiclogics.pageobjects.CalculationSettingsPageObject;
import com.cubiclogics.pageobjects.DocumentPageObject;
import com.cubiclogics.pageobjects.GeneralSettingsPageObject;
import com.cubiclogics.pageobjects.GlobalTemplatesPageObject;
import com.cubiclogics.pageobjects.HRReviewPageObject;
import com.cubiclogics.pageobjects.KRAModuleSectionPageObject;
import com.cubiclogics.pageobjects.ManagerViewPageObject;
import com.cubiclogics.pageobjects.ModulesPageObject;
import com.cubiclogics.pageobjects.PDFSettingsPageObject;
import com.cubiclogics.pageobjects.PraisePageObject;
import com.cubiclogics.pageobjects.RequestsPageObject;
import com.cubiclogics.pageobjects.UserPageObject;
import com.cubiclogics.pageobjects.User_SelfReviewPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

@Listeners(listeners.TestListener.class)

public class DocumentsPageTest extends Base {

	public DocumentsPageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	String text;

	

	
	private String ackText;
//		private KRAModuleSectionPageObject kRAModuleSectionPage2;
	private Helper helper2;
	private Actions actions2;
	private LoginPageTest loginpagetest2;
	private Utils utils2;
	private DetailListReader detaillistreader2;
	private WebDriver driver2;
	private DocumentPageObject documentPage2;
	private GlobalTemplatesPageObject globalTemplatesPage;

	private DocumentPageObject documentPage3;
	private Helper helper3;
	private LoginPageTest loginpagetest3;
	private Utils utils3;
	private DetailListReader detaillistreader3;
	private WebDriver driver3;



	private Helper helper4;

	private DocumentPageObject documentPage4;
	private LoginPageTest loginpagetest4;
	private Utils utils4;
	private DetailListReader detaillistreader4;
	private WebDriver driver4;
	private WebDriverWait wait4;




	@BeforeMethod(alwaysRun = true)
	public void setupTest(Method method, ITestResult result) {

		// ✅ Assign correct driver based on group
		if (method.isAnnotationPresent(Test.class)) {

			Test test = method.getAnnotation(Test.class);

			if (Arrays.asList(test.groups()).contains("user")) {
				result.setAttribute("driver", driver2);
			} else if (Arrays.asList(test.groups()).contains("manager")) {
				result.setAttribute("driver", driver3);
			} else if (Arrays.asList(test.groups()).contains("hrHeadAdmin")) {
				result.setAttribute("driver", driver4);
			} else {
				result.setAttribute("driver", getDriver()); // admin/default
			}
		}
	}

	@BeforeMethod( groups="user")
	public void launchUser(ITestContext context) throws IOException, InterruptedException {


		this.driver2 = createDriver();
		context.setAttribute("WebDriver2", driver2);
		utils2 = new Utils(driver2);
		loginpagetest2 = new LoginPageTest();

		helper2 = new Helper(driver2);
		actions2 = new Actions(driver2);
		documentPage2 = new DocumentPageObject(driver2);
		detaillistreader2 = new DetailListReader(driver2);
	
		loginpagetest2.loginToApplication(driver2, ConfigProp.UserEmailId.getKey(), ConfigProp.UserPassword.getKey());

	}

	@BeforeGroups("manager")
	public void launchManager(ITestContext context) throws IOException, InterruptedException {


		this.driver3 = createDriver();
		context.setAttribute("WebDriver3", driver3);
		documentPage3 = new DocumentPageObject(driver3);

		helper3 = new Helper(driver3);
		utils3 = new Utils(driver3);
	;
		// datacontainer = new HashMap<String, String>();
		detaillistreader3 = new DetailListReader(driver3);
		loginpagetest3 = new LoginPageTest();
		loginpagetest3.loginToApplication(driver3, ConfigProp.ManagerEmailId.getKey(),
				ConfigProp.ManagerEmailPassword.getKey());

	}

	@BeforeGroups("hrHeadAdmin")

	public void launchHRHeadAdmin(ITestContext context) throws IOException, InterruptedException {


		this.driver4 = createDriver();
		context.setAttribute("WebDriver4", driver4);
		documentPage4 = new DocumentPageObject(driver4);
		helper4 = new Helper(driver4);
		utils4 = new Utils(driver4);
		detaillistreader4 = new DetailListReader(driver4);
		loginpagetest4 = new LoginPageTest();
		loginpagetest4.loginToApplication(driver4, ConfigProp.HRHeadAdminEmailId.getKey(),
				ConfigProp.HRHeadAdminEmailPassword.getKey());

	}

	@Test(groups = "user", priority = 1)
	public void add_Documents_At_User_And_Validation() throws InterruptedException

	{
		text = "Remarks" + RandomStringUtils.randomAlphabetic(10);
		helper2.visitToDocuments();
		// utils2.waitTillShimmerDisappear();
		documentPage2.clickMyDocumentsTab();
		utils2.waitTillShimmerDisappear();
		utils2.uploadBulkFile(ConfigProp.SampleExcelFile.getKey());
		documentPage2.enterRemarks(text);
		documentPage2.clickUploadButton();
		softassert.assertTrue(utils2.actionompletedalert(), "Alert is not displayed");
		utils2.waitTillAlertDisappear();

		documentPage2.searchRemarks(text);
		Thread.sleep(2000);
		String remarks = detaillistreader2.getValueForGivenColumnNameAndRow(ConfigProp.MyDocumentsPageId.getKey(), 1,
				"Remarks");

		softassert.assertEquals(remarks, text, "Remarks is not matching or item doesnot exist");

		utils2.clickFirstRowViewIcon(ConfigProp.MyDocumentsPageId.getKey());
		utils2.waitForSpinnerToDisappear();
		Thread.sleep(2000);

		softassert.assertTrue(documentPage2.getPdfView() > 0, "Pdf view does not exist");

		softassert.assertAll();

	}

	@Test(priority = 2, groups = "manager", dependsOnMethods = "add_Documents_At_User_And_Validation")
	public void valdiate_Added_User_Documents_At_Manager() throws InterruptedException {
		helper3.visitToDocuments();
		utils3.waitTillShimmerDisappear();
		documentPage3.clickMyTeamDocumentsTab();
		utils3.waitTillShimmerDisappear();
		documentPage3.searchEmployeeName(ConfigProp.UserName.getKey());
		Thread.sleep(2000);
		utils3.clickVerticalElipseIcon();
		utils3.clickViewIcon();
		Thread.sleep(2000);
		documentPage3.searchRemarks(text);
		Thread.sleep(2000);
		String remarks = detaillistreader3.getValueForGivenColumnNameAndRow(ConfigProp.UserDocumentsPageId.getKey(), 1,
				"Remarks");
		softassert.assertEquals(remarks, text, "Remarks is not matching or item doesnot exist");
		utils3.clickFirstRowViewIcon(ConfigProp.UserDocumentsPageId.getKey());
		utils3.waitForSpinnerToDisappear();
		Thread.sleep(2000);

		softassert.assertTrue(documentPage3.getPdfView() > 0, "Pdf view does not exist");
		softassert.assertAll();

	}
	
	
	@Test(priority = 3, groups = "hrHeadAdmin", dependsOnMethods = "add_Documents_At_User_And_Validation")
	public void valdiate_Added_User_Documents_At_HR() throws InterruptedException
	{
		helper4.visitToDocuments();
		documentPage4.clickAllTeamDocumentsTab();
		utils4.waitTillShimmerDisappear();
		documentPage4.searchAllTeamEmployeeName(ConfigProp.UserName.getKey());
		Thread.sleep(2000);
		utils4.clickVerticalElipseIcon();
		utils4.clickViewIcon();
		Thread.sleep(2000);
		documentPage4.searchRemarks(text);
		Thread.sleep(2000);
		String remarks = detaillistreader4.getValueForGivenColumnNameAndRow(ConfigProp.UserDocumentsPageId.getKey(), 1,
				"Remarks");
		softassert.assertEquals(remarks, text, "Remarks is not matching or item doesnot exist");
		utils4.clickFirstRowViewIcon(ConfigProp.UserDocumentsPageId.getKey());
		utils4.waitForSpinnerToDisappear();
		Thread.sleep(2000);
		softassert.assertTrue(documentPage4.getPdfView() > 0, "Pdf view does not exist");
		softassert.assertAll();
		
	}
	
	@AfterMethod(groups = "user")
	public void quitBrower()
	{
		if (driver2!=null)
		{
			driver2.quit();
		}
		
		
	}
	

	@Test(groups = "user", priority = 4)
	public void delete_Documents_At_User_And_Validation() throws InterruptedException

	{
		helper2.visitToDocuments();
		utils2.waitTillShimmerDisappear();

		Thread.sleep(2000);

		if (utils2.detailListCountofFirstPage(ConfigProp.MyDocumentsPageId.getKey()).size() < 1) {

			throw new SkipException("Skipping this test due to no data available");

		}

		String remark = detaillistreader2.getValueForGivenColumnNameAndRow(ConfigProp.MyDocumentsPageId.getKey(), 1,
				"Remarks");
		utils2.clickFirstRowDeleteIcon(ConfigProp.MyDocumentsPageId.getKey());
		utils2.clickConfirmButton();
		softassert.assertTrue(utils2.actionompletedalert(), "Alert is not displayed after the delete confirmation");
		utils2.waitTillAlertDisappear();

		documentPage2.searchRemarks(remark);
		Thread.sleep(2000);
		
	String notext = (utils2.getTextNoDataAvailable(ConfigProp.MyDocumentsPageId.getKey()));
		softassert.assertEquals(notext,
				"no data available");
		softassert.assertAll();

	}

	@Test(groups = "user", priority = 5)
	public void edit_Documents_Remark_At_User_And_Validation() throws InterruptedException

	{
		String text = "Remarks" + RandomStringUtils.randomAlphabetic(10);
		helper2.visitToDocuments();
		documentPage2.clickMyDocumentsTab();
		utils2.waitTillShimmerDisappear();
		Thread.sleep(3000);
		utils2.uploadBulkFile(ConfigProp.SampleExcelFile.getKey());
		documentPage2.enterRemarks(text);
		documentPage2.clickUploadButton();
		Assert.assertTrue(utils2.actionompletedalert(), "Alert is not displayed");
		utils2.waitTillAlertDisappear();
		documentPage2.searchRemarks(text);
		Thread.sleep(2000);
		String remarks = detaillistreader2.getValueForGivenColumnNameAndRow(ConfigProp.MyDocumentsPageId.getKey(), 1,
				"Remarks");
		Assert.assertEquals(remarks, text, "Remarks is not matching or item doesnot exist");

		utils2.clickFirstRowPencilIcon(ConfigProp.MyDocumentsPageId.getKey());
		String upatedtext = "Remarks" + RandomStringUtils.randomAlphabetic(10);
		documentPage2.enterUpdateRemarks(upatedtext);

		documentPage2.clickUpdateButton();
	//	softassert.assertTrue(utils2.actionompletedalert(), "Alert is not displayed");
		utils2.waitTillShimmerDisappear();
		softassert.assertAll();

	}

	@AfterGroups(value = { "admin", "user", "manager", "hrHeadAdmin" }, alwaysRun = true)
	public void tearDown() {
		if (getDriver() != null)
			getDriver().quit();
		System.out.println("Admin view Driver quited");

		if (driver2 != null) {
			driver2.quit();
			System.out.println("User view Driver quited");
		}

		if (driver3 != null) {
			driver3.quit();
			System.out.println("Manager view Driver quited");
	
			helper3 = null;
			loginpagetest3 = null;
			utils3 = null;
			detaillistreader3 = null;

			driver3 = null;
		
		}

		if (driver4 != null) {
			driver4.quit();
			System.out.println("HR view Driver quited");
		}

	}

}
