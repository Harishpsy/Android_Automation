package pages.Doubts.Doubt;

import Locators.DoubtsLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;

import java.time.Duration;

/**
 * Page object for navigating to the Doubts section from the main footer.
 */
public class Doubt extends BaseActions {

    public Doubt(AndroidDriver driver) {
        super(driver);
    }

    public void peformDoubtsAction() {
        clickingDoubtsButton();
    }

    /**
     * Ensures the app is currently on the Doubts tab before running downstream Doubts tests.
     */
    public void ensureOnDoubtsTab() {
        if (!isElementPresent(DoubtsLocators.POST_TABS_CONTAINER)) {
            clickIfPresent(DoubtsLocators.DOUBTS_FOOTER_TAB, Duration.ofSeconds(5));
        }
    }

    private void clickingDoubtsButton() {
        clickElement(DoubtsLocators.DOUBTS_FOOTER_TAB);
        logStep(Status.PASS, "Clicked the Doubt button in the footer", captureScreenshot("Clicked_Doubt_Button"));
    }
}
