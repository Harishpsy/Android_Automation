package pages.AllCourse.SubscribedCourse.VideoTab;

import Locators.CourseFlowLocators;
import pages.Menu.MyNotes.Video_Module;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Page actions for the Videos tab inside a subscribed course.
 */
public class Video extends BaseActions {

    private static final Duration SHORT_POLL = Duration.ofSeconds(3);
    private static final int MAX_SCROLL_COUNT = 5;

    private final Video_Module videoModule;

    public Video(AndroidDriver driver) {
        super(driver);
        this.videoModule = new Video_Module(driver);
    }

    /**
     * Opens the Videos tab (if available on the current course), lists videos, checks duplicates, and plays the first video.
     */
    public void performingVideoAction() throws InterruptedException {
        try {
            logStep(Status.INFO, "Starting Video Actions", captureScreenshot("Video Start"));

            if (!clickingVideoTab()) {
                logStep(Status.INFO, "Videos tab is not present for this course; skipping video actions",
                        captureScreenshot("Videos Tab Absent"));
                return;
            }

            getCourseNames();
            verifyDuplicateCourseNames();
            scrollToBeginning();
            clickingvideo();

            logStep(Status.PASS, "Successfully completed all video actions",
                    captureScreenshot("Video Complete"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Error performing video actions: " + e.getMessage(),
                    captureScreenshot("Video Error"));
            throw e;
        }
    }

    protected boolean clickingVideoTab() {
        if (clickIfPresent(CourseFlowLocators.VIDEO_TAB, SHORT_POLL)) {
            logStep(Status.PASS, "Successfully Clicked Video Tab", captureScreenshot("Video Tab Clicked"));
            return true;
        }

        if (isElementPresent(CourseFlowLocators.COURSE_DETAIL_TABS_SCROLLVIEW)) {
            swipeTabsHorizontally(0.8, 0.2);
            if (clickIfPresent(CourseFlowLocators.VIDEO_TAB, SHORT_POLL)) {
                logStep(Status.PASS, "Successfully Clicked Video Tab", captureScreenshot("Video Tab Clicked"));
                return true;
            }
            swipeTabsHorizontally(0.2, 0.8);
            if (clickIfPresent(CourseFlowLocators.VIDEO_TAB, SHORT_POLL)) {
                logStep(Status.PASS, "Successfully Clicked Video Tab", captureScreenshot("Video Tab Clicked"));
                return true;
            }
        }

        return false;
    }

    protected void clickingvideo() throws InterruptedException {
        try {
            clickElement(CourseFlowLocators.FIRST_VIDEO_ITEM);
            logStep(Status.PASS, "Successfully Clicked Video", captureScreenshot("Video Clicked"));

            videoModule.navigateBackToApp();
            logStep(Status.PASS, "Navigated Back From Video", captureScreenshot("Video Back"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click video: " + e.getMessage(),
                    captureScreenshot("Video Click Failed"));
            throw e;
        }
    }

    protected int getCourseNames() throws InterruptedException {
        Set<String> seenCourses = new HashSet<>();
        int uniqueCourseCount = 0;
        int scrollCount = 0;

        logStep(Status.INFO, "Starting to collect video names", captureScreenshot("Video Names Start"));

        while (scrollCount < MAX_SCROLL_COUNT) {
            List<WebElement> courseElements = wait.until(
                    ExpectedConditions.presenceOfAllElementsLocatedBy(CourseFlowLocators.VIDEO_TITLES));
            boolean newDataFound = false;

            for (WebElement courseElement : courseElements) {
                String courseName = courseElement.getText();
                if (seenCourses.add(courseName)) {
                    logStep(Status.INFO, "Found Video: " + courseName, null);
                    newDataFound = true;
                    uniqueCourseCount++;
                }
            }

            if (!newDataFound) {
                logStep(Status.INFO, "No new videos found after scroll", captureScreenshot("No New Videos"));
                break;
            }

            scrollDown();
            scrollCount++;
            logStep(Status.INFO, "Scrolled Video List - Count: " + scrollCount,
                    captureScreenshot("Scroll " + scrollCount));
        }

        logStep(Status.INFO, "Total unique Video Names: " + uniqueCourseCount,
                captureScreenshot("Unique Videos"));
        return uniqueCourseCount;
    }

    protected void verifyDuplicateCourseNames() {
        try {
            List<WebElement> allCourseElements = wait.until(
                    ExpectedConditions.presenceOfAllElementsLocatedBy(CourseFlowLocators.VIDEO_TITLES));

            if (allCourseElements.isEmpty()) {
                logStep(Status.WARNING, "No video elements found on the list page",
                        captureScreenshot("No Videos Found"));
                return;
            }

            Set<String> uniqueNames = new HashSet<>();
            boolean duplicateFound = false;

            for (WebElement element : allCourseElements) {
                String courseName = element.getText();
                if (!uniqueNames.add(courseName)) {
                    logStep(Status.WARNING, "Duplicate Video Found: " + courseName,
                            captureScreenshot("Duplicate Video"));
                    duplicateFound = true;
                }
            }

            if (!duplicateFound) {
                logStep(Status.PASS, "No duplicates found in the video list page",
                        captureScreenshot("No Duplicates"));
            }
        } catch (NoSuchElementException e) {
            logStep(Status.FAIL, "The video elements were not found: " + e.getMessage(),
                    captureScreenshot("Videos Not Found"));
        }
    }

    private void swipeTabsHorizontally(double startXPct, double endXPct) {
        try {
            WebElement scrollView = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(CourseFlowLocators.COURSE_DETAIL_TABS_SCROLLVIEW));
            int startX = scrollView.getLocation().getX() + (int) (scrollView.getSize().getWidth() * startXPct);
            int endX = scrollView.getLocation().getX() + (int) (scrollView.getSize().getWidth() * endXPct);
            int centerY = scrollView.getLocation().getY() + scrollView.getSize().getHeight() / 2;

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1)
                    .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, centerY))
                    .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                    .addAction(finger.createPointerMove(Duration.ofMillis(400), PointerInput.Origin.viewport(), endX, centerY))
                    .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(Collections.singletonList(swipe));
        } catch (Exception ignored) {
            // Tab strip may not be scrollable on this course
        }
    }
}
