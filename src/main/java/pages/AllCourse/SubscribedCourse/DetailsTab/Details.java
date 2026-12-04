package pages.AllCourse.SubscribedCourse.DetailsTab;

import pages.AllCourse.SubscribedCourse.EbooksTab.Ebook;
import Locators.AllCourseLocators;
import pages.Menu.MyNotes.Video_Module;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;

import java.time.Duration;

/**
 * Automates the Details tab: FAQ expansion and email/message/phone support actions.
 */
public class Details extends BaseActions {

    private static final Duration SHORT_TIMEOUT = Duration.ofSeconds(3);

    private final Video_Module video;
    private final Ebook ebook;

    public Details(AndroidDriver driver) {
        super(driver);
        this.video = new Video_Module(driver);
        this.ebook = new Ebook(driver);
    }

    /**
     * Opens the Details tab, toggles FAQs, and tests email, message, and phone actions.
     */
    public void performDetailsActions() throws InterruptedException {
        try {
            scrollRight();
            clickingDetailsTab();
            scrollToEnd();
            faqPlusIcon();
            faqPlusIcon();
            scrollToBeginning();
            email();
            message();
            video.navigateBackToApp();
            phone();
            video.navigateBackToApp();
            navigateBack();
        } catch (NoSuchElementException e) {
            logStep(Status.FAIL, "Error during the detailsActions: " + e.getMessage(),
                    captureScreenshot("Details Error"));
        }
    }

    protected void scrollRight() {
        if (!clickIfPresent(AllCourseLocators.DETAILS_TAB, SHORT_TIMEOUT)) {
            ebook.scrollHorizontalRight(1);
            logStep(Status.PASS, "Successfully Scrolled Right", captureScreenshot("Scrolled Right"));
        }
    }

    protected void clickingDetailsTab() {
        clickElement(AllCourseLocators.DETAILS_TAB);
        logStep(Status.PASS, "Successfully Clicked Details Tab", captureScreenshot("Details Tab Clicked"));
    }

    /**
     * Clicks the email support icon if present and runs the email dialog actions.
     */
    public void email() {
        if (clickIfPresent(AllCourseLocators.DETAILS_EMAIL_BUTTON, SHORT_TIMEOUT)) {
            logStep(Status.PASS, "Successfully Clicked Email Button", captureScreenshot("Email Clicked"));
            emailActions();
        } else {
            logStep(Status.INFO, "Email Was Not Present In The Detail Tab", captureScreenshot("Email Not Present"));
        }
    }

    protected void emailActions() {
        clickTextField();
        enterText();
        clickCancel();
    }

    protected void clickTextField() {
        clickElement(AllCourseLocators.DETAILS_QUESTION_FIELD);
        logStep(Status.PASS, "Successfully clicked the text field", captureScreenshot("Text Field Clicked"));
    }

    protected void enterText() {
        enteringText(AllCourseLocators.DETAILS_QUESTION_FIELD);
        logStep(Status.PASS, "Successfully Entered the text", captureScreenshot("Text Entered"));
    }

    protected void clickSend() {
        clickElement(AllCourseLocators.DETAILS_SEND_BUTTON);
        logStep(Status.PASS, "Successfully clicked the Send button", captureScreenshot("Send Clicked"));
    }

    protected void clickCancel() {
        clickElement(AllCourseLocators.DETAILS_CANCEL_BUTTON);
        logStep(Status.PASS, "Successfully clicked the Cancel button", captureScreenshot("Cancel Clicked"));
    }

    /**
     * Clicks the message support icon if present.
     */
    public void message() {
        if (clickIfPresent(AllCourseLocators.DETAILS_MESSAGE_BUTTON, SHORT_TIMEOUT)) {
            logStep(Status.PASS, "Successfully clicked the Message button", captureScreenshot("Message Clicked"));
        } else {
            logStep(Status.INFO, "Message Was Not Present In The Detail Tab", captureScreenshot("Message Not Present"));
        }
    }

    /**
     * Clicks the phone support icon if present.
     */
    public void phone() {
        if (clickIfPresent(AllCourseLocators.DETAILS_PHONE_BUTTON, SHORT_TIMEOUT)) {
            logStep(Status.PASS, "Successfully clicked the Phone button", captureScreenshot("Phone Clicked"));
        } else {
            logStep(Status.INFO, "Phone Was Not Present In The Detail Tab", captureScreenshot("Phone Not Present"));
        }
    }

    /**
     * Expands or collapses the first FAQ item.
     */
    public void faqPlusIcon() {
        clickElement(AllCourseLocators.DETAILS_FAQ_PLUS_ICON);
        logStep(Status.PASS, "Successfully clicked FAQ Plus Icon", captureScreenshot("FAQ Plus Clicked"));
    }
}
