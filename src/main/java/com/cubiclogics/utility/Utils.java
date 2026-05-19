package com.cubiclogics.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.TextStyle;
import java.time.temporal.WeekFields;
import java.time.DayOfWeek;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.cubiclogics.properties.ConfigProp;

import io.restassured.path.json.JsonPath;

public class Utils {

//	private static final String Inputilestream = null;

	static WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	Actions actions;

	public Utils(WebDriver driver) {

		this.driver = driver;

		PageFactory.initElements(driver, this);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		js = (JavascriptExecutor) driver;
		actions = new Actions(driver);

	}

	public static int getRandomNumber(int min, int max) {
		return ThreadLocalRandom.current().nextInt(min, max + 1);
	}

	@FindBy(xpath = "//div[contains(@class,'ms-DatePicker-currentYear')]")
	private WebElement yearelement;

	@FindBy(className = "//div[@class=\"ms-DatePicker-optionGrid_optionGrid_daee6904\"]//child::button")
	private List<WebElement> monthslist;

	@FindBy(xpath = "//td[contains(@class, 'dayWrapper_daee6904_ms-DatePicker')]//span")
	private List<WebElement> dateslist;

//	@FindBy(xpath = "//div[@role='listbox']//div")
//	private List<WebElement> reactDropDownList;

	@FindBy(xpath = "//div[@class='swal2-success-ring']")

	private WebElement actioncompletedalert;

	@FindBy(xpath = "//span[@class='swal2-x-mark']")

	private WebElement actionnotcompletedalert;

	private By verticalEllipseIcon = By.xpath("//i[@data-icon-name='MoreVertical']");

	public void clickVerticalElipseIcon() {

		WebElement element = wait.until(
				ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(verticalEllipseIcon)));

		js.executeScript("arguments[0].click()", element);
	}

	private By editIcon = By.xpath("//ul[contains(@class,'ms-ContextualMenu-list')]//i[@data-icon-name='Edit']");
	private By deleteIcon = By.xpath("//ul[contains(@class,'ms-ContextualMenu-list')]//i[@data-icon-name='Delete']");
	private By archiveIcon = By.xpath("//ul[contains(@class,'ms-ContextualMenu-list')]//i[@data-icon-name='Archive']");
	private By cloneIcon = By
			.xpath("//ul[contains(@class,'ms-ContextualMenu-list')]//i[@data-icon-name='DependencyAdd']");
	private By disableIcon = By.id("projectDetailist_DisableProject");
	private By viewIcon = By.xpath("//ul[contains(@class,'ms-ContextualMenu-list')]//i[@data-icon-name='RedEye']");
	private By undoIcon = By.xpath("//ul[contains(@class,'ms-ContextualMenu-list')]//i[@data-icon-name='Undo']");

	public void clickEditIcon() {

		WebElement element = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(editIcon)));

		actions.moveToElement(element).click(element).build().perform();
	}

	public void clickDeleteIcon() {

		WebElement element = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(deleteIcon)));

		actions.moveToElement(element).click(element).build().perform();
	}

	public void clickArchiveIcon() {

		WebElement element = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(archiveIcon)));

		actions.moveToElement(element).click(element).build().perform();
	}

	public void clickCloneIcon() {

		WebElement element = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(cloneIcon)));

		actions.moveToElement(element).click(element).build().perform();
	}

	public void clickDisableIcon() {

		WebElement element = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(disableIcon)));

		actions.moveToElement(element).click(element).build().perform();
	}

	public void clickViewIcon() {

		WebElement element = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(viewIcon)));

		actions.moveToElement(element).click(element).build().perform();
	}

	public void clickUndoIcon() {

		WebElement element = wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(undoIcon)));

		actions.moveToElement(element).click(element).build().perform();
	}

	private By confirmButton = By.xpath("//button[contains(@class,'swal2-confirm')]");

	@FindBy(xpath = "//button[contains(@class,'swal2-confirm')]")
	public WebElement confirmButtonWebElement;

	private By confirmButton2 = By.xpath("//button[text()='OK']");

	public void clickConfirmButton() {
		WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(confirmButton));

		actions.moveToElement(btn).pause(Duration.ofSeconds(2)).click(btn).build().perform();
		// btn.click();
	}

	public void clickConfirmButton3() {
		WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(confirmButton2));
		btn.click();
	}

	public void clickConfirmButton2() {

		WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(confirmButton));

		// JavaScriptExecutor click
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", btn);

	}

	@FindBy(xpath = "//div[@role='listbox']//div[1]")
	private WebElement firstOptionDropDownList;

	public void clickfirstOptionDropDownList() {
		firstOptionDropDownList.click();
	}

	public String getfirstOptionDropDownList() {
		return firstOptionDropDownList.getText();
	}

	// button[contains(@class, 'swal2-confirm')]

//	public void selectDate(String year, String month, String date) throws InterruptedException {
//
//		Thread.sleep(2000);
//		String dispyear = yearelement.getText();
//
//		if (dispyear == year)
//
//		{
//
//			for (WebElement singlemonth : monthslist) {
//
//				if (singlemonth.getText().equalsIgnoreCase(month))
//
//				{
//					singlemonth.click();
//					break;
//				}
//
//			}
//
//			for (WebElement singledate : dateslist) {
//
//			}
//
//		}
//
//	}

	@FindBy(xpath = "//div[@class='settingslogs_pagination_dev_static_global']//div[text()='No Data Available']")
	private WebElement nodataavailable;

	public String softassert(String pageID) {
		String xpath = "//div[@id='" + pageID + "']//div[text()='No Data Available']";

		return wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).getText();

	}

	@FindBy(xpath = "//div[@class='ms-List-page' and @role='presentation']//div[@data-list-index='0']//i[@data-icon-name='MoreVertical']")
	private WebElement firstElipseIcon;

	public void clickFirstElipseIcon() {
		firstElipseIcon.click();

	}

