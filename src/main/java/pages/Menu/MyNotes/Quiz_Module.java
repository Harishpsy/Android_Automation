package pages.Menu.MyNotes;

import Locators.MenuLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;

/**
 * Handles quiz card interactions within the My Notes section.
 */
public class Quiz_Module extends BaseActions {

    /**
     * Initializes the Quiz_Module with the given AndroidDriver.
     *
     * @param driver the active AndroidDriver instance
     */
    public Quiz_Module(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Executes quiz verification and start-quiz actions if a quiz card is present.
     */
    public void performQuizActions() {
        try {
            WebElement quizCard = driver.findElement(MenuLocators.NOTES_QUIZ_CARD);
            logStep(Status.PASS, "Quiz was present in the list page", captureScreenshot("Quiz Found"));

            if (quizCard.isDisplayed()) {
                clickCourseTitle();
                storeQuizNameBeforeClick();
                quizActions();
            } else {
                logStep(Status.FAIL, "Error While executing the quiz actions", captureScreenshot("Quiz Display Error"));
            }
        } catch (Exception e) {
            logStep(Status.INFO, "There is no quiz in the list page", captureScreenshot("No Quiz Found"));
        }
    }

    private void clickCourseTitle() {
        try {
            clickElement(MenuLocators.NOTES_QUIZ_COURSE_TITLE);
            logStep(Status.PASS, "Successfully clicked the course title", captureScreenshot("Clicked Course Title"));
            navigateBack();
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click course title: " + e.getMessage(),
                    captureScreenshot("Failed Click Course Title"));
            throw e;
        }
    }

    private void storeQuizNameBeforeClick() {
        try {
            String quizTitleBeforeClick = getText(MenuLocators.NOTES_QUIZ_TITLE_BEFORE);
            logStep(Status.INFO, "Quiz Name Before Click: " + quizTitleBeforeClick,
                    captureScreenshot("Quiz Before Click"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to store quiz name before click: " + e.getMessage(),
                    captureScreenshot("Failed Store Quiz Name"));
            throw e;
        }
    }

    private void quizActions() {
        try {
            startQuiz();
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to perform quiz actions: " + e.getMessage(),
                    captureScreenshot("Failed Quiz Actions"));
            throw e;
        }
    }

    /**
     * Clicks the Start Quiz button on the first quiz card.
     */
    public void startQuiz() {
        try {
            clickElement(MenuLocators.NOTES_START_QUIZ_BUTTON);
            logStep(Status.PASS, "Successfully Clicked The Start Quiz Button", captureScreenshot("Started Quiz"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to start quiz: " + e.getMessage(), captureScreenshot("Failed Start Quiz"));
            throw e;
        }
    }
}
