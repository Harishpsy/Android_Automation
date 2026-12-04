package pages.Doubts.Filter;

import pages.Doubts.Doubt.Doubt;
import Locators.DoubtsLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page object for filtering doubts by subject, exam, all, and course search.
 */
public class DoubtFilter extends BaseActions {

    public DoubtFilter(AndroidDriver driver) {
        super(driver);
    }

    public void performDoubtFilter() {
        new Doubt(driver).ensureOnDoubtsTab();
        clickFilter();
        clickSubject();
        clickExam();
        clickAll();
        scrollList();
        clickSearch();
        clickCourse();
        clickCancelInFilter();
        clickFilter();
        clickClose();
    }

    private void clickFilter() {
        clickElement(DoubtsLocators.FILTER_BUTTON);
        logStep(Status.PASS, "Clicked Filter button", captureScreenshot("Clicked_Filter_Button"));
    }

    private void clickSubject() {
        clickElement(DoubtsLocators.FILTER_SUBJECT_RADIO);
        logStep(Status.PASS, "Clicked Subject radio", captureScreenshot("Clicked_Subject_Button"));
    }

    private void clickExam() {
        clickElement(DoubtsLocators.FILTER_EXAM_RADIO);
        logStep(Status.PASS, "Clicked Exam radio", captureScreenshot("Clicked_Exam_Button"));
    }

    private void clickAll() {
        clickElement(DoubtsLocators.FILTER_ALL_RADIO);
        logStep(Status.PASS, "Clicked All radio", captureScreenshot("Clicked_All_Button"));
    }

    private void clickCourse() {
        clickElement(DoubtsLocators.FILTER_COURSE_BUTTON);
        logStep(Status.PASS, "Clicked Course in doubt filter", captureScreenshot("Clicked_Course_Button"));
    }

    private void clickSearch() {
        WebElement searchField = wait.until(ExpectedConditions.elementToBeClickable(DoubtsLocators.FILTER_SEARCH_FIELD));
        searchField.click();
        searchField.sendKeys("Mock");
        logStep(Status.PASS, "Searched for 'Mock' in doubt filter", captureScreenshot("Clicked_Search_Field"));
    }

    private void clickCancelInFilter() {
        clickElement(DoubtsLocators.FILTER_CANCEL_COURSE);
        logStep(Status.PASS, "Cleared selected course filter", captureScreenshot("Clicked_Cancel_In_Filter"));
    }

    private void clickClose() {
        clickElement(DoubtsLocators.FILTER_CLOSE_BUTTON);
        logStep(Status.PASS, "Closed doubt filter", captureScreenshot("Clicked_Close_Button"));
    }
}
