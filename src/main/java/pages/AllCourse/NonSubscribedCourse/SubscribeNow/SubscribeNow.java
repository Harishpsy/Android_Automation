package pages.AllCourse.NonSubscribedCourse.SubscribeNow;

import Locators.AllCourseLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;

/**
 * Automates the subscription, coupon application, and Razorpay checkout cancellation flow.
 */
public class SubscribeNow extends BaseActions {

    public SubscribeNow(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Executes the subscription dialog, coupon, and Razorpay exit flow.
     */
    public void performSubscribeNowAction() {
        try {
            clickSubscribeNowButton();
            closeIcon();
            clickSubscribeNowButton();
            couponCodeAction();
            clickBuyNowButton();
            razorPayActions();
            closeIcon();

            logStep(Status.PASS, "Subscription flow completed successfully",
                    captureScreenshot("SubscriptionComplete"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Subscription flow failed: " + e.getMessage(),
                    captureScreenshot("SubscriptionFailed"));
            throw e;
        }
    }

    private void clickSubscribeNowButton() {
        clickElement(AllCourseLocators.SUBSCRIBE_NOW_BUTTON);
        logStep(Status.PASS, "Clicked Subscribe Now button",
                captureScreenshot("SubscribeNowClicked"));
    }

    private void closeIcon() {
        clickElement(AllCourseLocators.SUBSCRIBE_CLOSE_ICON);
        logStep(Status.PASS, "Closed subscription dialog",
                captureScreenshot("SubscriptionClosed"));
    }

    private void couponCodeAction() {
        try {
            enterCouponCode();
            clickApplyButton();

            logStep(Status.PASS, "Coupon code applied successfully",
                    captureScreenshot("CouponApplied"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to apply coupon code: " + e.getMessage(),
                    captureScreenshot("CouponFailed"));
            throw e;
        }
    }

    private void enterCouponCode() {
        clickElement(AllCourseLocators.COUPON_INPUT);
        logStep(Status.INFO, "Coupon code field clicked", null);

        enteringText(AllCourseLocators.COUPON_EDIT_TEXT);
        logStep(Status.INFO, "Coupon code entered", null);

        driver.hideKeyboard();
    }

    private void clickApplyButton() {
        clickElement(AllCourseLocators.COUPON_APPLY_BUTTON);
        logStep(Status.PASS, "Apply button clicked",
                captureScreenshot("ApplyClicked"));
    }

    private void clickBuyNowButton() {
        clickElement(AllCourseLocators.BUY_NOW_BUTTON);
        logStep(Status.PASS, "Buy Now button clicked",
                captureScreenshot("BuyNowClicked"));
    }

    protected void razorPayActions() {
        try {
            clickRazorpayBackButton();
            clickContinueButton();
            clickRazorpayBackButton();
            clickYesButton();
            clickingDismissButton();

            logStep(Status.PASS, "Razorpay payment flow completed",
                    captureScreenshot("PaymentFlowComplete"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Razorpay payment flow failed: " + e.getMessage(),
                    captureScreenshot("PaymentFailed"));
            throw e;
        }
    }

    private void clickRazorpayBackButton() {
        clickElement(AllCourseLocators.RAZORPAY_BACK_BUTTON);
        logStep(Status.INFO, "Clicked Razorpay back button", null);
    }

    private void clickContinueButton() {
        clickElement(AllCourseLocators.CONTINUE_PAYMENT_BUTTON);
        logStep(Status.PASS, "Continued to payment",
                captureScreenshot("PaymentContinued"));
    }

    private void clickYesButton() {
        clickElement(AllCourseLocators.YES_EXIT_BUTTON);
        logStep(Status.INFO, "Confirmed exit from payment", null);
    }

    private void clickingDismissButton() {
        clickElement(AllCourseLocators.PAYMENT_DISMISS_BUTTON);
        logStep(Status.PASS, "Dismissed payment dialog",
                captureScreenshot("PaymentDismissed"));
    }
}
