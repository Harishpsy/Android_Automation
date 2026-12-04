package pages.Doubts.CreatingDoubt;

import Locators.DoubtsLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.Doubts.Doubt.Doubt;

import java.time.Duration;

/**
 * Page object for creating a new doubt, including course selection and Android 16 Photo Picker image upload.
 */
public class CreatingDoubt extends BaseActions {

    public CreatingDoubt(AndroidDriver driver) {
        super(driver);
    }

    public void performCreatingDoubtActions() throws InterruptedException {
        createDoubt();
        clickCloseIcon();
        createDoubt();
        clickSubject();
        navigateBack();
        createDoubt();
        clickExam();
        searchCourse();
        selectCourse();
        clickCancel();
        selectCourse();
        clickConfirm();
        enterQuestionText();
        handleImageUpload();
        clickNextButton();
        wait.until(ExpectedConditions.presenceOfElementLocated(DoubtsLocators.ANY_BACK_BUTTON));
        navigateBack();
        wait.until(ExpectedConditions.presenceOfElementLocated(DoubtsLocators.ANY_BACK_BUTTON));
        navigateBack();
        wait.until(ExpectedConditions.visibilityOfElementLocated(DoubtsLocators.RULES_LINK));
        clickRules();
        navigateBack();
    }

    /**
     * Lightweight smoke check: opens Doubts, creates a doubt, and returns to Home.
     */
    public void smokeCreateDoubt() {
        new Doubt(driver).ensureOnDoubtsTab();
        createDoubt();
        clickExam();
        searchCourse();
        selectCourse();
        clickConfirm();
        enterQuestionText();
        handleImageUpload();
        clickNextButton();
        logStep(Status.PASS, "Smoke: created doubt and returning back", null);
        recoverToHome();
    }

    private void createDoubt() {
        clickElement(DoubtsLocators.DOUBT_INPUT_FIELD);
        logStep(Status.PASS, "Clicked create doubt field", captureScreenshot("Create_Doubt_Field"));
    }

    private void clickCloseIcon() {
        clickElement(DoubtsLocators.CLOSE_ICON);
        logStep(Status.PASS, "Clicked close icon", captureScreenshot("Close_Icon"));
    }

    private void clickSubject() {
        clickElement(DoubtsLocators.SUBJECT_BUTTON);
        logStep(Status.PASS, "Clicked subject button", captureScreenshot("Subject_Button"));
    }

    private void clickExam() {
        clickElement(DoubtsLocators.EXAM_BUTTON);
        logStep(Status.PASS, "Clicked exam button", captureScreenshot("Exam_Button"));
    }

    private void searchCourse() {
        clickElement(DoubtsLocators.COURSE_SEARCH_FIELD);
        WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(DoubtsLocators.COURSE_SEARCH_FIELD));
        searchField.sendKeys("Mock");
        logStep(Status.PASS, "Searched for 'Mock' course", captureScreenshot("Search_Course"));
        try {
            driver.hideKeyboard();
        } catch (Exception ignored) {
            // Keyboard may already be hidden
        }
    }

    private void selectCourse() {
        clickElement(DoubtsLocators.COURSE_TITLE);
        logStep(Status.PASS, "Selected searched course title", captureScreenshot("Select_Course"));
    }

    public void clickCancel() {
        clickElement(DoubtsLocators.CANCEL_BUTTON);
        logStep(Status.PASS, "Clicked cancel button", captureScreenshot("Cancel_Button"));
    }

    public void clickConfirm() {
        clickElement(DoubtsLocators.CONFIRM_BUTTON);
        logStep(Status.PASS, "Clicked confirm button", captureScreenshot("Confirm_Button"));
    }

    private void enterQuestionText() {
        enteringText(DoubtsLocators.QUESTION_FIELD);
        logStep(Status.PASS, "Entered question text", captureScreenshot("Enter_Question"));
    }

    private void handleImageUpload() {
        clickAddImage();
        selectImageFromGallery();
        clickDeleteImage();
        clickCancel();
        clickDeleteImage();
        clickConfirm();
        clickAddImage();
        selectImageFromGallery();
    }

    public void selectImageFromGallery() {
        selectFromGallery();
        clickImage();
        clickCrop();
    }

    private void clickAddImage() {
        clickElement(DoubtsLocators.ADD_IMAGE_BUTTON);
        logStep(Status.PASS, "Clicked the Add Image button", captureScreenshot("Clicked_Add_Image"));
    }

    public void selectFromGallery() {
        clickElement(DoubtsLocators.GALLERY_OPTION);
        clickFirstAvailable(
                Duration.ofSeconds(2),
                DoubtsLocators.PERMISSION_ALLOW_ALL_BUTTON,
                DoubtsLocators.PERMISSION_ALLOW_BUTTON
        );
        logStep(Status.PASS, "Selected gallery option", captureScreenshot("Clicked_Gallery_Option"));
    }

    public void clickImage() {
        boolean clicked = clickFirstAvailable(
                Duration.ofSeconds(10),
                DoubtsLocators.PHOTO_PICKER_FIRST_PHOTO,
                DoubtsLocators.PHOTO_PICKER_FALLBACK_THUMBNAIL
        );
        if (!clicked) {
            clickElement(DoubtsLocators.PHOTO_PICKER_FIRST_PHOTO);
        }
        logStep(Status.PASS, "Selected image from photo picker", captureScreenshot("Clicked_Image"));
    }

    public void clickCrop() {
        clickElement(DoubtsLocators.CROP_BUTTON);
        logStep(Status.PASS, "Clicked the Crop button", captureScreenshot("Clicked_Crop"));
    }

    public void clickDeleteImage() {
        clickElement(DoubtsLocators.DELETE_IMAGE_BUTTON);
        logStep(Status.PASS, "Clicked the Delete Image button", captureScreenshot("Clicked_Delete_Image"));
    }

    private void clickNextButton() {
        clickElement(DoubtsLocators.NEXT_BUTTON);
        logStep(Status.PASS, "Clicked the Next button", captureScreenshot("Clicked_Next_Button"));
    }

    private void clickRules() {
        clickElement(DoubtsLocators.RULES_LINK);
        logStep(Status.PASS, "Clicked the rules link", captureScreenshot("Rules_Link_Clicked"));
    }
}
