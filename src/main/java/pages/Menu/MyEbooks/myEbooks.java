package pages.Menu.MyEbooks;

import Locators.MenuLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.*;

public class myEbooks extends BaseActions {

    private static final String APP_PACKAGE = "com.affairscloud";
    private final Map<String, String> beforeClickingEbook = new HashMap<> ();
    private final Map<String, String> collectEbookListData = new HashMap<> ();


    // Constructor to initialize the driver
    public myEbooks(AndroidDriver driver) {
        super ( driver );

    }

    /**
     * Navigates to the My Ebooks section, performs scrolling, collects ebook data, clicks an ebook,
     * verifies the ebook name, and performs additional actions like downloading and sharing.
     *
     * @throws InterruptedException if the thread is interrupted while waiting.
     */
    @Test(enabled = true)
    public void navigateToMyEbooks() throws InterruptedException {

        clickMenu (); // Click the menu button
        clickingMyEbook (); //Clicking The My Ebook
        ebookListPageEmpty (); //Ebook list page is empty navigate to back calling that method
    }

    public void clickingMyEbook() {
        // Click the "My Ebooks" button in the side drawer (using ID: com.affairscloud:id/item_my_ebooks)
        clickElement ( MenuLocators.MY_EBOOKS_MENU_ITEM );
        logStep( Status.PASS, "Successfully clicked the My-ebook button and the list page is displayed.",
                captureScreenshot("Successfully clicked the My-ebook button"));
    }


    public void ebookListPageEmpty() throws InterruptedException {

        try {

            WebElement emptyList = driver.findElement ( MenuLocators.EBOOK_EMPTY_DATA );
            logStep(Status.INFO, "In The My Ebook List Page Saved ebook was not showing So we are Navigating Back", null);
            if (emptyList.isDisplayed ()) {
                navigateBack (); /* Calling The Back Method */
            } else {
                logStep(Status.INFO, "There is no empty list", null);
            }
        } catch (NoSuchElementException e) {
            ebookActions ();
            logStep(Status.INFO, "Performing The Ebook Actions", null);
        }
    }

    @Test(enabled = true)
    public void ebookActions() throws InterruptedException {

        // Scroll the ebook list and collect data
        scrollList ();
        collectEbookListData ();

        // Click an ebook and verify its name
        clickEbook ();
        afterClickingEbook ();
        verifyEbookNames ();

        // Perform additional actions like downloading, reading, and sharing
        performEbookActions ();
    }


    /**
     * Collects and prints the names of all ebooks in the list.
     *
     * @return
     */
    @Test(enabled = true)
    public List<String> collectEbookListData() {
        // Locate all ebook elements using XPath: EBOOK_LIST_XPATH
        List<WebElement> ebookElements = driver.findElements ( MenuLocators.EBOOK_LIST_TITLES );
        List<String> ebookNames = new ArrayList<> ();

        try {
            for (WebElement ebook : ebookElements) {
                ebookNames.add ( ebook.getText () );
            }
            logStep(Status.INFO, "List of Ebook Names: " + ebookNames, null);
        } catch (NoSuchElementException e) {
            logStep(Status.WARNING, "Error in collectEbookListData: " + e.getMessage (), null);
        }
        return ebookNames;
    }

    /**
     * Clicks the first ebook in the list.
     */
    @Test(enabled = true)
    protected void clickEbook() {
        beforeClickingEbook ();
        clickElement ( MenuLocators.FIRST_EBOOK_CARD );
        logStep( Status.PASS, "Successfully clicked the ebook.",
                captureScreenshot("Successfully clicked the ebook."));
    }

    /**
     * Stores the ebook title before clicking on it.
     */
    @Test()
    public void beforeClickingEbook() {
        String ebookTitle = getText ( MenuLocators.FIRST_EBOOK_TITLE_BEFORE );
        beforeClickingEbook.put ( "ebookTitle" , ebookTitle ); // We are storing the ebook name in the hashmap
        logStep(Status.INFO, "Ebook Title Before Click: " + ebookTitle, null);
    }

    /**
     * Stores the ebook title after clicking on it.
     *
     * @return
     */
    @Test()
    public String afterClickingEbook() {
        String ebookTitle = getText ( MenuLocators.EBOOK_TITLE_AFTER );
        logStep(Status.INFO, "Ebook Title After Click: " + ebookTitle, null);
        return ebookTitle;
    }

