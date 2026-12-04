package pages.Menu.AboutsUs;

import Locators.MenuLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;

/**
 * Handles navigation to the About Us section from the side menu.
 */
public class aboutUs extends BaseActions {

    /**
     * Initializes the aboutUs handler with the given AndroidDriver.
     *
     * @param driver the active AndroidDriver instance
     */
    public aboutUs(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Opens the side menu, scrolls to the bottom, and opens About Us.
     *
     * @throws InterruptedException if interrupted while clicking menu
     */
    public void navigateToAboutUs() throws InterruptedException {
        clickMenu();
        scrollToEnd();
        performingAboutUsActions();
    }

    /**
     * Clicks the About Us item and navigates back.
     */
    public void performingAboutUsActions() {
        clickAboutUs();
        navigateBack();
    }

    /**
     * Clicks the About Us button in the side menu.
     */
    public void clickAboutUs() {
        clickElement(MenuLocators.ABOUT_US_BUTTON);
        logStep(Status.PASS, "Successfully Clicked The About Us Button",
                captureScreenshot("Successfully Clicked The About Us Button"));
    }
}
