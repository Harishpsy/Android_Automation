package pages.Homepage.Article;

import Locators.HomepageLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Handles article discovery and interaction flows from the Homepage.
 */
public class articles extends BaseActions {

    private static final int MAX_SCROLL_ATTEMPTS = 12;

    /**
     * Initializes the Homepage articles handler with the given AndroidDriver.
     *
     * @param driver the active AndroidDriver instance
     */
    public articles(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Scrolls to the Homepage Article section, opens an article, performs actions, and returns to the top.
     *
     * @throws InterruptedException if interrupted while scrolling or performing actions
     */
    public void performingArticlesActions() throws InterruptedException {
        try {
            clickingArticle();
            scrollList();
            footerCommonActions();
            threeDotsActions();
            navigateBack();
            scrollToBeginning();

            logStep(Status.PASS, "All article actions completed successfully",
                    captureScreenshot("ArticleActionsCompleted"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to perform article actions: " + e.getMessage(),
                    captureScreenshot("ArticleActionsFailed"));
            throw e;
        }
    }

    /**
     * Lightweight smoke check: opens a Homepage article, verifies content loads, and navigates back.
     */
    public void smokeOpenAndVerifyArticle() throws InterruptedException {
        clickingArticle();
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(HomepageLocators.ARTICLE_DETAIL_TITLE),
                ExpectedConditions.visibilityOfElementLocated(HomepageLocators.ARTICLE_DETAIL_WEBVIEW)
        ));
        logStep(Status.PASS, "Smoke: article detail page opened and content loaded", null);
        navigateBack();
        recoverToHome();
    }

    private void clickingArticle() throws InterruptedException {
        int attempts = 0;

        while (attempts < MAX_SCROLL_ATTEMPTS) {
            try {
                WebElement element = driver.findElement(HomepageLocators.HOMEPAGE_ARTICLE_ITEM);
                element.click();
                logStep(Status.PASS, "Article clicked successfully", captureScreenshot("ArticleClicked"));
                return;
            } catch (NoSuchElementException e) {
                logStep(Status.INFO, "Article not found, scrolling... Attempt: " + (attempts + 1), null);
                scrollDown();
                attempts++;
            }
        }

        logStep(Status.FAIL, "Article not found after " + MAX_SCROLL_ATTEMPTS + " scroll attempts",
                captureScreenshot("ArticleNotFound"));
    }
}