//	public void clickGivenRowclickFirstElipseIcon(String pageID, int rowNum) {
//
//		String xpath = "//div[@id='" + pageID
//				+ "']//div[@class='ms-List-page' and @role='presentation']//div[@tabindex='0']//i[@data-icon-name='MoreVertical']";
//		WebElement we = driver.findElement(By.xpath(xpath));
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).click();
//
//	}

	public void grabListItems()

	{

		// Wait for the table to load

		// Loop through the pages
		int currentPage = 1;
		boolean hasNextPage = true;

		while (hasNextPage) {
			// Wait for the rows to load on the current page
			List<WebElement> rows = wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("div.ms-List-cell")));

			// Loop through all rows and fetch data
			for (WebElement row : rows) {
				String rowData = row.getText();
				System.out.println("Row data: " + rowData); // Print the row data
			}

			// Check if there is a "Next" button and if it's enabled
			WebElement nextButton = driver.findElement(By.cssSelector("i[data-icon-name='ChevronRight']"));
			if (nextButton != null && nextButton.isEnabled()) {
				nextButton.click();
				currentPage++;
				// Wait for the page to load after clicking "Next"
				wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.loading-indicator"))); // Adjust
																														// this
																														// based
																														// on
																														// the

				// actual
				// loading
				// indicator
			} else {
				hasNextPage = false; // No next page, exit the loop
			}
		}

	}

	public void waitTillShimmerDisappear()

	{
		wait.until(ExpectedConditions
				.invisibilityOfElementLocated(By.xpath("//div[contains(@class,'ms-Shimmer-container')]")));
	}

	public void waitTillShimmerDisappear2() {

		wait.until(ExpectedConditions
				.invisibilityOfElementLocated(By.xpath("//div[contains(@class,'shimmer-container')]")));
	}

	public void waitForSpinnerToDisappear() {
		// Define the locator for the spinner element
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		By spinnerLocator = By.xpath("//div[contains(@class,'ms-Spinner') and contains(@class,'root')]");

		try {
			wait.until(ExpectedConditions.invisibilityOfElementLocated(spinnerLocator));
		} catch (TimeoutException e) {
			System.out.println("Spinner did not disappear within 30 sec.");
		}
	}

	public void scrollToElement(WebElement element) {

		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}

	public void refresh()

	{
		driver.navigate().refresh();
	}

	public static String propertiesDetails(String Input) throws IOException

	{
		FileInputStream fis = new FileInputStream(
				new File(System.getProperty("user.dir") + "/src/test/java/configurations/config.properties"));

		Properties pro = new Properties();

		pro.load(fis);

		return pro.getProperty(Input);

	}

//	public void selectDropDownOption(String Input) {
//
//		for (WebElement dropdownitem : reactDropDownList)
//
//		{
//
//			if (dropdownitem.getText().equalsIgnoreCase(Input))
//
//			{
//				
//				js.executeScript("arguments[0].click();", dropdownitem);
//				break;
//			}
//
//		}
//
//	}

	@FindBy(xpath = "//div[@role='listbox']//div")
	private By reactDropDownListLocator = By.xpath("//div[@role='listbox']//div");

	public void selectDropDownOption(String input) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Wait for dropdown to be present and visible
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(reactDropDownListLocator));

		boolean optionClicked = false;

		for (int attempt = 0; attempt < 3; attempt++) {
			try {
				List<WebElement> dropdownItems = driver.findElements(reactDropDownListLocator);

				for (WebElement item : dropdownItems) {
					if (item.getText().trim().equalsIgnoreCase(input)) {
						js.executeScript("arguments[0].click();", item);
						optionClicked = true;
						break;
					}
				}

				if (optionClicked)
					break; // Exit outer loop if clicked

			} catch (StaleElementReferenceException e) {
				// Retry after a short wait
				try {
					Thread.sleep(500);
				} catch (InterruptedException ignored) {
				}
			}
		}

		if (!optionClicked) {
			throw new NoSuchElementException("Dropdown option '" + input + "' not found after retries.");
		}
	}

	public boolean isNoDataAvailableDisplayed(String pageid) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(4));
			By noDataLocator = By.xpath("//div[@id='" + pageid
					+ "']//div[contains(@class,'pagination_dev_static_global')]//div[normalize-space()='No data available']");
			return wait.until(ExpectedConditions.visibilityOfElementLocated(noDataLocator)).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	@FindBy(xpath = "//button[@type='button' and contains(@id,'list')]")
	private By reactDropDownListLocator2 = By.xpath("//button[@type='button' and contains(@id,'list')]");

	public void selectDropDownOptionType2(String input) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Wait for dropdown to be present and visible
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(reactDropDownListLocator2));

		boolean optionClicked = false;

		for (int attempt = 0; attempt < 3; attempt++) {
			try {
				List<WebElement> dropdownItems = driver.findElements(reactDropDownListLocator2);

				for (WebElement item : dropdownItems) {
					if (item.getText().trim().equalsIgnoreCase(input)) {
						js.executeScript("arguments[0].click();", item);
						optionClicked = true;
						break;
					}
				}

				if (optionClicked)
					break; // Exit outer loop if clicked

			} catch (StaleElementReferenceException e) {
				// Retry after a short wait
				try {
					Thread.sleep(500);
				} catch (InterruptedException ignored) {
				}
			}
		}

		if (!optionClicked) {
			throw new NoSuchElementException("Dropdown option '" + input + "' not found after retries.");
		}
	}

