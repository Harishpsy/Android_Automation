package base;

import Setup.Base;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Listeners;
import reporting.TestListener;

/**
 * Base class for all feature test classes; delegates ExtentReports lifecycle to {@link TestListener}.
 */
@Listeners(TestListener.class)
public class BaseTest extends Base {

    @Override
    @AfterMethod(alwaysRun = true)
    public void captureTestResult(ITestResult result) {
        recoverAppIfNeeded(result);
    }
}
