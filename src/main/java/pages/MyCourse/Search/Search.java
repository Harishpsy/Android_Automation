package pages.MyCourse.Search;

import Locators.SearchLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import com.google.common.collect.ImmutableMap;
import io.appium.java_client.android.AndroidDriver;

/**
 * Handles course search, keyboard search action, clearing, and back navigation in My Course.
 */
public class Search extends BaseActions {

    /**
     * Initializes the Search handler with the given AndroidDriver.
     *
     * @param driver the active AndroidDriver instance
     */
    public Search(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Executes the end-to-end search, clear, and back-navigation flow in My Course.
     */
    public void performSearchActions() {
        try {
            clickSearch();
            clickBackButton();
            clickSearch();
            enteringTextInSearchField();
            clickingSearchInTheKeyBoard();
            driver.hideKeyboard();
            clearSearch();
            clickBackButton();

            logStep(Status.PASS, "All search actions completed successfully", captureScreenshot("SearchCompleted"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to perform search actions: " + e.getMessage(),
                    captureScreenshot("SearchFailed"));
            throw e;
        }
    }

    private void clickSearch() {
        try {
            clickElement(SearchLocators.SEARCH_ICON);
            logStep(Status.PASS, "Search button clicked successfully", captureScreenshot("SearchButtonClicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click search button: " + e.getMessage(),
                    captureScreenshot("SearchButtonFailed"));
            throw e;
        }
    }

    private void enteringTextInSearchField() {
        try {
            clickElement(SearchLocators.SEARCH_INPUT);
            enteringText(SearchLocators.SEARCH_INPUT, "Current Affairs");
            logStep(Status.PASS, "Text entered in search field successfully", captureScreenshot("TextEntered"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to enter text in search field: " + e.getMessage(),
                    captureScreenshot("TextEntryFailed"));
            throw e;
        }
    }

    private void clearSearch() {
        try {
            clickElement(SearchLocators.CLEAR_SEARCH_BUTTON);
            logStep(Status.PASS, "Search cleared successfully", captureScreenshot("SearchCleared"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to clear search: " + e.getMessage(), captureScreenshot("ClearFailed"));
            throw e;
        }
    }

    private void clickBackButton() {
        try {
            clickElement(SearchLocators.BACK_BUTTON);
            logStep(Status.PASS, "Back button clicked successfully", captureScreenshot("BackButtonClicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click back button: " + e.getMessage(),
                    captureScreenshot("BackButtonFailed"));
            throw e;
        }
    }

    private void clickingSearchInTheKeyBoard() {
        try {
            driver.isKeyboardShown();
            driver.executeScript("mobile: performEditorAction", ImmutableMap.of("action", "search"));
            logStep(Status.PASS, "Keyboard search button clicked successfully",
                    captureScreenshot("KeyboardSearchClicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click keyboard search button: " + e.getMessage(),
                    captureScreenshot("KeyboardSearchFailed"));
            throw e;
        }
    }
}