//	public void selectDropDownOptionByIndex(int index) {
//		if (index >= 0 && index < reactDropDownList.size()) {
//			WebElement dropdownItem = reactDropDownList.get(index);
//
//			// Use JavaScript click to ensure compatibility with React-based dropdowns
//			js.executeScript("arguments[0].click();", dropdownItem);
//		} else {
//			throw new IllegalArgumentException("Invalid index: " + index + ". List size: " + reactDropDownList.size());
//		}
//	}

//	public void selectDropDownOptionByIndex(int index) {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//		 List<WebElement> dropdownItems = wait.until(
//	                ExpectedConditions.visibilityOfAllElementsLocatedBy(reactDropDownList))
//	
//
//		try {
//			Thread.sleep(2000);
//		}
//
//		catch (Exception e) {
//		}
//		wait.until(driver -> !reactDropDownList.isEmpty());
//
//		if (index >= 0 && index < reactDropDownList.size()) {
//			WebElement dropdownItem = reactDropDownList.get(index);
//			js.executeScript("arguments[0].click();", dropdownItem);
//		} else {
//			throw new IllegalArgumentException("Invalid index: " + index + ". List size: " + reactDropDownList.size());
//		}
//	}

	public void selectDropDownOptionByIndex(int index) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		// Wait until elements are present and visible
		List<WebElement> dropdownItems = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(reactDropDownList));

		if (dropdownItems.isEmpty()) {
			throw new RuntimeException("Dropdown list is empty");
		}

		if (index >= 0 && index < dropdownItems.size()) {

			WebElement item = dropdownItems.get(index);

			// Wait until clickable
			wait.until(ExpectedConditions.elementToBeClickable(item));

			try {
				item.click();
			} catch (Exception e) {
				// Fallback for React issues
				js.executeScript("arguments[0].click();", item);
			}

		} else {
			throw new IllegalArgumentException("Invalid index: " + index + ". List size: " + dropdownItems.size());
		}
	}

//	public String getDropDownOptionByIndex(int index) {
//		if (index >= 0 && index < reactDropDownList.size()) {
//			WebElement dropdownItem = reactDropDownList.get(index);
//			String result = dropdownItem.getText().trim();
//			return result;
//		}
//		return "";
//	}

	public String getDropDownOptionByIndex(int index) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		List<WebElement> dropdownItems = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(reactDropDownList));

		if (dropdownItems.isEmpty()) {
			throw new RuntimeException("Dropdown list is empty");
		}

		if (index >= 0 && index < dropdownItems.size()) {

			WebElement item = dropdownItems.get(index);

			// Wait until visible (extra safety)
			wait.until(ExpectedConditions.visibilityOf(item));

			return item.getText().trim();
		}

		throw new IllegalArgumentException("Invalid index: " + index + ". List size: " + dropdownItems.size());
	}

//	public boolean actionompletedalert() {
//		try {
//			// wait.until(ExpectedConditions.visibilityOf(actioncompletedalert)); // ✅ Wait
//			// until visible
//			wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(actioncompletedalert)));
//			return actioncompletedalert.isDisplayed();
//
//		} catch (TimeoutException e) {
//			return false; // alert didn't appear in time
//		}
//	}

	private By actionCompletedAlert = By.cssSelector(".swal2-popup.swal2-icon-success");

	public boolean actionompletedalert() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

			WebElement alert = wait.until(ExpectedConditions.visibilityOfElementLocated(actionCompletedAlert));

			return alert.isDisplayed();

		} catch (TimeoutException e) {
			return false;
		}
	}

	public void waitTillAlertDisappear()

	{

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(actionCompletedAlert));

	}

	public boolean actionocmpletedalertForSyncFuntionality() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(300));
		try {
			wait.until(ExpectedConditions.visibilityOf(actioncompletedalert)); // ✅ Wait until visible
			return actioncompletedalert.isDisplayed(); // safe now
		} catch (TimeoutException e) {
			return false; // alert didn't appear in time
		}
	}

	private By actionNotCompletedAlert = By.cssSelector(".swal2-popup.swal2-icon-error");

	public boolean actionNotCompletedAlert() {
		try {
			// Wait until the alert is visible
			wait.until(ExpectedConditions.visibilityOfElementLocated(actionNotCompletedAlert));

			// Check if the alert is displayed
			return driver.findElement(actionNotCompletedAlert).isDisplayed();
		} catch (TimeoutException e) {
			// Alert didn't appear in time
			return false;
		}
	}

