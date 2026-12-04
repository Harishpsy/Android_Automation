package pages.Homepage.Ebooks;

import Locators.HomepageLocators;
import Locators.MenuLocators;
import pages.Menu.MyEbooks.myEbooks;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Handles eBook discovery and interaction flows from the Homepage.
 */
public class ebooks extends BaseActions {

    private static final int MAX_SCROLL_ATTEMPTS = 15;

    private final myEbooks myEbookActions;

    /**
     * Initializes the Homepage ebooks handler with the given AndroidDriver.
     *
     * @param driver the active AndroidDriver instance
     */
    public ebooks(AndroidDriver driver) {
        super(driver);
        this.myEbookActions = new myEbooks(driver);
    }

    /**
     * Scrolls to the Homepage eBook section, opens an eBook, runs eBook actions, and returns to the top.
     *
     * @throws InterruptedException if interrupted while scrolling or performing actions
     */
    public void performingEbooksActions() throws InterruptedException {
        clickingEbook();
        myEbookActions.performEbookActions();
        scrollToBeginning();
    }

    /**
     * Lightweight smoke check: opens a Homepage eBook, clicks Download, and navigates back.
     */
    public void smokeDownloadEbook() throws InterruptedException {
        clickingEbook();
        if (clickIfPresent(MenuLocators.EBOOK_DOWNLOAD_BUTTON, Duration.ofSeconds(10))) {
            logStep(Status.PASS, "Smoke: clicked eBook Download button, waiting for download to complete...", null);
            new WebDriverWait(driver, Duration.ofSeconds(30)).until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(MenuLocators.EBOOK_READ_BUTTON),
                    ExpectedConditions.invisibilityOfElementLocated(MenuLocators.EBOOK_DOWNLOAD_BUTTON)
            ));
            logStep(Status.PASS, "Smoke: eBook download completed", null);
        } else {
            logStep(Status.INFO, "Smoke: eBook Download button not shown (may already be downloaded)", null);
        }
        navigateBack();
        recoverToHome();
    }

    private void clickingEbook() throws InterruptedException {
        int attempts = 0;

        while (attempts < MAX_SCROLL_ATTEMPTS) {
            try {
                WebElement element = driver.findElement(HomepageLocators.HOMEPAGE_EBOOK_ITEM);
                element.click();
                logStep(Status.PASS, "Ebook clicked successfully", captureScreenshot("EbookClicked"));
                return;
            } catch (NoSuchElementException e) {
                logStep(Status.INFO, "Ebook not found, scrolling... Attempt: " + (attempts + 1), null);
                scrollDown();
                attempts++;
            }
        }

        logStep(Status.WARNING, "Ebook not found after " + MAX_SCROLL_ATTEMPTS + " scroll attempts", null);
    }
}

