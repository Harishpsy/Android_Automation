package pages.Menu.AppSettings;

import Locators.MenuLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;

/**
 * Handles App Settings navigation, toggles, and legal page checks in the side menu.
 */
public class appSetting extends BaseActions {

    /**
     * Initializes the appSetting handler with the given AndroidDriver.
     *
     * @param driver the active AndroidDriver instance
     */
    public appSetting(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Opens the side menu and performs all App Settings verification actions.
     *
     * @throws InterruptedException if interrupted while clicking the menu
     */
    public void navigateToAppSettings() throws InterruptedException {
        try {
            clickMenu();
            logStep(Status.PASS, "Menu clicked successfully", captureScreenshot("MenuClicked"));
            performingAppSettingsActions();
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to navigate to App Settings: " + e.getMessage(),
                    captureScreenshot("AppSettingsNavigationFailed"));
            throw e;
        }
    }

    protected void performingAppSettingsActions() {
        try {
            clickAppSettings();
            clickNotificationtoogle();
            clickNotificationSoundtoogle();
            termsAndConditions();
            privacyPolicy();
            navigateBack();
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to perform App Settings actions: " + e.getMessage(),
                    captureScreenshot("AppSettingsActionsFailed"));
            throw e;
        }
    }

    /**
     * Clicks the App Settings entry in the side menu.
     */
    public void clickAppSettings() {
        try {
            clickElement(MenuLocators.APP_SETTINGS_ITEM);
            logStep(Status.PASS, "App Settings button clicked successfully", captureScreenshot("AppSettingsClicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click App Settings button: " + e.getMessage(),
                    captureScreenshot("AppSettingsClickFailed"));
            throw e;
        }
    }

    private void clickNotificationtoogle() {
        try {
            clickElement(MenuLocators.NOTIFICATION_TOGGLE);
            logStep(Status.PASS, "Notification toggle clicked successfully",
                    captureScreenshot("NotificationToggleClicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click Notification toggle: " + e.getMessage(),
                    captureScreenshot("NotificationToggleFailed"));
            throw e;
        }
    }

    private void clickNotificationSoundtoogle() {
        try {
            clickElement(MenuLocators.NOTIFICATION_SOUND_TOGGLE);
            logStep(Status.PASS, "Notification sound toggle clicked successfully",
                    captureScreenshot("SoundToggleClicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click Notification sound toggle: " + e.getMessage(),
                    captureScreenshot("SoundToggleFailed"));
            throw e;
        }
    }

    private void termsAndConditions() {
        try {
            clickElement(MenuLocators.TERMS_LINK);
            logStep(Status.PASS, "Terms and Conditions clicked successfully", captureScreenshot("TermsClicked"));
            navigateBack();
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to handle Terms and Conditions: " + e.getMessage(),
                    captureScreenshot("TermsFailed"));
            throw e;
        }
    }

    private void privacyPolicy() {
        try {
            clickElement(MenuLocators.PRIVACY_LINK);
            logStep(Status.PASS, "Privacy Policy clicked successfully", captureScreenshot("PrivacyPolicyClicked"));
            navigateBack();
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to handle Privacy Policy: " + e.getMessage(),
                    captureScreenshot("PrivacyPolicyFailed"));
            throw e;
        }
    }

    private void logout() {
        try {
            clickElement(MenuLocators.LOGOUT_BUTTON);
            logStep(Status.PASS, "Logout button clicked successfully", captureScreenshot("LogoutClicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to logout: " + e.getMessage(), captureScreenshot("LogoutFailed"));
            throw e;
        }
    }
}
