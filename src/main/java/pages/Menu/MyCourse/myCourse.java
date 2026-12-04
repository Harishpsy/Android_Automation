package pages.Menu.MyCourse;

import Locators.MenuLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.Test;

/**
 * Handles navigation to the My Course section from the side menu.
 */
public class myCourse extends BaseActions {

    /**
     * Initializes the myCourse handler with the given AndroidDriver.
     *
     * @param driver the active AndroidDriver instance
     */
    public myCourse(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Opens the side menu, navigates to My Course, and returns via the back button.
     *
     * @throws InterruptedException if interrupted while clicking menu
     */
    @Test
    public void clickingMyCourse() throws InterruptedException {
        try {
            clickMenu();
            logStep(Status.PASS, "Successfully clicked menu button", captureScreenshot("Menu Clicked"));

            clickElement(MenuLocators.MY_COURSES_ITEM);
            logStep(Status.PASS, "Successfully clicked My Course button in side menu",
                    captureScreenshot("My Course Clicked"));

            clickElement(MenuLocators.MENU_PAGE_BACK_BUTTON);
            logStep(Status.PASS, "Successfully clicked back button in My Course",
                    captureScreenshot("Back Clicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to perform My Course actions: " + e.getMessage(),
                    captureScreenshot("My Course Error"));
            throw e;
        }
    }
}
