package pages.Doubts.Followed;

import pages.Doubts.AllDoubts.AllDoubts;
import pages.Doubts.Doubt.Doubt;
import Locators.DoubtsLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

/**
 * Page object for the Followed doubts tab.
 */
public class followed extends BaseActions {

    private final AllDoubts allDoubtsModule;

    public followed(AndroidDriver driver) {
        super(driver);
        allDoubtsModule = new AllDoubts(driver);
    }

    public void performFollowedAction() {
        new Doubt(driver).ensureOnDoubtsTab();
        clickingFollowed();
        noFollowedDoubt();
    }

    private void noFollowedDoubt() {
        try {
            WebElement noData = driver.findElement(DoubtsLocators.NO_POST_CONTAINER);
            if (noData.isDisplayed()) {
                logStep(Status.PASS, "No data in the Followed page", captureScreenshot("No_Data_Followed"));
            } else {
                scrollList();
                allDoubtsModule.doubtfooterActions();
            }
        } catch (NoSuchElementException e) {
            scrollList();
            allDoubtsModule.doubtfooterActions();
        }
    }

    private void clickingFollowed() {
        clickElement(DoubtsLocators.FOLLOWED_TAB);
        logStep(Status.PASS, "Clicked the Followed tab", captureScreenshot("Clicked_Followed"));
    }
}
