package com.cubiclogics.testcases;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

public class SampleTest {

	String role, browser, headless, url, username, password, env, flag;

	public SampleTest(String role, String browser, String headless, String url, String username, String password,
			String env, String flag) {

		this.role = role;
		this.browser = browser;
		this.headless = headless;
		this.url = url;
		this.username = username;
		this.password = password;
		this.env = env;
		this.flag = flag;
	}

	@BeforeClass
	public void before_Method() {

		System.out.println("Test Initiated");
	}

	@DataProvider(name = "classData")
	public static Object[][] getData() {

		return new Object[][] { { "Admin1", "Chrome", "Yes", "URL1", "User1", "Pass1", "Env1", "Flag1" },
				{ "Manager", "Edge", "No", "URL2", "User2", "Pass2", "Env2", "Flag2" },
				{ "Employee", "Chrome", "Yes", "URL3", "User3", "Pass3", "Env3", "Flag3" },
				{ "Admin", "Firefox", "No", "URL4", "User4", "Pass4", "Env4", "Flag4" },
				{ "Manager", "Chrome", "Yes", "URL5", "User5", "Pass5", "Env5", "Flag5" },
				{ "Employee", "Edge", "No", "URL6", "User6", "Pass6", "Env6", "Flag6" },
				{ "Admin", "Chrome", "Yes", "URL7", "User7", "Pass7", "Env7", "Flag7" },
				{ "Manager", "Firefox", "No", "URL8", "User8", "Pass8", "Env8", "Flag8" },
				{ "Employee", "Chrome", "Yes", "URL9", "User9", "Pass9", "Env9", "Flag9" },
				{ "Admin", "Edge", "No", "URL10", "User10", "Pass10", "Env10", "Flag10" } };
	}

	@Factory(dataProvider = "classData")
	public static Object[] factoryMethod(String role, String browser, String headless, String url, String username,
			String password, String env, String flag) {

		return new Object[] { new SampleTest(role, browser, headless, url, username, password, env, flag) };
	}

	@Test
	public void test1() {
		System.out.println("Role: " + role);

	}

	@Test
	public void test2() {
		System.out.println("Browser: " + browser);
	}

	@Test
	public void test3() {
		System.out.println("Headless: " + headless);
	}

	
	
	
	@AfterClass
	public void after_Method() {

		System.out.println("Test has been Stopped");
	}
	
	
}
