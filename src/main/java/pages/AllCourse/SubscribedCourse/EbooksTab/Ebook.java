package pages.AllCourse.SubscribedCourse.EbooksTab;

import Locators.EbookTabLocators;
import pages.Menu.MyEbooks.myEbooks;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.*;

public class Ebook extends BaseActions {

    private static final int SWIPE_DURATION_MS = 500; // Duration of each swipe in milliseconds
    private final Map<String, String> EbookNames = new HashMap<>();
    private myEbooks EbookModule;

    public Ebook(AndroidDriver driver) {
        super(driver);
        EbookModule = new myEbooks(driver);
    }

    public void performEbookActions() throws InterruptedException {
        waitForHorizontalScrollView();
        clickEbookTab(); // Click on the E-Books tab
        storeEbookNameBeforeClick();
        clickingEbook();
        storeEbookNameAfterClick();
        verifyArticleNames();
        ebookAction();
        wait.until(ExpectedConditions.presenceOfElementLocated(EbookTabLocators.EBOOK_TITLES));
        getCourseNames();
        verifyDuplicateCourseNames();
        scrollToBeginning();
    }

    public void ebookAction() throws InterruptedException {
        EbookModule.clickingDownloadButton();
        logStep(Status.PASS, "Clicked Download Button", captureScreenshot("Download Clicked"));

        EbookModule.pdfViewerActions();
        logStep(Status.PASS, "Performed PDF Viewer Actions", captureScreenshot("PDF Actions"));

        EbookModule.clickingReadIcon();
        logStep(Status.PASS, "Clicked Read Icon", captureScreenshot("Read Icon Clicked"));

        EbookModule.pdfViewerActions();
        threeDotsActions();
        footerCommonActions();
        navigateBack();
    }

    protected void clickEbookTab() {
        if (clickFirstAvailable(Duration.ofSeconds(3), EbookTabLocators.EBOOKS_TAB, EbookTabLocators.EBOOKS_TAB_FALLBACK)) {
            logStep(Status.PASS, "Successfully Clicked E-Books Tab", captureScreenshot("E-Books Tab Clicked"));
            return;
        }

        for (int i = 0; i < 3; i++) {
            scrollHorizontalRight(1);
            if (clickFirstAvailable(Duration.ofSeconds(2), EbookTabLocators.EBOOKS_TAB, EbookTabLocators.EBOOKS_TAB_FALLBACK)) {
                logStep(Status.PASS, "Successfully Clicked E-Books Tab", captureScreenshot("E-Books Tab Clicked"));
                return;
            }
        }

        for (int i = 0; i < 4; i++) {
            performHorizontalScroll(0.2, 0.8, 1, "left");
            if (clickFirstAvailable(Duration.ofSeconds(2), EbookTabLocators.EBOOKS_TAB, EbookTabLocators.EBOOKS_TAB_FALLBACK)) {
                logStep(Status.PASS, "Successfully Clicked E-Books Tab", captureScreenshot("E-Books Tab Clicked"));
                return;
            }
        }

        clickElement(EbookTabLocators.EBOOKS_TAB);
        logStep(Status.PASS, "Successfully Clicked E-Books Tab", captureScreenshot("E-Books Tab Clicked"));
    }

    protected void storeEbookNameBeforeClick() {
        String articleTitleBeforeClick = getText(EbookTabLocators.FIRST_EBOOK_TITLE);
        EbookNames.put("beforeClick", articleTitleBeforeClick);
        logStep(Status.INFO, "Ebook name before click: " + articleTitleBeforeClick, captureScreenshot("Before Click"));
    }

    protected void clickingEbook() {
        clickElement(EbookTabLocators.FIRST_EBOOK_TITLE);
        logStep(Status.PASS, "Successfully Clicked Ebook", captureScreenshot("Ebook Clicked"));
    }

    protected void storeEbookNameAfterClick() {
        String articleTitleAfterClick = getText(EbookTabLocators.EBOOK_DETAIL_TITLE);
        EbookNames.put("afterClick", articleTitleAfterClick);
        logStep(Status.INFO, "Ebook name after click: " + articleTitleAfterClick, captureScreenshot("After Click"));
    }

    protected void verifyArticleNames() {
        String beforeClick = EbookNames.get("beforeClick");
        String afterClick = EbookNames.get("afterClick");

        if (beforeClick != null && beforeClick.equals(afterClick)) {
            logStep(Status.PASS, "Ebook names match before and after clicking", captureScreenshot("Names Match"));
        } else {
            logStep(Status.FAIL, "Ebook names do NOT match! Before: [" + beforeClick + "], After: [" + afterClick + "]",
                    captureScreenshot("Names Mismatch"));
        }
    }

