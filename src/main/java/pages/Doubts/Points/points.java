package pages.Doubts.Points;

import pages.Doubts.Doubt.Doubt;
import Locators.DoubtsLocators;
import pages.Menu.MyPoints.myPoints;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;

/**
 * Page object for the Points tab inside the Doubts section.
 */
public class points extends BaseActions {

    private static final int SWIPE_DURATION_MS = 500;

    private final myPoints myPointsModule;

    public points(AndroidDriver driver) {
        super(driver);
        this.myPointsModule = new myPoints(driver);
    }

    public void performPointsActions() throws InterruptedException {
        new Doubt(driver).ensureOnDoubtsTab();
        scrollRight();
        clickingPoints();
        myPointsModule.clickViewEarnedPoints();
        scrollList();
        navigateBackInPoints();
    }

    private void clickingPoints() {
        clickElement(DoubtsLocators.POINTS_TAB);
        logStep(Status.PASS, "Clicked the Points tab", captureScreenshot("Clicked_Points_Tab"));
    }

    protected void scrollRight() {
        try {
            WebElement pointsTab = driver.findElement(DoubtsLocators.POINTS_TAB);
            if (!pointsTab.isDisplayed()) {
                scrollHorizontalRight(1);
            }
        } catch (NoSuchElementException | IllegalStateException e) {
            scrollHorizontalRight(1);
        }
    }

    private void navigateBackInPoints() {
        clickElement(DoubtsLocators.POINTS_BACK_BUTTON);
        logStep(Status.PASS, "Clicked the back button from Points", captureScreenshot("Clicked_Points_Back"));
    }

    public void scrollHorizontalRight(int swipeCount) {
        performHorizontalScroll(0.8, 0.2, swipeCount);
    }

    private void performHorizontalScroll(double startXPercentage, double endXPercentage, int swipeCount) {
        try {
            WebElement scrollView = waitForHorizontalScrollView();
            int startX = calculateCoordinate(scrollView, startXPercentage, true);
            int endX = calculateCoordinate(scrollView, endXPercentage, true);
            int centerY = calculateCoordinate(scrollView, 0.5, false);

            for (int i = 0; i < swipeCount; i++) {
                swipe(startX, centerY, endX, centerY, SWIPE_DURATION_MS);
            }
            wait.until(ExpectedConditions.visibilityOfElementLocated(DoubtsLocators.POINTS_TAB));
        } catch (Exception e) {
            logStep(Status.FAIL, "Error performing horizontal scroll: " + e.getMessage(),
                    captureScreenshot("Error_Horizontal_Scroll"));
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

    private WebElement waitForHorizontalScrollView() {
        WebDriverWait tabWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return tabWait.until(ExpectedConditions.visibilityOfElementLocated(DoubtsLocators.POST_TABS_CONTAINER));
    }

    private int calculateCoordinate(WebElement element, double percentage, boolean isWidth) {
        int baseCoordinate = isWidth ? element.getLocation().getX() : element.getLocation().getY();
        int size = isWidth ? element.getSize().getWidth() : element.getSize().getHeight();
        return baseCoordinate + (int) (size * percentage);
    }
}