//	public boolean verifyDropDownListItems(String input) {
//		try {
//
//			wait.until(ExpectedConditions.visibilityOfAllElements(reactDropDownList));
//			
//			try 
//			{
//				Thread.sleep(2000);
//			}
//			
//			catch (Exception e)
//			{
//				
//			}
//			
//
//			// Check if any of the items match the input
//			for (WebElement dropdownItem : reactDropDownList) {
//				if (dropdownItem.getText().equalsIgnoreCase(input)) {
//					return true;
//				}
//			}
//		} catch (TimeoutException e) {
//			System.out.println("Dropdown list did not load in time.");
//		}
//		return false;
//	}

	private By reactDropDownList = By.xpath("//div[@role='listbox']//div");

	public boolean verifyDropDownListItems(String input) {
		try {
			// Wait until at least one element is visible
			wait.until(ExpectedConditions.visibilityOfElementLocated(reactDropDownList));

			try {

				Thread.sleep(2000);
			} catch (Exception e) {
			}

			// Fetch elements AFTER wait
			List<WebElement> dropdownItems = wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(reactDropDownList));

			for (WebElement item : dropdownItems) {
				String text = item.getText().trim();
                System.out.println(input);
				if (!text.isEmpty() && text.equalsIgnoreCase(input)) {
					return true;
				}
			}

		} catch (TimeoutException e) {
			System.out.println("Dropdown list did not load in time."+e);
		}

		return false;
	}

	private By reactDropDownList2 = By.xpath("//button[@type='button' and contains(@id,'list')]");

	public boolean verifyDropDownListItems2(String input) {
		try {

			// Wait until at least one element is visible
			wait.until(ExpectedConditions.visibilityOfElementLocated(reactDropDownList2));

			// Optional wait (keep if needed for React rendering)
			try {
				Thread.sleep(2000);
			} catch (Exception e) {
			}

			// Fetch elements AFTER wait
			List<WebElement> dropdownItems = wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(reactDropDownList2));

			// Check if any of the items match the input
			for (WebElement dropdownItem : dropdownItems) {
				String text = dropdownItem.getText().trim();

				if (!text.isEmpty() && text.equalsIgnoreCase(input)) {
					return true;
				}
			}

		} catch (TimeoutException e) {
			System.out.println("Dropdown list did not load in time.");
		}

		return false;
	}

	public void uploadBulkFile(String path)

	{

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		File file = new File(path);
		String absolutePath = file.getAbsolutePath();

		WebElement uploadinput = driver.findElement(By.xpath("//input[contains(@id,'file-input')]"));
		// System.out.print(absolutePath);
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[contains(@id,'file-input')]")));

		uploadinput.sendKeys(absolutePath);
	}

	public void selectDate2(String dateStr) throws InterruptedException {
		// Parse the input date
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		LocalDate targetDate = LocalDate.parse(dateStr, formatter);
		Thread.sleep(3000); // Replace with WebDriverWait in production

		// Navigate to correct year and month
		while (true) {
			String displayedMonthYear = driver.findElement(By.cssSelector(".ms-DatePicker-monthAndYear")).getText();
			DateTimeFormatter displayedFormatter = DateTimeFormatter.ofPattern("MMMM yyyy");
			LocalDate displayedDate = LocalDate.parse("01 " + displayedMonthYear,
					DateTimeFormatter.ofPattern("dd MMMM yyyy"));

			if (displayedDate.getYear() == targetDate.getYear()
					&& displayedDate.getMonthValue() == targetDate.getMonthValue()) {
				break;
			} else if (displayedDate.isBefore(targetDate)) {
				driver.findElement(By.cssSelector(".ms-DatePicker-nextMonth")).click();
			} else {
				driver.findElement(By.cssSelector(".ms-DatePicker-prevMonth")).click();
			}

			Thread.sleep(2000); // wait for animation
		}

		// Select the day
		List<WebElement> dayButtons = driver.findElements(By.cssSelector(".ms-DatePicker-day-button"));

		for (WebElement dayButton : dayButtons) {
			String ariaLabel = dayButton.getAttribute("aria-label");
			if (ariaLabel != null && ariaLabel.contains(targetDate.getMonth().name().substring(0, 1)
					+ targetDate.getMonth().name().substring(1).toLowerCase())) {
				if (ariaLabel.endsWith(String.valueOf(targetDate.getYear()))
						&& ariaLabel.contains(String.valueOf(targetDate.getDayOfMonth()))) {
					dayButton.click();
					break;
				}
			}
		}
	}

	public void selectDate(String dateStr) throws InterruptedException {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		LocalDate targetDate = LocalDate.parse(dateStr, formatter);

		// Wait for calendar to be visible (replace with proper WebDriverWait in
		// production)
		Thread.sleep(2000);

		// Loop to navigate to correct year and month
		while (true) {
			WebElement monthYearElement = driver.findElement(By.xpath("//div[contains(@class,'monthAndYear')]"));
			String displayedMonthYear = monthYearElement.getText(); // e.g., "September 2025"
			DateTimeFormatter displayedFormatter = DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH);
			LocalDate displayedDate = LocalDate.parse("01 " + displayedMonthYear,
					DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH));

			if (displayedDate.getYear() == targetDate.getYear()
					&& displayedDate.getMonthValue() == targetDate.getMonthValue()) {
				break;
			} else if (displayedDate.isBefore(targetDate)) {
				// Click next month
				driver.findElement(By.xpath("//button[@title and contains(@title, 'next month')]")).click();
			} else {
				// Click previous month
				driver.findElement(By.xpath("//button[@title and contains(@title, 'previous month')]")).click();
			}

			Thread.sleep(1000); // Wait for animation
		}

		// Now select the correct day
		List<WebElement> dayButtons = driver.findElements(By.xpath("//td[@role='gridcell']//button"));
		String targetAriaLabel = String.format("%d, %s, %d", targetDate.getDayOfMonth(),
				targetDate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH), targetDate.getYear());

		for (WebElement dayButton : dayButtons) {
			String ariaLabel = dayButton.getAttribute("aria-label");
			if (ariaLabel != null && ariaLabel.equalsIgnoreCase(targetAriaLabel)) {
				actions.moveToElement(dayButton).click(dayButton).build().perform();
				// dayButton.click();
				break;
			}
		}
	}

	public void taskdateselect(String date) throws InterruptedException {
		// driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);

		String targetDateStr = date;
		DateTimeFormatter inputFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		LocalDate targetDate = LocalDate.parse(targetDateStr, inputFormat);

		// Format for comparison and aria-label
		String expectedMonthYear = targetDate.format(DateTimeFormatter.ofPattern("MMMM yyyy"));
		String ariaLabel = targetDate.format(DateTimeFormatter.ofPattern("MMMM d, yyyy"));

		// Step 1: Navigate to correct month/year
		while (true) {
			WebElement monthYearHeader = driver.findElement(By.cssSelector(".ms-DatePicker-monthAndYear"));
			String currentMonthYear = monthYearHeader.getText().trim();

			if (currentMonthYear.equals(expectedMonthYear)) {
				break;
			}

			if (targetDate
					.isAfter(LocalDate.parse("01 " + currentMonthYear, DateTimeFormatter.ofPattern("dd MMMM yyyy")))) {
				driver.findElement(By.cssSelector("button.ms-DatePicker-nextMonth")).click();
			} else {
				driver.findElement(By.cssSelector("button.ms-DatePicker-prevMonth")).click();
			}

			Thread.sleep(300); // allow animation
		}

		// Step 2: Click the date
		String dateSelector = String.format("button[aria-label='%s']", ariaLabel);
		WebElement dateButton = driver.findElement(By.cssSelector(dateSelector));
		dateButton.click();

	}

	public static String randomAddress() {
		String number = RandomStringUtils.randomNumeric(3);
		String street = RandomStringUtils.randomAlphabetic(8).toLowerCase();
		String city = RandomStringUtils.randomAlphabetic(6).toLowerCase();
		String state = RandomStringUtils.randomAlphabetic(2).toUpperCase();
		String zip = RandomStringUtils.randomNumeric(5);

		return number + " " + capitalize(street) + " St, " + capitalize(city) + ", " + state + " " + zip;
	}

	private static String capitalize(String s) {
		if (s == null || s.isEmpty())
			return s;
		return Character.toUpperCase(s.charAt(0)) + s.substring(1);
	}

	public void scrollToBottom() {
		try {

			js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public List<WebElement> detailListCountofFirstPage(String pageid) {

		String xpath = "//div[@id='" + pageid
				+ "']//div[@class='ms-List-page']//div[@data-automationid='DetailsRowFields']";

		List<WebElement> el = driver.findElements(By.xpath(xpath));
		return el;
		// return
		// wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(xpath))).size();
	}

	public void clickVerticalIconGivenRowAndPage(String pageid, int row) {

		String xpath = "//div[@id='" + pageid + "']//div[@class='ms-List-page']//div[@data-list-index='" + (row - 1)
				+ "']//button[@aria-label='Show actions']";
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).click();
	}

	public void clickCircleIconGivenRowAndPage(String pageid, int row) {

		String xpath = "//div[@id='" + pageid + "']//div[@class='ms-List-page']//div[@data-selection-index='"
				+ (row - 1) + "']//i[contains(@class,'Check')]";
		WebElement We = driver.findElement(By.xpath(xpath));
		actions.moveToElement(We).click(We).build().perform();
	}

	public void clickFirstRowPencilIcon(String pageid)

	{
		String xpath = "(//div[@id='" + pageid + "']//i[@data-icon-name='Edit'])[1]";
		WebElement el = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
		js.executeScript("arguments[0].click()", el);

	}

	public void clickFirstRowViewIcon(String pageid)

	{
		String xpath = "(//div[@id='" + pageid + "']//i[@data-icon-name='RedEye'])[1]";
		WebElement el = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
		js.executeScript("arguments[0].click()", el);

	}

	public void clickFirstRowPencilIcon3(String pageid)

	{
		String xpath = "(//div[@id='" + pageid + "']//i[@data-icon-name='Edit'])[1]";
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).click();

	}

	// "(//div[@id='" + pageid + "']//i[@data-icon-name='Edit'])[1]"

	public void clickFirstRowPencilIcon2(String pageid)

	{
		String xpath = "//div[@id='" + pageid + "']//i[@data-icon-name='edit']";
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).click();

	}

	public void clickFirstRowDeleteIcon(String pageid)

	{
		String xpath = "(//div[@id='" + pageid + "']//i[@data-icon-name='Delete'])[1]";
		WebElement el = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
		actions.moveToElement(el).click(el).build().perform();

	}

	public void clickFirstRowDeleteIcon2(String pageid)

	{
		String xpath = "(//div[@id='" + pageid + "']//i[@data-icon-name='Delete'])[2]";
		WebElement el = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
		actions.moveToElement(el).click(el).build().perform();

	}

	public String getTextNoDataAvailable(String pageid) {
		try {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			String xpath = "//div[@id='" + pageid + "']//div[contains(@style,'text-align')]";
			return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText().toLowerCase();
		} catch (Exception e) {
			return "The deleted item still exists, or you tried to verify it too quickly after deletion. Please verify again after some time";
		}
	}

	public boolean displayCheck(WebElement element) {
		try {
			return element.isDisplayed();
		} catch (Exception e) {
			System.out.println("Element not found: " + e.getMessage());
		}
		return false;
	}

	public boolean displayCheck(WebElement element, int sec) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(sec));
			wait.until(ExpectedConditions.visibilityOf(element));
			return element.isDisplayed();
		} catch (TimeoutException e) {
			System.out.println("Element not visible within timeout: " + e.getMessage());
		} catch (NoSuchElementException e) {
			System.out.println("Element not found in DOM: " + e.getMessage());
		} catch (StaleElementReferenceException e) {
			System.out.println("Element became stale: " + e.getMessage());
		}
		return false;
	}

	public boolean isElementDisplayed(By locator) {
		return driver.findElements(locator).size() > 0;
	}

	public boolean isElementDisplayed(By locator, int timeout) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
			wait.until(ExpectedConditions.presenceOfElementLocated(locator));
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	public boolean displayLocaterCheck(By locator) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
			// Once visibleOfElementLocated returns, it guarantees isDisplayed() == true
			return true;
		} catch (TimeoutException | NoSuchElementException e) {
			return false;
		} catch (StaleElementReferenceException e) {
			// Try once more quickly—DOM may have refreshed
			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
				wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
				return true;
			} catch (Exception ex) {
				return false;
			}
		}
	}

	public int getCurrentWeekNumber() {
		LocalDate currentDate = LocalDate.now();

		// Get week number based on default locale
		int weekNumber = currentDate.get(WeekFields.of(Locale.getDefault()).weekOfWeekBasedYear());
		return weekNumber;

	}

	public static String getCurrent(String type) {
		LocalDate today = LocalDate.now();

		if ("day".equalsIgnoreCase(type)) {
			DayOfWeek dayOfWeek = today.getDayOfWeek();
			return dayOfWeek.toString(); // e.g., "TUESDAY"
		} else if ("date".equalsIgnoreCase(type)) {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
			return today.format(formatter); // e.g., "2025-09-10"
		}

		else if ("weeknumber".equalsIgnoreCase(type))

		{

			int weekNumber = today.get(WeekFields.of(Locale.getDefault()).weekOfWeekBasedYear());

			return String.valueOf(weekNumber);

		}

		else {
			return "Invalid input. Use 'date' or 'day'.";
		}
	}

