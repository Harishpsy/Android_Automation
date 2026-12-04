package pages.AllCourse.SubscribedAndNonSubscribed;

import Locators.AllCourseLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Enumerates subscribed and non-subscribed courses in the All Courses listing.
 */
public class SubscribedAndNonSubscribed extends BaseActions {

    private static final int MAX_RETRIES = 3;

    public SubscribedAndNonSubscribed(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Collects counts of subscribed and non-subscribed courses and resets scroll position.
     */
    public void performingSubscribeAndUnsubscribeActions() throws InterruptedException {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(AllCourseLocators.COURSE_TITLE_ID));
            int subscribedCount = gettingCourseList("Subscribed", AllCourseLocators.SUBSCRIBED_COURSE_TITLE);
            scrollToBeginning();
            wait.until(ExpectedConditions.visibilityOfElementLocated(AllCourseLocators.COURSE_TITLE_ID));
            int nonSubscribedCount = gettingCourseList("Not Subscribed", AllCourseLocators.NON_SUBSCRIBED_COURSE_TITLE);
            scrollToBeginning();

            logStep(Status.PASS,
                    "Course listing completed - Subscribed: " + subscribedCount + ", Non-Subscribed: " + nonSubscribedCount,
                    captureScreenshot("CourseListingComplete"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Course listing failed: " + e.getMessage(),
                    captureScreenshot("CourseListingFailed"));
            throw e;
        }
    }

    /**
     * Scrolls through the list and counts unique courses matching the given XPath expression.
     */
    public int gettingCourseList(String courseType, String xpathExpression) throws InterruptedException {
        return gettingCourseList(courseType, AllCourseLocators.byXpath(xpathExpression));
    }

    private int gettingCourseList(String courseType, By locator) throws InterruptedException {
        Set<String> courses = new HashSet<>();
        int uniqueCourseCount = 0;
        int previousElementCount = 0;
        int retryCount = 0;
        int scrollCount = 0;

        logStep(Status.INFO, "Starting to list " + courseType + " courses", null);

        while (true) {
            List<WebElement> courseElements = driver.findElements(locator);
            int currentElementCount = courseElements.size();

            if (currentElementCount == previousElementCount) {
                retryCount++;
                logStep(Status.INFO, "No new courses found, retry attempt: " + retryCount, null);

                if (retryCount >= MAX_RETRIES) {
                    logStep(Status.INFO, "Maximum retries reached for " + courseType + " courses", null);
                    break;
                }
            } else {
                retryCount = 0;
            }

            previousElementCount = currentElementCount;

            for (WebElement courseElement : courseElements) {
                String courseName = courseElement.getText().trim();

                if (!courseName.isEmpty() && courses.add(courseName)) {
                    logStep(Status.INFO, courseType + " Course: " + courseName, null);
                    uniqueCourseCount++;
                }
            }

            scrollDown();
            scrollCount++;
            logStep(Status.INFO, "Scrolled down (" + scrollCount + " times)", null);
        }

        logStep(Status.INFO, "Total unique " + courseType.toLowerCase() + " courses: " + uniqueCourseCount, null);
        return uniqueCourseCount;
    }
}
