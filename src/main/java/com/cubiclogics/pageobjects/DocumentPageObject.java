package com.cubiclogics.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DocumentPageObject {
	
	private WebDriver driver;
	private WebDriverWait wait;
	private org.openqa.selenium.interactions.Actions actions;
	JavascriptExecutor js;

	public DocumentPageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		actions = new Actions(driver);
		js = (JavascriptExecutor) driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	// Pivot Tabs
	@FindBy(xpath = "//button[@name='My Document(s)']")
	private WebElement myDocumentsTab;

	@FindBy(xpath = "//button[@role='tab']//span[text()=\"My Team's Document(s)\"]")
	private WebElement myTeamDocumentsTab;



	// Remarks TextArea
	@FindBy(id = "EPMDocumentMain-textfield1")
	private WebElement remarksTextArea;


	// Upload Button
	@FindBy(id = "EPMDocumentMain-Primarybutton1")
	private WebElement uploadButton;
	
	@FindBy(xpath = "//input[@placeholder='Remarks']")
	private WebElement searchInput;
	
	@FindBy(xpath = "//input[@id='EPMTeamDocument-textfield1' and  @placeholder='Employee Name']")
	private WebElement employeeNameInput;
	
	
	@FindBy(xpath = "//input[@id='EPAllTeamDocuments-textfield1' and  @placeholder='Employee Name']")
	private WebElement allTeamEmployeeNameInput;
	
	
	public void searchAllTeamEmployeeName(String remarks) {
	    WebElement element = wait.until(ExpectedConditions.elementToBeClickable(allTeamEmployeeNameInput));
	    
	    element.click();
	    element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE)); // clear existing text
	    element.sendKeys(remarks);
	}
	
	
	
	
	
	
	
	By pdfView = By.xpath("//div[@id='FileViewer-div1']");
	
	
	public int getPdfView() {
	    List<WebElement> elements = driver.findElements(pdfView);
	    return elements.size(); // returns 0 if not found (no exception)
	}
	
	
	// Click "My Document(s)" tab
	public void clickMyDocumentsTab() {
	    wait.until(ExpectedConditions.elementToBeClickable(myDocumentsTab)).click();
	}

	// Click "My Team's Document(s)" tab
	public void clickMyTeamDocumentsTab() {
	    wait.until(ExpectedConditions.elementToBeClickable(myTeamDocumentsTab)).click();
	}

	// Enter Remarks
	public void enterRemarks(String remarks) {
	    WebElement element = wait.until(ExpectedConditions.visibilityOf(remarksTextArea));
	    
	    element.click();
	    element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE)); // clear existing text
	    element.sendKeys(remarks);
	}
	
	
	public void searchRemarks(String remarks) {
	    WebElement element = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
	    
	    element.click();
	    element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE)); // clear existing text
	    element.sendKeys(remarks);
	}
	
	
	public void searchEmployeeName(String remarks) {
	    WebElement element = wait.until(ExpectedConditions.elementToBeClickable(employeeNameInput));
	    
	    element.click();
	    element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE)); // clear existing text
	    element.sendKeys(remarks);
	}


	
	

	// Click Upload Button
	public void clickUploadButton() {
	    wait.until(ExpectedConditions.elementToBeClickable(uploadButton)).click();
	}
	
	// Remarks TextArea (Update Panel)
	@FindBy(id = "DocumentDetails-textfield1")
	private WebElement updateRemarksTextArea;

	// Update Button
	@FindBy(id = "DocumentDetails-primarybutton1")
	private WebElement updateButton;
	
	
	// Enter Remarks in Update Panel
	public void enterUpdateRemarks(String remarks) {
	    WebElement element = wait.until(ExpectedConditions.visibilityOf(updateRemarksTextArea));
	    
	    element.click();
	    element.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE)); // clear existing text
	    element.sendKeys(remarks);
	}

	// Click Update Button
	public void clickUpdateButton() {
	    wait.until(ExpectedConditions.elementToBeClickable(updateButton)).click();
	}

	
	

	@FindBy(xpath = "//button[@name=\"All Team's Document(s)\"]")
	public WebElement allTeamDocumentsTab;
	
	public void clickAllTeamDocumentsTab() {
	    wait.until(ExpectedConditions.elementToBeClickable(allTeamDocumentsTab)).click();
	}
	
	
	
	
	
	
}
