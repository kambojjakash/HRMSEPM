package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePageObject {

	WebDriver driver;
	WebDriverWait wait;

	public HomePageObject(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		PageFactory.initElements(driver, this);
	}
	


	public void click(WebElement element) {
	//	wait.until(ExpectedConditions.elementToBeClickable(element)).click();
		wait.until(
				ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(element))).click();;
	}

	@FindBy(name = "My Team")
	private WebElement myTeamTab;

	@FindBy(name = "Additional Reviews")
	private WebElement additionalReviewsTab;

	@FindBy(name = "360 Feedback")
	private WebElement feedback360Tab;

	@FindBy(name = "Praise")
	private WebElement praiseTab;

	@FindBy(name = "PIP")
	private WebElement pipTab;

	@FindBy(name = "My Task(s)")
	private WebElement myTasksTab;

	@FindBy(name = "Requests")
	private WebElement requestsTab;

	public void clickMyTeam() {
		click(myTeamTab);
	}

	public void clickAdditionalReviews() {
		click(additionalReviewsTab);
	}

	public void clickFeedback360() {
		click(feedback360Tab);
	}

	public void clickPraise() {
		click(praiseTab);
	}

	public void clickPIP() {
		click(pipTab);
	}

	public void clickMyTasks() {
		click(myTasksTab);
	}

	public void clickRequests() {
		click(requestsTab);
	}

	

	
}
