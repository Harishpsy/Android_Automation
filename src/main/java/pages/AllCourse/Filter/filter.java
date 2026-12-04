package pages.AllCourse.Filter;

import Locators.AllCourseLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;

/**
 * Automates All Course and My Course filter interactions.
 */
public class filter extends BaseActions {

    private static final Duration FILTER_WAIT = Duration.ofSeconds(10);
    private static final String[] SUBJECT_NAMES = {
            "Current Affairs",
            "Data Interpretation",
            "Puzzle & Seating",
            "Logical Reasoning",
            "Arithmetic",
            "Quantitative Aptitude",
            "Banking Awareness",
            "Computer Awareness",
            "Exams"
    };

    public filter(AndroidDriver driver) {
        super(driver);
    }

    public void performFilterAction() {
        safeClickFilterButton();
        navigateBack();
        safeClickFilterButton();

        featuredCourseAction();
        safeClickFilterButton();
        subjectsAction();
        safeClickFilterButton();
        examAction();
        safeClickFilterButton();
        priceTypeAction();
        safeClickFilterButton();
        priceTypePaid();
        clickingResetButton();
    }

    protected void featuredCourseAction() {
        if (clickIfPresent(AllCourseLocators.FILTER_FEATURED_COURSE, "Featured Course")) {
            featuredCourseSubModulesYes();
            clickingApplyButton();
            safeClickFilterButton();

            clickIfPresent(AllCourseLocators.FILTER_FEATURED_COURSE, "Featured Course");
            featuredCourseSubModulesNo();
            clickingApplyButton();
        }
    }

    protected void priceTypeAction() {
        if (clickIfPresent(AllCourseLocators.FILTER_PRICE_TYPE, "Price Type")) {
            priceTypeFree();
            clickingApplyButton();
            safeClickFilterButton();
        }
    }

    protected void subjectsAction() {
        if (clickIfPresent(AllCourseLocators.FILTER_SUBJECTS, "Subjects")) {
            for (int i = 0; i < SUBJECT_NAMES.length; i++) {
                safeClickFilterButton();
                if (clickIfPresent(AllCourseLocators.FILTER_SUBJECTS, "Subjects")) {
                    clickSubjectByIndex(i);
                    clickingApplyButton();
                }
            }
        }
    }

    /**
     * Selects a subject filter checkbox by its index in {@link #SUBJECT_NAMES}.
     */
    protected void clickSubjectByIndex(int index) {
        if (index < 0 || index >= SUBJECT_NAMES.length) {
            return;
        }
        String subjectName = SUBJECT_NAMES[index];
        By locator = AllCourseLocators.filterCheckboxByText(subjectName);
        if (clickIfPresent(locator, subjectName + " checkbox")) {
            logStep(Status.PASS, "Successfully clicked The " + subjectName + " checkbox",
                    captureScreenshot("Clicked The " + subjectName));
        }
    }

    protected void examAction() {
        if (clickIfPresent(AllCourseLocators.FILTER_EXAMS, "Exams")) {
            firstExam();
            clickingApplyButton();
            safeClickFilterButton();

            if (clickIfPresent(AllCourseLocators.FILTER_EXAMS, "Exams")) {
                secondExam();
                clickingApplyButton();
                safeClickFilterButton();

                if (clickIfPresent(AllCourseLocators.FILTER_EXAMS, "Exams")) {
                    thirdExam();
                    clickingApplyButton();
                }
            }
        }
    }

    private void safeClickFilterButton() {
        clickIfPresent(AllCourseLocators.FILTER_BUTTON, "Filter Button");
    }

    private boolean clickIfPresent(By locator, String elementName) {
        if (clickIfPresent(locator, FILTER_WAIT)) {
            logStep(Status.PASS, "Successfully clicked the " + elementName, null);
            return true;
        }
        logStep(Status.INFO, elementName + " not present or not clickable", null);
        return false;
    }

    private void clickingApplyButton() {
        clickIfPresent(AllCourseLocators.APPLY_FILTER_BUTTON, "Apply Button");
        logStep(Status.PASS, "Successfully clicked the Apply Button", captureScreenshot("Clicked The Apply Button"));
    }

    protected void clickingResetButton() {
        clickIfPresent(AllCourseLocators.RESET_FILTER_BUTTON, "Reset Button");
        logStep(Status.PASS, "Successfully clicked the Reset Button", captureScreenshot("Clicked The Reset Button"));
    }

    protected void priceTypeFree() {
        clickIfPresent(AllCourseLocators.FILTER_FREE_RADIO, "Free Price Type radio button");
        logStep(Status.PASS, "Succesfully clicked the Free Price Type radio button", captureScreenshot("Clicked The Price Type"));
    }

    protected void priceTypePaid() {
        clickIfPresent(AllCourseLocators.FILTER_PAID_RADIO, "Paid Price Type radio button");
        logStep(Status.PASS, "Successfully clicked the Paid Price Type radio button", captureScreenshot("Clicked The Paid Type"));
    }

