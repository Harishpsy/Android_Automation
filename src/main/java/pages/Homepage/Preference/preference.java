package pages.Homepage.Preference;

import Locators.PreferenceNotificationLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;

public class preference extends BaseActions {

    public preference(AndroidDriver driver) {
        super(driver);
    }

    public void navigateToPreference() {
        try {
            clickPreference();
            close();
            clickPreference();
            clickDropDown();
            clickPreference();
            clickDropDowns();
            clickPreference();
            clickAddPrefrence();
            clickingPreferenceName();
            navigateBack();
            clickAddPrefrence();
            clickingPreferenceName();
            savePreference();

            logStep(Status.PASS, "All preference actions completed successfully",
                    captureScreenshot("PreferenceFlowCompleted"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Preference flow failed: " + e.getMessage(),
                    captureScreenshot("PreferenceFlowFailed"));
            throw e;
        }
    }

    protected void clickPreference() {
        clickElement(PreferenceNotificationLocators.TOOLBAR_TITLE);
        logStep(Status.PASS, "Preference button clicked", captureScreenshot("PreferenceClicked"));
    }

    protected void clickDropDown() {
        clickElement(PreferenceNotificationLocators.PREFERENCE_RAILWAY_OPTION);
        logStep(Status.PASS, "Railway dropdown clicked", captureScreenshot("RailwayClicked"));
    }

    protected void clickDropDowns() {
        clickElement(PreferenceNotificationLocators.PREFERENCE_BANK_OPTION);
        logStep(Status.PASS, "Bank & Insurance dropdown clicked", captureScreenshot("BankInsuranceClicked"));
    }

    protected void clickAddPrefrence() {
        clickElement(PreferenceNotificationLocators.ADD_PREFERENCE_BUTTON);
        logStep(Status.PASS, "Add Preference button clicked", captureScreenshot("AddPreferenceClicked"));
    }

    protected void close() {
        clickElement(PreferenceNotificationLocators.PREFERENCE_CLOSE_ICON);
        logStep(Status.PASS, "Close icon clicked", captureScreenshot("CloseClicked"));
    }

    protected void clickingPreferenceName() {
        clickElement(PreferenceNotificationLocators.SECOND_PREFERENCE_CHECKBOX);
        logStep(Status.PASS, "Preference name selected", captureScreenshot("PreferenceNameSelected"));
    }

    protected void savePreference() {
        clickElement(PreferenceNotificationLocators.SAVE_PREFERENCE_BUTTON);
        logStep(Status.PASS, "Preferences saved", captureScreenshot("PreferencesSaved"));
    }
}
