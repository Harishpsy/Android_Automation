package pages.AllCourse.SubscribedCourse.ArticleTab;

import Locators.AllCourseLocators;
import Locators.CommonLocators;
import pages.Menu.MyNotes.Article_Module;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Automates the Articles tab inside a subscribed course: title verification, scrolling, and duplicate checks.
 */
public class Article extends BaseActions {

    private static final int MAX_SCROLLS = 5;

    private final Article_Module article;
    private final Map<String, String> articleNames = new HashMap<>();

    public Article(AndroidDriver driver) {
        super(driver);
        this.article = new Article_Module(driver);
    }

    /**
     * Opens the Articles tab, verifies an article's title, performs three-dot actions, and checks for duplicates.
     */
    public void performArticleActions() throws InterruptedException {
        clickArticle();
        storeArticleNameBeforeClick();
        clickingArticle();
        storeArticleNameAfterClick();
        verifyArticleNames();
        scrollArticleList();
        threeDotsActions();
        navigateBack();
        getCourseNames();
        verifyDuplicateCourseNames();
        scrollToBeginning();
    }

    protected void clickArticle() {
        clickElement(AllCourseLocators.ARTICLES_TAB);
        logStep(Status.PASS, "Successfully Clicked The Article Tab",
                captureScreenshot("Successfully Clicked The Article Tab"));
    }

    protected void thredotsActions() throws InterruptedException {
        threedots();
        share();
        threedots();
        reportAction();
    }

    protected void clickingArticle() {
        clickElement(AllCourseLocators.FIRST_COURSE_ARTICLE);
        logStep(Status.PASS, "Successfully Clicked The Article",
                captureScreenshot("Successfully Clicked The Article"));
    }

    protected void storeArticleNameBeforeClick() {
        String articleTitleBeforeClick = getText(AllCourseLocators.FIRST_COURSE_ARTICLE);
        articleNames.put("beforeClick", articleTitleBeforeClick);
        logStep(Status.INFO, "Article name before click: " + articleTitleBeforeClick, null);
    }

    protected void storeArticleNameAfterClick() {
        String articleTitleAfterClick = getText(AllCourseLocators.ARTICLE_DETAIL_TITLE);
        articleNames.put("afterClick", articleTitleAfterClick);
        logStep(Status.INFO, "Article name after click: " + articleTitleAfterClick, null);
    }

    /**
     * Scrolls through the opened article content.
     */
    public void scrollArticleList() throws InterruptedException {
        scrollList();
        logStep(Status.PASS, "Successfully Scrolled Article List",
                captureScreenshot("Successfully Scrolled Article List"));
    }

    protected void verifyArticleNames() {
        String beforeClick = articleNames.get("beforeClick");
        String afterClick = articleNames.get("afterClick");

        if (beforeClick != null && beforeClick.equals(afterClick)) {
            logStep(Status.PASS, "Article names match before and after clicking",
                    captureScreenshot("Article names match"));
        } else {
            logStep(Status.FAIL, "Article names do NOT match - Before: [" + beforeClick + "], After: [" + afterClick + "]",
                    captureScreenshot("Article names mismatch"));
        }
    }

    protected int getCourseNames() throws InterruptedException {
        Set<String> seenCourses = new HashSet<>();
        int uniqueCourseCount = 0;
        int scrollCount = 0;

        while (scrollCount < MAX_SCROLLS) {
            List<WebElement> courseElements = driver.findElements(AllCourseLocators.COURSE_ARTICLE_TITLES);
            boolean newDataFound = false;

            for (WebElement courseElement : courseElements) {
                String courseName = courseElement.getText();
                if (seenCourses.add(courseName)) {
                    logStep(Status.INFO, "Article Name: " + courseName, null);
                    newDataFound = true;
                    uniqueCourseCount++;
                }
            }

            if (!newDataFound) {
                break;
            }

            scrollDown();
            scrollCount++;
            logStep(Status.PASS, "Scrolled Article List - Count: " + scrollCount,
                    captureScreenshot("Scroll " + scrollCount));
        }

        logStep(Status.INFO, "Total unique Article Names: " + uniqueCourseCount,
                captureScreenshot("Unique Articles Count"));
        return uniqueCourseCount;
    }

    protected void verifyDuplicateCourseNames() {
        try {
            List<WebElement> allCourseElements = driver.findElements(AllCourseLocators.COURSE_ARTICLE_TITLES);

            if (allCourseElements.isEmpty()) {
                logStep(Status.WARNING, "No course elements found on the list page",
                        captureScreenshot("No Articles Found"));
                return;
            }

            Set<String> uniqueNames = new HashSet<>();
            boolean duplicateFound = false;

            for (WebElement element : allCourseElements) {
                String courseName = element.getText();
                if (!uniqueNames.add(courseName)) {
                    logStep(Status.WARNING, "Duplicate Found In The Article List Page: " + courseName,
                            captureScreenshot("Duplicate Article"));
                    duplicateFound = true;
                }
            }

            if (!duplicateFound) {
                logStep(Status.PASS, "No duplicates found in the Article list page",
                        captureScreenshot("No Duplicates"));
            }
        } catch (NoSuchElementException e) {
            logStep(Status.FAIL, "The Article elements were not found: " + e.getMessage(),
                    captureScreenshot("Element Not Found"));
        }
    }

    @Override
    public void scrollDown() throws InterruptedException {
        driver.findElement(CommonLocators.SCROLL_FORWARD);
    }
}
