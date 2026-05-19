package com.cubiclogics.testcases;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.testng.IClassListener;
import org.testng.IDataProviderListener;
import org.testng.IInvokedMethodListener;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.cubiclogics.properties.ConfigProp;
import com.cubiclogics.utility.FetchDetailsFromExcel;

public class TestNGListersImplementation
		implements ITestListener, IClassListener, ISuiteListener, IInvokedMethodListener, IDataProviderListener {

	public void Test1()

	{

	}

	@DataProvider(parallel = true)
	public Object[][] userDetail() {
		Object[][] detail = new Object[][] { { "Shan", 25 }, { "Ravi", 30 }, { "Sid", 32 }, { "Kushal", 33 } };

		return detail;
	}

	@Test(dataProvider = "userDetail")
	public void TestuserDetail(String name, Integer empid) {

		System.out.println("My name: " + name + " and my empid " + empid);

	}

	@Test
	public void sampleTest() {

		String value = FetchDetailsFromExcel.getCellValue("src\\main\\java\\com\\cubiclogics\\testdata\\InputData.xlsx",
				"Rating", "Rating", 1);
		System.out.println("Fetched value from excel is: " + value);
	}


	@Test
	 public void calc() {
	        // Given values
	        double M = 12;  // Example value for M
	        double a = 5;   // Example value for a
	        double N = 40;  // Example value for N

	        // Calculate (M + a) / N and round the result
	        double result = (N / (M * a)) * 100;

	        // Round the result to 2 decimal places using BigDecimal
	        BigDecimal bdResult = new BigDecimal(result);
	        
	        // Round up to 2 decimal places with RoundingMode.HALF_UP
	        bdResult = bdResult.setScale(2, RoundingMode.HALF_UP);

	        // Print the final result
	        System.out.println("Final rounded result: " + bdResult);
	    }
	
	
	
	public static boolean areNumbersNearlyEqual(double num1, double num2, double tolerance) {
        // Calculate the absolute difference between the two numbers
        double difference = Math.abs(num1 - num2);
        
        // Check if the difference is within the allowed tolerance
        return difference <= tolerance;
    }
	
	public void testdifference()
	{
		
		
	}
}
