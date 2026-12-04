package Locators;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/**
 * Locators for LoginPage, Logout, and menubase authentication/navigation flows.
 */
public final class AuthLocators {

    private AuthLocators() {
    }

    // Shared home/menu locators
    public static final By MENU_BUTTON = By.xpath("//android.widget.ImageButton[@resource-id='com.affairscloud:id/menu_btn']");
    public static final By NAV_VIEW = By.id("com.affairscloud:id/nav_view");

    // LoginPage
    public static final By LOGIN_BUTTON = By.id("com.affairscloud:id/btn_login");
    public static final By GOOGLE_ACCOUNT_CONTAINER = new AppiumBy.ByAndroidUIAutomator(
            "new UiSelector().resourceId(\"com.google.android.gms:id/container\").instance(0)"
    );

    // Logout
    public static final By LOGOUT_ROW = By.id("com.affairscloud:id/rl_logout");
    public static final By LOGOUT_TEXT = By.id("com.affairscloud:id/tv_logout");
}
