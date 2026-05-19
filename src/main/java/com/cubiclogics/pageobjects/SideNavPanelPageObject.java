

package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.cubiclogics.utility.Utils;

public class SideNavPanelPageObject {

	WebDriver driver;
	WebDriverWait wait;
	Actions actions;
	JavascriptExecutor jse;
	Utils utils;

	public SideNavPanelPageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		this.actions = new Actions(driver);
		this.utils = new Utils(driver);
		this.jse = (JavascriptExecutor) driver;
	}

	// ================= LOCATORS =================

	private By hamburgerButton = By.xpath("//div[@class='menuIcon']//i[@data-icon-name='GlobalNavButton']");
	private By homeLink = By.xpath("//div[@id='MasterNavbar-div1']//div[@name='Home']//a[@title='Home']");
	private By kpiLink = By.xpath("(//div[@name='KPI']//a[@title='KPI'])[2]");
	private By delegationLink = By.xpath("(//div[@name='Delegation']//a[@title='Delegation'])[2]");
	private By documentsButton = By.xpath("(//div[@name='Document(s)']//button[@title='Document(s)'])[2]");
	private By dashboardButton = By.xpath("//div[@name='Dashboard']//button[@title='Dashboard']");
	private By settingsLink = By.xpath("//div[@id='EPMSettings57']");
	private By helpButton = By.xpath("//div[@name='Help']//button[@title='Help']");
	private By administrationLink = By
			.xpath("(//div[@name='Administration']//button[contains(@class,'ms-Nav-chevronButton')])[2]");
	private By usersButton = By.xpath("//div[@name='User(s)']//button[@title='User(s)']");
	public By departmentsButton = By.xpath("//div[@name='Departments']//button[@title='Departments']");
	public By locationsButton = By.xpath("//div[@name='Locations']//button[@title='Locations']");
	public By jobTitlesButton = By.xpath("//div[@name='Job Title(s)']//button[@title='Job Title(s)']");
	private By categoryButton = By.xpath("//div[@name='Category']//button[@title='Category']");
	private By krasLocator = By.xpath("//button[contains(@title,'KRA')]");
	private By goalLocator = By.xpath("//button[contains(@title,'Goal')]");
	private By competencySkillsButton = By.xpath("(//button[contains(@title,'Competency')])[1]");
	private By templateOption = By.xpath("//div[@name='Template(s)']//button[@title='Template(s)']");
	private By oneToOneTemplateButton = By.xpath("//div[@name='1:1 Template']//button[@title='1:1 Template']");
	private By feedbackTemplateButton = By
			.xpath("//div[@name='Feedback Template']//button[@title='Feedback Template']");
	private By reportButton = By.xpath("//div[@name='Report']//button[@title='Report']");
	private By reviewReportLink = By.xpath("//div[@name='Review Report']//a[@title='Review Report']");

	// ================= REUSABLE WAIT METHODS =================

	private WebElement waitForClickable(By locator) {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(locator)));
	}

	private WebElement waitForVisible(By locator) {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(locator)));
	}

	// ================= ACTION METHODS =================

	public void clickHamburgerButton() {
		WebElement element = waitForClickable(hamburgerButton);
		actions.moveToElement(element).click().perform();
	}

	public void clickHome() {
		waitForClickable(homeLink).click();
	}

	public void clickKPI() {
		waitForClickable(kpiLink).click();
	}

	public void clickDelegation() {
		
		wait.until(driver -> {
			try {
				WebElement element = waitForClickable(delegationLink);
				element.click();
				return true;
			} catch (StaleElementReferenceException e) {
				return false;
			}
		});
		
		
		
		
		
		
		
	}

	public void clickDocuments() {
	wait.until(driver -> {
		try {
			WebElement element = waitForClickable(documentsButton);
			element.click();
			return true;
		} catch (StaleElementReferenceException e) {
			return false;
		}
	});
	
	
	}

	public void clickDashboard() {
		waitForClickable(dashboardButton).click();
	}

	public void clickSettings() {
		try {

			WebElement element = waitForClickable(settingsLink);

			actions.moveToElement(element).click().perform();
		} catch (Exception e) {
			driver.navigate().refresh();
			waitForClickable(settingsLink).click();
		}
	}

	public void clickHelp() {
		waitForClickable(helpButton).click();
	}

	public void clickAdministration() {

		WebElement element = waitForClickable(administrationLink);

		// jse.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
		try {

			Thread.sleep(1000);
			jse.executeScript("arguments[0].click();", element);
		}

		catch (Exception e) {

		}

	}

	public void clickUsers() {
		waitForClickable(usersButton).click();
	}

	public void clickDepartments() {
		waitForClickable(departmentsButton).click();
	}

	public void clickLocations() {
		waitForClickable(locationsButton).click();
	}

	public void clickJobTitles() {
		waitForClickable(jobTitlesButton).click();
	}

	public void clickCategory() {
		waitForClickable(categoryButton).click();
	}

	public void clickKRAs() {

		wait.until(driver -> {
			try {
				WebElement element = waitForClickable(krasLocator);
				jse.executeScript("arguments[0].click();", element);
				return true;
			} catch (StaleElementReferenceException e) {
				return false;
			}
		});
	}

	public void clickGoals() {	
		waitForClickable(goalLocator).click();
	}

	public void clickCompetencySkills() {
		waitForClickable(competencySkillsButton).click();
	}

	public void clickTemplates() {
		wait.until(driver -> {
			try {
				WebElement element = waitForClickable(templateOption);
				element.click();
				return true;
			} catch (StaleElementReferenceException e) {
				return false;
			}
		});
	}

	

	public void clickOneToOneTemplate() {
//		waitForClickable(oneToOneTemplateButton).click();
		driver.findElement(
			    By.xpath("//div[normalize-space()='1:1 Template']")
			).click();
	}

	public void clickFeedbackTemplate() {
		waitForClickable(feedbackTemplateButton).click();
	}

	public void clickReport() {
		waitForClickable(reportButton).click();
	}

	public void clickReviewReport() {
		waitForClickable(reviewReportLink).click();
	}
}