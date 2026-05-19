package com.cubiclogics.utility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryTestCase implements IRetryAnalyzer {

	private int retryCount = 0;
	private static final int maxRetryCount = 1; // run test again ONCE when it fails

	@Override
	public boolean retry(ITestResult result) {
		if (retryCount < maxRetryCount) {
			retryCount++;
			return true; // retry failed test
		}
		return false; // stop retrying

	}

}
