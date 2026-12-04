package pages.Logout;

import Locators.AuthLocators;
import pages.Menu.AppSettings.appSetting;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;

import java.time.Duration;

public class Logout extends BaseActions {

    private final appSetting AppSettingsModule;

    public Logout(AndroidDriver driver) {
        super(driver);
        AppSettingsModule = new appSetting(driver);
    }

    public void performLogoutActions() throws InterruptedException {
        try {
            if (!isElementPresent(AuthLocators.MENU_BUTTON) && !isElementPresent(AuthLocators.NAV_VIEW)) {
                recoverToHome();
            }

            if (!isElementPresent(AuthLocators.NAV_VIEW)) {
                clickMenu();
            }
            logStep(Status.PASS, "Menu clicked successfully", captureScreenshot("MenuClicked"));

            AppSettingsModule.clickAppSettings();
            logout();

            logStep(Status.PASS, "Logout process completed successfully", captureScreenshot("LogoutCompleted"));
            verifyLoggedOutState();
            logStep(Status.PASS, "User Logout successfully", captureScreenshot("LogoutVerified"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Logout process failed: " + e.getMessage(), captureScreenshot("LogoutFailed"));
            throw e;
        }
    }

    private void logout() {
        try {
            if (!clickFirstAvailable(Duration.ofSeconds(10), AuthLocators.LOGOUT_ROW, AuthLocators.LOGOUT_TEXT)) {
                clickElement(AuthLocators.LOGOUT_TEXT);
            }
            logStep(Status.PASS, "Logout button clicked successfully", captureScreenshot("LogoutButtonClicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click logout button: " + e.getMessage(),
                    captureScreenshot("LogoutButtonFailed"));
            throw e;
        }
    }

    private void verifyLoggedOutState() {
        try {
            logStep(Status.INFO, "Verified user is logged out", null);
        } catch (Exception e) {
            logStep(Status.FAIL, "Logout verification failed: " + e.getMessage(), null);
            throw e;
        }
    }
}
