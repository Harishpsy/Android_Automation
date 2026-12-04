package LoginPage;

import Setup.Base;
import com.aventstack.extentreports.Status;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends Base {

    private static final By MENU_BUTTON = By.xpath("//android.widget.ImageButton[@resource-id='com.affairscloud:id/menu_btn']");
    private static final By LOGIN_BUTTON = By.id("com.affairscloud:id/btn_login");
    private static final By GOOGLE_ACCOUNT_CONTAINER = new AppiumBy.ByAndroidUIAutomator(
            "new UiSelector().resourceId(\"com.google.android.gms:id/container\").instance(0)"
    );

    public LoginPage(AndroidDriver driver) {
        Base.driver = driver;
    }

    public void loginWithGoogle() {
        try {
            logStep(Status.INFO, "Starting Google login process", null);

            // If already logged in (e.g., noReset=true), skip login flow
            if (isElementVisible(MENU_BUTTON, Duration.ofSeconds(5))) {
                logStep(Status.PASS, "User is already logged in (home screen visible)", captureScreenshot("Already_Logged_In"));
                return;
            }

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(LOGIN_BUTTON));
            loginButton.click();
            logStep(Status.PASS, "Successfully clicked the login with Google button", captureScreenshot("Login_Button_Click"));

            WebElement accountOption = wait.until(ExpectedConditions.elementToBeClickable(GOOGLE_ACCOUNT_CONTAINER));
            accountOption.click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(MENU_BUTTON));
            logStep(Status.PASS, "Google login process completed successfully", captureScreenshot("Login_Completed_Successfully"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Google login failed: " + e.getMessage(), captureScreenshot("Google_Login_Failed"));
            throw new RuntimeException("Google login failed: " + e.getMessage(), e);
        }
    }

    private boolean isElementVisible(By locator, Duration timeout) {
        try {
            new WebDriverWait(driver, timeout).until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
