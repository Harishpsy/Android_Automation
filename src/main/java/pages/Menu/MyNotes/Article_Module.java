package pages.Menu.MyNotes;

import Locators.MenuLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.HashMap;
import java.util.Map;

/**
 * Handles article interactions within the My Notes section.
 */
public class Article_Module extends BaseActions {

    private final Map<String, String> articleNames = new HashMap<>();

    /**
     * Initializes the Article_Module with the given AndroidDriver.
     *
     * @param driver the active AndroidDriver instance
     */
    public Article_Module(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Executes the full article verification and interaction flow in My Notes.
     */
    public void performArticleActions() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(MenuLocators.NOTES_ARTICLE_CARD));
            logStep(Status.PASS, "Article was found in the My Notes List Page", captureScreenshot("Article Found"));

            clickCourseTitle();
            storeArticleNameBeforeClick();
            clickArticle();
            storeArticleNameAfterClick();
            verifyArticleNames();
            scrollArticleList();
            threeDotsActions();
            footerCommonActions();
        } catch (NoSuchElementException e) {
            logStep(Status.FAIL, "Article was not found in the My Notes List Page: " + e.getMessage(),
                    captureScreenshot("Article Not Found"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Error performing article actions: " + e.getMessage(),
                    captureScreenshot("Article Action Error"));
            throw new RuntimeException(e);
        }
    }

    private void clickCourseTitle() {
        try {
            clickElement(MenuLocators.NOTES_ARTICLE_COURSE_TITLE);
            logStep(Status.PASS, "Successfully clicked the course title", captureScreenshot("Clicked Course Title"));
            navigateBack();
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click course title: " + e.getMessage(),
                    captureScreenshot("Failed Click Course Title"));
            throw e;
        }
    }

    private void clickArticle() {
        try {
            clickElement(MenuLocators.NOTES_ARTICLE_ITEM);
            logStep(Status.PASS, "Successfully clicked the article", captureScreenshot("Clicked Article"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click article: " + e.getMessage(),
                    captureScreenshot("Failed Click Article"));
            throw e;
        }
    }

    private void storeArticleNameBeforeClick() {
        try {
            String articleTitle = getText(MenuLocators.NOTES_ARTICLE_TITLE_BEFORE);
            articleNames.put("beforeClick", articleTitle);
            logStep(Status.INFO, "Article name before click: " + articleTitle, captureScreenshot("Article Before Click"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to store article name before click: " + e.getMessage(),
                    captureScreenshot("Failed Store Before"));
            throw e;
        }
    }

    private void storeArticleNameAfterClick() {
        try {
            String articleTitle = getText(MenuLocators.NOTES_ARTICLE_TITLE_AFTER);
            articleNames.put("afterClick", articleTitle);
            logStep(Status.INFO, "Article name after click: " + articleTitle, captureScreenshot("Article After Click"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to store article name after click: " + e.getMessage(),
                    captureScreenshot("Failed Store After"));
            throw e;
        }
    }

    /**
     * Scrolls through the article list and logs the result.
     */
    public void scrollArticleList() {
        try {
            scrollList();
            logStep(Status.PASS, "Scrolled through the article list", captureScreenshot("Scrolled Article List"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to scroll article list: " + e.getMessage(),
                    captureScreenshot("Failed Scroll Articles"));
            throw e;
        }
    }

    private void verifyArticleNames() {
        try {
            String beforeClick = articleNames.get("beforeClick");
            String afterClick = articleNames.get("afterClick");

            if (beforeClick != null && beforeClick.equals(afterClick)) {
                logStep(Status.PASS, "Verification passed - Article names match",
                        captureScreenshot("Article Names Match"));
            } else {
                logStep(Status.FAIL, "Verification failed - Article names differ. Before: ["
                        + beforeClick + "], After: [" + afterClick + "]",
                        captureScreenshot("Article Names Differ"));
            }
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to verify article names: " + e.getMessage(),
                    captureScreenshot("Failed Verification"));
            throw e;
        }
    }
}
