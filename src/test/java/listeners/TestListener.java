package listeners;

import com.aventstack.extentreports.*;
import com.cubiclogics.utility.ExtentManager;
import com.cubiclogics.utility.ScreenShots;

import org.testng.*;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.util.Arrays;



//public class TestListener implements ITestListener {
//
//    private static ExtentReports extent = ExtentManager.getInstance();
//    private static ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();
//
//    @Override
//    public void onTestStart(ITestResult result) {
//
//        // Include DataProvider parameters in test name
//        String testName = result.getMethod().getMethodName() + 
//                          Arrays.toString(result.getParameters());
//
//        ExtentTest test = extent.createTest(testName);
//        testThread.set(test);
//    }
//
//    @Override
//    public void onTestSuccess(ITestResult result) {
//        testThread.get().log(Status.PASS, "Test passed successfully");
//    }
//
//    @Override
//    public void onTestFailure(ITestResult result) {
//
//        testThread.get().log(Status.FAIL, "Test failed: " + result.getThrowable());
//
//        Object driverObject = result.getTestContext().getAttribute("WebDriver");
//
//        if (driverObject != null) {
//
//            WebDriver driver = (WebDriver) driverObject;
//
//            // Pass parameters for unique screenshot names
//            String screenshotPath = ScreenShots.takeScreenshot(
//                    driver,
//                    result.getMethod().getMethodName(),
//                    result.getParameters()
//            );
//
//            try {
//                testThread.get().addScreenCaptureFromPath(screenshotPath);
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
//    }
//
//    @Override
//    public void onTestSkipped(ITestResult result) {
//
//        testThread.get().log(Status.SKIP, "Test skipped: " + result.getThrowable());
//
//        Object driverObject = result.getTestContext().getAttribute("WebDriver");
//
//        if (driverObject != null) {
//
//            WebDriver driver = (WebDriver) driverObject;
//
//            String screenshotPath = ScreenShots.takeScreenshot(
//                    driver,
//                    result.getMethod().getMethodName(),
//                    result.getParameters()
//            );
//
//            try {
//                testThread.get().addScreenCaptureFromPath(screenshotPath);
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
//    }
//
//    @Override
//    public void onFinish(ITestContext context) {
//        extent.flush();
//    }
//}

public class TestListener implements ITestListener {

    private static ExtentReports extent = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {

        String testName = result.getMethod().getMethodName() +
                Arrays.toString(result.getParameters());

        ExtentTest test = extent.createTest(testName);
        testThread.set(test);

        System.out.println("STARTED: " + testName); // Debug
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        if (testThread.get() != null) {
            testThread.get().log(Status.PASS, "Test passed successfully");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentTest test = testThread.get();

        if (test == null) {
            String testName = result.getMethod().getMethodName() +
                    Arrays.toString(result.getParameters());
            test = extent.createTest(testName);
            testThread.set(test);
        }

        test.log(Status.FAIL, "Test failed: " + result.getThrowable());

        WebDriver driver = null;

        // ✅ 1. FIRST: Try getting driver from result (multi-driver support)
        Object driverObject = result.getAttribute("driver");

        if (driverObject != null) {
            driver = (WebDriver) driverObject;
        } 
        else {
            // ✅ 2. FALLBACK: Get driver from TestContext (single-driver classes)
            Object contextDriver = result.getTestContext().getAttribute("WebDriver");

            if (contextDriver != null) {
                driver = (WebDriver) contextDriver;
            }
        }

//        // ✅ 3. FINAL fallback (optional but safe)
//        if (driver == null) {
//            try {
//                driver = Base.getDriver();
//            } catch (Exception e) {
//                // ignore if not available
//            }
//        }

        // ✅ 4. Take screenshot if driver found
        if (driver != null) {

            String screenshotPath = ScreenShots.takeScreenshot(
                    driver,
                    result.getMethod().getMethodName(),
                    result.getParameters()
            );

            try {
                test.addScreenCaptureFromPath(screenshotPath);
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            test.log(Status.WARNING, "WebDriver is NULL, screenshot not captured");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentTest test = testThread.get();

        if (test == null) {
            String testName = result.getMethod().getMethodName() +
                    Arrays.toString(result.getParameters());
            test = extent.createTest(testName);
            testThread.set(test);
        }

        test.log(Status.SKIP, "Test skipped: " + result.getThrowable());

        Object driverObject = result.getTestContext().getAttribute("WebDriver");

        if (driverObject != null) {

            WebDriver driver = (WebDriver) driverObject;

            String screenshotPath = ScreenShots.takeScreenshot(
                    driver,
                    result.getMethod().getMethodName(),
                    result.getParameters()
            );

            try {
                test.addScreenCaptureFromPath(screenshotPath);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void onFinish(ITestContext context) {

        if (extent != null) {
            extent.flush();
        }
        
        
        try {
            // ✅ Use dynamic folder from ExtentManager
            String reportPath = ExtentManager.reportFolder + "/ExtentReport.html";

            File reportFile = new File(reportPath);

            if (reportFile.exists()) {

                System.out.println("Opening Extent Report: " + reportPath);

                String os = System.getProperty("os.name").toLowerCase();

                if (os.contains("win")) {
                    Runtime.getRuntime().exec("cmd /c start " + reportPath);
                } 
                else if (os.contains("mac")) {
                    Runtime.getRuntime().exec("open " + reportPath);
                } 
                else {
                    Runtime.getRuntime().exec("xdg-open " + reportPath);
                }

            } else {
                System.out.println("Report not found: " + reportPath);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}










