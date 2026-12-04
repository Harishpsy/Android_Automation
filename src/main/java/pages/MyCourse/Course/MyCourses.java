package pages.MyCourse.Course;

import pages.AllCourse.AllCourseTab.AllCourseActions;
import pages.AllCourse.Filter.filter;
import Locators.CourseFlowLocators;
import pages.MyCourse.Search.Search;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;

import java.time.Duration;

/**
 * Page actions for the My Courses tab: listing, opening a subscribed course, search, filter, and three-dots actions.
 */
public class MyCourses extends BaseActions {

    private static final String DEFAULT_COURSE_FILTER = "Crack Current Affairs";
    private static final Duration SHORT_POLL = Duration.ofSeconds(3);

    private final AllCourseActions allCourseModule;
    private final filter filterAction;
    private final Search searchActions;

    public MyCourses(AndroidDriver driver) {
        super(driver);
        this.allCourseModule = new AllCourseActions(driver);
        this.filterAction = new filter(driver);
        this.searchActions = new Search(driver);
    }

    /**
     * Runs the full My Courses verification flow.
     */
    public void performMyCourseAction() throws InterruptedException {
        try {
            clickMyCourse();
            allCourseModule.performingAllCourseActions();
            scrollToBeginning();
            clickingParticularCourse();
            navigateBack();
            clickingParticularCourse();
            searchActions.performSearchActions();
            filterAction.performMyCourseFilterAction();
            threedots();
            share();
            threedots();
            reportAction();
            navigateBack();

            logStep(Status.PASS, "All My Course actions completed successfully",
                    captureScreenshot("MyCourseCompleted"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to perform My Course actions: " + e.getMessage(),
                    captureScreenshot("MyCourseFailed"));
            throw e;
        }
    }

    private void clickMyCourse() {
        try {
            clickElement(CourseFlowLocators.MY_COURSES_TAB);
            logStep(Status.PASS, "My Courses tab clicked successfully",
                    captureScreenshot("MyCoursesTabClicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click My Courses tab: " + e.getMessage(),
                    captureScreenshot("MyCoursesTabFailed"));
            throw e;
        }
    }

    private void clickingParticularCourse() {
        try {
            String configuredCourse = System.getProperty("courseName", "").trim();
            String filterText = configuredCourse.isEmpty() ? DEFAULT_COURSE_FILTER : configuredCourse;
            By targetCourse = CourseFlowLocators.myCourseByTextContains(filterText);

            boolean clicked = clickIfPresent(targetCourse, SHORT_POLL);
            if (!clicked) {
                clicked = clickIfPresent(CourseFlowLocators.FIRST_MY_COURSE, SHORT_POLL);
            }
            if (!clicked) {
                throw new NoSuchElementException("No course card found in My Courses");
            }

            logStep(Status.PASS, "Subscribed course clicked successfully in My Courses",
                    captureScreenshot("MyCourseCardClicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click course in My Courses: " + e.getMessage(),
                    captureScreenshot("MyCourseCardFailed"));
            throw e;
        }
    }
}
