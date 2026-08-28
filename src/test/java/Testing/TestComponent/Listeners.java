package Testing.TestComponent;

import Resources.ExtentReporterNG;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;

// Class declaration that groups the related example logic in one place.
public class Listeners extends BaseTest implements ITestListener {
    ExtentTest test;
    ExtentReports extent = ExtentReporterNG.getReportObject();
    ThreadLocal<ExtentTest> extenttest = new ThreadLocal<ExtentTest>();

    @Override
    // Method definition that performs a specific part of the program workflow.
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
        extenttest.set(test);
    }

    @Override
    // Method definition that performs a specific part of the program workflow.
    public void onTestSuccess(ITestResult result) {
        extenttest.get().log(Status.PASS, "Test Passed");
    }

    // Method definition that performs a specific part of the program workflow.
    public void onTestFailure(ITestResult result) {
        extenttest.get().fail(result.getThrowable());
        try {
            driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
        } catch (IllegalAccessException | NoSuchFieldException e) {
            throw new RuntimeException(e);
        }
        // Store text data that will be processed by the program logic.
        String filepath = null;
        try {
            filepath = getScreenshot(result.getMethod().getMethodName(), driver);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        extenttest.get().addScreenCaptureFromPath(filepath, result.getMethod().getMethodName());
    }

    // Method definition that performs a specific part of the program workflow.
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