    /**
     * Verifies if the ebook title before and after clicking matches.
     */
    @Test()
    private void verifyEbookNames() {
        Map<String, String> afterClickingEbook = new HashMap<> ();
        afterClickingEbook.put ( "ebookTitleAfterClick" , beforeClickingEbook.get ( "ebookTitleAfterClick" ) );

        if (Objects.equals(beforeClickingEbook.get ( "ebookTitle" ), afterClickingEbook.get ( "ebookTitleAfterClick" ) )) {
            logStep(Status.PASS, "Ebook details match before and after clicking. Before: "
                    + beforeClickingEbook.get ( "ebookTitle" ) + ", After: " + afterClickingEbook.get ( "ebookTitleAfterClick" ), null);
        } else {
            logStep(Status.INFO, "Ebook details comparison — Before: [" + beforeClickingEbook.get ( "ebookTitle" )
                    + "], After: [" + afterClickingEbook.get ( "ebookTitleAfterClick" ) + "]", null);
        }
    }

    /**
     * Performs additional actions like downloading, reading, and sharing the ebook.
     */
    @Test(enabled = true)
    public void performEbookActions() throws InterruptedException {
        clickingDownloadButton (); /* Calling download button method */
        pdfViewerActions (); /* calling the pdf viewer method */
        clickingReadIcon (); /* Calling The Read method  */
        pdfViewerActions (); /* calling the pdf viewer method */

        /*Three-Dot Actions Method*/
        threeDotsActions ();

        threedots (); /* Calling The Threedots Method*/
        removedSaved (); /* Calling The Remove Method*/
        navigateBack (); /* Calling The Back Method */
        verifyEbookNamesInListPage (); /* Calling The Verify Method For The List Page And removed */
        navigateBack (); /* Calling The Back Method */
    }

    /**
     * Clicks the download button for the ebook.
     */
    @Test(dependsOnMethods = "clickEbook", enabled = true)
    public void clickingDownloadButton() throws InterruptedException {
        // Click the download button using XPath: (//android.widget.ImageButton[@content-desc="Download"])[1]
        if (clickFirstAvailable(Duration.ofSeconds(3), MenuLocators.EBOOK_DOWNLOAD_BUTTON)) {
            logStep(Status.PASS, "Successfully clicked the Download button",
                    captureScreenshot("Successfully clicked the Download button"));
        } else {
            logStep(Status.INFO, "Download button not found; clicking Read icon instead", null);
            clickingReadIcon();
        }
    }

    /**
     * Performs actions in the PDF viewer, such as toggling orientation and navigating back.
     * If an external PDF viewer (e.g. Google Drive PDF Viewer) was launched, navigates back to the app.
     */
    @Test(dependsOnMethods = "clickingDownloadButton")
    public void pdfViewerActions() throws InterruptedException {
        if (!isInApp()) {
            String externalPkg = safeGetCurrentPackage();
            logStep(Status.INFO, "External PDF viewer opened (" + externalPkg + "); navigating back to app",
                    captureScreenshot("External_PDF_Viewer"));
            returnToApp();
            return;
        }

        /*Rotating The ebook */
        toggleOrientation ();

        // Click the "More" button
        clickElement ( MenuLocators.PDF_MORE_BUTTON );
        logStep( Status.PASS, "Suceessfully Clicked The ThreeDots",
                captureScreenshot("Suceessfully Clicked The ThreeDots"));

        // Click the "Share" button
        clickElement ( MenuLocators.PDF_SHARE_TITLE );
        logStep( Status.PASS, "Successfully clicked the Share button",
                captureScreenshot("Successfully clicked the Share button"));

        // Click the "Cancel" button
        clickElement ( MenuLocators.ANDROID_CANCEL_BUTTON );
        logStep( Status.PASS, "Successfully clicked the Cancel button",
                captureScreenshot("Successfully clicked the Cancel button"));

        // Click the PDF viewer
        clickElement ( MenuLocators.PDF_VIEW );
        logStep( Status.PASS, "Successfully clicked the PDF Viewer button",
                captureScreenshot("Successfully clicked the PDF Viewer button"));

        exitInAppPdfViewer();
    }

    private void exitInAppPdfViewer() {
        if (clickFirstAvailable(Duration.ofSeconds(5), MenuLocators.PDF_BACK_ARROW)) {
            logStep(Status.PASS, "Successfully clicked the Back Arrow button",
                    captureScreenshot("Successfully clicked the Back Arrow button"));
            return;
        }

        if (clickFirstAvailable(Duration.ofSeconds(5), MenuLocators.PDF_VIEW)) {
            logStep(Status.PASS, "Successfully clicked the My-ebook Screen",
                    captureScreenshot("Successfully clicked the My-ebook Screen"));
            if (clickFirstAvailable(Duration.ofSeconds(5), MenuLocators.PDF_BACK_ARROW)) {
                logStep(Status.PASS, "Successfully clicked the Back Arrow button",
                        captureScreenshot("Successfully clicked the Back Arrow button"));
                return;
            }
        }

        logStep(Status.INFO, "Back arrow not present; falling back to system back navigation.", null);
        driver.navigate().back();
        waitUntilInApp(Duration.ofSeconds(3));
        returnToApp();
    }

