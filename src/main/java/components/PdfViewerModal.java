package components;

import config.ConfigLoader;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import pages.BasePage;

import java.time.Duration;

/**
 * Reusable component for handling in-app and external PDF viewer navigation.
 */
public class PdfViewerModal extends BasePage {

    private static final By IN_APP_BACK_ARROW = By.id("com.affairscloud:id/ivArrowBack");

    public PdfViewerModal(AndroidDriver driver) {
        super(driver);
    }

    public boolean isExternalViewerOpen() {
        String appPackage = ConfigLoader.get("appPackage", "com.affairscloud");
        return driver != null && !appPackage.equals(driver.getCurrentPackage());
    }

    public void returnToApp() {
        String appPackage = ConfigLoader.get("appPackage", "com.affairscloud");
        if (driver == null) {
            return;
        }
        if (appPackage.equals(driver.getCurrentPackage())) {
            clickIfPresent(IN_APP_BACK_ARROW, Duration.ofSeconds(2));
            return;
        }
        for (int i = 0; i < 3; i++) {
            driver.navigate().back();
            if (appPackage.equals(driver.getCurrentPackage())) {
                return;
            }
        }
        driver.activateApp(appPackage);
    }
}
