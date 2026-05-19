package com.cubiclogics.utility;

import com.cubiclogics.pageobjects.SideNavPanelPageObject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.cubiclogics.pageobjects.HomeMainTabsPageObject;
import com.cubiclogics.pageobjects.ModulesPageObject;
import com.cubiclogics.pageobjects.SettingsPageObject;

public class Helper {

	SideNavPanelPageObject sideNav;
	SettingsPageObject settingPage;
	WebDriver driver;
	HomeMainTabsPageObject homemaintabspage;
	ModulesPageObject modulepage;
	private WebDriverWait wait;

	public Helper(WebDriver driver) {
		this.driver = driver;

		sideNav = new SideNavPanelPageObject(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		homemaintabspage = new HomeMainTabsPageObject(driver);
		settingPage = new SettingsPageObject(driver);
		modulepage = new ModulesPageObject(driver);
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "(//button[@aria-label='Close'])[2]")
	private WebElement closeSecondPanel;

	public void clickcloseSecondPanel() {

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(closeSecondPanel)));
		closeSecondPanel.click();
	}

	public void visitHome() {
		driver.navigate().refresh();
		sideNav.clickHome();
		;

	}

	public void visitToUser() {
		driver.navigate().refresh();
		sideNav.clickSettings();
		settingPage.clickUsers();
	}

	public void visitToKPICyclePage() {
		driver.navigate().refresh();
		sideNav.clickSettings();
		settingPage.clickKPICycleFeature();

	}

	public void visitToKPIReviewCyclePage() {
		driver.navigate().refresh();
		// sideNav.clickHamburgerButton();
		sideNav.clickKPI();

	}

	public void visitToAppraisalCyclePage() {
		driver.navigate().refresh();
		sideNav.clickSettings();
		settingPage.clickAppraisalCycleFeature();

	}

	public void visitToDepartment() {
		driver.navigate().refresh();
		sideNav.clickHamburgerButton();
		sideNav.clickAdministration();
		sideNav.clickDepartments();

	}

	// =====================================================
	// VISIT DEPARTMENTS
	// =====================================================
	public void visitToDepartments() {
		driver.navigate().refresh();
		sideNav.clickHamburgerButton();
		sideNav.clickAdministration();
		sideNav.clickDepartments();
	}

	// =====================================================
	// VISIT LOCATIONS
	// =====================================================
	public void visitToLocations() {
		driver.navigate().refresh();
		sideNav.clickHamburgerButton();
		sideNav.clickAdministration();
		sideNav.clickLocations();
	}

	// =====================================================
	// VISIT JOB TITLES
	// =====================================================
	public void visitToJobTitles() {
		driver.navigate().refresh();
		sideNav.clickHamburgerButton();
		sideNav.clickAdministration();
		sideNav.clickJobTitles();
	}

	// =====================================================
	// VISIT CATEGORY
	// =====================================================
	public void visitToCategory() {
		driver.navigate().refresh();
		sideNav.clickHamburgerButton();
		sideNav.clickAdministration();
		sideNav.clickCategory();
	}

	// =====================================================
	// VISIT KRA(s)
	// =====================================================
	public void visitToKRAs() throws InterruptedException {
		driver.navigate().refresh();
		sideNav.clickHamburgerButton();
		sideNav.clickAdministration();
		sideNav.clickKRAs();
	}

	// =====================================================
	// VISIT GOALS
	// =====================================================
	public void visitToGoals() {

		driver.navigate().refresh();
		sideNav.clickHamburgerButton();
		sideNav.clickAdministration();
		sideNav.clickGoals();
	}

	// =====================================================
	// VISIT COMPETENCY & SKILLS
	// =====================================================
	public void visitToCompetencyAndSkills() {
		driver.navigate().refresh();
		sideNav.clickHamburgerButton();
		sideNav.clickAdministration();
		sideNav.clickCompetencySkills();
	}

	// =====================================================
	// VISIT TEMPLATE(s)
	// =====================================================
	public void visitToTemplates() {
		driver.navigate().refresh();
		sideNav.clickHamburgerButton();
		sideNav.clickAdministration();
		sideNav.clickTemplates();
	}

	// =====================================================
	// VISIT 1:1 TEMPLATE
	// =====================================================
	public void visitToOneOnOneTemplate() {
		driver.navigate().refresh();
		sideNav.clickHamburgerButton();
		sideNav.clickAdministration();
		sideNav.clickOneToOneTemplate();
	}

	// =====================================================
	// VISIT FEEDBACK TEMPLATE
	// =====================================================

	public void visitToGeneralSettings() {
		driver.navigate().refresh();
		sideNav.clickSettings();
		settingPage.clickGeneralSettings();
	}

	public void visitRatingsPage() {
		driver.navigate().refresh();
		sideNav.clickSettings();
		settingPage.clickRatingsFeature();

	}

	public void visit360RatingPage() {
		driver.navigate().refresh();
		sideNav.clickSettings();
		settingPage.click360FeedbackFeature();
	}

	public void visitTOKRAModuleSetting() {
		driver.navigate().refresh();
		sideNav.clickSettings();
		settingPage.clickKraModuleSection();

	}

	public void visitFeedbackTemplatePage() {

		driver.navigate().refresh();
		sideNav.clickHamburgerButton();
		sideNav.clickAdministration();
		sideNav.clickFeedbackTemplate();

	}

	public void visitAppraisalsPage() {
		driver.navigate().refresh();
		homemaintabspage.clickAppraisalsTab();
	}

	public void visitMyTeamPage() {
		// driver.navigate().refresh();
		homemaintabspage.clickMyTeamTab();
	}

	public void visitAdditionalReviewsPage() {
		driver.navigate().refresh();
		homemaintabspage.clickAdditionalReviewsTab();
	}

	public void visit360FeedbackPage() {
		driver.navigate().refresh();
		sideNav.clickHome();
		homemaintabspage.click360FeedbackTab();
	}

	public void visitPraisePage() {
		driver.navigate().refresh();
		sideNav.clickHome();
		homemaintabspage.clickPraiseTab();
	}

	public void visitPipPage() {

		driver.navigate().refresh();
		sideNav.clickHome();
		homemaintabspage.clickPipTab();
	}

	public void visitMyTasksPage() {
		homemaintabspage.clickMyTasksTab();
	}

	public void visitFeedbackPage() {
		driver.navigate().refresh();
		sideNav.clickHome();
		homemaintabspage.click360FeedbackTab();
	}

	public void visitReleaseAppraisalPage() {
		driver.navigate().refresh();
		homemaintabspage.clickReleaseAppraisalTab();
	}

	public void visitShowTemplate() {
		driver.navigate().refresh();
		sideNav.clickSettings();
		settingPage.clickShowTemplateFeature();
	}

	public void visitAdministration() {
		driver.navigate().refresh();
		sideNav.clickHamburgerButton();
		sideNav.clickAdministration();
	}

	public void visitModulePage() {
		driver.navigate().refresh();
		sideNav.clickSettings();
		settingPage.clickModulesFeature();

	}

	public void visitModulePage2() {
		sideNav.clickSettings();
		settingPage.clickModulesFeature();

	}

	public void vistToHome() {
		driver.navigate().refresh();
		sideNav.clickHome();
	}

	public void visitToOneOnOneMeetings() {
		driver.navigate().refresh();
		sideNav.clickHome();
		homemaintabspage.clickOneOnOneTabTab();

	}

	public void visitSelfReview() {
		driver.navigate().refresh();
		sideNav.clickHome();
		homemaintabspage.clickSelfReviewTab();

	}

	public void visitMyTeam() {
		driver.navigate().refresh();
		sideNav.clickHome();
		homemaintabspage.clickMyTeamTab();

	}

	public void visitRequest() {
		driver.navigate().refresh();
		sideNav.clickHome();
		homemaintabspage.clickRequestsTab();

	}

	public void visitToCalculationSettings() {
		// TODO Auto-generated method stub
		
		driver.navigate().refresh();
		sideNav.clickSettings();
		settingPage.clickCalculation();
		
	}
	
	
	public void visitToDocuments() {
		driver.navigate().refresh();
		sideNav.clickHamburgerButton();
		sideNav.clickDocuments();
	}
	
	
	
	public void visitToDelegation() {
		driver.navigate().refresh();
		sideNav.clickHamburgerButton();
		sideNav.clickDelegation();;
	}
	

}
