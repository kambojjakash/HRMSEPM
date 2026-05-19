package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomeMainTabsPageObject {

	WebDriver driver;
	WebDriverWait wait;
	Actions actions;

	public HomeMainTabsPageObject(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		actions = new Actions(driver);
	}

	// =====================================================
	// APPRAISALS TAB
	// =====================================================

	@FindBy(name = "Appraisals")
	private WebElement appraisalsTab;

	public void clickAppraisalsTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(appraisalsTab))).click();
	}

	// =====================================================
	// MY TEAM TAB
	// =====================================================

	@FindBy(name = "My Team")
	private WebElement myTeamTab;

	public void clickMyTeamTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(myTeamTab))).click();
	}

	// =====================================================
	// ADDITIONAL REVIEWS TAB
	// =====================================================

	@FindBy(name = "Additional Reviews")
	public WebElement additionalReviewsTab;

	public void clickAdditionalReviewsTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(additionalReviewsTab))).click();
	}

	// =====================================================
	// 360 FEEDBACK TAB
	// =====================================================

	@FindBy(xpath="//button[contains(@name,'360 Feedback')]")
	public WebElement feedback360Tab;

	public void click360FeedbackTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(feedback360Tab))).click();
	}

	// =====================================================
	// PRAISE TAB
	// =====================================================

	@FindBy(name = "Praise")
	public WebElement praiseTab;

	public void clickPraiseTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(praiseTab))).click();
	}

	// =====================================================
	// PIP TAB
	// =====================================================

	@FindBy(name = "PIP")
	public WebElement pipTab;

	public void clickPipTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(pipTab))).click();
	}

	// =====================================================
	// MY TASK(S) TAB
	// =====================================================

	@FindBy(name = "My Task(s)")
	private WebElement myTasksTab;

	public void clickMyTasksTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(myTasksTab))).click();
	}

	// =====================================================
	// REQUESTS TAB
	// =====================================================

	@FindBy(xpath = "//button[@name='Requests']")
	private WebElement requestsTab;

	public void clickRequestsTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(requestsTab))).click();
	}

	// =====================================================
	// RELEASE APPRAISAL TAB
	// =====================================================

	@FindBy(name = "Release Appraisal")
	private WebElement releaseAppraisalTab;

	public void clickReleaseAppraisalTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(releaseAppraisalTab))).click();
	}

	@FindBy(xpath = "//button[@name='1:1']")
	public WebElement oneOnOneTab;

	public void clickOneOnOneTabTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(oneOnOneTab))).click();
	}

	@FindBy(xpath = "//button[contains(@name,'Self Review')]")
	private WebElement selfReviewTab;

	public void clickSelfReviewTab() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(selfReviewTab))).click();
	}
}
