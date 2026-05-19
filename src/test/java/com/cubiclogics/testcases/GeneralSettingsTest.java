package com.cubiclogics.testcases;

import java.io.IOException;
import java.util.HashMap;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Wait;
import org.testng.Assert;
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
import com.cubiclogics.pageobjects.GeneralSettingsPageObject;
import com.cubiclogics.pageobjects.SettingsPageObject;
import com.cubiclogics.pageobjects.SideNavPanelPageObject;
import com.cubiclogics.pageobjects.UserPageObject;
import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.DetailListReader;
import com.cubiclogics.utility.Helper;
import com.cubiclogics.utility.Utils;

@Listeners(listeners.TestListener.class)
public class GeneralSettingsTest extends Base {

	public GeneralSettingsTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	private WebDriver driver;

	Helper helper;
	Actions actions;
	Utils utils;
	LoginPageTest loginpagetest;
	GeneralSettingsPageObject generalsettingspageobject;

	SideNavPanelPageObject sidnavpanelpageobject;
	DetailListReader detaillistreader;
	SettingsPageObject projectpageobject;
	HashMap<String, String> departmentdata;

	@BeforeClass
	public void Browser_Launch_And_Login(ITestContext context) throws IOException, InterruptedException {

		launchBrowser();
		// WebDriver driver = getDriver();
		context.setAttribute("WebDriver", getDriver());
		generalsettingspageobject = new GeneralSettingsPageObject(getDriver());
		utils = new Utils(getDriver());
		loginpagetest = new LoginPageTest();
		sidnavpanelpageobject = new SideNavPanelPageObject(getDriver());
		detaillistreader = new DetailListReader(getDriver());
		helper = new Helper(getDriver());
		actions = new Actions(getDriver());
		actions = new Actions(getDriver());
		departmentdata = new HashMap<String, String>();
		loginpagetest.loginToApplication(getDriver());

	}

	public void GeneralSettingsPageTest() throws IOException

	{

	}

	@Test(priority = 1)
	public void change_Theme_To_DarkMode_And_Varification() throws InterruptedException

