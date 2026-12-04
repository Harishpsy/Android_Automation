package pages.Menu.InviteFriends;

import Locators.MenuLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;

/**
 * Handles Invite Friends navigation from the side menu.
 */
public class invite extends BaseActions {

    /**
     * Initializes the invite handler with the given AndroidDriver.
     *
     * @param driver the active AndroidDriver instance
     */
    public invite(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Opens the side menu, clicks Invite Friends, and dismisses the share sheet.
     *
     * @throws InterruptedException if interrupted while clicking menu
     */
    public void navigateToInviteFriends() throws InterruptedException {
        try {
            clickMenu();
            logStep(Status.PASS, "Successfully clicked menu button", captureScreenshot("Menu Clicked"));

            clickInvite();
            commonCancel();
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to navigate to Invite Friends: " + e.getMessage(),
                    captureScreenshot("Invite Friends Error"));
            throw e;
        }
    }

    /**
     * Clicks the Invite Friends option in the side menu.
     */
    public void clickInvite() {
        try {
            clickElement(MenuLocators.INVITE_FRIENDS_BUTTON);
            logStep(Status.PASS, "Successfully clicked the Invite button", captureScreenshot("Invite Clicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click Invite button: " + e.getMessage(),
                    captureScreenshot("Failed Invite Click"));
            throw e;
        }
    }
}
