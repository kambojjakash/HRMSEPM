package com.cubiclogics.base;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.codehaus.groovy.tools.Utilities;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

import com.cubiclogics.properties.ConfigProp;

import org.openqa.selenium.chrome.ChromeOptions;

public class Base {

	private static ThreadLocal<WebDriver> tdriver = new ThreadLocal<>();

	public static void setDriver(WebDriver driver) {
		tdriver.set(driver);
	}

	public static WebDriver getDriver() {
		return tdriver.get();
	}

	public Base() throws IOException

	{

		// datacontainer = new HashMap<String, String>();

	}

	public void launchBrowser() throws IOException

	{
		WebDriver driver = null;
		String browser = ConfigProp.BROWSER.getKey();
		String mode = ConfigProp.HEADLESSMODE.getKey();

		if (browser.equalsIgnoreCase("chrome"))

		{

			String downloadFilepath = new File("ExportedExcelFiles").getAbsolutePath();
			Map<String, Object> prefs = new HashMap<>();
//			prefs.put("download.default_directory", downloadFilepath);
//			prefs.put("download.prompt_for_download", false);
//			prefs.put("download.directory_upgrade", true);
//			prefs.put("safebrowsing.enabled", true);
//			prefs.put("safebrowsing.disable_download_protection", true);
//			prefs.put("profile.default_content_setting_values.automatic_downloads", 1);

			ChromeOptions options = new ChromeOptions();

			options.addArguments("--disable-gpu");
			options.addArguments("--disable-software-rasterizer");
			options.addArguments("--disable-dev-shm-usage");
			options.addArguments("--no-sandbox");
			// options.addArguments("--incognito");

			if (mode.equalsIgnoreCase("yes")) {
				options.addArguments("--headless=new"); // Run in headless mode
				// options.addArguments("--disable-gpu"); // (Optional) Needed for Windows
				options.addArguments("--window-size=1920,1080"); // (Optional) Set window size
			}

			options.setExperimentalOption("prefs", prefs);
		//	options.setExperimentalOption("debuggerAddress", "localhost:9222");
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver(options);

		}

		else if (browser.equalsIgnoreCase("edge"))

		{

			WebDriverManager.edgedriver().setup();
			EdgeOptions options = new EdgeOptions();
			options.addArguments("--guest");
			if (mode.equalsIgnoreCase("yes")) {
				options.addArguments("--headless=new"); // Headless mode
				options.addArguments("--window-size=1920,1080");
			}

			driver = new EdgeDriver(options);

		}

		else if (browser.equalsIgnoreCase("firefox"))

		{
			WebDriverManager.firefoxdriver().setup();
			FirefoxOptions options = new FirefoxOptions();
			options.addArguments("--disable-gpu");

			if (mode.equalsIgnoreCase("yes")) {
				options.addArguments("-headless"); // Firefox headless
			}

			driver = new FirefoxDriver(options);

		}

		// tdriver.set(driver);
		// getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		// getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		setDriver(driver);

		if (!mode.equalsIgnoreCase("yes")) {
			getDriver().manage().window().maximize();
		}

	}

	public WebDriver createDriver() throws IOException {

		WebDriver driver = null;
		String browser = ConfigProp.BROWSER.getKey();
		String mode = ConfigProp.HEADLESSMODE.getKey();

		if (browser.equalsIgnoreCase("chrome")) {

			ChromeOptions options = new ChromeOptions();
			WebDriverManager.chromedriver().setup();
		//	options.setExperimentalOption("debuggerAddress", "localhost:9222");

			if (mode.equalsIgnoreCase("yes")) {
				options.addArguments("--headless=new"); // Run in headless mode
				// options.addArguments("--disable-gpu"); // (Optional) Needed for Windows
				options.addArguments("--window-size=1920,1080"); // (Optional) Set window size
			}

			driver = new ChromeDriver(options);
		}

		else if (browser.equalsIgnoreCase("edge")) {

			WebDriverManager.edgedriver().setup();

			EdgeOptions options = new EdgeOptions();
			options.addArguments("--guest");
			if (mode.equalsIgnoreCase("yes")) {
				options.addArguments("--headless=new"); // Headless mode
				options.addArguments("--window-size=1920,1080");
			}

			driver = new EdgeDriver(options);
		}

		else if (browser.equalsIgnoreCase("firefox")) {

			WebDriverManager.firefoxdriver().setup();

			FirefoxOptions options = new FirefoxOptions();
			options.addArguments("--disable-gpu");

			if (mode.equalsIgnoreCase("yes")) {
				options.addArguments("-headless"); // Firefox headless
			}

			driver = new FirefoxDriver(options);

		}

		if (!mode.equalsIgnoreCase("yes")) {
			driver.manage().window().maximize();
		}

		
		
		
		
		
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		return driver;

	}

//	public void quitBrowser() {
//		if (getDriver() != null) {
//			getDriver().quit();
//			tdriver.remove();
//		}
//	}

	public static void quitBrowser() {
		WebDriver driver = getDriver();
		if (driver != null) {
			driver.quit();
			tdriver.remove();
		}
	}

	protected SoftAssert softassert;

	@BeforeMethod (alwaysRun = true)
	public void setupSoftAssert() {
		softassert = new SoftAssert();
	}

}