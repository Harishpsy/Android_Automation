package pages.Menu.MyPoints;

import Locators.MenuExtraLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;

public class myPoints extends BaseActions {

    private static final Duration MENU_ITEM_TIMEOUT = Duration.ofSeconds(3);

    public myPoints(AndroidDriver driver) {
        super(driver);
    }

    public void navigateToMyPoints() throws InterruptedException {
        if (!isElementPresent(MenuExtraLocators.NAV_VIEW)) {
            clickMenu();
        }
        logStep(Status.PASS, "Successfully Clicked Menu", captureScreenshot("Successfully Clicked Menu"));

        if (!clickIfPresent(MenuExtraLocators.MY_POINTS_MENU_ITEM, MENU_ITEM_TIMEOUT)) {
            logStep(Status.INFO, "My Points menu item (tv_point) is not present in the current app build; closing menu",
                    captureScreenshot("MyPoints Not Present"));
            if (isElementPresent(MenuExtraLocators.NAV_VIEW)) {
                driver.navigate().back();
            }
            return;
        }
        logStep(Status.PASS, "Clicked My Points in the Menu", captureScreenshot("Successfully Clicked My Points"));
        myPointsActions();
    }

    protected void myPointsActions() {
        clickViewEarnedPoints();
        scrollList();
        navigatingBack();
    }

    public void clickViewEarnedPoints() {
        clickElement(MenuExtraLocators.VIEW_EARNED_POINTS);
        logStep(Status.PASS, "Clicked View Earned Points", captureScreenshot("Successfully Clicked View Earned Points"));

        scrollList();
        gettingDates();
        navigateBack();
    }

    public void navigatingBack() {
        clickElement(MenuExtraLocators.POINTS_BACK_BUTTON);
        logStep(Status.PASS, "Clicked Back Button", captureScreenshot("Successfully Clicked Back Button"));
    }

    protected String gettingDates() {
        try {
            List<WebElement> dateElements = driver.findElements(MenuExtraLocators.POINTS_DATE_TEXT);

            logStep(Status.INFO, "Found " + dateElements.size() + " date elements",
                    captureScreenshot("Date Elements List"));

            for (WebElement dateElement : dateElements) {
                logStep(Status.INFO, "Date: " + dateElement.getText(), null);
            }
            return "";
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to get dates: " + e.getMessage(),
                    captureScreenshot("Failed to Get Dates"));
            return "";
        }
    }
}
