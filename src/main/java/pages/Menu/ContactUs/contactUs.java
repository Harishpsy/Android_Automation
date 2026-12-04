package pages.Menu.ContactUs;

import Locators.MenuExtraLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class contactUs extends BaseActions {

    public contactUs(AndroidDriver driver) {
        super(driver);
    }

    public void navigateToContactUs() throws InterruptedException {
        try {
            openContactUsFromMenu();
            performingContactUsActions();
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to navigate to Contact Us: " + e.getMessage(),
                    captureScreenshot("Contact Us Navigation Error"));
            throw e;
        }
    }

    private void openContactUsFromMenu() throws InterruptedException {
        if (!isElementPresent(MenuExtraLocators.NAV_VIEW)) {
            clickMenu();
            logStep(Status.PASS, "Clicked menu button", captureScreenshot("Menu Clicked"));
        }
        if (!isElementPresent(MenuExtraLocators.CONTACT_US_MENU_ITEM)) {
            scrollToEnd();
            logStep(Status.INFO, "Scrolled to end of menu", captureScreenshot("Menu Scrolled"));
        }
        clickContactUs();
    }

    private void performingContactUsActions() throws InterruptedException {
        try {
            enteringText();
            navigateBack();

            openContactUsFromMenu();
            logStep(Status.PASS, "Returned to menu and reopened Contact Us",
                    captureScreenshot("Returned to Menu"));
            enteringText();
            clickSubmitButton();

            try {
                new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(ExpectedConditions.invisibilityOfElementLocated(MenuExtraLocators.CONTACT_US_INPUT));
            } catch (Exception ignored) {
                navigateBack();
            }
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to perform Contact Us actions: " + e.getMessage(),
                    captureScreenshot("Contact Us Actions Error"));
            throw e;
        }
    }

    protected void clickContactUs() {
        try {
            clickElement(MenuExtraLocators.CONTACT_US_MENU_ITEM);
            logStep(Status.PASS, "Clicked Contact Us button", captureScreenshot("Contact Us Clicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click Contact Us button: " + e.getMessage(),
                    captureScreenshot("Failed Contact Us Click"));
            throw e;
        }
    }

    private void enteringText() {
        try {
            enteringText(MenuExtraLocators.CONTACT_US_INPUT);
            logStep(Status.PASS, "Entered text in Contact Us", captureScreenshot("Text Entered"));

            try {
                driver.hideKeyboard();
                logStep(Status.INFO, "Keyboard hidden", null);
            } catch (Exception ignored) {
                // Keyboard already hidden
            }
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to enter text: " + e.getMessage(),
                    captureScreenshot("Text Entry Failed"));
            throw e;
        }
    }

    private void clickSubmitButton() {
        try {
            clickElement(MenuExtraLocators.CONTACT_US_SUBMIT_BUTTON);
            logStep(Status.PASS, "Clicked Submit button", captureScreenshot("Submit Clicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click Submit button: " + e.getMessage(),
                    captureScreenshot("Submit Failed"));
            throw e;
        }
    }
}
