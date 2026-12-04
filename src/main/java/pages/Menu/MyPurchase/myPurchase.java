package pages.Menu.MyPurchase;

import Locators.MenuLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;

/**
 * Handles navigation and notification tab checks within the My Purchase section.
 */
public class myPurchase extends BaseActions {

    /**
     * Initializes the myPurchase handler with the given AndroidDriver.
     *
     * @param driver the active AndroidDriver instance
     */
    public myPurchase(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Opens the side menu and performs the My Purchase actions.
     *
     * @throws InterruptedException if interrupted while clicking menu
     */
    public void navigateToMyPurchase() throws InterruptedException {
        clickMenu();
        logStep(Status.PASS, "Successfully Clicked Menu", captureScreenshot("Successfully Clicked Menu"));
        performingMyPurchaseActions();
    }

    protected void performingMyPurchaseActions() throws InterruptedException {
        clickMyPurchase();
        scrollList();
        performingNothificationActions();
        navigateBack();
    }

    protected void clickMyPurchase() {
        clickElement(MenuLocators.MY_PURCHASE_BUTTON);
        logStep(Status.PASS, "Successfully Clicked The My Purchase Button In The Menu",
                captureScreenshot("Successfully Clicked My Purchase"));
    }

    protected void performingNothificationActions() {
        clickNotification();
        clickPromotion();
        clickGeneral();
        navigateBack();
    }

    private void clickNotification() {
        clickElement(MenuLocators.NOTIFICATION_ICON);
        logStep(Status.PASS, "Successfully Clicked The Notification Icon",
                captureScreenshot("Successfully Clicked Notification"));
    }

    private void clickPromotion() {
        clickElement(MenuLocators.PROMOTION_TAB);
        logStep(Status.PASS, "Successfully Clicked The Promotion Tab",
                captureScreenshot("Successfully Clicked Promotion"));
    }

    private void clickGeneral() {
        clickElement(MenuLocators.GENERAL_TAB);
        logStep(Status.PASS, "Successfully Clicked The General Tab",
                captureScreenshot("Successfully Clicked General"));
    }
}
