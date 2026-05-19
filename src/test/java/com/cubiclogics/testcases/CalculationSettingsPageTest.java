package com.cubiclogics.testcases;

import java.io.IOException;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.cubiclogics.base.Base;
import com.cubiclogics.base.LoginPageTest;
import com.cubiclogics.pageobjects.AssignTemplatePageObject;
import com.cubiclogics.pageobjects.CalculationSettingsPageObject;
import com.cubiclogics.pageobjects.GlobalTemplatesPageObject;
import com.cubiclogics.pageobjects.HomeMainTabsPageObject;
import com.cubiclogics.pageobjects.KRAModuleSectionPageObject;
import com.cubiclogics.pageobjects.ManagerViewPageObject;
import com.cubiclogics.pageobjects.ModulesPageObject;
import com.cubiclogics.pageobjects.MyTemplatePageObject;
import com.cubiclogics.pageobjects.PraisePageObject;
import com.cubiclogics.pageobjects.SideNavPanelPageObject;
import com.cubiclogics.pageobjects.User_SelfReviewPageObject;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

@Listeners(listeners.TestListener.class)
public class CalculationSettingsPageTest extends Base {

	public CalculationSettingsPageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	private Helper helper;
	private LoginPageTest loginpagetest;
	private Utils utils;
	private ModulesPageObject modulePage;
	private SideNavPanelPageObject sideNavPanelPage;
	private GlobalTemplatesPageObject globalTemplatesPage;
	private MyTemplatePageObject myTemplatePage;
	private AssignTemplatePageObject assignTemplatePage;
	private CalculationSettingsPageObject calculationPage;

	@BeforeClass
	public void setUp(ITestContext context) throws IOException, InterruptedException {

		launchBrowser();
		context.setAttribute("WebDriver", getDriver());
		// loginpagetest = new LoginPageTest();

		// loginpagetest.loginToApplication(getDriver());
		utils = new Utils(getDriver());
		this.helper = new Helper(getDriver());
		modulePage = new ModulesPageObject(getDriver());
		sideNavPanelPage = new SideNavPanelPageObject(getDriver());
		globalTemplatesPage = new GlobalTemplatesPageObject(getDriver());
		myTemplatePage = new MyTemplatePageObject(getDriver());
		assignTemplatePage = new AssignTemplatePageObject(getDriver());

		calculationPage = new CalculationSettingsPageObject(getDriver());
	}

	@Test(dataProvider = "calculationTypeDataString")
	public void select_calculation_Radio_Buttions_And_Validation(String type) throws InterruptedException {

		helper.visitToCalculationSettings();
		Thread.sleep(2000);

		if (!calculationPage.isRatingCalculationTypeSelected(type)) {
			calculationPage.selectRatingCalculationType(type);
			calculationPage.clickSaveButton();
			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}

		helper.visitToCalculationSettings();
		Thread.sleep(2000);
		softassert.assertTrue(calculationPage.isRatingCalculationTypeSelected(type),
				type + "ratio button is not selected state");
		softassert.assertAll();

	}

	@DataProvider(name = "calculationTypeDataString")
	public Object[][] getCalculationTypeDataString() {
		return new Object[][] { { "question" }, { "category" }, { "both" } };
	}

	@AfterClass
	public void teardown() {
	
		quitBrowser();
	}
}
