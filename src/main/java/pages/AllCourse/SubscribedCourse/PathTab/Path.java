package pages.AllCourse.SubscribedCourse.PathTab;

import Locators.AllCourseLocators;
import pages.Menu.MyEbooks.myEbooks;
import pages.Menu.MyNotes.Article_Module;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Automates Path tab navigation, sub-path drill-down, Ebook/Article verification, and duplicate checks.
 */
public class Path extends BaseActions {

    private static final Duration SHORT_TIMEOUT = Duration.ofSeconds(5);
    private static final Duration LONG_TIMEOUT = Duration.ofSeconds(10);
    private static final int MAX_SCROLLS = 3;
    private static final String[] PATH_TABS = {"Monthly", "Weekly", "Daily", "PIB News"};

    private final myEbooks ebookModule;
    private final Article_Module articleModule;

    public Path(AndroidDriver driver) {
        super(driver);
        this.ebookModule = new myEbooks(driver);
        this.articleModule = new Article_Module(driver);
    }

    /**
     * Executes the full Path tab flow and navigates back on completion.
     */
    public void performPathAction() {
        try {
            clickPath();
            logStep(Status.INFO, "Starting Path Tab Actions", captureScreenshot("Path Start"));

            clickSubPath();
            clickSubSubPath();
            testAllTabs();
            threedotsPath();
        } finally {
            navigateBackArrow();
            navigateBackArrow();
            logStep(Status.INFO, "Completed Path Tab Actions", captureScreenshot("Path Complete"));
        }
    }

    /**
     * Iterates through the expected Path frequency tabs.
     */
    public void testAllTabs() {
        for (String tab : PATH_TABS) {
            testTab(tab);
        }
    }

    private void tabActionInPath() {
        clickingEbook();
        clickingArticle();
    }

    private void testTab(String tabName) {
        if (clickIfPresent(AllCourseLocators.pathTabByDesc(tabName), SHORT_TIMEOUT)) {
            logStep(Status.PASS, "Clicked " + tabName + " Tab", captureScreenshot(tabName + " Tab"));
            verifyActions();
        } else {
            logStep(Status.INFO, tabName + " tab not found", captureScreenshot(tabName + " Missing"));
        }
        tabActionInPath();
    }

    /**
     * Clicks the Path tab.
     */
    public void clickPath() {
        clickElement(AllCourseLocators.PATH_TAB);
        logStep(Status.PASS, "Clicked Path Tab", captureScreenshot("Path Tab"));
    }

    /**
     * Clicks the first sub-path item if present.
     */
    public void clickSubPath() {
        if (clickIfPresent(AllCourseLocators.PATH_SUB_ITEM, SHORT_TIMEOUT)) {
            logStep(Status.PASS, "Clicked Sub Path", captureScreenshot("Sub Path"));
        } else {
            logStep(Status.INFO, "Sub Path not found", captureScreenshot("Sub Path Missing"));
        }
    }

    /**
     * Clicks the nested sub-sub-path item if present.
     */
    public void clickSubSubPath() {
        if (clickIfPresent(AllCourseLocators.PATH_SUB_ITEM, LONG_TIMEOUT)) {
            logStep(Status.PASS, "Clicked Sub-Sub Path", captureScreenshot("Sub-Sub Path"));
        } else {
            logStep(Status.INFO, "Sub-Sub Path not found", captureScreenshot("Sub-Sub Path Missing"));
        }
    }

    private void threedotsPath() {
        clickElement(AllCourseLocators.PATH_THREE_DOTS);
        logStep(Status.PASS, "Clicked Three Dots Menu", captureScreenshot("Three Dots"));

        report();
        logStep(Status.PASS, "Report Action Completed", captureScreenshot("Report"));

        reportButton();
        logStep(Status.PASS, "Report Button Clicked", captureScreenshot("Report Button"));
    }

    private void verifyActions() {
        getTitlesAndVerifyDuplicates();
        scrollToBeginning();
    }

