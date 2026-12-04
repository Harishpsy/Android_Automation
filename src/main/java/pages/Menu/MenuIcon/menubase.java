package pages.Menu.MenuIcon;

import Locators.AuthLocators;
import Setup.Base;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class menubase extends Base {

    public menubase(AndroidDriver driver) {
        setDriver(driver);
    }

    public void clickMenu() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            WebElement menuButton = wait.until(ExpectedConditions.elementToBeClickable(AuthLocators.MENU_BUTTON));
            menuButton.click();
            logStep(Status.PASS, "Successfully clicked the Menu button", captureScreenshot("Menu_Button_Clicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Error while clicking the Menu button: " + e.getMessage(), captureScreenshot("Menu_Button_Error"));
            throw e;
        }
    }
}
