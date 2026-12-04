package pages.AllCourse.AllCourseTab;

import Locators.AllCourseLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;

/**
 * Navigates to the All Courses bottom tab.
 */
public class allCourseTab extends BaseActions {

    public allCourseTab(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Clicks the All Course tab and logs the step.
     */
    public void clickingAllCoursetab() {
        clickElement(AllCourseLocators.ALL_COURSE_TAB);
        logStep(Status.PASS, "Successfully Clicked The All Course Tab",
                captureScreenshot("Clicked The All Course Tab"));
    }
}
