package pages.Doubts.MyAnswered;

import pages.Doubts.AllDoubts.AllDoubts;
import pages.Doubts.Doubt.Doubt;
import Locators.DoubtsLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Page object for the My Answered doubts tab.
 */
public class MyAnswer extends BaseActions {

    private final AllDoubts allDoubtsModule;

    public MyAnswer(AndroidDriver driver) {
        super(driver);
        this.allDoubtsModule = new AllDoubts(driver);
    }

    public void performMyAnswerActions() throws InterruptedException {
        new Doubt(driver).ensureOnDoubtsTab();
        clickingMyAnswer();
        myAnswerAction();
        try {
            driver.hideKeyboard();
        } catch (Exception ignored) {
            // Keyboard may already be hidden
        }
        gettingUserNameInAnswer();
        scrollToBeginning();
        navigateBack();
    }

    private void clickingMyAnswer() {
        clickElement(DoubtsLocators.MY_ANSWERED_TAB);
        logStep(Status.PASS, "Clicked the My Answered tab", captureScreenshot("Clicked_My_Answered"));
    }

    private void myAnswerAction() {
        allDoubtsModule.clickingAnswer();
    }

    protected int gettingUserNameInAnswer() throws InterruptedException {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(DoubtsLocators.DOUBT_USER_NAME));
        Set<String> seenUsers = new HashSet<>();
        int uniqueUserCount = 0;
        int scrollCount = 0;

        while (scrollCount < 5) {
            List<WebElement> userNameElements = driver.findElements(DoubtsLocators.DOUBT_USER_NAME);
            boolean newDataFound = false;

            for (WebElement userElement : userNameElements) {
                String userName = userElement.getText();
                if (seenUsers.add(userName)) {
                    newDataFound = true;
                    uniqueUserCount++;
                }
            }

            if (!newDataFound) {
                break;
            }

            scrollDown();
            scrollCount++;
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(DoubtsLocators.DOUBT_USER_NAME));
        }

        logStep(Status.INFO, "Total unique user names in My Answered: " + uniqueUserCount, null);
        return uniqueUserCount;
    }
}
