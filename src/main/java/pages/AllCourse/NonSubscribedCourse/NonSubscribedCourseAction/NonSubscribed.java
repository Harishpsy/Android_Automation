package pages.AllCourse.NonSubscribedCourse.NonSubscribedCourseAction;

import pages.AllCourse.NonSubscribedCourse.PathTab.PathNonSubscribed;
import pages.AllCourse.NonSubscribedCourse.SubscribeNow.SubscribeNow;
import pages.AllCourse.SubscribedAndNonSubscribed.SubscribedAndNonSubscribed;
import pages.AllCourse.SubscribedCourse.DetailsTab.Details;
import pages.AllCourse.SubscribedCourse.FreeTab.Free;
import Locators.CourseFlowLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;

import java.time.Duration;

/**
 * Page actions for verifying a non-subscribed course flow (details, subscribe now, path, and free tabs).
 */
public class NonSubscribed extends BaseActions {

    private static final Duration SHORT_POLL = Duration.ofSeconds(3);
    private static final int MAX_SCROLL_ATTEMPTS = 15;

    private final SubscribedAndNonSubscribed course;
    private final Details detailModule;
    private final Free freeModule;
    private final PathNonSubscribed pathsModule;
    private final SubscribeNow subscribeNowModule;

    public NonSubscribed(AndroidDriver driver) {
        super(driver);
        this.course = new SubscribedAndNonSubscribed(driver);
        this.detailModule = new Details(driver);
        this.subscribeNowModule = new SubscribeNow(driver);
        this.pathsModule = new PathNonSubscribed(driver);
        this.freeModule = new Free(driver);
    }

    /**
     * Executes the end-to-end non-subscribed course verification flow.
     */
    public void performNonSubscribedActions() throws InterruptedException {
        try {
            clickingCourse();
            detailActions();
            pathActions();
            freeActions();
            navigateBack();

            logStep(Status.PASS, "Non-subscribed course actions completed successfully",
                    captureScreenshot("NonSubscribedActionsComplete"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Non-subscribed course actions failed: " + e.getMessage(),
                    captureScreenshot("NonSubscribedActionsFailed"));
            throw e;
        }
    }

    private void clickingCourse() throws InterruptedException {
        try {
            course.gettingCourseList("Not Subscribed", CourseFlowLocators.NON_SUBSCRIBED_COURSE_XPATH);
            scrollToBeginning();

            boolean clicked = clickIfPresent(CourseFlowLocators.FIRST_NON_SUBSCRIBED_COURSE, SHORT_POLL);
            for (int i = 0; !clicked && i < MAX_SCROLL_ATTEMPTS; i++) {
                scrollDown();
                clicked = clickIfPresent(CourseFlowLocators.FIRST_NON_SUBSCRIBED_COURSE, SHORT_POLL);
            }

            if (!clicked) {
                throw new NoSuchElementException("Non-subscribed course not found after scrolling");
            }

            logStep(Status.PASS, "Clicked on non-subscribed course",
                    captureScreenshot("NonSubscribedCourseClicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click non-subscribed course: " + e.getMessage(),
                    captureScreenshot("NonSubscribedCourseClickFailed"));
            throw e;
        }
    }

    private void detailActions() throws InterruptedException {
        try {
            detailModule.email();
            logStep(Status.INFO, "Email action performed", null);

            detailModule.message();
            logStep(Status.INFO, "Message action performed", null);

            detailModule.phone();
            logStep(Status.INFO, "Phone action performed", null);

            scrollToEnd();
            detailModule.faqPlusIcon();
            logStep(Status.INFO, "FAQ action performed", null);

            scrollToBeginning();
            subscribeNowModule.performSubscribeNowAction();
        } catch (Exception e) {
            logStep(Status.FAIL, "Detail actions failed: " + e.getMessage(),
                    captureScreenshot("NonSubscribedDetailFailed"));
            throw e;
        }
    }

    private void pathActions() throws InterruptedException {
        try {
            pathsModule.performPathActions();
            backAction();
        } catch (Exception e) {
            logStep(Status.FAIL, "Path actions failed: " + e.getMessage(),
                    captureScreenshot("NonSubscribedPathFailed"));
            throw e;
        }
    }

    private void freeActions() throws InterruptedException {
        try {
            freeModule.performFreeActions();
            logStep(Status.INFO, "Free actions performed", null);
        } catch (Exception e) {
            logStep(Status.FAIL, "Free actions failed: " + e.getMessage(),
                    captureScreenshot("NonSubscribedFreeFailed"));
            throw e;
        }
    }

    private void backAction() {
        clickElement(CourseFlowLocators.BACK_ARROW_BUTTON);
        logStep(Status.PASS, "Clicked back button", captureScreenshot("BackButtonClicked"));
    }
}
