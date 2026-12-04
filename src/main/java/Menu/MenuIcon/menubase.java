package Menu.MenuIcon;

import Setup.Base;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class menubase extends Base {

    private static final By MENU_BUTTON = By.xpath("//android.widget.ImageButton[@resource-id='com.affairscloud:id/menu_btn']");

    public menubase(AndroidDriver driver) {
        Base.driver = driver;
    }

    public void clickMenu() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            WebElement menuButton = wait.until(ExpectedConditions.elementToBeClickable(MENU_BUTTON));
            menuButton.click();
            logStep(Status.PASS, "Successfully clicked the Menu button", captureScreenshot("Menu_Button_Clicked"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Error while clicking the Menu button: " + e.getMessage(), captureScreenshot("Menu_Button_Error"));
            throw e;
        }
    }
}
