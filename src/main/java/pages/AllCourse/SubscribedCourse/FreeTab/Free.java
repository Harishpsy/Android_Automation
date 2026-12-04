package pages.AllCourse.SubscribedCourse.FreeTab;

import pages.AllCourse.SubscribedCourse.EbooksTab.Ebook;
import Locators.AllCourseLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;

import java.time.Duration;

/**
 * Automates the Free tab inside a course, including free articles, ebooks, and three-dot actions.
 */
public class Free extends BaseActions {

    private static final Duration SHORT_TIMEOUT = Duration.ofSeconds(3);

    private final Ebook ebook;

    public Free(AndroidDriver driver) {
        super(driver);
        this.ebook = new Ebook(driver);
    }

    /**
     * Navigates to the Free tab and exercises free content actions.
     */
    public void performFreeActions() throws InterruptedException {
        scrollRight();
        clickingFreeTab();
        freeContentActions();
    }

    protected void freeContentActions() throws InterruptedException {
        clickArticle();
        clickEbook();
        threedotClick();
        removedSaved();
        threedotClick();
        share();
        threedotClick();
        report();
        reportButton();
    }

    protected void clickingFreeTab() {
        clickElement(AllCourseLocators.FREE_TAB);
        logStep(Status.PASS, "Successfully Clicked Free Tab", captureScreenshot("Free Tab Clicked"));
    }

    protected void scrollRight() {
        if (clickIfPresent(AllCourseLocators.FREE_TAB, SHORT_TIMEOUT)) {
            logStep(Status.PASS, "Free Tab Found and Clicked", captureScreenshot("Free Tab Clicked"));
        } else {
            ebook.scrollHorizontalRight(1);
            logStep(Status.INFO, "Scrolled Right to Find Free Tab", captureScreenshot("Scrolled Right"));
        }
    }

    protected void clickArticle() {
        if (!clickIfPresent(AllCourseLocators.FREE_ARTICLE, SHORT_TIMEOUT)) {
            logStep(Status.INFO, "No Article in Free Content", captureScreenshot("No Article"));
            return;
        }
        try {
            logStep(Status.PASS, "Clicked Free Article", captureScreenshot("Article Clicked"));
            scrollList();
            logStep(Status.PASS, "Scrolled Article Content", captureScreenshot("Article Scrolled"));
            threeDotsActions();
            navigateBack();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logStep(Status.INFO, "Article actions interrupted", captureScreenshot("No Article"));
        }
    }

    protected void clickEbook() {
        if (!clickIfPresent(AllCourseLocators.FREE_EBOOK, SHORT_TIMEOUT)) {
            logStep(Status.INFO, "No Ebook in Free Content", captureScreenshot("No Ebook"));
            return;
        }
        try {
            logStep(Status.PASS, "Clicked Free Ebook", captureScreenshot("Ebook Clicked"));
            ebook.ebookAction();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logStep(Status.INFO, "Ebook actions interrupted", captureScreenshot("No Ebook"));
        }
    }

    protected void threedotClick() {
        clickElement(AllCourseLocators.FREE_THREE_DOTS);
        logStep(Status.PASS, "Clicked Three Dots Menu", captureScreenshot("Three Dots Clicked"));
    }
}