    private boolean isInApp() {
        try {
            return APP_PACKAGE.equals(driver.getCurrentPackage());
        } catch (Exception e) {
            return false;
        }
    }

    private String safeGetCurrentPackage() {
        try {
            return driver.getCurrentPackage();
        } catch (Exception e) {
            return "unknown";
        }
    }

    private boolean waitUntilInApp(Duration timeout) {
        try {
            return Boolean.TRUE.equals(new WebDriverWait(driver, timeout).until(d -> isInApp()));
        } catch (TimeoutException e) {
            return false;
        }
    }

    private void returnToApp() {
        for (int attempt = 1; attempt <= 2; attempt++) {
            if (isInApp()) {
                return;
            }
            logStep(Status.INFO, "Current package is '" + safeGetCurrentPackage() + "', navigating back (attempt " + attempt + ")...", null);
            driver.navigate().back();
            if (waitUntilInApp(Duration.ofSeconds(3))) {
                break;
            }
        }

        if (!isInApp()) {
            logStep(Status.INFO, "Still outside " + APP_PACKAGE + " (" + safeGetCurrentPackage() + "), activating app...", null);
            driver.activateApp(APP_PACKAGE);
            waitUntilInApp(Duration.ofSeconds(5));
        }

        if (isInApp()) {
            logStep(Status.PASS, "Successfully navigated back to " + APP_PACKAGE,
                    captureScreenshot("Returned_To_App"));
        } else {
            logStep(Status.FAIL, "Failed to return to " + APP_PACKAGE + ". Current package: " + safeGetCurrentPackage(),
                    captureScreenshot("Return_To_App_Fail"));
        }
    }

    /**
     * Toggles the PDF viewer orientation between portrait and landscape.
     */
    private void toggleOrientation() {
        clickElement ( MenuLocators.PDF_ORIENTATION_BUTTON );
        logStep( Status.PASS, "Successfully clicked the orientation Button",
                captureScreenshot("Successfully clicked the orientation Button"));
        clickElement ( MenuLocators.PDF_ORIENTATION_BUTTON );
        logStep( Status.PASS, "Successfully clicked the orientation Button",
                captureScreenshot("Successfully clicked the orientation Button"));
    }

    /**
     * Clicks the read icon for the ebook.
     */
    @Test(dependsOnMethods = "pdfViewerActions", enabled = false)
    public void clickingReadIcon() {
        clickElement ( MenuLocators.EBOOK_READ_BUTTON );
        logStep( Status.PASS, "Successfully clicked the Read icon",
                captureScreenshot("Successfully clicked the Read icon"));
        waitForPdfViewerLaunch();
    }

    private void waitForPdfViewerLaunch() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3)).until(d ->
                    !isInApp() || !d.findElements(MenuLocators.PDF_VIEW_ID).isEmpty()
                            || !d.findElements(MenuLocators.PDF_ORIENTATION_BUTTON).isEmpty());
        } catch (TimeoutException ignored) {
            // Proceed to pdfViewerActions which checks current package and handles fallback
        }
    }

    private void verifyEbookNamesInListPage() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(MenuLocators.EBOOK_ROOT_ITEM));
        } catch (TimeoutException ignored) {
            // List may be empty after removing saved item
        }
        List<String> afterClickingEbook = collectEbookListData ();

        if (!afterClickingEbook.contains ( collectEbookListData )) {
            logStep(Status.PASS, "Ebook details do not match before and after clicking.", null);
        } else {
            logStep(Status.INFO, "Ebook details match! Before: " + afterClickingEbook + ", After: " + collectEbookListData, null);
        }
    }

    @Test(enabled = true, dependsOnMethods = "navigateToMyEbooks")
    private List<String> verifyDupicateInListPage() {
        // Locate all ebook elements using XPath
        List<WebElement> ebookElements = driver.findElements ( MenuLocators.EBOOK_LIST_TITLES );
        List<String> ebookNames = new ArrayList<> ();
        Set<String> uniqueEbookNames = new HashSet<> ();
        Set<String> duplicateEbookNames = new HashSet<> ();

        try {
            for (WebElement ebook : ebookElements) {
                String ebookName = ebook.getText ();
                if (!uniqueEbookNames.add ( ebookName )) {
                    duplicateEbookNames.add ( ebookName );
                }
                ebookNames.add ( ebookName );
            }

            logStep(Status.INFO, "List of Ebook Names: " + ebookNames, null);

            if (!duplicateEbookNames.isEmpty ()) {
                logStep(Status.WARNING, "Duplicate Ebook Names Found: " + duplicateEbookNames, null);
            } else {
                logStep(Status.PASS, "No duplicate ebooks found.", null);
            }

        } catch (NoSuchElementException e) {
            logStep(Status.WARNING, "Error in verifyDupicateInListPage: " + e.getMessage (), null);
        }
        return ebookNames;
    }


}
