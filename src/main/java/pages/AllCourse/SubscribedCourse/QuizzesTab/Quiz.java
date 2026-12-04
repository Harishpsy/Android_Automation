package pages.AllCourse.SubscribedCourse.QuizzesTab;

import Locators.AllCourseLocators;
import Locators.CourseFlowLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import pages.AllCourse.AllCourseTab.allCourseTab;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Automates the Quizzes tab inside a subscribed course: three-dot actions, listing, and duplicate checks.
 */
public class Quiz extends BaseActions {

    private static final int MAX_SCROLLS = 5;

    public Quiz(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Opens the Quizzes tab, executes three-dot actions, collects quiz names, and checks for duplicates.
     */
    public void performQuizActions() throws InterruptedException {
        try {
            clickingQuizTab();
            threedotsAction();
            getCourseNames();
            verifyDuplicateCourseNames();
            scrollToBeginning();

            logStep(Status.PASS, "Successfully completed all quiz actions",
                    captureScreenshot("Quiz Actions Complete"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Error performing quiz actions: " + e.getMessage(),
                    captureScreenshot("Quiz Error"));
            throw e;
        }
    }

    /**
     * Lightweight smoke check: opens All Courses -> first course -> Quizzes -> Unattempted,
     * attends a quiz, pauses it, opens the same quiz from Paused tab (scrolling if needed),
     * selects a choice, submits the quiz, navigates to the Solution page, and returns to Home.
     */
    public void smokeAttendAndSubmitQuiz() throws InterruptedException {
        recoverToHome();
        new allCourseTab(driver).clickingAllCoursetab();
        clickElement(AllCourseLocators.FIRST_COURSE_CARD_TITLE);
        clickingQuizTab();
        clickIfPresent(AllCourseLocators.QUIZ_UNATTEMPTED_FILTER, Duration.ofSeconds(5));
        String quizTitle = getText(AllCourseLocators.QUIZ_FIRST_TITLE);

        // 1. Open unattempted quiz, select a choice, and pause it
        clickElement(AllCourseLocators.QUIZ_FIRST_ROW);
        clickIfPresent(AllCourseLocators.QUIZ_INSTRUCTIONS_CLOSE, Duration.ofSeconds(5));
        clickElement(AllCourseLocators.QUIZ_FIRST_OPTION);
        clickElement(AllCourseLocators.QUIZ_PAUSE_BUTTON);
        clickIfPresent(AllCourseLocators.QUIZ_LEAVE_CONFIRM, Duration.ofSeconds(5));

        // 2. Open Paused tab, scroll until the same quiz is visible, and resume it
        clickElement(AllCourseLocators.QUIZ_PAUSED_FILTER);
        for (int i = 0; i < 8; i++) {
            if (clickIfPresent(AllCourseLocators.quizByTitle(quizTitle), Duration.ofSeconds(3))) {
                break;
            }
            scrollDown();
        }

        // 3. Select a choice, open Grid -> SUBMIT -> OK, and navigate to Solution page
        clickIfPresent(AllCourseLocators.QUIZ_INSTRUCTIONS_CLOSE, Duration.ofSeconds(5));
        clickElement(AllCourseLocators.QUIZ_FIRST_OPTION);
        clickElement(AllCourseLocators.QUIZ_GRID_BUTTON);
        clickElement(AllCourseLocators.QUIZ_DRAWER_SUBMIT);
        clickElement(AllCourseLocators.QUIZ_SUBMIT_OK);
        clickElement(AllCourseLocators.QUIZ_VIEW_SOLUTION);

        logStep(Status.PASS, "Smoke: paused, resumed, submitted quiz, and opened Solution page: " + quizTitle, null);
        recoverToHome();
    }

    protected void clickingQuizTab() {
        clickElement(AllCourseLocators.QUIZZES_TAB);
        logStep(Status.PASS, "Successfully Clicked The Quiz Tab",
                captureScreenshot("Quiz Tab Clicked"));
    }

    protected int getCourseNames() throws InterruptedException {
        Set<String> seenCourses = new HashSet<>();
        int uniqueCourseCount = 0;
        int scrollCount = 0;

        logStep(Status.INFO, "Starting to collect quiz names",
                captureScreenshot("Quiz Names Start"));

        while (scrollCount < MAX_SCROLLS) {
            List<WebElement> courseElements = driver.findElements(AllCourseLocators.QUIZ_TITLE);
            boolean newDataFound = false;

            for (WebElement courseElement : courseElements) {
                String courseName = courseElement.getText();
                if (seenCourses.add(courseName)) {
                    logStep(Status.INFO, "Found Quiz: " + courseName, null);
                    newDataFound = true;
                    uniqueCourseCount++;
                }
            }

            if (!newDataFound) {
                logStep(Status.INFO, "No new quizzes found after scroll",
                        captureScreenshot("No New Quizzes"));
                break;
            }

            scrollDown();
            scrollCount++;
            logStep(Status.INFO, "Scrolled Quiz List - Count: " + scrollCount,
                    captureScreenshot("Scroll " + scrollCount));
        }

        logStep(Status.INFO, "Total unique Quiz Names: " + uniqueCourseCount,
                captureScreenshot("Unique Quizzes"));
        return uniqueCourseCount;
    }

    protected void verifyDuplicateCourseNames() {
        try {
            List<WebElement> allCourseElements = driver.findElements(AllCourseLocators.QUIZ_TITLE);

            if (allCourseElements.isEmpty()) {
                logStep(Status.WARNING, "No quiz elements found on the list page",
                        captureScreenshot("No Quizzes Found"));
                return;
            }

            Set<String> uniqueNames = new HashSet<>();
            boolean duplicateFound = false;

            for (WebElement element : allCourseElements) {
                String courseName = element.getText();
                if (!uniqueNames.add(courseName)) {
                    logStep(Status.WARNING, "Duplicate Quiz Found: " + courseName,
                            captureScreenshot("Duplicate Quiz"));
                    duplicateFound = true;
                }
            }

            if (!duplicateFound) {
                logStep(Status.PASS, "No duplicates found in the quiz list page",
                        captureScreenshot("No Duplicates"));
            }
        } catch (NoSuchElementException e) {
            logStep(Status.FAIL, "The quiz elements were not found: " + e.getMessage(),
                    captureScreenshot("Quizzes Not Found"));
        }
    }
}
