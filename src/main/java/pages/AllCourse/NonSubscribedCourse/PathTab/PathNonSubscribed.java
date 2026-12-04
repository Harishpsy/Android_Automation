package pages.AllCourse.NonSubscribedCourse.PathTab;

import pages.AllCourse.SubscribedCourse.PathTab.Path;
import Locators.AllCourseLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

import java.time.Duration;

/**
 * Verifies Path tab navigation and Ebook/Article items for a non-subscribed course.
 */
public class PathNonSubscribed extends BaseActions {

    private static final Duration TAB_WAIT = Duration.ofSeconds(3);
    private static final Duration ITEM_WAIT = Duration.ofSeconds(2);
    private static final String[] PATH_TABS = {"Monthly", "Weekly", "Daily", "PIB News"};

    private final Path pathModule;

    public PathNonSubscribed(AndroidDriver driver) {
        super(driver);
        this.pathModule = new Path(driver);
    }

    /**
     * Opens the Path tab, drills into sub-paths, and checks all frequency tabs.
     */
    public void performPathActions() throws InterruptedException {
        try {
            pathModule.clickPath();
            pathModule.clickSubPath();
            pathModule.clickSubSubPath();
            testAllTabs();

            logStep(Status.PASS, "Path actions completed successfully",
                    captureScreenshot("PathActionsComplete"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Path actions failed: " + e.getMessage(),
                    captureScreenshot("PathActionsFailed"));
            throw e;
        }
    }

    /**
     * Iterates through the expected Path frequency tabs and checks Ebook/Article items.
     */
    public void testAllTabs() {
        for (String tabName : PATH_TABS) {
            testTab(tabName);
        }
    }

    private void testTab(String tabName) {
        if (clickIfPresent(AllCourseLocators.pathTabByDesc(tabName), TAB_WAIT)) {
            logStep(Status.PASS, "Clicked " + tabName + " tab",
                    captureScreenshot(tabName + "TabClicked"));
        } else {
            logStep(Status.INFO, tabName + " tab not found", null);
        }
        tabActionInPath();
    }

    private void tabActionInPath() {
        clickPathItemIfPresent(AllCourseLocators.PATH_EBOOK_ITEM, "Ebook", "EbookClicked");
        clickPathItemIfPresent(AllCourseLocators.PATH_ARTICLE_ITEM, "Article", "ArticleClicked");
    }

    private void clickPathItemIfPresent(By locator, String itemName, String screenshotName) {
        if (clickIfPresent(locator, ITEM_WAIT)) {
            logStep(Status.PASS, "Clicked " + itemName.toLowerCase() + " in path",
                    captureScreenshot(screenshotName));
        } else {
            logStep(Status.INFO, itemName + " not found in path", null);
        }
    }
}
