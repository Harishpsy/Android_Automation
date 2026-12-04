package Setup;

import com.aventstack.extentreports.Status;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static io.appium.java_client.AppiumBy.id;
import static org.openqa.selenium.By.className;
import static org.openqa.selenium.By.xpath;

public class BaseActions extends Base {

    private static final Duration DEFAULT_WAIT = Duration.ofSeconds(20);
    private static final Duration SHORT_WAIT = Duration.ofSeconds(5);

    public WebDriverWait wait;

    public BaseActions(AndroidDriver driver) {
        Base.driver = driver;
        if (driver != null) {
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        }
        this.wait = new WebDriverWait(driver, DEFAULT_WAIT);
    }

    protected void clickElement(By locator) {
        try {
            WebElement clickAction = wait.until(ExpectedConditions.elementToBeClickable(locator));
            clickAction.click();
            logStep(Status.PASS, "Clicked element: " + locator, captureScreenshot("Click_" + locator));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click element: " + locator, captureScreenshot("Click_Fail_" + locator));
            throw e;
        }
    }

    protected void clickWithWait(String xpath, String elementName) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).click();
            logStep(Status.PASS, "Successfully Clicked The " + elementName, captureScreenshot("Clicked_" + elementName));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click " + elementName + ": " + e.getMessage(), captureScreenshot("Click_Fail_" + elementName));
            throw e;
        }
    }

    protected String getText(By locator) {
        try {
            WebElement gettingText = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            String text = gettingText.getText();
            logStep(Status.INFO, "Got text: " + text + " from element: " + locator, captureScreenshot("GetText_" + locator));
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
            logStep(Status.PASS, "Entered text in element: " + locator, captureScreenshot("EnterText_" + locator));
            return "";
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to enter text in element: " + locator, captureScreenshot("EnterText_Fail_" + locator));
            throw e;
        }
    }

    protected boolean clickFirstAvailable(Duration timeout, By... locators) {
        WebDriverWait shortWait = new WebDriverWait(driver, timeout);
        for (By locator : locators) {
            try {
                WebElement element = shortWait.until(ExpectedConditions.elementToBeClickable(locator));
                if (element.isDisplayed()) {
                    element.click();
                    return true;
                }
            } catch (TimeoutException | NoSuchElementException ignored) {
                // Try next fallback locator
            }
        }
        return false;
    }

    protected boolean isElementPresent(By locator) {
        List<WebElement> elements = driver.findElements(locator);
        return !elements.isEmpty() && elements.get(0).isDisplayed();
    }

    public void scrollList() {
        try {
            scrollToEnd();
            scrollToBeginning();
            logStep(Status.PASS, "Successfully scrolled list", captureScreenshot("Scroll_List"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to scroll list: " + e.getMessage(), captureScreenshot("Scroll_Fail"));
        }
    }

    protected void scrollDown() throws InterruptedException {
        try {
            driver.findElement(new AppiumBy.ByAndroidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollForward();"));
            logStep(Status.PASS, "Successfully scrolled down", null);
        } catch (Exception e) {
            logStep(Status.FAIL, "Error while scrolling down: " + e.getMessage(), captureScreenshot("Scroll_Down_Fail"));
        }
    }

    protected void scrollToEnd() {
        try {
            driver.findElement(new AppiumBy.ByAndroidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollToEnd(30)"));
            logStep(Status.PASS, "Successfully scrolled to the bottom", captureScreenshot("Scroll_End"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Error while scrolling to bottom: " + e.getMessage(), captureScreenshot("Scroll_End_Fail"));
        }
    }

    protected void scrollToBeginning() {
        try {
            driver.findElement(new AppiumBy.ByAndroidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollToBeginning(30)"));
            logStep(Status.PASS, "Successfully scrolled to the top", captureScreenshot("Scroll_Top"));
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
            logStep(Status.PASS, "Completed report action", captureScreenshot("Report_Complete"));

            threedots();
            removedSaved();
        } catch (Exception e) {
            logStep(Status.FAIL, "Error in three dots actions: " + e.getMessage(), captureScreenshot("ThreeDots_Error"));
            throw e;
        }
    }

    protected void threedotsTabAction() {
        try {
            clickElement(By.xpath("(//android.widget.ImageView[@resource-id=\"com.affairscloud:id/ivMore\"])[1]"));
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
            logStep(Status.PASS, "Completed three dots actions", captureScreenshot("ThreeDots_Actions_Complete"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Error in three dots actions", captureScreenshot("ThreeDots_Actions_Fail"));
            throw e;
        }
    }

    public void threedots() throws InterruptedException {
        try {
            boolean clicked = clickFirstAvailable(
                    SHORT_WAIT,
                    By.id("com.affairscloud:id/iv_more"),
                    By.id("com.affairscloud:id/more_btn")
            );
            if (clicked) {
                logStep(Status.PASS, "Clicked three dots button", captureScreenshot("ThreeDots_Click"));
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
            clickElement(xpath("(//*[@resource-id=\"com.affairscloud:id/content\"])[1]"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click save/remove button", captureScreenshot("Remove_Saved_Fail"));
            throw e;
        }
    }

    public void share() {
        try {
            clickElement(xpath("//*[@text=\"Share\"]"));
            commonCancel();
        } catch (Exception e) {
            logStep(Status.FAIL, "Error in share action", captureScreenshot("Share_Error"));
            throw e;
        }
    }

    public void report() {
        try {
            clickElement(xpath("//*[@text=\"Report\"]"));
            clickElement(xpath("(//*[@resource-id=\"com.affairscloud:id/cbReport\"])[2]"));
            enteringText(By.className("android.widget.EditText"));
            logStep(Status.PASS, "Successfully completed report action", captureScreenshot("Report_Action"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Error in report action", captureScreenshot("Report_Error"));
            throw e;
        }
    }

    public void commonCancel() {
        try {
            if (!clickFirstAvailable(SHORT_WAIT, xpath("//*[@text=\"Cancel\"]"), xpath("//*[@content-desc=\"Close\"]"))) {
                driver.navigate().back();
                logStep(Status.PASS, "Dismissed sheet/dialog via system back", captureScreenshot("Cancel_Back"));
            }
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to dismiss/cancel dialog", captureScreenshot("Cancel_Fail"));
            throw e;
        }
    }

    public void cancel() {
        try {
            clickElement(id("com.affairscloud:id/tv_cancel"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click cancel button", captureScreenshot("Cancel_Fail"));
            throw e;
        }
    }

    public void reportButton() {
        try {
            clickElement(id("com.affairscloud:id/tv_report"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click report button", captureScreenshot("Report_Fail"));
            throw e;
        }
    }

    public void reportAction() {
        try {
            report();
            reportButton();
            logStep(Status.PASS, "Completed report action", captureScreenshot("Report_Complete"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Error in report action", captureScreenshot("Report_Error"));
            throw e;
        }
    }

    public void footerCommonActions() {
        // Implement if needed with logging
    }

    private void performLikeAction() {
        try {
            clickElement(id("com.affairscloud:id/like_layout"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to perform like action", captureScreenshot("Like_Fail"));
            throw e;
        }
    }

    protected void performCommentAction() {
        try {
            clickElement(id("com.affairscloud:id/comment_layout"));
            enteringText(className("android.widget.EditText"));
            clickElement(id("com.affairscloud:id/iv_send"));
            logStep(Status.PASS, "Successfully performed comment action", captureScreenshot("Comment_Action"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to perform comment action", captureScreenshot("Comment_Fail"));
            throw e;
        }
    }

    protected void performReplyActionIfPresent() {
        By replyLocator = xpath("(//android.widget.TextView[@resource-id=\"com.affairscloud:id/tv_replay\"])[1]");
        try {
            if (clickFirstAvailable(SHORT_WAIT, replyLocator)) {
                enteringText(className("android.widget.EditText"));
                clickElement(id("com.affairscloud:id/iv_send"));
                navigateBack();
                logStep(Status.PASS, "Successfully performed reply action", captureScreenshot("Reply_Action"));
            } else {
                logStep(Status.INFO, "No reply button present", captureScreenshot("No_Reply"));
            }
        } catch (Exception e) {
            logStep(Status.INFO, "No reply button present", captureScreenshot("No_Reply"));
        }
    }

    protected void navigateBack() {
        boolean clicked = clickFirstAvailable(
                SHORT_WAIT,
                By.id("com.affairscloud:id/btn_back"),
                By.xpath("//*[@resource-id=\"com.affairscloud:id/img_back_press\"]")
        );
        if (clicked) {
            logStep(Status.PASS, "Clicked back button", captureScreenshot("Back_Click"));
        } else {
            logStep(Status.FAIL, "Neither back button could be clicked", captureScreenshot("Back_Fail"));
        }
    }

    public void clickMenu() throws InterruptedException {
        try {
            clickElement(By.xpath("//android.widget.ImageButton[@resource-id='com.affairscloud:id/menu_btn']"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Error clicking menu button", captureScreenshot("Menu_Error"));
            throw e;
        }
    }
}