	{

		helper.visitToGeneralSettings();
		Thread.sleep(2000);

		if (!generalsettingspageobject.isDarkModeSelected()) {
			generalsettingspageobject.clickDarkModeCheckbox();
			softassert.assertTrue(utils.actionompletedalert(),
					"Successful alert is not displayed after click on the dark moode checkbox");
		}

		helper.visitToGeneralSettings();
		Thread.sleep(2000);
		softassert.assertTrue(generalsettingspageobject.isDarkModeSelected(), "Dark mode checkbox is not selected");
		softassert.assertAll();
	}
	// Select DateFormat from Input
//		String theme = sDR.generalSettingsDataReader("Theme");
//		if (theme.equalsIgnoreCase("DarKMode") || theme.equalsIgnoreCase("LightMode")
//				|| theme.equalsIgnoreCase("SiteTheme")) {
//			switch (theme.toLowerCase()) {
//			case "darkmode":
//				generalsettingsobject.clickDarkModeCheckbox();
//				break;
//			case "lightmode":
//				generalsettingsobject.clickLightModeCheckbox();
//				break;
//			case "sitetheme":
//				generalsettingsobject.clickSiteThemeCheckbox();
//				break;}

//	@Test(priority = 2)
//	public void change_Theme_To_LightMode_And_Varification() throws InterruptedException {
//
//		helper.visitToGeneralSettings();
//
//		Thread.sleep(2000);
//
//		if (!generalsettingspageobject.isLightModeSelected()) {
//
//			generalsettingspageobject.clickLightModeCheckbox();
//			softassert.assertTrue(utils.actionompletedalert(),
//					"Successful alert is not displayed after click on the light moode checkbox");
//			utils.waitTillAlertDisappear();
//
//		}
//
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		softassert.assertTrue(generalsettingspageobject.isLightModeSelected(), "Light mode checkbox is not selected");
//		utils.waitTillAlertDisappear();
//		softassert.assertAll();
//	}
//
//	@Test(priority = 3)
//	public void change_Theme_To_SiteMode_And_Varification() throws InterruptedException {
//
//		helper.visitToGeneralSettings();
//
//		Thread.sleep(2000);
//		if (!generalsettingspageobject.isSiteThemeSelected()) {
//			generalsettingspageobject.clickSiteThemeCheckbox();
//			softassert.assertTrue(utils.actionompletedalert(),
//					"Successful alert is not displayed after click on the site moode checkbox");
//			utils.waitTillAlertDisappear();
//		}
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		softassert.assertTrue(generalsettingspageobject.isSiteThemeSelected(),
//				"Site theme mode checkbox is not selected");
//		utils.waitTillAlertDisappear();
//		softassert.assertAll();
//	}
//
//	@Test(priority = 4)
//	public void change_Theme_To_CustomThemeMode_And_Varification() throws InterruptedException {
//
//		helper.visitToGeneralSettings();
//
//		generalsettingspageobject.clickCustomThemeCheckbox();
//
//		String hexcolor = utils.generateHexColor();
//		generalsettingspageobject.enterHexColor(hexcolor);
//		;
//		generalsettingspageobject.clickCustomThemeSubmitButton();
//		softassert.assertTrue(utils.actionompletedalert(),
//				"Successful alert is not displayed after click on the Submit button of custom theme");
//		utils.waitTillAlertDisappear();
//
//		helper.visitToGeneralSettings();
//
//		generalsettingspageobject.clickCustomThemeCheckbox();
//
//		Thread.sleep(3000);
//		softassert.assertEquals(generalsettingspageobject.getHexColor(), hexcolor.toLowerCase(),
//				"Custom theme hex color value is not updated");
//		utils.waitTillAlertDisappear();
//
//		softassert.assertAll();
//	}
//
//	@Test(priority = 4)
//	public void change_Date_Format() throws InterruptedException
//
//	{
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickDateformatDropdown();
//		utils.selectDropDownOptionType2("MM/DD/YYYY");
//		generalsettingspageobject.clickSaveDateFormat();
//		softassert.assertTrue(utils.actionompletedalert(),
//				"Alert is not displayed click on the save button of date format");
//		utils.waitTillAlertDisappear();
//		helper.visitToGeneralSettings();
//
//		Thread.sleep(2000);
//		softassert.assertEquals(generalsettingspageobject.getSelectedDateFormat(), "MM/DD/YYYY",
//				"Date format is not updated in the General settings page");
//		softassert.assertAll();
//
//	}

	@Test(priority = 5)
	public void enter_Acknowlegement_Text_Validate_Detail_Perisitance() throws InterruptedException

	{
		String ackText = RandomStringUtils.randomAlphabetic(100);
		helper.visitToGeneralSettings();
		Thread.sleep(2000);
		generalsettingspageobject.clickAcknowledgementAccordion();
		generalsettingspageobject.enterAcknowledgementText(ackText);
		generalsettingspageobject.clickSaveAcknowledgementButton();

		softassert.assertTrue(utils.actionompletedalert(),
				"Successful alert is not displayed after click on the Save Acknowledgement button");
		utils.waitTillAlertDisappear();
		helper.visitToGeneralSettings();
		Thread.sleep(2000);
		generalsettingspageobject.clickAcknowledgementAccordion();
		softassert.assertEquals(generalsettingspageobject.getAcknowledgementText(), ackText,
				"Acknowledgement text is not updated in the General settings page");
		softassert.assertAll();

	}

//	@Test(priority = 6)
//	public void change_Default_Currency_And_Validate_Persistance() throws InterruptedException
//
//	{
//	}
//
//	@Test(priority = 7)
//	public void change_Language() throws InterruptedException
//
//	{
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickLanguageDropdown();
//
//		String lan = null;
//
//		if (generalsettingspageobject.getSelectedLanguage().equals("English")
//				|| !generalsettingspageobject.getSelectedLanguage().equals("German")) {
//			utils.selectDropDownOption("German");
//			utils.actionompletedalert();
//			lan = "German";
//		} else if (generalsettingspageobject.getSelectedLanguage().equals("German")
//				|| !generalsettingspageobject.getSelectedLanguage().equals("English")) {
//			utils.selectDropDownOption("English");
//
//			utils.actionompletedalert();
//			lan = "English";
//		}
//
//		// Thread.sleep(2000);
//		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
//		utils.waitTillAlertDisappear();
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		softassert.assertEquals(generalsettingspageobject.getSelectedLanguage(), lan,
//				"Language is not updated in the General settings page");
//
//		softassert.assertAll();
//		
//		
//		 if (!generalsettingspageobject.getSelectedLanguage().equals("English")) {
//			utils.selectDropDownOption("English");
//			utils.actionompletedalert();
//			};
//		
//		
//		
//
//	}

//	@Test(priority = 8)
//	public void enable_FavIcon_And_Validate() throws InterruptedException {
//
//		helper.visitToGeneralSettings();
//		Thread.sleep(3000);
//		// link[@rel='shortcut icon']
//
//		// href="https://kb.hr365.us/HRMS-HR365/Images/PM365/performance-management-Outer.png"
//
//		String favicon = "/PM365/performance-management-Outer.png";
//
//		if (generalsettingspageobject.getFaviconToggle().equalsIgnoreCase("false")) {
//			generalsettingspageobject.clickFaviconToggle();
//			softassert.assertTrue(utils.actionompletedalert(),
//					"Successful alert is not displayed after click on the fav icon Trun on");
//		}
//
//		utils.refresh();
//		helper.visitToGeneralSettings();
//		Thread.sleep(3000);
//		softassert.assertTrue(generalsettingspageobject.getFaviconToggle().equalsIgnoreCase("true"),
//				"Fav Ion Toggle is not in on mode after click on the fave icon toggle");
//		softassert.assertTrue(generalsettingspageobject.getheaderfaviconURL().contains(favicon),
//				"Fav Icon is not updated");
//		softassert.assertAll();
//	}
//
//	@Test(priority = 9)
//	public void disable_Fav_Icon_And_Validate() throws InterruptedException {
//
//		helper.visitToGeneralSettings();
//
//		Thread.sleep(3000);
//		String sharepointicon = "_layouts/15/images/favicon.ico";
//
//		if (generalsettingspageobject.getFaviconToggle().equalsIgnoreCase("true")) {
//			generalsettingspageobject.clickFaviconToggle();
//			softassert.assertTrue(utils.actionompletedalert(),
//					"Successful alert is not displayed after click on the fav icon Trun off");
//		}
//
//		utils.refresh();
//		helper.visitToGeneralSettings();
//		Thread.sleep(3000);
//		softassert.assertTrue(generalsettingspageobject.getFaviconToggle().equalsIgnoreCase("false"),
//				"Fav Ion Toggle is not in off mode after click on the fav icon toggle");
//
//		softassert.assertTrue(generalsettingspageobject.getheaderfaviconURL().contains(sharepointicon),
//				"SharePoint icon is not updated");
//		System.out.println(generalsettingspageobject.getheaderfaviconURL());
//		softassert.assertAll();
//	}
//
//	@Test(priority = 10)
//	public void Update_BrandLogo_And_Validate_On_Side_Nav_Pan() throws InterruptedException, IOException
//
//	{
//
//		helper.visitToGeneralSettings();
//
//		Thread.sleep(2000);
//		utils.uploadBulkFile(ConfigProp.UploadLogoURL.getKey());
//		// generalsettingspageobject.clickCropButton();
//		generalsettingspageobject.clickSaveUploadLogoButton();
//		softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
//		utils.waitTillAlertDisappear();
//
//		utils.refresh();
//
//		sidnavpanelpageobject.clickHamburgerButton();
//		Thread.sleep(1000);
//
//		softassert.assertTrue(!generalsettingspageobject.getLogo().contains("kb.hr365"),
//				"Updated logo is not displaying on side nav pan");
//
//	}
//
//	@Test(priority = 11)
//	public void reset_BrandLogo_And_Validate_On_Side_Nav_Pan() throws InterruptedException
//
//	{
//		helper.visitToGeneralSettings();
//
//		Thread.sleep(2000);
//		try {
//			if (utils.displayCheck(generalsettingspageobject.deleteButton) == false) {
//				Update_BrandLogo_And_Validate_On_Side_Nav_Pan();
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new SkipException(
//					"Skipping this test due to reset button is not available as the Upload logo is not working");
//		}
//
//		helper.visitToGeneralSettings();
//
//		Thread.sleep(2000);
//		generalsettingspageobject.clickDeleteButton();
//		utils.clickConfirmButton();
//		softassert.assertTrue(utils.actionompletedalert(),
//
//				"Successful alert is not displayed after clcick on the delete logo button");
//		utils.waitTillAlertDisappear();
//		utils.refresh();
//		sidnavpanelpageobject.clickHamburgerButton();
//		Thread.sleep(2000);
//		softassert.assertTrue(generalsettingspageobject.getLogo().contains("kb.hr365"), "Logo is not reset to default");
//		softassert.assertAll();
//
//	}
//
//	@Test(priority = 12)
//
//	public void Hide_Side_Nav_Panel_Component_And_Validate() throws InterruptedException {
//		helper.visitToGeneralSettings();
//
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//
//		if (generalsettingspageobject.isHideSideNavigationPanelEnabled().equalsIgnoreCase("false")) {
//			generalsettingspageobject.clickHideSideNavigationPanelToggle();
//
//			softassert.assertTrue(utils.actionompletedalert(),
//					"Successful alert is not displayed after click on the fav icon Trun off");
//		}
//
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//		Thread.sleep(2000);
//		softassert.assertTrue(generalsettingspageobject.isHideSideNavigationPanelEnabled().equalsIgnoreCase("True"),
//				"Hide Side Navigation Panel Toggle is not in off mode after click on the toggle");
//		utils.waitTillAlertDisappear();
//		softassert.assertAll();
//
//	}
//
//	@Test(priority = 13)
//
//	public void Hide_WebPart_Title_And_Validate() throws InterruptedException {
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//		if (generalsettingspageobject.isHideWebPartTitleEnabled().equalsIgnoreCase("false")) {
//			generalsettingspageobject.clickHideWebPartTitleToggle();
//			softassert.assertTrue(utils.actionompletedalert(),
//					"Successful alert is not displayed after clicking on the Hide WebPart Title toggle");
//			utils.waitTillAlertDisappear();
//		}
//
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//		Thread.sleep(2000);
//		softassert.assertTrue(generalsettingspageobject.isHideWebPartTitleEnabled().equalsIgnoreCase("true"),
//				"Hide WebPart Title Toggle is not in on mode after click on the toggle");
//		softassert.assertAll();
//	}
//
//	@Test(priority = 14)
//	public void Remove_Custom_Webpart_CSS_And_Validate() throws InterruptedException {
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//		if (generalsettingspageobject.isRemoveCustomWebpartCssEnabled().equalsIgnoreCase("false")) {
//			generalsettingspageobject.clickRemoveCustomWebpartCssToggle();
//			softassert.assertTrue(utils.actionompletedalert(),
//					"Successful alert is not displayed after clicking on the Remove Custom Webpart CSS toggle");
//		}
//		utils.refresh();
//		helper.visitToGeneralSettings();
//		generalsettingspageobject.clickSharepointConfigButton();
//		Thread.sleep(2000);
//		softassert.assertTrue(generalsettingspageobject.isRemoveCustomWebpartCssEnabled().equalsIgnoreCase("true"),
//				"Remove Custom Webpart CSS Toggle is not in on mode after click on the toggle");
//		softassert.assertAll();
//	}
//
//	@Test(priority = 15)
//	public void Hide_Top_Command_Bar_On_SharePoint_Page_And_Validate() throws InterruptedException {
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//		if (generalsettingspageobject.isHideTopCommandBarEnabled().equalsIgnoreCase("false")) {
//			generalsettingspageobject.clickHideTopCommandBarToggle();
//			softassert.assertTrue(utils.actionompletedalert(),
//					"Successful alert is not displayed after clicking on the Hide Top Command Bar toggle");
//		}
//
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//		softassert.assertTrue(generalsettingspageobject.isHideTopCommandBarEnabled().equalsIgnoreCase("true"),
//				"Hide Top Command Bar Toggle is not in on mode after click on the toggle");
//		softassert.assertAll();
//	}
//
//	@Test(priority = 16)
//
//	public void Hide_Top_Bar_On_SharePoint_And_Validate() throws InterruptedException {
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//		if (generalsettingspageobject.isHideTopBarEnabled().equalsIgnoreCase("false")) {
//			generalsettingspageobject.clickHideTopBarToggle();
//			softassert.assertTrue(utils.actionompletedalert(),
//					"Successful alert is not displayed after clicking on the Hide Top Bar toggle");
//		}
//
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//		Thread.sleep(2000);
//		softassert.assertTrue(generalsettingspageobject.isHideTopBarEnabled().equalsIgnoreCase("true"),
//				"Hide Top Bar Toggle is not in on mode after click on the toggle");
//		softassert.assertAll();
//	}
//
//	@Test(priority = 17)
//	public void Hide_Top_Site_Header_And_Validate() throws InterruptedException {
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//		if (generalsettingspageobject.isHideTopSiteHeaderEnabled().equalsIgnoreCase("false")) {
//			generalsettingspageobject.clickHideTopSiteHeaderToggle();
//			softassert.assertTrue(utils.actionompletedalert(),
//					"Successful alert is not displayed after clicking on the Hide Top Site Header toggle");
//		}
//
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//		softassert.assertTrue(generalsettingspageobject.isHideTopSiteHeaderEnabled().equalsIgnoreCase("true"),
//				"Hide Top Site Header Toggle is not in on mode after click on the toggle");
//		softassert.assertAll();
//	}
//
//	@Test(priority = 18)
//	public void Hide_Comments_Wrapper_And_Validate() throws InterruptedException {
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//		if (generalsettingspageobject.isHideCommentsWrapperEnabled().equalsIgnoreCase("false")) {
//			generalsettingspageobject.clickHideCommentsWrapperToggle();
//			softassert.assertTrue(utils.actionompletedalert(),
//					"Successful alert is not displayed after clicking on the Hide Comments Wrapper toggle");
//		}
//
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//		Thread.sleep(2000);
//		softassert.assertTrue(generalsettingspageobject.isHideCommentsWrapperEnabled().equalsIgnoreCase("true"),
//				"Hide Comments Wrapper Toggle is not in on mode after click on the toggle");
//		softassert.assertAll();
//	}
//
//	@Test(priority = 19)
//	public void Unhide_Side_Nav_Panel_Component_And_Validate() throws InterruptedException {
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//
//		if (generalsettingspageobject.isHideSideNavigationPanelEnabled().equalsIgnoreCase("true")) {
//			generalsettingspageobject.clickHideSideNavigationPanelToggle();
//			softassert.assertTrue(utils.actionompletedalert(),
//					"Successful alert is not displayed after turning OFF Hide Side Navigation Panel");
//		}
//
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//
//		softassert.assertTrue(generalsettingspageobject.isHideSideNavigationPanelEnabled().equalsIgnoreCase("false"),
//				"Hide Side Navigation Panel Toggle is not OFF after toggle");
//
//		utils.waitTillAlertDisappear();
//		softassert.assertAll();
//	}
//
//	@Test(priority = 20)
//	public void Unhide_WebPart_Title_And_Validate() throws InterruptedException {
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//
//		if (generalsettingspageobject.isHideWebPartTitleEnabled().equalsIgnoreCase("true")) {
//			generalsettingspageobject.clickHideWebPartTitleToggle();
//			softassert.assertTrue(utils.actionompletedalert(),
//					"Successful alert is not displayed after turning OFF Hide WebPart Title");
//			utils.waitTillAlertDisappear();
//		}
//
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//		Thread.sleep(2000);
//		softassert.assertTrue(generalsettingspageobject.isHideWebPartTitleEnabled().equalsIgnoreCase("false"),
//				"Hide WebPart Title Toggle is not OFF after toggle");
//
//		softassert.assertAll();
//	}
//
//	@Test(priority = 21)
//	public void Dont_Remove_Custom_Webpart_CSS_And_Validate() throws InterruptedException {
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//
//		if (generalsettingspageobject.isRemoveCustomWebpartCssEnabled().equalsIgnoreCase("true")) {
//			generalsettingspageobject.clickRemoveCustomWebpartCssToggle();
//			softassert.assertTrue(utils.actionompletedalert(),
//					"Successful alert is not displayed after turning OFF Remove Custom Webpart CSS");
//		}
//
//		utils.refresh();
//		helper.visitToGeneralSettings();
//		generalsettingspageobject.clickSharepointConfigButton();
//		Thread.sleep(2000);
//		softassert.assertTrue(generalsettingspageobject.isRemoveCustomWebpartCssEnabled().equalsIgnoreCase("false"),
//				"Remove Custom Webpart CSS Toggle is not OFF after toggle");
//
//		softassert.assertAll();
//	}
//
//	@Test(priority = 22)
//	public void Unhide_Top_Command_Bar_On_SharePoint_Page_And_Validate() throws InterruptedException {
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//
//		if (generalsettingspageobject.isHideTopCommandBarEnabled().equalsIgnoreCase("true")) {
//			generalsettingspageobject.clickHideTopCommandBarToggle();
//			softassert.assertTrue(utils.actionompletedalert(),
//					"Successful alert is not displayed after turning OFF Hide Top Command Bar");
//		}
//
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//		Thread.sleep(2000);
//		softassert.assertTrue(generalsettingspageobject.isHideTopCommandBarEnabled().equalsIgnoreCase("false"),
//				"Hide Top Command Bar Toggle is not OFF after toggle");
//
//		softassert.assertAll();
//	}
//
//	@Test(priority = 23)
//	public void Unhide_Top_Bar_On_SharePoint_And_Validate() throws InterruptedException {
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//
//		if (generalsettingspageobject.isHideTopBarEnabled().equalsIgnoreCase("true")) {
//			generalsettingspageobject.clickHideTopBarToggle();
//			softassert.assertTrue(utils.actionompletedalert(),
//					"Successful alert is not displayed after turning OFF Hide Top Bar");
//		}
//
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//		Thread.sleep(2000);
//		softassert.assertTrue(generalsettingspageobject.isHideTopBarEnabled().equalsIgnoreCase("false"),
//				"Hide Top Bar Toggle is not OFF after toggle");
//
//		softassert.assertAll();
//	}
//
//	@Test(priority = 24)
//	public void Unhide_Top_Site_Header_And_Validate() throws InterruptedException {
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//
//		if (generalsettingspageobject.isHideTopSiteHeaderEnabled().equalsIgnoreCase("true")) {
//			generalsettingspageobject.clickHideTopSiteHeaderToggle();
//			softassert.assertTrue(utils.actionompletedalert(),
//					"Successful alert is not displayed after turning OFF Hide Top Site Header");
//		}
//
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//		Thread.sleep(2000);
//		softassert.assertTrue(generalsettingspageobject.isHideTopSiteHeaderEnabled().equalsIgnoreCase("false"),
//				"Hide Top Site Header Toggle is not OFF after toggle");
//
//		softassert.assertAll();
//	}
//
//	@Test(priority = 25)
//	public void Unhide_Comments_Wrapper_And_Validate() throws InterruptedException {
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//
//		if (generalsettingspageobject.isHideCommentsWrapperEnabled().equalsIgnoreCase("true")) {
//			generalsettingspageobject.clickHideCommentsWrapperToggle();
//			softassert.assertTrue(utils.actionompletedalert(),
//					"Successful alert is not displayed after turning OFF Hide Comments Wrapper");
//		}
//
//		helper.visitToGeneralSettings();
//		Thread.sleep(2000);
//		generalsettingspageobject.clickSharepointConfigButton();
//		Thread.sleep(2000);
//		softassert.assertTrue(generalsettingspageobject.isHideCommentsWrapperEnabled().equalsIgnoreCase("false"),
//				"Hide Comments Wrapper Toggle is not OFF after toggle");
//
//		softassert.assertAll();
//	}

	@Test(dataProvider = "ratingTypes",priority = 26)
	public void select_overallRating_Type_And_validate(String ratingType) throws InterruptedException {
		helper.visitToGeneralSettings();

		utils.waitForSpinnerToDisappear();
		Thread.sleep(2000);
		
	
		if (!generalsettingspageobject.isRatingTypeSelected(ratingType)) {
			generalsettingspageobject.selectRatingType(ratingType);
			softassert.assertTrue(utils.actionompletedalert(), "Alert is not displayed");
			utils.waitTillAlertDisappear();
		}
		helper.visitToGeneralSettings();
		utils.waitForSpinnerToDisappear();
		Thread.sleep(2000);
		softassert.assertTrue(generalsettingspageobject.isRatingTypeSelected(ratingType),
				ratingType + " check box is not in selected state");
		softassert.assertAll();

	}
	

	@DataProvider(name = "ratingTypes")
	public Object[][] getRatingTypes() {
		return new Object[][] { { "absolute rating" }, { "average rating" }, { "absolute average rating" } };
	}

	@AfterClass
	public void teardown() {
		quitBrowser();
	}

}
