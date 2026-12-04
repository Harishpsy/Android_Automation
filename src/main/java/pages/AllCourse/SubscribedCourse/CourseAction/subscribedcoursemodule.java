package pages.AllCourse.SubscribedCourse.CourseAction;

import Locators.CourseFlowLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;

import java.time.Duration;

/**
 * Page actions for opening and interacting with a subscribed course from All Courses.
 */
public class subscribedcoursemodule extends BaseActions {

    private static final String DEFAULT_COURSE_FILTER = "Crack Current Affairs";
    private static final Duration SHORT_POLL = Duration.ofSeconds(3);

    public subscribedcoursemodule(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Opens a subscribed course, verifies back navigation, reopens it, and runs share/report actions.
     */
    public void performingSubscribedCourseAction() throws InterruptedException {
        clickingParticularCourse();
        wait.until(d -> isElementPresent(CourseFlowLocators.COURSE_DETAIL_TABS));
        navigateBack();
        clickingParticularCourse();
        threedots();
        share();
        threedots();
        reportAction();
    }

    private void clickingParticularCourse() {
        String configuredCourse = System.getProperty("courseName", "").trim();
        String filterText = configuredCourse.isEmpty() ? DEFAULT_COURSE_FILTER : configuredCourse;
        By targetLocator = CourseFlowLocators.subscribedCourseByTextContains(filterText);

        boolean clicked = clickIfPresent(targetLocator, SHORT_POLL);
        if (!clicked) {
            clicked = clickIfPresent(CourseFlowLocators.FIRST_SUBSCRIBED_COURSE, SHORT_POLL);
        }
        if (!clicked) {
            clicked = clickIfPresent(CourseFlowLocators.FIRST_SUBJECT_COURSE, SHORT_POLL);
        }
        if (!clicked) {
            throw new NoSuchElementException("No subscribed course card found in All Courses");
        }

        logStep(Status.PASS, "Successfully clicked subscribed course",
                captureScreenshot("Clicked Subscribed Course"));
    }
}
