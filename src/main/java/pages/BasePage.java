package pages;

import Setup.BaseActions;
import io.appium.java_client.android.AndroidDriver;

/**
 * Base class for fluent Page Objects, inheriting shared waits, navigation, and reporting helpers.
 */
public class BasePage extends BaseActions {

    public BasePage(AndroidDriver driver) {
        super(driver);
    }
}
