package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GeneralSettingsPageObject {

	private WebDriver driver;
	private WebDriverWait wait;
	private Actions actions;

	public GeneralSettingsPageObject(WebDriver driver) {
		this.driver = driver;

		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		this.actions = new Actions(driver);
	}

	public void clickElement(WebElement element) {
		// wait.until(ExpectedConditions.elementToBeClickable(element)).click();

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(element))).click();
		;
	}

	public void clickElementUsingActionClass(WebElement element) {
		// wait.until(ExpectedConditions.elementToBeClickable(element)).click();

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(element)));
		actions.moveToElement(element).click(element);
	}

	// ---------- Audit Log Button ----------
	@FindBy(name = "generalAuditLogsSettingsButton")
	WebElement auditLogButton;

	// ---------- Configure SharePoint API permissions link ----------
	@FindBy(linkText = "Click Here")
	WebElement apiPermissionClickHere;

	// ---------- Date Format Dropdown ----------
	@FindBy(id = "Dropdown498")
	WebElement dateFormatDropdown;

	// ---------- Save Button ----------
	@FindBy(xpath = "//button[@name='saveFileButton']")
	WebElement saveUploadLogoButton;

	// ---------- SharePoint Page Configuration - Configure Button ----------
	@FindBy(name = "OpenConfigureButton")
	WebElement sharepointConfigButton;

	// ---------- Quick Setup - Configure Button ----------
	@FindBy(name = "IsConfigureSetUpButton")
	WebElement quickSetupButton;

	// ---------- Theme Options ----------
	@FindBy(xpath = "//input[@id='dark-default']/..")
	WebElement darkModeCheckbox;

	@FindBy(xpath = "//input[@id='light-default']/..")
	WebElement lightModeCheckbox;

	@FindBy(xpath = "//input[@id='theme-default']/..")
	WebElement siteThemeCheckbox;

	@FindBy(xpath = "//input[@id='custom-default']/..")
	WebElement customThemeCheckbox;

	// ---------- GCC Toggle ----------
	@FindBy(id = "Deeplink")
	WebElement gccToggle;

	// ---------- Favicon Toggle ----------
	@FindBy(xpath = "//button[@id='Favicon-GeneralSettings']")
	WebElement faviconToggle;

	// ---------- Language Settings Button ----------
	@FindBy(name = "LanguagePartPanelButton")
	WebElement languageSettingsButton;

	// ---------- Audit Log Button ----------
	public void clickAuditLogButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(auditLogButton))).click();
	}

	// ---------- Configure SharePoint API permissions link ----------
	public void clickApiPermissionClickHere() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(apiPermissionClickHere)))
				.click();
	}

	// ---------- Date Format Dropdown ----------

	// ---------- Save Button ----------
	public void clickSaveUploadLogoButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveUploadLogoButton))).click();
	}

	// ---------- SharePoint Page Configuration - Configure Button ----------
	public void clickSharepointConfigButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(sharepointConfigButton)))
				.click();
	}

	// ---------- Quick Setup - Configure Button ----------
	public void clickQuickSetupButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(quickSetupButton))).click();
	}

	// ---------- Theme Options ----------
	public void clickDarkModeCheckbox() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(darkModeCheckbox))).click();
	}

	public void clickLightModeCheckbox() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(lightModeCheckbox))).click();
	}

	public void clickSiteThemeCheckbox() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(siteThemeCheckbox))).click();
	}

	public void clickCustomThemeCheckbox() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(customThemeCheckbox))).click();
	}

	// ---------- GCC Toggle ----------
	public void clickGccToggle() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(gccToggle))).click();
	}

	// ---------- Favicon Toggle ----------
	public void clickFaviconToggle() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(faviconToggle))).click();
	}

	public String getFaviconToggle() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(faviconToggle)))
				.getAttribute("aria-checked");
	}

	// ---------- Language Settings Button ----------
	public void clickLanguageSettingsButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(languageSettingsButton)))
				.click();
	}

	// span[contains(@id,'Dropdown')]

	// ---------- Theme Selection State Methods ----------
	public boolean isLightModeSelected() {
		String classValue = lightModeCheckbox.getAttribute("class");
		return classValue != null && classValue.contains("is-checked");
	}

	public boolean isDarkModeSelected() {
		String classValue = darkModeCheckbox.getAttribute("class");
		return classValue != null && classValue.contains("is-checked");
	}

	public boolean isSiteThemeSelected() {
		String classValue = siteThemeCheckbox.getAttribute("class");
		return classValue != null && classValue.contains("is-checked");
	}

	public boolean isSiteCustomThemeSelected() {
		String classValue = customThemeCheckbox.getAttribute("class");
		return classValue != null && classValue.contains("is-checked");
	}

	@FindBy(xpath = "//div[@class='menuIconFull']//img")
	private WebElement getLogo;

	public String getLogo() {
		wait.until(ExpectedConditions.visibilityOf(getLogo));
		return getLogo.getAttribute("src");
	}

	@FindBy(name = "ImageToCropButton")
	private WebElement cropButton;

	// ---------- Save Button ----------
	public void clickCropButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(cropButton))).click();
	}

	@FindBy(name = "DeleteLogoButton")
	public WebElement deleteButton;

	public void clickDeleteButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(deleteButton))).click();
	}

	@FindBy(xpath = "//link[@rel='shortcut icon']")
	public WebElement headerfaviconURL;

	public String getheaderfaviconURL() {
		// TODO Auto-generated method stub
		return headerfaviconURL.getAttribute("href");
	}

	@FindBy(xpath = "//span[contains(@id,'Dropdown')]")
	WebElement dateformatDropdown;
	@FindBy(xpath = "//div[@id='languagesAllDataSelect']//child::div[contains(@class,'single')]")
	WebElement languageDropdown;

	public void clickDateformatDropdown() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(dateformatDropdown)));

		actions.moveToElement(dateformatDropdown).click(dateformatDropdown).build().perform();
	}

	public void clickLanguageDropdown() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(languageDropdown)));
		actions.moveToElement(languageDropdown).click(languageDropdown).build().perform();
	}

	public String getSelectedDateFormat() {
		return wait.until(ExpectedConditions.visibilityOf(dateformatDropdown)).getText();
	}

	public String getSelectedLanguage() {
		return wait.until(ExpectedConditions.visibilityOf(languageDropdown)).getText();
	}

	// =================== SharePoint Page Configuration Toggles ===================
	@FindBy(id = "HideWebpart-GeneralSettings")
	private WebElement hideSideNavigationPanelToggle;

	@FindBy(id = "HideWebPartTtitle-GeneralSettings")
	private WebElement hideWebPartTitleToggle;

	@FindBy(id = "RemoveCustomWebpartCss-GeneralSettings")
	private WebElement removeCustomWebpartCssToggle;

	@FindBy(id = "HideTopCommandBar-GeneralSettings")
	private WebElement hideTopCommandBarToggle;

	@FindBy(id = "HideTopBar-GeneralSettings")
	private WebElement hideTopBarToggle;

	@FindBy(id = "HideTopSiteHeader-GeneralSettings")
	private WebElement hideTopSiteHeaderToggle;

	@FindBy(id = "HideCommentsWrapper-GeneralSettings")
	private WebElement hideCommentsWrapperToggle;

	// =================== Toggle Click Methods ===================
	public void clickHideSideNavigationPanelToggle() {
		wait.until(
				ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(hideSideNavigationPanelToggle)));
		actions.moveToElement(hideSideNavigationPanelToggle).click().perform();
	}

	public void clickHideWebPartTitleToggle() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(hideWebPartTitleToggle)));
		actions.moveToElement(hideWebPartTitleToggle).click().perform();
	}

	public void clickRemoveCustomWebpartCssToggle() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(removeCustomWebpartCssToggle)));
		actions.moveToElement(removeCustomWebpartCssToggle).click().perform();
	}

	public void clickHideTopCommandBarToggle() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(hideTopCommandBarToggle)));
		actions.moveToElement(hideTopCommandBarToggle).click().perform();
	}

	public void clickHideTopBarToggle() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(hideTopBarToggle)));
		actions.moveToElement(hideTopBarToggle).click().perform();
	}

	public void clickHideTopSiteHeaderToggle() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(hideTopSiteHeaderToggle)));
		actions.moveToElement(hideTopSiteHeaderToggle).click().perform();
	}

	public void clickHideCommentsWrapperToggle() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(hideCommentsWrapperToggle)));
		actions.moveToElement(hideCommentsWrapperToggle).click().perform();
	}

	// =================== Toggle State Get Methods ===================
	public String isHideSideNavigationPanelEnabled() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(hideSideNavigationPanelToggle)));
		return hideSideNavigationPanelToggle.getAttribute("aria-checked");
	}

	public String isHideWebPartTitleEnabled() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(hideWebPartTitleToggle)));
		return hideWebPartTitleToggle.getAttribute("aria-checked");
	}

	public String isRemoveCustomWebpartCssEnabled() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(removeCustomWebpartCssToggle)));
		return removeCustomWebpartCssToggle.getAttribute("aria-checked");
	}

	public String isHideTopCommandBarEnabled() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(hideTopCommandBarToggle)));
		return hideTopCommandBarToggle.getAttribute("aria-checked");
	}

	public String isHideTopBarEnabled() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(hideTopBarToggle)));
		return hideTopBarToggle.getAttribute("aria-checked");
	}

	public String isHideTopSiteHeaderEnabled() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(hideTopSiteHeaderToggle)));
		return hideTopSiteHeaderToggle.getAttribute("aria-checked");
	}

	public String isHideCommentsWrapperEnabled() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(hideCommentsWrapperToggle)));
		return hideCommentsWrapperToggle.getAttribute("aria-checked");
	}

	@FindBy(xpath = "//button[contains(@name,'SubmitButton')]")
	private WebElement customThemeSubmitButton;

	// =================== Toggle Click Methods ===================
	public void clickCustomThemeSubmitButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(customThemeSubmitButton)));
		actions.moveToElement(customThemeSubmitButton).click().perform();
	}

	@FindBy(xpath = "//input[@aria-label='Hex']")
	private WebElement HexColorInputBox;

	public void enterHexColor(String hexColor) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(HexColorInputBox)));
		HexColorInputBox.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		HexColorInputBox.sendKeys(hexColor);
	}

	public String getHexColor() {
		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(HexColorInputBox)))
				.getAttribute("value");
	}

	// ---------- Acknowledgement Accordion Toggle (Expand / Collapse) ----------
	@FindBy(xpath = "//button[@name='AccordianAddButton']")
	private WebElement acknowledgementAccordionToggle;

	// ---------- Acknowledgement Editor (Quill Editor) ----------
	@FindBy(xpath = "//div[contains(@class,'ql-editor')]")
	private WebElement acknowledgementEditor;

	@FindBy(xpath = "//div[contains(@class,'ql-editor')]//p")
	private WebElement getacknowledgementText;

	// ---------- Save Acknowledgement Button ----------
	@FindBy(name = "saveAcknowledgementButton")
	private WebElement saveAcknowledgementButton;

	// ---------- Click Acknowledgement Accordion ----------
	public void clickAcknowledgementAccordion() {
		wait.until(
				ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(acknowledgementAccordionToggle)))
				.click();
	}

	// ---------- Enter Acknowledgement Text ----------
	public void enterAcknowledgementText(String text) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(acknowledgementEditor)));
		acknowledgementEditor.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
		acknowledgementEditor.sendKeys(text);
	}

	// ---------- Click Save Acknowledgement ----------
	public void clickSaveAcknowledgementButton() {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveAcknowledgementButton)))
				.click();
	}

	public String getAcknowledgementText() {

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(getacknowledgementText)));
		return getacknowledgementText.getText();
	}

	@FindBy(xpath = "//button[@id='EPMGeneralSettings-Primarybutton1']")
	private WebElement saveButtonDateFormat;

	public void clickSaveDateFormat() {

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(saveButtonDateFormat))).click();

	}

	// aside[@role='complementary' and @aria-label="Comments"]

	// div[@id='spLeftNav']

	// div[@role='menubar']

	// div[@data-sp-feature-tag='PageTitle web part (Title area)']

	@FindBy(xpath = "//label[@for='AbsoluteRatingOver']")
	private WebElement absoluteRatingCheckbox;

	@FindBy(xpath = "//label[@for='RatingOver']")
	private WebElement averageRatingCheckbox;

	@FindBy(xpath = "//label[@for='AbsAvgRating']")
	private WebElement absoluteAverageRatingCheckbox;
	
	
	

	public void selectRatingType(String ratingType) {

		WebElement checkbox = null;

		switch (ratingType.toLowerCase()) {

		case "absolute":
		case "absolute rating":
			checkbox = absoluteRatingCheckbox;
			break;

		case "average":
		case "average rating":
			checkbox = averageRatingCheckbox;
			break;

		case "absolute average":
		case "absolute average rating":
			checkbox = absoluteAverageRatingCheckbox;
			break;

		default:
			throw new IllegalArgumentException("Invalid rating type: " + ratingType);
		}

		if (!checkbox.isSelected()) {
			actions.moveToElement(checkbox).click(checkbox).build().perform();
		//	checkbox.click();
		}
	}

	
	

	
	public boolean isRatingTypeSelected(String type) {

	    By locator;

	    switch (type.toLowerCase()) {
	        case "absolute rating":
	            locator = By.xpath("//input[@id='AbsoluteRatingOver']/ancestor::div[contains(@class,'ms-Checkbox')]");
	            break;

	        case "average rating":
	            locator = By.xpath("//input[@id='RatingOver']/ancestor::div[contains(@class,'ms-Checkbox')]");
	            break;

	        case "absolute average rating":
	            locator = By.xpath("//input[@id='AbsAvgRating']/ancestor::div[contains(@class,'ms-Checkbox')]");
	            break;

	        default:
	            return false;
	    }

	    WebElement checkboxDiv = driver.findElement(locator);

	    return checkboxDiv.getAttribute("class").contains("is-checked");
	}
	
	
	

	
	
	
}