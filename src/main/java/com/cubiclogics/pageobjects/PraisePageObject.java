package com.cubiclogics.pageobjects;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PraisePageObject {

	private WebDriver driver;
	private WebDriverWait wait;
	private Actions actions;

	public PraisePageObject(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		this.actions = new Actions(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "ExportPraiseButtonForUI")
	private WebElement exportPraiseButton;

	public void clickExportPraiseButton() {

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(exportPraiseButton)));
		exportPraiseButton.click();
	}

	@FindBy(name = "Praise Given")
	private WebElement praiseGivenTab;

	@FindBy(name = "Praise Received")
	private WebElement praiseReceivedTab;

	public void clickPraiseGivenTab() {

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(praiseGivenTab)));
		praiseGivenTab.click();
	}

	public void clickPraiseReceivedTab() {

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(praiseReceivedTab)));
		praiseReceivedTab.click();
	}

	@FindBy(name = "AddPraiseButton")
	private WebElement AddPraiseButton;

	public void clickAddPraiseButton() {

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(AddPraiseButton)));
		
		actions.moveToElement(AddPraiseButton).click(AddPraiseButton).build().perform();
		
	}

	@FindBy(xpath = "//div[@id='EPMAddPraiseDiv23']//input")
	private WebElement toPeoplePickerInput;

	public void enterPraiseToUser(String user) {
		WebElement el = wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(toPeoplePickerInput)));
		el.sendKeys(user);
	}

	@FindBy(xpath = "//img[@alt='Courageous']/parent::div")
	private WebElement courageousBadge;

	public void clickCourageousBadge() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(courageousBadge))).click();
	}

	@FindBy(xpath = "//img[@alt='Thank You']/parent::div")
	private WebElement thankYouBadge;

	public void clickThankYouBadge() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(thankYouBadge))).click();
	}

	@FindBy(xpath = "//div[@id='EPMAddPraiseDiv11']//div[contains(@class,'ql-editor')]")
	private WebElement praiseCommentsEditor;

	public void enterPraiseComments(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(praiseCommentsEditor)));
		praiseCommentsEditor.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		praiseCommentsEditor.sendKeys(text);
	}

	@FindBy(xpath = "(//div[@id='EPMAddPraiseDiv31'])[1]")
	private WebElement firstBackgroundOption;

	public void selectFirstBackground() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(firstBackgroundOption)))
				.click();
	}

	public void selectBackgroundByTitle(String gradientTitle) {
		WebElement bg = wait.until(ExpectedConditions.refreshed(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[@id='EPMAddPraiseDiv31' and @title='" + gradientTitle + "']"))));
		bg.click();
	}

	@FindBy(name = "SubmitPraiseButton")
	private WebElement submitPraiseButton;

	public void clickSubmitPraise() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(submitPraiseButton))).click();
	}

	@FindBy(name = "PreviousBadgePageButton")
	private WebElement previousBadgeButton;

	public void clickPreviousBadgeButton() {

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(previousBadgeButton)));

		previousBadgeButton.click();
	}

	@FindBy(name = "NextBadgePageButton")
	private WebElement nextBadgeButton;

	public void clickNextBadgeButton() {

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(nextBadgeButton)));

		nextBadgeButton.click();
	}

	@FindBy(xpath = "//div[@data-item-key='column4']//input")
	private WebElement remarksInputField;

	public void enterRemarksSearch(String remarks) {

		 wait
				.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(remarksInputField)));

		remarksInputField.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		remarksInputField.sendKeys(remarks);
	}
	
	
	 public Map<String, String> getCardDetails(String expectedText) {

	        Map<String, String> result = new HashMap<>();
	        boolean isFound = false;

	        // Step 1: Try without clicking Show More
	        result = findCard(expectedText);

	        if (!result.isEmpty()) {
	            return result;
	        }

	        // Step 2: If not found → click Show More
	        try {
	            WebElement showMore = driver.findElement(By.xpath("//div[text()='Show More']"));
	            showMore.click();

	            Thread.sleep(2000);

	            result = findCard(expectedText);

	        } catch (NoSuchElementException e) {
	            System.out.println("Show More button not available");
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }

	        if (result.isEmpty()) {
	            System.out.println("Text not present: " + expectedText);
	        }

	        return result;
	    }

	    public Map<String, String> findCard(String expectedText) {

       Map<String, String> cardDetails = new HashMap<>();

	        List<WebElement> allCards = driver.findElements(By.xpath("//div[@id='ViewCard-div3']"));

	        for (WebElement card : allCards) {
	            try {
	                // Message
	                WebElement message = card.findElement(By.xpath(".//span//span"));
	                String actualText = message.getText().trim();

	                if (actualText.equalsIgnoreCase(expectedText)) {

	                    // Category
	                    String badge = card.findElement(By.xpath(".//div[@id='ViewCard-div11']/label")).getText();

	                    // Sender
	                    String senderName = card.findElement(By.xpath(".//div[@id='ViewCard-div5']//div[contains(@style,'font-weight: 500')]")).getText();
	                    String senderRole = card.findElement(By.xpath(".//div[@id='ViewCard-div5']//div[contains(@style,'font-size: 12px')]")).getText();

	                    // Receiver
	                    String receiverName = card.findElement(By.xpath(".//div[@id='ViewCard-div10']//div[contains(@style,'font-weight: 500')]")).getText();
	                    String receiverRole = card.findElement(By.xpath(".//div[@id='ViewCard-div10']//div[contains(@style,'font-size: 12px')]")).getText();

	                    // Put into HashMap
	                    cardDetails.put("Message", actualText);
	                    cardDetails.put("badge", badge);
	                    cardDetails.put("SenderName", senderName);
	                    cardDetails.put("SenderRole", senderRole);
	                    cardDetails.put("ReceiverName", receiverName);
	                    cardDetails.put("ReceiverRole", receiverRole);

	                    return cardDetails;
	                }

	            } catch (Exception e) {
	                // ignore and continue
	            }
	        }

	        return cardDetails; // empty map if not found
	    }
	
	    
	    public String getFirstBadgeName() {

	        WebElement imgElement = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("(//div[@id='EPMAddPraiseDiv16']//img)[1]")
	            )
	        );

	        return imgElement.getAttribute("alt");
	    }
	

}
