package listeners;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    private int retryCount = 0;
    private static final int maxRetryCount = 1;

    @Override
    public boolean retry(ITestResult result) {

        Throwable cause = result.getThrowable();

        if (retryCount < maxRetryCount && isRetryableException(cause)) {
            retryCount++;
            System.out.println("Retrying test: " + result.getName() + " | Attempt: " + retryCount);
            return true;
        }
        return false;
    }

    private boolean isRetryableException(Throwable cause) {

        while (cause != null) {
            if (cause instanceof StaleElementReferenceException ||
                cause instanceof TimeoutException || cause instanceof ElementClickInterceptedException ) {
                return true;
            }
            cause = cause.getCause();
        }
        return false;
    }
}