package reporting;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG listener that manages ExtentReports lifecycle per test method.
 */
public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        ReportManager.initReports();
    }

    @Override
    public void onTestStart(ITestResult result) {
        if (ReportManager.getTest() == null) {
            String description = result.getMethod().getDescription();
            ReportManager.startTest(
                    result.getMethod().getMethodName(),
                    description != null ? description : ""
            );
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String screenshot = ReportManager.isScreenshotOnPass()
                ? ReportManager.captureScreenshot(result.getName() + "_final")
                : null;
        ReportManager.logStep(Status.PASS, "Test Passed", screenshot);
        cleanupAfterMethod();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String screenshot = ReportManager.captureScreenshot(result.getName() + "_final");
        String errorMsg = result.getThrowable() != null ? result.getThrowable().getMessage() : "Test Failed";
        ReportManager.logStep(Status.FAIL, errorMsg, screenshot);
        cleanupAfterMethod();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest current = ReportManager.getTest();
        if (current != null) {
            current.skip("Test Skipped");
        }
        cleanupAfterMethod();
    }

    @Override
    public void onFinish(ITestContext context) {
        ReportManager.flush();
    }

    private void cleanupAfterMethod() {
        ReportManager.clearTest();
        ReportManager.flush();
    }
}
