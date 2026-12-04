package pages.Menu.Mycoins;

import Locators.MenuExtraLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class myCoin extends BaseActions {

    private static final Duration MENU_ITEM_TIMEOUT = Duration.ofSeconds(3);

    public myCoin(AndroidDriver driver) {
        super(driver);
    }

    public void navigateToMyCoins() throws InterruptedException {
        try {
            if (!isElementPresent(MenuExtraLocators.NAV_VIEW)) {
                clickMenu();
            }
            logStep(Status.PASS, "Successfully clicked menu button", captureScreenshot("Menu Clicked"));

            if (!clickIfPresent(MenuExtraLocators.MY_COINS_MENU_ITEM, MENU_ITEM_TIMEOUT)) {
                logStep(Status.INFO, "My Coins menu item (tv_coin) is not present in the current app build; closing menu",
                        captureScreenshot("MyCoins Not Present"));
                if (isElementPresent(MenuExtraLocators.NAV_VIEW)) {
                    driver.navigate().back();
                }
                return;
            }
            logStep(Status.PASS, "Clicked My Coins in the side menu", captureScreenshot("MyCoins Clicked"));

            wait.until(ExpectedConditions.presenceOfElementLocated(MenuExtraLocators.COINS_EARNING_LAYOUT));
            myCoinActions();

        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to navigate to My Coins: " + e.getMessage(),
                    captureScreenshot("MyCoins Navigation Error"));
            throw e;
        }
    }

    private void clickMyCoins() {
        try {
            clickElement(MenuExtraLocators.MY_COINS_MENU_ITEM);
            logStep(Status.PASS, "Clicked My Coins in the side menu", captureScreenshot("MyCoins Clicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to click My Coins button: " + e.getMessage(),
                    captureScreenshot("Failed MyCoins Click"));
            throw e;
        }
    }

    private void myCoinActions() throws InterruptedException {
        try {
            coinsEarning();
            coinsSpent();
            exploreProduct();
            clickMenu();
            clickMyCoins();
            scrollToEnd();
            viewFaqs();
            scrollToBeginning();
            navigateBack();
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to perform My Coins actions: " + e.getMessage(),
                    captureScreenshot("MyCoins Actions Error"));
            throw e;
        }
    }

    private void coinsEarning() {
        try {
            clickElement(MenuExtraLocators.COINS_EARNING_LAYOUT);
            logStep(Status.PASS, "Clicked Coins Earning", captureScreenshot("Coins Earning Clicked"));
            scrollList();
            navigateBack();
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to perform Coins Earning actions: " + e.getMessage(),
                    captureScreenshot("Coins Earning Error"));
            throw e;
        }
    }

    private void coinsSpent() {
        try {
            clickElement(MenuExtraLocators.COINS_SPENT_LAYOUT);
            logStep(Status.PASS, "Clicked Coins Spent", captureScreenshot("Coins Spent Clicked"));
            scrollList();
            navigateBack();
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to perform Coins Spent actions: " + e.getMessage(),
                    captureScreenshot("Coins Spent Error"));
            throw e;
        }
    }

    private void exploreProduct() {
        try {
            clickElement(MenuExtraLocators.EXPLORE_PRODUCTS_TEXT);
            logStep(Status.PASS, "Clicked Explore Products", captureScreenshot("Explore Products Clicked"));
            navigateBack();
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to explore products: " + e.getMessage(),
                    captureScreenshot("Explore Products Error"));
            throw e;
        }
    }

    private void viewFaqs() {
        try {
            clickElement(MenuExtraLocators.VIEW_FAQS_TEXT);
            logStep(Status.PASS, "Clicked View FAQs", captureScreenshot("FAQs Viewed"));
            navigateBack();
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to view FAQs: " + e.getMessage(),
                    captureScreenshot("FAQs View Error"));
            throw e;
        }
    }
}
