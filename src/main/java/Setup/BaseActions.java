package Setup;

import Locators.CommonLocators;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BaseActions extends Base {

    private static final Duration DEFAULT_WAIT = Duration.ofSeconds(20);
    private static final Duration SHORT_WAIT = Duration.ofSeconds(5);
    private static final int MAX_RECOVER_STEPS = 8;

    public WebDriverWait wait;

    public BaseActions(AndroidDriver driver) {
        setDriver(driver);
        this.test = getTest();
        if (driver != null) {
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        }
        this.wait = new WebDriverWait(driver, DEFAULT_WAIT);
    }

    protected String passScreenshot(String name) {
        return Base.isScreenshotOnPass() ? captureScreenshot(name) : null;
    }

    protected void clickElement(By locator) {
        try {
            WebElement clickAction = wait.until(ExpectedConditions.elementToBeClickable(locator));
            clickAction.click();
            logStep(Status.PASS, "Clicked element: " + locator, null);
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click element: " + locator, captureScreenshot("Click_Fail_" + locator));
            throw e;
        }
    }

    protected void clickWithWait(String xpath, String elementName) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(CommonLocators.byXpath(xpath))).click();
            logStep(Status.PASS, "Successfully Clicked The " + elementName, null);
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click " + elementName + ": " + e.getMessage(), captureScreenshot("Click_Fail_" + elementName));
            throw e;
        }
    }

    protected String getText(By locator) {
        try {
            WebElement gettingText = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            String text = gettingText.getText();
            logStep(Status.INFO, "Got text: " + text + " from element: " + locator, null);
            return text;
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to get text from element: " + locator, captureScreenshot("GetText_Fail_" + locator));
            throw e;
        }
    }

    protected String enteringText(By locator) {
        return enteringText(locator, "Thanks for the valuable content");
    }

    protected String enteringText(By locator, String text) {
        try {
            WebElement input = wait.until(ExpectedConditions.elementToBeClickable(locator));
            input.sendKeys(text);
            logStep(Status.PASS, "Entered text in element: " + locator, null);
            return "";
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to enter text in element: " + locator, captureScreenshot("EnterText_Fail_" + locator));
            throw e;
        }
    }

    /**
     * Clicks the element if it becomes clickable within the given timeout.
     */
    protected boolean clickIfPresent(By locator, Duration timeout) {
        return clickFirstAvailable(timeout, locator);
    }

    /**
     * Ensures the app is in the foreground and navigates back until the home menu button is visible.
     */
    protected void recoverToHome() {
        if (driver == null) {
            return;
        }
        try {
            if (!APP_PACKAGE.equals(driver.getCurrentPackage())) {
                driver.activateApp(APP_PACKAGE);
            }
            for (int attempt = 0; attempt < MAX_RECOVER_STEPS; attempt++) {
                if (isElementPresent(CommonLocators.MENU_BUTTON)) {
                    logStep(Status.INFO, "Recovered to home screen", null);
                    return;
                }
                boolean clickedBack = clickFirstAvailable(
                        Duration.ofSeconds(2),
                        CommonLocators.BTN_BACK,
                        CommonLocators.IMG_BACK_PRESS
                );
                if (!clickedBack) {
                    driver.navigate().back();
                }
                if (!APP_PACKAGE.equals(driver.getCurrentPackage())) {
                    driver.activateApp(APP_PACKAGE);
                }
            }
            if (isElementPresent(CommonLocators.MENU_BUTTON)) {
                logStep(Status.INFO, "Recovered to home screen", null);
            } else {
                logStep(Status.WARNING, "Could not verify home menu button after recovery attempts",
                        captureScreenshot("Recover_Home_Incomplete"));
            }
        } catch (Exception e) {
            logStep(Status.WARNING, "Error during recoverToHome: " + e.getMessage(),
                    captureScreenshot("Recover_Home_Error"));
        }
    }

    protected boolean clickFirstAvailable(Duration timeout, By... locators) {
        if (driver == null || locators == null || locators.length == 0) {
            return false;
        }
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, timeout);
            return Boolean.TRUE.equals(shortWait.until(d -> {
                for (By locator : locators) {
                    List<WebElement> matches = d.findElements(locator);
                    for (WebElement element : matches) {
                        if (element.isDisplayed() && element.isEnabled()) {
                            element.click();
                            return true;
                        }
                    }
                }
                return false;
            }));
        } catch (TimeoutException | NoSuchElementException ignored) {
            return false;
        }
    }

    protected boolean isElementPresent(By locator) {
        List<WebElement> elements = driver.findElements(locator);
        return !elements.isEmpty() && elements.get(0).isDisplayed();
    }

    public void scrollList() {
        try {
            scrollToEnd();
            scrollToBeginning();
            logStep(Status.PASS, "Successfully scrolled list", passScreenshot("Scroll_List"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to scroll list: " + e.getMessage(), captureScreenshot("Scroll_Fail"));
        }
    }

    protected void scrollDown() throws InterruptedException {
        try {
            driver.findElement(CommonLocators.SCROLL_FORWARD);
            logStep(Status.PASS, "Successfully scrolled down", null);
        } catch (Exception e) {
            logStep(Status.FAIL, "Error while scrolling down: " + e.getMessage(), captureScreenshot("Scroll_Down_Fail"));
        }
    }

    protected void scrollToEnd() {
        try {
            driver.findElement(CommonLocators.SCROLL_TO_END);
            logStep(Status.PASS, "Successfully scrolled to the bottom", passScreenshot("Scroll_End"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Error while scrolling to bottom: " + e.getMessage(), captureScreenshot("Scroll_End_Fail"));
        }
    }

    protected void scrollToBeginning() {
        try {
            driver.findElement(CommonLocators.SCROLL_TO_BEGINNING);
            logStep(Status.PASS, "Successfully scrolled to the top", passScreenshot("Scroll_Top"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Error while scrolling to top: " + e.getMessage(), captureScreenshot("Scroll_Top_Fail"));
        }
    }

    public void threeDotsActions() throws InterruptedException {
        try {
            logStep(Status.INFO, "Starting three dots actions", null);

            threedots();
            share();

            threedots();
            report();
            reportButton();
            logStep(Status.PASS, "Completed report action", passScreenshot("Report_Complete"));

            threedots();
            removedSaved();
        } catch (Exception e) {
            logStep(Status.FAIL, "Error in three dots actions: " + e.getMessage(), captureScreenshot("ThreeDots_Error"));
            throw e;
        }
    }

    protected void threedotsTabAction() {
        try {
            clickElement(CommonLocators.IV_MORE_TAB);
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click three dots tab", captureScreenshot("ThreeDots_Tab_Fail"));
            throw e;
        }
    }

    protected void threedotsAction() {
        try {
            threedotsTabAction();
            removedSaved();
            threedotsTabAction();
            share();
            threedotsTabAction();
            report();
            reportButton();
            logStep(Status.PASS, "Completed three dots actions", passScreenshot("ThreeDots_Actions_Complete"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Error in three dots actions", captureScreenshot("ThreeDots_Actions_Fail"));
            throw e;
        }
    }

    public void threedots() throws InterruptedException {
        try {
            boolean clicked = clickFirstAvailable(
                    SHORT_WAIT,
                    CommonLocators.IV_MORE,
                    CommonLocators.MORE_BTN
            );
            if (clicked) {
                logStep(Status.PASS, "Clicked three dots button", passScreenshot("ThreeDots_Click"));
            } else {
                logStep(Status.FAIL, "Neither three dots button could be clicked", captureScreenshot("ThreeDots_Fail"));
            }
        } catch (Exception e) {
            logStep(Status.FAIL, "Error in threedots method: " + e.getMessage(), captureScreenshot("ThreeDots_Error"));
            throw e;
        }
    }

    public void removedSaved() {
        try {
            clickElement(CommonLocators.CONTENT_FIRST);
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click save/remove button", captureScreenshot("Remove_Saved_Fail"));
            throw e;
        }
    }

    public void share() {
        try {
            clickElement(CommonLocators.SHARE_TEXT);
            commonCancel();
        } catch (Exception e) {
            logStep(Status.FAIL, "Error in share action", captureScreenshot("Share_Error"));
            throw e;
        }
    }

    public void report() {
        try {
            clickElement(CommonLocators.REPORT_TEXT);
            clickElement(CommonLocators.REPORT_CHECKBOX_SECOND);
            enteringText(CommonLocators.EDIT_TEXT);
            logStep(Status.PASS, "Successfully completed report action", passScreenshot("Report_Action"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Error in report action", captureScreenshot("Report_Error"));
            throw e;
        }
    }

    public void commonCancel() {
        try {
            if (!clickFirstAvailable(SHORT_WAIT, CommonLocators.CANCEL_TEXT, CommonLocators.CLOSE_DESC)) {
                driver.navigate().back();
                logStep(Status.PASS, "Dismissed sheet/dialog via system back", passScreenshot("Cancel_Back"));
            }
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to dismiss/cancel dialog", captureScreenshot("Cancel_Fail"));
            throw e;
        }
    }

    public void cancel() {
        try {
            clickElement(CommonLocators.TV_CANCEL);
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click cancel button", captureScreenshot("Cancel_Fail"));
            throw e;
        }
    }

    public void reportButton() {
        try {
            clickElement(CommonLocators.TV_REPORT);
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click report button", captureScreenshot("Report_Fail"));
            throw e;
        }
    }

    public void reportAction() {
        try {
            report();
            reportButton();
            logStep(Status.PASS, "Completed report action", passScreenshot("Report_Complete"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Error in report action", captureScreenshot("Report_Error"));
            throw e;
        }
    }

    public void footerCommonActions() {
        // Implement if needed with logging
    }

    protected void navigateBack() {
        boolean clicked = clickFirstAvailable(
                SHORT_WAIT,
                CommonLocators.BTN_BACK,
                CommonLocators.IMG_BACK_PRESS
        );
        if (clicked) {
            logStep(Status.PASS, "Clicked back button", null);
        } else {
            logStep(Status.FAIL, "Neither back button could be clicked", captureScreenshot("Back_Fail"));
        }
    }

    public void clickMenu() throws InterruptedException {
        try {
            clickElement(CommonLocators.MENU_BUTTON_IMAGE);
        } catch (Exception e) {
            logStep(Status.FAIL, "Error clicking menu button", captureScreenshot("Menu_Error"));
            throw e;
        }
    }
}
