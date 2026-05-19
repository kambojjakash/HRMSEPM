package com.cubiclogics.pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdvanceSettings_KRAModuleSectionPageObject   {
	
	 private WebDriver driver;
	    private WebDriverWait wait;
	    private Actions actions;
	   
	    // Constructor to initialize WebDriver, WebDriverWait, Actions, and PageFactory
	    public AdvanceSettings_KRAModuleSectionPageObject(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15), Duration.ofSeconds(20)); // Wait time can be adjusted
	        this.actions = new Actions(driver);

	        // Initialize the PageFactory
	        PageFactory.initElements(driver, this);
	        
	    }

	    public void test()
	    {
	    	
	    
	    }
	   
	    
	    
	    

}
