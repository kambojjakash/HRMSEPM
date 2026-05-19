package com.cubiclogics.utility;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DetailListReader {

	private WebDriver driver;
	private WebDriverWait wait;

//	@FindBy(css = "#TaskAlert")
	private WebElement taskAlertDiv;

	public DetailListReader(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(driver, this);
	}

	// Fetch column index based on column name
	private int getColumnIndexByName(String columnName, String pageId) {

		this.taskAlertDiv = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(pageId)));
		List<WebElement> headers = taskAlertDiv
				.findElements(By.cssSelector(".ms-DetailsList-headerWrapper [role='columnheader']"));

		for (int i = 0; i < headers.size(); i++) {
			String rawText = headers.get(i).getAttribute("innerText").trim();

			// Remove sort icons (private unicode range)
			String cleanHeader = rawText.replaceAll("[\\uE000-\\uF8FF]", "").trim();

			// Log for debugging
			// System.out.println("Header " + i + ": '" + cleanHeader + "'");

			if (cleanHeader.equalsIgnoreCase(columnName)) {
				return i;
			}
		}
		throw new NoSuchElementException("Column with name '" + columnName + "' not found.");
	}

	// Get cell value based on row index and column name
	public String getValueForGivenColumnNameAndRow(String pageId, int rowIndex, String columnName) {

		try
		{
		
		int colIndex = getColumnIndexByName(columnName, pageId);

		// Wait for row to be visible
		List<WebElement> rows = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				// By.cssSelector("#TaskAlert [role='row'][data-item-index]")

				By.cssSelector("#" + pageId + " [role='row'][data-item-index]")));

		if (rowIndex - 1 >= rows.size()) {
			throw new IndexOutOfBoundsException("Row index " + (rowIndex - 1) + " is out of bounds.");
		}

		WebElement row = rows.get(rowIndex - 1);
		List<WebElement> cells = row.findElements(By.cssSelector(".ms-DetailsRow-cell"));

		if (colIndex >= cells.size()) {
			throw new IndexOutOfBoundsException(
					"Column index " + colIndex + " is out of bounds for row " + (rowIndex - 1));
		}

		return cells.get(colIndex).getText().replaceAll("[^\\x20-\\x7E]", "").trim();
		}
		
		catch(Exception e)
		{
			return "Either item does not exist or search is not working";
		}

	}

	public void getDetailsForGivenColumnNameWithUniqueValue(String id, String columnName, String value)

	{
		String targetTaskName = columnName;

		// Step 1: Find the table wrapper
		WebElement tableWrapper = driver.findElement(By.id(id));

		// Step 2: Extract column headers
		List<WebElement> columnHeaders = tableWrapper
				.findElements(By.cssSelector("div[role='columnheader'] span.ms-DetailsHeader-cellName"));
		List<String> columnNames = new ArrayList<>();
		for (WebElement header : columnHeaders) {
			columnNames.add(header.getText().trim());
		}

		// Step 3: Find all rows
		List<WebElement> rows = tableWrapper
				.findElements(By.cssSelector("div[role='row'][data-automationid='DetailsRow']"));

		// Step 4: Iterate through rows to find the matching Task Name
		for (WebElement row : rows) {
			List<WebElement> cells = row.findElements(By.cssSelector("div.ms-DetailsRow-cell"));

			// Find Task Name (assuming it's the first cell, or use correct column index)
			String taskName = cells.get(0).getText().trim();

			if (taskName.equalsIgnoreCase(targetTaskName)) {
				// Step 5: Print all column name + cell value pairs
				System.out.println("Found row for Task Name: " + taskName);
				for (int i = 0; i < columnNames.size() && i < cells.size(); i++) {
					String columnName1 = columnNames.get(i);
					String cellValue = cells.get(i).getText().trim();
					System.out.println(columnName1 + ": " + cellValue);
				}
				break;
			}
		}

	}

	private int getColumnIndexByName2(String columnName, String pageId) {

		this.taskAlertDiv = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(pageId)));

		List<WebElement> headers = taskAlertDiv
				.findElements(By.cssSelector(".ms-DetailsList-headerWrapper [role='columnheader']"));

		for (int i = 0; i < headers.size(); i++) {

			String rawText = headers.get(i).getAttribute("innerText").trim();

			// Remove sort icons (private unicode range)
			String cleanHeader = rawText.replaceAll("[\\uE000-\\uF8FF]", "").replaceAll("\\s+", " ").trim();

			// 🔥 CHANGE IS HERE → contains instead of equalsIgnoreCase
			if (cleanHeader.toLowerCase().contains(columnName.toLowerCase())) {
				return i;
			}
		}

		throw new NoSuchElementException("Column containing name '" + columnName + "' not found.");
	}

	public String getValueForGivenColumnNameAndRow2(String pageId, int rowIndex, String columnName) {

		int colIndex = getColumnIndexByName2(columnName, pageId);

		List<WebElement> rows = wait.until(ExpectedConditions
				.visibilityOfAllElementsLocatedBy(By.cssSelector("#" + pageId + " [role='row'][data-item-index]")));

		if (rowIndex - 1 >= rows.size()) {
			throw new IndexOutOfBoundsException("Row index " + (rowIndex - 1) + " is out of bounds.");
		}

		WebElement row = rows.get(rowIndex - 1);
		List<WebElement> cells = row.findElements(By.cssSelector(".ms-DetailsRow-cell"));

		if (colIndex >= cells.size()) {
			throw new IndexOutOfBoundsException(
					"Column index " + colIndex + " is out of bounds for row " + (rowIndex - 1));
		}

		return cells.get(colIndex).getText().replaceAll("[^\\x20-\\x7E]", "").trim();
	}

}
