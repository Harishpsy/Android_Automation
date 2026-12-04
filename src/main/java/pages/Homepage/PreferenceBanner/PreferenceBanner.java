package pages.Homepage.PreferenceBanner;

import Locators.HomepageLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.Collections;

/**
 * Handles swiping and clicking the Homepage preference banner.
 */
public class PreferenceBanner extends BaseActions {

    private static final int SWIPE_DURATION_MS = 500;

    /**
     * Initializes the PreferenceBanner handler with the given AndroidDriver.
     *
     * @param driver the active AndroidDriver instance
     */
    public PreferenceBanner(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Performs the main actions related to the preference banner.
     */
    public void performPreferenceBannerAction() {
        try {
            swipeBannerLeft(5);
            swipeBannerRight(5);
            handlePreferenceBanner();
        } catch (Exception e) {
            logStep(Status.FAIL, "Error during preference banner actions: " + e.getMessage(), null);
        }
    }

    /**
     * Handles the preference banner interaction (click and navigate back).
     */
    public void handlePreferenceBanner() {
        try {
            WebElement preferenceBanner = waitForBannerVisibility();
            if (preferenceBanner.isDisplayed()) {
                clickElement(HomepageLocators.PREFERENCE_BANNER_IMAGE);
                navigateBack();
            } else {
                logStep(Status.WARNING, "The preference banner is not displayed.", null);
            }
        } catch (NoSuchElementException e) {
            logStep(Status.FAIL, "Error handling preference banner: " + e.getMessage(), null);
        }
    }

    private void swipeBannerLeft(int swipeCount) {
        performSwipeOnBanner(0.9, 0.1, swipeCount, "left");
    }

    private void swipeBannerRight(int swipeCount) {
        performSwipeOnBanner(0.1, 0.9, swipeCount, "right");
    }

    private void performSwipeOnBanner(double startXPercentage, double endXPercentage, int swipeCount, String direction) {
        try {
            WebElement preferenceBanner = waitForBannerVisibility();
            int startX = calculateCoordinate(preferenceBanner, startXPercentage, true);
            int endX = calculateCoordinate(preferenceBanner, endXPercentage, true);
            int centerY = calculateCoordinate(preferenceBanner, 0.5, false);

            for (int i = 0; i < swipeCount; i++) {
                swipe(startX, centerY, endX, centerY, SWIPE_DURATION_MS);
                logStep(Status.INFO, "Swipe " + direction + " " + (i + 1) + " performed on the preference banner.", null);
            }
        } catch (Exception e) {
            logStep(Status.FAIL, "Error performing swipe on banner: " + e.getMessage(), null);
        }
    }

    private void swipe(int startX, int startY, int endX, int endY, int duration) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerMove(Duration.ofMillis(duration), PointerInput.Origin.viewport(), endX, endY))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }

    private WebElement waitForBannerVisibility() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(HomepageLocators.PREFERENCE_BANNER_IMAGE));
    }

    private int calculateCoordinate(WebElement element, double percentage, boolean isXAxis) {
        if (isXAxis) {
            return element.getLocation().getX() + (int) (element.getSize().getWidth() * percentage);
        }
        return element.getLocation().getY() + (int) (element.getSize().getHeight() * percentage);
    }
}
