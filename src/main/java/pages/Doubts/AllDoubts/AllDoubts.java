package pages.Doubts.AllDoubts;

import pages.Doubts.CreatingDoubt.CreatingDoubt;
import pages.Doubts.Doubt.Doubt;
import Locators.DoubtsLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

/**
 * Page object for interactions on the All Doubts feed.
 */
public class AllDoubts extends BaseActions {

    private final CreatingDoubt creatingDoubtModule;

    public AllDoubts(AndroidDriver driver) {
        super(driver);
        creatingDoubtModule = new CreatingDoubt(driver);
    }

    public void performAllDoubtsActions() throws InterruptedException {
        try {
            new Doubt(driver).ensureOnDoubtsTab();
            doubtfooterActions();
            clickingAnswer();
            String enteredText = enteringText();
            cameraActions();
            clickingSendButton();
            verifyAnswerText(enteredText);
            clickLike();
            clickReplyButton();
            handleReplyActions();
            navigateBack();
            scrollList();

            logStep(Status.PASS, "All doubts actions completed successfully",
                    captureScreenshot("AllDoubtsFlowCompleted"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Doubts flow failed: " + e.getMessage(),
                    captureScreenshot("AllDoubtsFlowFailed"));
            throw e;
        }
    }

    public void clickingAnswer() {
        clickElement(DoubtsLocators.FIRST_ANSWER_INPUT);
        logStep(Status.PASS, "Answer field clicked", captureScreenshot("AnswerFieldClicked"));
    }

    private String enteringText() {
        WebElement textField = wait.until(ExpectedConditions.visibilityOfElementLocated(DoubtsLocators.ANSWER_INPUT));
        textField.sendKeys("Thank you for the valuable content");
        tryHideKeyboard();

        String enteredText = textField.getText();
        logStep(Status.INFO, "Entered Text: " + enteredText, captureScreenshot("TextEntered"));
        return enteredText;
    }

    private void enteringTextInReply() {
        WebElement textField = wait.until(ExpectedConditions.elementToBeClickable(DoubtsLocators.REPLY_COMMENT_INPUT));
        textField.sendKeys("Thank you for the content");
        tryHideKeyboard();

        logStep(Status.INFO, "Entered Reply Text: " + textField.getText(), captureScreenshot("ReplyTextEntered"));
    }

    private void cameraActions() {
        try {
            logStep(Status.INFO, "Starting camera actions", null);
            performCameraOperations();
            logStep(Status.PASS, "Camera actions completed successfully",
                    captureScreenshot("CameraActionsCompleted"));
        } catch (NoSuchElementException e) {
            logStep(Status.FAIL, "Camera Action Error: " + e.getMessage(),
                    captureScreenshot("CameraActionsFailed"));
            throw e;
        }
    }

    private void performCameraOperations() {
        clickingCameraButton();
        creatingDoubtModule.selectImageFromGallery();
        creatingDoubtModule.clickDeleteImage();
        creatingDoubtModule.clickCancel();
        creatingDoubtModule.clickDeleteImage();
        creatingDoubtModule.clickConfirm();
        clickingCameraButton();
        creatingDoubtModule.selectImageFromGallery();
    }

    private void clickingCameraButton() {
        clickElement(DoubtsLocators.CAMERA_BUTTON);
        logStep(Status.INFO, "Camera button clicked", null);
    }

    private void clickingSendButton() {
        clickElement(DoubtsLocators.SEND_ANSWER_BUTTON);
        logStep(Status.PASS, "Send button clicked", captureScreenshot("SendButtonClicked"));
    }

    private void clickingSendButtonInReply() {
        clickElement(DoubtsLocators.SEND_REPLY_BUTTON);
        logStep(Status.PASS, "Reply send button clicked", captureScreenshot("ReplySent"));
    }

    private void verifyAnswerText(String expectedText) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(DoubtsLocators.POST_DESCRIPTION));
        List<WebElement> answerElements = driver.findElements(DoubtsLocators.POST_DESCRIPTION);

        boolean found = false;
        for (WebElement element : answerElements) {
            String actualText = element.getText();
            if (expectedText.equals(actualText)) {
                found = true;
                logStep(Status.PASS, "Text verification successful: " + expectedText,
                        captureScreenshot("TextVerified"));
                break;
            }
        }

        if (!found) {
            logStep(Status.FAIL, "Expected text not found in any answer: " + expectedText,
                    captureScreenshot("TextVerificationFailed"));
            throw new AssertionError("Expected text not found in any answer: " + expectedText);
        }
    }

    private void clickLike() {
        if (!clickIfPresent(DoubtsLocators.FIRST_LIKE_BUTTON, Duration.ofSeconds(3))) {
            driver.findElement(DoubtsLocators.LIKE_SCROLL_TARGET).click();
        }
        logStep(Status.PASS, "Like button clicked", captureScreenshot("LikeClicked"));
    }

    private void clickReplyButton() {
        if (!clickIfPresent(DoubtsLocators.FIRST_REPLY_BUTTON, Duration.ofSeconds(3))) {
            driver.findElement(DoubtsLocators.REPLY_SCROLL_TARGET).click();
        }
        logStep(Status.PASS, "Reply button clicked", captureScreenshot("ReplyClicked"));
    }

    private void clickingReplyAnswerButton() {
        clickElement(DoubtsLocators.REPLY_COMMENT_INPUT);
        logStep(Status.INFO, "Reply answer field clicked", null);
    }

    private void handleReplyActions() {
        clickingReplyAnswerButton();
        enteringTextInReply();
        clickingSendButtonInReply();
        wait.until(ExpectedConditions.presenceOfElementLocated(DoubtsLocators.SEND_REPLY_BUTTON));
        navigateBack();
    }

    private void tryHideKeyboard() {
        try {
            driver.hideKeyboard();
        } catch (Exception ignored) {
            // Keyboard may already be hidden
        }
    }

    public void doubtfooterActions() {
        clickFollow();
        clickShare();
        threeDotActions();
    }

    private void clickShare() {
        clickElement(DoubtsLocators.SHARE_BUTTON);
        logStep(Status.PASS, "Share button clicked", captureScreenshot("ShareClicked"));
        commonCancel();
    }

    private void clickFollow() {
        clickElement(DoubtsLocators.FIRST_FOLLOW_BUTTON);
        logStep(Status.PASS, "Follow button clicked", captureScreenshot("FollowClicked"));
    }

    private void threeDotActions() {
        doubtThreeDots();
        report();
        reportButton();
        doubtThreeDots();
        share();
    }

    private void doubtThreeDots() {
        clickElement(DoubtsLocators.FIRST_MORE_BUTTON);
        logStep(Status.INFO, "Three dots menu clicked", null);
    }
}