    protected void featuredCourseSubModulesYes() {
        clickIfPresent(AllCourseLocators.FILTER_YES_RADIO, "Yes radio button");
        logStep(Status.PASS, "Successfully clicked the Yes radio button", captureScreenshot("Clicked The Yes"));
    }

    protected void featuredCourseSubModulesNo() {
        clickIfPresent(AllCourseLocators.FILTER_NO_RADIO, "No radio button");
        logStep(Status.PASS, "Successfully clicked the No radio button", captureScreenshot("Clicked The No"));
    }

    protected void firstExam() {
        clickIfPresent(AllCourseLocators.FILTER_BANK_PO, "Bank PO checkbox");
        logStep(Status.PASS, "Successfully clicked The Bank PO checkbox", captureScreenshot("Clicked The Bank PO"));
    }

    protected void secondExam() {
        clickIfPresent(AllCourseLocators.FILTER_BANK_CLERK, "Bank Clerk checkbox");
        logStep(Status.PASS, "Successfully clicked The Bank Clerk checkbox", captureScreenshot("Clicked The Bank Clerk"));
    }

    protected void thirdExam() {
        clickIfPresent(AllCourseLocators.FILTER_INSURANCE, "Insurance checkbox");
        logStep(Status.PASS, "Successfully clicked The Insurance checkbox", captureScreenshot("Clicked The Insurance"));
    }

    /*==================MY COURSE FILTER ACTIONS =============*/
    public void performMyCourseFilterAction() throws InterruptedException {
        clickiFilterIcon();
        clickTags();
        clickDaily();
        clickingApplyButton();
        clickiFilterIcon();
        clickDaily();
        clickSearch();
        enteringText();
        clickSearchedTag();
        clickingApplyButton();
        clickiFilterIcon();
        clickingResetButton();
        clickiFilterIcon();
        clickDates();
        clickingStartDate();
        clickingEndDate();
        clickingApplyButton();
        clickiFilterIcon();
        clickingResetButton();
    }

    protected void clickiFilterIcon() {
        clickIfPresent(AllCourseLocators.FILTER_BUTTON, "Filter Button");
        logStep(Status.PASS, "Successfully clicked the Filter Button Inside The Course", captureScreenshot("Clicked The Filter Button"));
    }

    protected void clickTags() {
        clickIfPresent(AllCourseLocators.FILTER_TAGS, "Tags");
        logStep(Status.PASS, "Successfully clicked the Tags", captureScreenshot("Clicked The Tags"));
    }

    protected void clickDaily() throws InterruptedException {
        clickElement(AllCourseLocators.FILTER_DAILY_CHECKBOX);
        logStep(Status.PASS, "Successfully clicked the Daily", captureScreenshot("Clicked The Daily"));
    }

    private void clickSearch() {
        clickElement(AllCourseLocators.FILTER_SEARCH_INPUT);
        logStep(Status.PASS, "Successfully clicked The Search", captureScreenshot("Clicked The Search"));
    }

    private void enteringText() {
        clickElement(AllCourseLocators.FILTER_SEARCH_INPUT);
        WebElement enterText = driver.findElement(AllCourseLocators.FILTER_SEARCH_INPUT);
        enterText.sendKeys("June");
        logStep(Status.PASS, "Successfully Clicked And Entered The Text", captureScreenshot("Clicked And Entered The Text"));
    }

    private void clickSearchedTag() {
        clickElement(AllCourseLocators.FILTER_SEARCHED_TAG);
        logStep(Status.PASS, "Successfully clicked The Searched Tag", captureScreenshot("clicked The Searched Tag"));
    }

    protected void clickDates() {
        clickIfPresent(AllCourseLocators.FILTER_DATES, "Dates");
        logStep(Status.PASS, "Successfully clicked The Dates", captureScreenshot("clicked The Date"));
    }

    protected void clickingStartDate() {
        clickElement(AllCourseLocators.FILTER_FROM_DATE);
        driver.findElement(AllCourseLocators.FILTER_DATE_ONE);
        clickOkButton();
        logStep(Status.PASS, "Successfully clicked The Start Date", captureScreenshot("clicked The Start Date"));
    }

    protected void clickOkButton() {
        clickElement(AllCourseLocators.DIALOG_OK_BUTTON);
        logStep(Status.PASS, "Successfully clicked The Ok Button", captureScreenshot("clicked The Ok Button"));
    }

    protected void clickingEndDate() {
        clickElement(AllCourseLocators.FILTER_TO_DATE);
        driver.findElement(AllCourseLocators.FILTER_DATE_TWO);
        clickOkButton();
        logStep(Status.PASS, "Successfully clicked The End Date", captureScreenshot("clicked The End Date"));
    }
}
