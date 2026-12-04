package pages.Menu.AllCourse;

import Locators.MenuLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.Test;

/**
 * Handles All Courses navigation and user profile retrieval from the side menu.
 */
public class allCourse extends BaseActions {

    public String userName;
    private String userEmail;

    /**
     * Initializes the allCourse handler with the given AndroidDriver.
     *
     * @param driver the active AndroidDriver instance
     */
    public allCourse(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Opens the side menu, retrieves user details, and navigates to All Courses and back.
     *
     * @throws InterruptedException if interrupted while clicking menu
     */
    public void performingAllCourseActions() throws InterruptedException {
        try {
            clickMenu();
            logStep(Status.PASS, "Menu clicked successfully", captureScreenshot("MenuClicked"));

            userDetails();
            clickingAllCourse();
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to perform All Course actions: " + e.getMessage(),
                    captureScreenshot("AllCourseActionsFailed"));
            throw e;
        }
    }

    /**
     * Clicks the All Courses menu item and then navigates back.
     */
    @Test
    public void clickingAllCourse() {
        try {
            clickElement(MenuLocators.ALL_COURSES_ITEM);
            logStep(Status.PASS, "All Course button clicked successfully", captureScreenshot("AllCourseClicked"));

            clickElement(MenuLocators.MENU_PAGE_BACK_BUTTON);
            logStep(Status.PASS, "Application back button clicked successfully",
                    captureScreenshot("BackButtonClicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to complete All Course navigation: " + e.getMessage(),
                    captureScreenshot("AllCourseNavigationFailed"));
            throw e;
        }
    }

    /**
     * Retrieves and stores the logged-in user's name and email from the side menu.
     */
    public void userDetails() {
        try {
            this.userName = getUserNameFromProfile();
            this.userEmail = getUserMailId();
            logStep(Status.INFO, "Retrieved user details - Name: " + userName + ", Email: " + userEmail, null);
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to retrieve user details: " + e.getMessage(), null);
            throw e;
        }
    }

    /**
     * Returns the logged-in user's first name from the side menu header.
     *
     * @return the user's first name
     */
    public String getUserNameFromProfile() {
        try {
            String name = getText(MenuLocators.NAV_USER_FIRST_NAME);
            logStep(Status.INFO, "Login User Name: " + name, null);
            return name;
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to get username: " + e.getMessage(), null);
            throw e;
        }
    }

    /**
     * Returns the logged-in user's email address from the side menu header.
     *
     * @return the user's email address
     */
    public String getUserMailId() {
        try {
            String mailId = getText(MenuLocators.NAV_EMAIL);
            logStep(Status.INFO, "Login User Mail Id: " + mailId, null);
            return mailId;
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to get user email: " + e.getMessage(), null);
            throw e;
        }
    }
}
