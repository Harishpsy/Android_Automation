package pages.Homepage.Notification;

import Locators.PreferenceNotificationLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;

public class notification extends BaseActions {

    public notification(AndroidDriver driver) {
        super(driver);
    }

    public void performingNotificationActions() {
        try {
            clickNotification();
            clickPromotion();
            clickGeneral();
            navigateBack();

            logStep(Status.PASS, "All notification actions completed successfully",
                    captureScreenshot("NotificationActionsComplete"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Notification actions failed: " + e.getMessage(),
                    captureScreenshot("NotificationActionsFailed"));
            throw e;
        }
    }

    private void clickNotification() {
        clickElement(PreferenceNotificationLocators.NOTIFICATION_ICON);
        logStep(Status.PASS, "Notification icon clicked", captureScreenshot("NotificationIconClicked"));
    }

    private void clickPromotion() {
        clickElement(PreferenceNotificationLocators.PROMOTION_TAB);
        logStep(Status.PASS, "Promotion tab clicked", captureScreenshot("PromotionTabClicked"));
    }

    private void clickGeneral() {
        clickElement(PreferenceNotificationLocators.GENERAL_TAB);
        logStep(Status.PASS, "General tab clicked", captureScreenshot("GeneralTabClicked"));
    }
}
