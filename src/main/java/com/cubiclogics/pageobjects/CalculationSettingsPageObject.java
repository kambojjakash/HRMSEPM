package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CalculationSettingsPageObject {

    WebDriver driver;
    WebDriverWait wait;

    public CalculationSettingsPageObject(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }

    /* -------------------- SAVE BUTTON -------------------- */

    @FindBy(xpath = "//button[contains(@id,'EPMMainSetting-icon')]")
    private WebElement saveButton;

    public void clickSaveButton() {
        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(saveButton)));
        saveButton.click();
    }

    /* -------------------- CALCULATE RATING RADIO BUTTONS -------------------- */

    @FindBy(xpath = "//label[contains(@for,'ChoiceGroup') and contains(@for,'Question')]")
    public WebElement questionLabel;

    @FindBy(xpath = "//label[contains(@for,'ChoiceGroup') and contains(@for,'Category')]")
    public WebElement categoryLabel;

    @FindBy(xpath = "//label[contains(@for,'ChoiceGroup') and contains(@for,'Both')]")
    public WebElement bothLabel;

//    public void selectQuestion() {
//        wait.until(ExpectedConditions.refreshed(
//                ExpectedConditions.elementToBeClickable(questionRadio)));
//        questionRadio.click();
//    }
//
//    public void selectCategory() {
//        wait.until(ExpectedConditions.refreshed(
//                ExpectedConditions.elementToBeClickable(categoryRadio)));
//        categoryRadio.click();
//    }
//
//    public void selectBoth() {
//        wait.until(ExpectedConditions.refreshed(
//                ExpectedConditions.elementToBeClickable(bothRadio)));
//        bothRadio.click();
//    }
//
//    /* -------------------- GET SELECTED STATES -------------------- */
//
//    public boolean isQuestionSelected() {
//        wait.until(ExpectedConditions.refreshed(
//                ExpectedConditions.visibilityOf(questionRadio)));
//        return questionRadio.isSelected();
//    }
//
//    public boolean isCategorySelected() {
//        wait.until(ExpectedConditions.refreshed(
//                ExpectedConditions.visibilityOf(categoryRadio)));
//        return categoryRadio.isSelected();
//    }
//
//    public boolean isBothSelected() {
//        wait.until(ExpectedConditions.refreshed(
//                ExpectedConditions.visibilityOf(bothRadio)));
//        return bothRadio.isSelected();
//    }

    /* -------------------- GET SELECTED CALCULATION TYPE -------------------- */

//    public String getSelectedCalculationType() {
//        wait.until(ExpectedConditions.refreshed(
//                ExpectedConditions.visibilityOf(questionRadio)));
//
//        if (questionRadio.isSelected()) {
//            return "Question";
//        } else if (categoryRadio.isSelected()) {
//            return "Category";
//        } else if (bothRadio.isSelected()) {
//            return "Both";
//        }
//        return "None";
//    }
    
    
    
    
    public boolean isRatingCalculationTypeSelected(String type) {

        WebElement element = null;

        switch (type.toLowerCase()) {
            case "question":
                element = questionLabel;
                break;

            case "category":
                element = categoryLabel;
                break;

            case "both":
                element = bothLabel;
                break;
        }

        return element != null && element.getAttribute("class").contains("is-checked");
    }
    
 
    
    
    public void selectRatingCalculationType(String type) {

        WebElement element = null;

        switch (type.toLowerCase()) {
            case "question":
                element = questionLabel;
                break;

            case "category":
                element = categoryLabel;
                break;

            case "both":
                element = bothLabel;
                break;
        }

        if (element != null) {
            element.click(); // always click label
        }
    }
    
    
 
    
}
