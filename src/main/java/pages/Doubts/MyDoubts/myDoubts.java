package pages.Doubts.MyDoubts;

import pages.Doubts.Doubt.Doubt;
import Locators.DoubtsLocators;
import pages.Menu.AllCourse.allCourse;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page object for the My Doubts tab.
 */
public class myDoubts extends BaseActions {
    private final allCourse allCourseModule;

    public myDoubts(AndroidDriver driver) {
        super(driver);
        this.allCourseModule = new allCourse(driver);
    }

    public void performMyDoubtsActions() {
        new Doubt(driver).ensureOnDoubtsTab();
        clickMyDoubts();
        noFollowedDoubt();
    }

    private void noFollowedDoubt() {
        try {
            WebElement noData = driver.findElement(DoubtsLocators.NO_POST_CONTAINER);
            if (noData.isDisplayed()) {
                logStep(Status.PASS, "No data in My Doubts page", captureScreenshot("No_Data_MyDoubts"));
            } else {
                verifyUserNameInMyDoubts();
            }
        } catch (NoSuchElementException e) {
            verifyUserNameInMyDoubts();
        }
    }

    private void clickMyDoubts() {
        clickElement(DoubtsLocators.MY_DOUBTS_TAB);
        logStep(Status.PASS, "Clicked the My Doubts tab", captureScreenshot("Clicked_MyDoubts"));
    }

    private void verifyUserNameInMyDoubts() {
        List<WebElement> userNameElements = driver.findElements(DoubtsLocators.DOUBT_USER_NAME);

        for (WebElement userNameElement : userNameElements) {
            String myDoubtsUserName = userNameElement.getText();
            if (myDoubtsUserName.equals(allCourseModule.userName)) {
                logStep(Status.PASS, "User name matches in My Doubts: " + myDoubtsUserName,
                        captureScreenshot("User_Names_Match"));
            } else {
                logStep(Status.FAIL, "User name mismatch in My Doubts: " + myDoubtsUserName,
                        captureScreenshot("User_Names_Mismatch"));
            }
        }
    }
}
