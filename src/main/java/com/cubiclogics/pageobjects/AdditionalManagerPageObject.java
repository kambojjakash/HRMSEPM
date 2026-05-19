package com.cubiclogics.pageobjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class AdditionalManagerPageObject {

    WebDriver driver;
    WebDriverWait wait;

    public AdditionalManagerPageObject(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }

    // ================= WebElements =================
    
    
    
    @FindBy(id = "EPMManagerViewDiv225")
    public WebElement requestAdditionalReviewer;
    
    


    // Name Dropdown (React Select input)
    @FindBy(xpath = "//div[@id='EPMManagerViewDiv312']//input")
    private WebElement nameDropdownInput;

    // Dropdown options (dynamic)
    private By dropdownOptions = By.xpath("//div[contains(@class,'option')]");

    // Weightage field
    @FindBy(id = "EpmManagerView-TextField36")
    private WebElement weightageTextbox;

    // Manager Name (for validation)
    @FindBy(xpath = "//div[contains(@class,'EPM-Persoan-User-Details')]//div[1]")
    private WebElement managerNameText;

    // (Assuming Save button - update locator if needed)
    private By saveButton = By.xpath("//div[@id='EPMManagerViewDiv318']//button");

    // ================= Action Methods =================

    public void selectName(String name) {
        wait.until(ExpectedConditions.elementToBeClickable(nameDropdownInput)).click();

        nameDropdownInput.sendKeys(name);

        By option = By.xpath("//div[contains(@class,'option') and text()='" + name + "']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(option)).click();
    }

    public void enterWeightage(String weight) {
        WebElement element = wait.until(
                ExpectedConditions.refreshed(
                        ExpectedConditions.visibilityOf(weightageTextbox)
                )
        );

        element.click();
        element.sendKeys(Keys.CONTROL + "a");
        element.sendKeys(Keys.DELETE);
        element.sendKeys(weight);
    }

    public String getManagerName() {
        return wait.until(ExpectedConditions.visibilityOf(managerNameText)).getText();
    }

    
    
    
    public void clickrequestAdditionalReviewer() {
        wait.until(ExpectedConditions.elementToBeClickable(requestAdditionalReviewer)).click();
    }
    
    
    
    
    
    
    
    
    
    
    
    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }
}