    protected int getCourseNames() throws InterruptedException {
        Set<String> seenCourses = new HashSet<>(); // To track unique Article names
        int uniqueCourseCount = 0;
        int scrollCount = 0; // Counter to track the number of scrolls

        while (scrollCount < 5) { // Scroll exactly five times
            List<WebElement> courseElements = driver.findElements(EbookTabLocators.EBOOK_TITLES);
            boolean newDataFound = false;

            for (WebElement courseElement : courseElements) {
                String courseName = courseElement.getText();

                if (seenCourses.add(courseName)) { // Only adds if it's not already present
                    logStep(Status.INFO, "Ebook Name: " + courseName, null);
                    newDataFound = true;
                    uniqueCourseCount++;
                }
            }

            if (!newDataFound) {
                break; // If no new data is found after scrolling, exit the loop
            }

            scrollDown();
            scrollCount++; // Increment the scroll counter
            logStep(Status.INFO, "Scrolled Ebook List - Count: " + scrollCount, captureScreenshot("Scroll " + scrollCount));
            wait.until(ExpectedConditions.presenceOfElementLocated(EbookTabLocators.EBOOK_TITLES));
        }

        logStep(Status.INFO, "Total unique Ebooks Names: " + uniqueCourseCount, captureScreenshot("Unique Ebooks Count"));
        return uniqueCourseCount;
    }

    protected void verifyDuplicateCourseNames() {
        try {
            List<WebElement> allCourseElements = driver.findElements(EbookTabLocators.EBOOK_TITLES);

            if (allCourseElements.isEmpty()) {
                logStep(Status.WARNING, "No course elements found on the Ebook list page", captureScreenshot("No Ebooks Found"));
                return;
            }

            Set<String> uniqueNames = new HashSet<>();
            boolean duplicateFound = false;

            for (WebElement element : allCourseElements) {
                String courseName = element.getText();

                if (!uniqueNames.add(courseName)) {
                    logStep(Status.WARNING, "Duplicate Found In The Ebooks List Page: " + courseName,
                            captureScreenshot("Duplicate Ebook"));
                    duplicateFound = true;
                }
            }

            if (!duplicateFound) {
                logStep(Status.PASS, "No duplicates found in the Ebooks list page", captureScreenshot("No Duplicates"));
            }

        } catch (NoSuchElementException e) {
            logStep(Status.FAIL, "The Ebooks elements were not found: " + e.getMessage(),
                    captureScreenshot("Ebooks Not Found"));
        }
    }

    public void scrollDown() throws InterruptedException {
        driver.findElement(EbookTabLocators.SCROLL_FORWARD);
    }

    public void scrollHorizontalRight(int swipeCount) {
        performHorizontalScroll(0.8, 0.2, swipeCount, "right");
    }

    private void performHorizontalScroll(double startXPercentage, double endXPercentage, int swipeCount, String direction) {
        try {
            WebElement scrollView = waitForHorizontalScrollView();
            int startX = calculateCoordinate(scrollView, startXPercentage, true);
            int endX = calculateCoordinate(scrollView, endXPercentage, true);
            int centerY = calculateCoordinate(scrollView, 0.5, false);

            for (int i = 0; i < swipeCount; i++) {
                swipe(startX, centerY, endX, centerY, SWIPE_DURATION_MS);
                logStep(Status.INFO, "Scroll " + direction + " " + (i + 1) + " performed on the HorizontalScrollView",
                        captureScreenshot("Scroll " + direction));
            }
        } catch (Exception e) {
            logStep(Status.FAIL, "Error performing horizontal scroll: " + e.getMessage(),
                    captureScreenshot("Scroll Error"));
        }
    }

    private void swipe(int startX, int startY, int endX, int endY, int duration) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerMove(Duration.ofMillis(duration), PointerInput.Origin.viewport(), endX, endY))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }

    private WebElement waitForHorizontalScrollView() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(EbookTabLocators.COURSE_DETAIL_TABS_SCROLLVIEW));
    }

    private int calculateCoordinate(WebElement element, double percentage, boolean isWidth) {
        int baseCoordinate = isWidth ? element.getLocation().getX() : element.getLocation().getY();
        int size = isWidth ? element.getSize().getWidth() : element.getSize().getHeight();
        return baseCoordinate + (int) (size * percentage);
    }
}