//	public int getDropDownListCount() {
//
//		return reactDropDownList.size();
//	}

	public int getDropDownListCount() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		List<WebElement> dropdownItems = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(reactDropDownList));

		return dropdownItems.size();
	}

	public boolean verifyDisplayShowEntriesPan(String pageid) {

		String xpath = "//div[@id='" + pageid + "']//span[contains(@id,'Dropdown') and contains(@class,'ms-Dropdown')]";
		WebElement We = driver.findElement(By.xpath(xpath));
		actions.moveToElement(We).click(We).build().perform();

		try {
			WebElement We1 = driver.findElement(By.xpath("//div[contains(@class,'dropdownItemsWrapper')]"));
			return We1.isDisplayed();
		}

		catch (Exception e) {
			return false;
		}

	}

	public String generateRandomFutureDate(int maxDaysInFuture) {
		Random random = new Random();
		int daysToAdd = random.nextInt(maxDaysInFuture) + 1; // at least 1 day in future
		LocalDate futureDate = LocalDate.now().plusDays(daysToAdd);

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		return futureDate.format(formatter);
	}

	public String generateRandomPastDate(int maxDaysInPast) {
		Random random = new Random();
		int daysToSubtract = random.nextInt(maxDaysInPast) + 1; // at least 1 day in the past
		LocalDate pastDate = LocalDate.now().minusDays(daysToSubtract);

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		return pastDate.format(formatter);
	}

	public String getCurrentDate() {
		LocalDate today = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		return today.format(formatter);
	}

	public void selectprojectoffDate(String dateStr) throws InterruptedException {
		// Step 1: Parse the target date
		DateTimeFormatter inputFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		LocalDate targetDate = LocalDate.parse(dateStr, inputFormat);

		// Step 2: Loop until the correct month and year are visible in the calendar
		while (true) {
			WebElement monthYearElement = driver
					.findElement(By.cssSelector("[class^='monthAndYear-'] span[aria-live='polite']"));

			String displayedMonthYear = monthYearElement.getText().trim().replaceAll("\\u00A0", " ") // clean
																										// non-breaking
																										// spaces
					.replaceAll("\\s+", " "); // normalize spacing

			// Correct formatter: For "September 2025"
			DateTimeFormatter monthYearFormatter = DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH);
			LocalDate displayedDate;
			try {
				displayedDate = YearMonth.parse(displayedMonthYear, monthYearFormatter).atDay(1);
			} catch (Exception e) {
				throw new RuntimeException("Failed to parse displayed month/year: [" + displayedMonthYear + "]", e);
			}

			// Compare month and year
			if (displayedDate.getMonthValue() == targetDate.getMonthValue()
					&& displayedDate.getYear() == targetDate.getYear()) {
				break;
			} else if (displayedDate.isBefore(targetDate)) {
				WebElement nextButton = driver
						.findElement(By.cssSelector("[class^='headerIconButton-'][title*='Go to next month']"));
				nextButton.click();
			} else {
				WebElement prevButton = driver.findElement(By.xpath(
						"//*[starts-with(@class, 'headerIconButton-') and contains(@title, 'Go to previous month')]"));
				prevButton.click();
			}

			Thread.sleep(1000); // Consider replacing with WebDriverWait
		}

		// Step 3: Select the specific day
		String ariaLabel = String.format("%d, %s, %d", targetDate.getDayOfMonth(),
				targetDate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH), targetDate.getYear());

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement dayToClick = wait.until(ExpectedConditions
				.elementToBeClickable(By.cssSelector("button[class^='dayButton-'][aria-label='" + ariaLabel + "']")));

		dayToClick.click();
	}

	public static String generateHexColor() {
		Random random = new Random();
		int color = random.nextInt(0xFFFFFF + 1); // Range: 0x000000 to 0xFFFFFF
		return String.format("%06X", color);
	}

	public static void selectUserFromSuggestionDropdown2(String emailId) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

		By userByEmail = By
				.xpath("//div[contains(@class,'cp-dropdown-item')]//p[@class='cp-dropdown-email' and @title='" + emailId
						+ "']");

		WebElement emailElement = wait.until(ExpectedConditions.visibilityOfElementLocated(userByEmail));

		emailElement.click();
	}

	public void selectUserFromSuggestionDropdown(String emailId) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String lowerEmail = emailId.toLowerCase();

		// Wait for dropdown container
		wait.until((ExpectedConditions.refreshed(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//div[contains(@class,'cp-dropdown-item')]")))));

		By userByEmail = By
				.xpath("//div[contains(@class,'cp-dropdown-item')]//p[contains(@class,'cp-dropdown-email') and "
						+ "translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='" + lowerEmail
						+ "']");

		WebElement emailElement = wait.until(ExpectedConditions.visibilityOfElementLocated(userByEmail));

		wait.until(ExpectedConditions.elementToBeClickable(emailElement)).click();
//
//	    // Scroll into view (important for headless)
//	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", emailElement);

	}

//	  public static Map<String, String> getJsonData(String setName) {
//
//	        JsonPath jp = new JsonPath(ConfigProp.InputDataJsonFile.getKey());
//
//	        Map<String, String> appraisalData =
//	                jp.getMap(setName);
//
//	        return appraisalData;
//	    }

	public static Map<String, String> getJsonData(String setName) {

		String jsonFilePath = ConfigProp.InputDataJsonFile.getKey();

		String jsonContent;
		try {
			jsonContent = new String(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(jsonFilePath)));
		} catch (Exception e) {
			throw new RuntimeException("Failed to read JSON file: " + jsonFilePath, e);
		}

		JsonPath jp = new JsonPath(jsonContent);

		Map<String, Object> rawMap = jp.getMap(setName);

		Map<String, String> resultMap = new HashMap<>();
		rawMap.forEach((k, v) -> resultMap.put(k, String.valueOf(v)));

		return resultMap;
	}

	public boolean isPageDisplayed(String pageId) {
		By page = By.xpath("//div[@id='" + pageId + "']");

		try {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(page)).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public void closePage(int pageno) {
		By closeButton = By.xpath("(//button[contains(@class,'ms-Panel-closeButton')])[" + pageno + "]");
		wait.until(ExpectedConditions.elementToBeClickable(closeButton)).click();
	}

	public void closePageUsingDetailListID(String id) {
		By closeButton = By
				.xpath("//div[contains(@class,'ms-Panel')] [.//div[@id='" + id + "']]  //button[@aria-label='Close']");
		wait.until(ExpectedConditions.elementToBeClickable(closeButton)).click();
	}

	private By commentTextArea = By.id("Epm360feedbackaction-textfield1");
	private By starRatingButtons = By.className("ms-Rating-button");
	private By submitButton = By.id("Epm360feedbackaction-primarybutton1");
	private By rowLabels = By.xpath("//div[@class='ms-DetailsRow-fields']");

	// Method to fill comment, select stars, and store data in HashMap
	public void fillFeedbackAndSubmit(int starCount) {
		// Initialize the data container (HashMap) to store data for each row
		Map<String, String> dataContainer = new HashMap<>();

		// Get all rows containing the feedback information
		List<WebElement> rows = driver.findElements(rowLabels);

		for (WebElement row : rows) {
			// Get the label for each row (e.g., Question/Category)
			String label = row.findElement(By.xpath("./div[1]")).getText();

			// Create a random comment and fill the comment box
			String comment = "Comment " + RandomStringUtils.randomAlphabetic(10);
			WebElement commentBox = row.findElement(commentTextArea);
			commentBox.clear();
			commentBox.sendKeys(comment);

			// Select the appropriate star rating (0 to 5 stars)
			selectStars(starCount);

			// Store the label, comment, and star rating in the data container
			dataContainer.put(label, "Comment: " + comment + ", Star Rating: " + starCount);

			// Log the information (optional)
			System.out.println("Filled feedback for: " + label);
			System.out.println("Comment: " + comment + " | Star Rating: " + starCount);
		}

		// After filling feedback for all rows, click the submit button
		WebElement submitBtn = driver.findElement(submitButton);
		wait.until(ExpectedConditions.elementToBeClickable(submitBtn));
		submitBtn.click();

		// Log data container (optional)
		System.out.println("Data collected: " + dataContainer);
	}

	// Method to select the star rating for a row
	private void selectStars(int stars) {
		// Find all star rating buttons (max 5 stars)
		List<WebElement> starButtons = driver.findElements(starRatingButtons);

		// Select stars based on the passed number
		for (int i = 0; i < stars && i < starButtons.size(); i++) {
			starButtons.get(i).click();
		}
	}

	public String getFieldType(String fieldName) {

		WebElement container = driver.findElement(By.xpath(
				"//label[normalize-space()='" + fieldName + "']/ancestor::div[contains(@class,'clientAddChild')]"));

		String html = container.getAttribute("outerHTML");

		if (html.contains("cp-search-input")) {
			return "People Picker";
		}

		if (html.contains("react-select-container")) {
			return "Choice Field";
		}

		if (html.contains("ms-DatePicker")) {
			return "Date Field";
		}

		if (html.contains("<textarea")) {
			return "Multi Line Text";
		}

		if (html.contains("type=\"number\"")) {
			return "Number Field";
		}

		// Single Line Text (explicit check)
		if (html.contains("type=\"text\"") && html.contains("ms-TextField-field")) {
			return "Single Line Text";
		}

		return "Unknown Field Type";
	}

	public String getFieldValue(String fieldName) {

		WebElement container = driver.findElement(By.xpath(
				"//label[normalize-space()='" + fieldName + "']/ancestor::div[contains(@class,'clientAddChild')]"));

		// Single line text
		if (!container.findElements(By.cssSelector("input[type='text']")).isEmpty()) {
			return container.findElement(By.cssSelector("input[type='text']")).getAttribute("value").trim();
		}

		// Multi line text
		if (!container.findElements(By.tagName("textarea")).isEmpty()) {
			return container.findElement(By.tagName("textarea")).getAttribute("value").trim();
		}

		// Number field
		if (!container.findElements(By.cssSelector("input[type='number']")).isEmpty()) {
			return container.findElement(By.cssSelector("input[type='number']")).getAttribute("value").trim();
		}

		// People picker
		if (!container.findElements(By.cssSelector(".cp-search-input")).isEmpty()) {
			return container.findElement(By.cssSelector(".cp-search-input")).getAttribute("value").trim();
		}

		// Date picker
		if (!container.findElements(By.cssSelector(".ms-DatePicker")).isEmpty()) {

			WebElement dateElement = container.findElement(By.cssSelector(".ms-TextField-field"));

			return dateElement.getText().trim();
		}

		// Choice dropdown
		if (!container.findElements(By.cssSelector(".react-select__single-value")).isEmpty()) {
			return container.findElement(By.cssSelector(".react-select__single-value")).getText().trim();
		}

		return "";
	}

	public int getColumnIndex(String listId, String columnName) {

		List<WebElement> headers = driver
				.findElements(By.xpath("//div[@id='" + listId + "']//div[@role='columnheader']"));

		for (int i = 0; i < headers.size(); i++) {

			// 🔥 Get only visible text nodes (ignore icons)
			List<WebElement> textSpans = headers.get(i).findElements(By.xpath(".//span[not(*)]"));

			for (WebElement span : textSpans) {

				String text = span.getText().trim();

				if (text.equalsIgnoreCase(columnName)) {
					return i + 1;
				}
			}
		}

		throw new RuntimeException("Column not found: " + columnName);
	}

	public boolean isValuePresentInColumn(String listId, String columnName, String value) {

		int colIndex = getColumnIndex(listId, columnName);

		while (true) {

			List<WebElement> rows = driver.findElements(
					By.xpath("//div[@id='" + listId + "']//div[@role='row' and contains(@class,'ms-DetailsRow')]"));

			for (WebElement row : rows) {

				List<WebElement> cells = row.findElements(By.xpath(".//div[@role='gridcell' or @role='rowheader']"));

				if (cells.size() >= colIndex) {

					String cellText = cells.get(colIndex - 1).getText().trim();

					if (cellText.contains(value)) {
						return true;
					}
				}
			}

			// Pagination
			By nextArrow = By.xpath("//div[@id='" + listId + "']//i[@data-icon-name='ChevronRight']");
			WebElement nextBtn = driver.findElement(nextArrow);

			if (!nextBtn.isEnabled() || nextBtn.getAttribute("class").contains("disabled")) {
				break;
			}

			nextBtn.click();
			wait.until(ExpectedConditions.stalenessOf(rows.get(0)));
		}

		return false;
	}

	public void clickEditIconForValue(String listId, String columnName, String value) {

		int colIndex = getColumnIndex(listId, columnName);

		while (true) {

			List<WebElement> rows = driver.findElements(
					By.xpath("//div[@id='" + listId + "']//div[@role='row' and contains(@class,'ms-DetailsRow')]"));

			for (WebElement row : rows) {

				List<WebElement> cells = row.findElements(By.xpath(".//div[@role='gridcell' or @role='rowheader']"));

				if (cells.size() >= colIndex) {

					String cellText = cells.get(colIndex - 1).getText().trim();

					if (cellText.contains(value)) {

						WebElement editBtn = row.findElement(By.xpath(".//button[@title='Edit']"));

						wait.until(ExpectedConditions.elementToBeClickable(editBtn)).click();
						return;
					}
				}
			}

			// Pagination
			By nextArrow = By.xpath("//div[@id='" + listId + "']//i[contains(@class,'ChevronRight')]");
			WebElement nextBtn = driver.findElement(nextArrow);

			if (!nextBtn.isEnabled() || nextBtn.getAttribute("class").contains("disabled")) {
				break;
			}

			nextBtn.click();
			wait.until(ExpectedConditions.stalenessOf(rows.get(0)));
		}

		throw new RuntimeException("Value does not exist: " + value);
	}

}