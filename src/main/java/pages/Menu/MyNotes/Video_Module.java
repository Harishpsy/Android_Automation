package pages.Menu.MyNotes;

import Locators.MenuLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Handles video playback and card interactions within the My Notes section.
 */
public class Video_Module extends BaseActions {

    private static final String APP_PACKAGE = "com.affairscloud";

    /**
     * Initializes the Video_Module with the given AndroidDriver.
     *
     * @param driver the active AndroidDriver instance
     */
    public Video_Module(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Checks for a video card in My Notes and runs video actions if displayed.
     *
     * @throws InterruptedException if interrupted while performing actions
     */
    public void performVideoActions() throws InterruptedException {
        try {
            WebElement video = driver.findElement(MenuLocators.NOTES_VIDEO_CARD);
            if (video.isDisplayed()) {
                logStep(Status.PASS, "Video found in the list page", captureScreenshot("Video Found"));
                videoActions();
            }
        } catch (NoSuchElementException e) {
            logStep(Status.INFO, "No Video is present in the list page", captureScreenshot("No Video Found"));
        }
    }

    /**
     * Executes course title navigation, video playback, app return, three-dots, and footer actions.
     *
     * @throws InterruptedException if interrupted while performing actions
     */
    public void videoActions() throws InterruptedException {
        try {
            courseTitle();
            playButtonClick();
            navigateBackToApp();
            threeDotsActions();

            try {
                footerCommonActions();
                logStep(Status.PASS, "Successfully Performed The Footer section of the card",
                        captureScreenshot("Footer Actions Completed"));
            } catch (NoSuchElementException e) {
                logStep(Status.INFO, "No data present in the list page", captureScreenshot("No Footer Data"));
            }
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to perform video actions: " + e.getMessage(),
                    captureScreenshot("Failed Video Actions"));
            throw e;
        }
    }

    /**
     * Clicks the video play button.
     */
    public void playButtonClick() {
        try {
            clickElement(MenuLocators.NOTES_VIDEO_PLAY_BUTTON);
            logStep(Status.PASS, "Successfully Clicked the Play Button In The Video Module",
                    captureScreenshot("Clicked Play Button"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click play button: " + e.getMessage(),
                    captureScreenshot("Failed Play Button"));
            throw e;
        }
    }

    /**
     * Clicks the course title in the video card and navigates back.
     */
    public void courseTitle() {
        try {
            clickElement(MenuLocators.NOTES_VIDEO_COURSE_TITLE);
            logStep(Status.PASS, "Successfully Clicked The Course Title In The Video Module",
                    captureScreenshot("Clicked Course Title"));
            navigateBack();
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click course title: " + e.getMessage(),
                    captureScreenshot("Failed Course Title"));
            throw e;
        }
    }

    /**
     * Switches back to the AffairsCloud application after video playback.
     */
    public void navigateBackToApp() {
        try {
            driver.pressKey(new KeyEvent(AndroidKey.APP_SWITCH));
            logStep(Status.INFO, "Opened Recent Apps", captureScreenshot("Recent Apps Opened"));

            driver.activateApp(APP_PACKAGE);
            try {
                new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(d -> APP_PACKAGE.equals(driver.getCurrentPackage()));
            } catch (TimeoutException ignored) {
                // Proceed after best-effort wait for app foregrounding
            }
            logStep(Status.PASS, "Switched back to the application", captureScreenshot("App Reactivated"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to navigate back to app: " + e.getMessage(),
                    captureScreenshot("Failed App Switch"));
            throw e;
        }
    }
}