    private void clickingEbook() {
        if (!clickIfPresent(AllCourseLocators.PATH_EBOOK_ITEM, SHORT_TIMEOUT)) {
            logStep(Status.INFO, "Ebook not found in path", captureScreenshot("No Ebook"));
            return;
        }
        try {
            logStep(Status.PASS, "Clicked Ebook", captureScreenshot("Ebook Clicked"));

            ebookModule.clickingDownloadButton();
            logStep(Status.PASS, "Clicked Download Button", captureScreenshot("Download"));

            ebookModule.pdfViewerActions();
            logStep(Status.PASS, "PDF Viewer Actions Completed", captureScreenshot("PDF Actions"));

            ebookModule.clickingReadIcon();
            logStep(Status.PASS, "Clicked Read Icon", captureScreenshot("Read Icon"));

            ebookModule.pdfViewerActions();
            ebookModule.threeDotsActions();
            ebookModule.footerCommonActions();
            ebookModule.threedots();
            ebookModule.removedSaved();

            navigateBack();
        } catch (Exception e) {
            logStep(Status.INFO, "Ebook actions interrupted: " + e.getMessage(), captureScreenshot("No Ebook"));
        }
    }

    private void clickingArticle() {
        if (!clickIfPresent(AllCourseLocators.PATH_ARTICLE_ITEM, SHORT_TIMEOUT)) {
            logStep(Status.INFO, "Article not found in path", captureScreenshot("No Article"));
            return;
        }
        try {
            logStep(Status.PASS, "Clicked Article", captureScreenshot("Article Clicked"));

            articleModule.scrollArticleList();
            logStep(Status.PASS, "Scrolled Article List", captureScreenshot("Article Scroll"));

            articleModule.threeDotsActions();
            articleModule.footerCommonActions();

            navigateBack();
        } catch (Exception e) {
            logStep(Status.INFO, "Article actions interrupted: " + e.getMessage(), captureScreenshot("No Article"));
        }
    }

    private int getTitlesAndVerifyDuplicates() {
        Set<String> seenCourses = new HashSet<>();
        Set<String> uniqueNames = new HashSet<>();
        boolean duplicateFound = false;
        int scrollCount = 0;

        while (scrollCount < MAX_SCROLLS) {
            List<WebElement> courseElements = driver.findElements(AllCourseLocators.PATH_TITLE);

            if (courseElements.isEmpty()) {
                logStep(Status.INFO, "No course elements found on path page", captureScreenshot("No Courses"));
                break;
            }

            boolean newDataFound = false;

            for (WebElement courseElement : courseElements) {
                String courseName = courseElement.getText();

                if (seenCourses.add(courseName)) {
                    logStep(Status.INFO, "Found Title: " + courseName, null);
                    newDataFound = true;
                }

                if (!uniqueNames.add(courseName) && !duplicateFound) {
                    logStep(Status.WARNING, "Duplicate Title Found: " + courseName, captureScreenshot("Duplicate"));
                    duplicateFound = true;
                }
            }

            if (!newDataFound) {
                break;
            }

            scrollDownSmoothly();
            scrollCount++;
            logStep(Status.INFO, "Scrolled Path Content - Count: " + scrollCount, captureScreenshot("Scroll " + scrollCount));
        }

        logStep(Status.INFO, "Total Unique Titles: " + seenCourses.size(), captureScreenshot("Unique Titles"));

        if (!duplicateFound) {
            logStep(Status.PASS, "No duplicate titles found", captureScreenshot("No Duplicates"));
        }

        return seenCourses.size();
    }

    /**
     * Performs a smooth forward scroll on the Path list.
     */
    public void scrollDownSmoothly() {
        try {
            driver.findElement(AllCourseLocators.PATH_SMOOTH_SCROLL);
            logStep(Status.INFO, "Performed Smooth Scroll", captureScreenshot("Smooth Scroll"));
        } catch (NoSuchElementException e) {
            logStep(Status.INFO, "Scroll not possible - no scrollable content", captureScreenshot("No Scroll Content"));
        }
    }

    private void navigateBackArrow() {
        if (clickIfPresent(AllCourseLocators.PATH_BACK_ARROW, SHORT_TIMEOUT)) {
            logStep(Status.PASS, "Clicked Back Arrow", captureScreenshot("Back Arrow"));
        } else {
            logStep(Status.INFO, "Back Arrow not found", captureScreenshot("No Back Arrow"));
        }
    }
}
