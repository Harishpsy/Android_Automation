package pages.AllCourse.AllCourseTab;

import Locators.AllCourseLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Collects and validates course titles displayed in the All Courses tab.
 */
public class AllCourseActions extends BaseActions {

    private static final int MAX_SCROLL_ATTEMPTS = 2;

    public AllCourseActions(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Scrolls through the All Courses list, counts unique courses, and checks for duplicates.
     */
    public void performingAllCourseActions() throws InterruptedException {
        try {
            int courseCount = getCourseNames();
            scrollToBeginning();
            verifyDuplicateCourseNames();

            logStep(Status.PASS, "Successfully processed " + courseCount + " unique courses",
                    captureScreenshot("AllCoursesProcessed"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to process all courses: " + e.getMessage(),
                    captureScreenshot("AllCoursesFailed"));
            throw e;
        }
    }

    private int getCourseNames() throws InterruptedException {
        Set<String> seenCourses = new HashSet<>();
        List<String> previousVisible = Collections.emptyList();
        int uniqueCourseCount = 0;
        int scrollAttempts = 0;

        while (scrollAttempts < MAX_SCROLL_ATTEMPTS) {
            List<WebElement> courseElements = driver.findElements(AllCourseLocators.COURSE_TITLE);
            List<String> currentVisible = new ArrayList<>(courseElements.size());
            boolean newDataFound = false;

            for (WebElement courseElement : courseElements) {
                String courseName = courseElement.getText();
                currentVisible.add(courseName);

                if (seenCourses.add(courseName)) {
                    logStep(Status.INFO, "Found course: " + courseName, null);
                    newDataFound = true;
                    uniqueCourseCount++;
                }
            }

            if (!newDataFound) {
                if (currentVisible.equals(previousVisible)) {
                    logStep(Status.INFO, "Reached end of course list (visible items unchanged)", null);
                    break;
                }
                scrollAttempts++;
                logStep(Status.INFO, "No new courses found, scroll attempt: " + scrollAttempts, null);
            } else {
                scrollAttempts = 0;
            }

            if (scrollAttempts >= MAX_SCROLL_ATTEMPTS) {
                logStep(Status.INFO, "Reached maximum scroll attempts (" + MAX_SCROLL_ATTEMPTS + ")", null);
                break;
            }

            previousVisible = currentVisible;
            scrollDown();
        }

        logStep(Status.INFO, "Total unique courses found: " + uniqueCourseCount,
                captureScreenshot("UniqueCoursesCount"));
        return uniqueCourseCount;
    }

    private void verifyDuplicateCourseNames() {
        try {
            List<WebElement> allCourseElements = driver.findElements(AllCourseLocators.COURSE_TITLE);

            if (allCourseElements.isEmpty()) {
                logStep(Status.WARNING, "No course elements found on the list page", null);
                return;
            }

            Set<String> uniqueNames = new HashSet<>();
            boolean duplicateFound = false;

            for (WebElement element : allCourseElements) {
                String courseName = element.getText();
                if (!uniqueNames.add(courseName)) {
                    logStep(Status.WARNING, "Duplicate course found: " + courseName, null);
                    duplicateFound = true;
                }
            }

            if (!duplicateFound) {
                logStep(Status.PASS, "No duplicates found in course list",
                        captureScreenshot("NoDuplicatesFound"));
            }
        } catch (NoSuchElementException e) {
            logStep(Status.FAIL, "Course elements not found: " + e.getMessage(),
                    captureScreenshot("CourseElementsNotFound"));
        }
    }
}
