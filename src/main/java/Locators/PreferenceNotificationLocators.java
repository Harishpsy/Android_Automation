package Locators;

import org.openqa.selenium.By;

/**
 * Locators for Homepage Preference and Notification flows.
 */
public final class PreferenceNotificationLocators {

    private PreferenceNotificationLocators() {
    }

    // Preference
    public static final By TOOLBAR_TITLE = By.id("com.affairscloud:id/toolbar_title");
    public static final By PREFERENCE_RAILWAY_OPTION = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/menu_title\" and @text=\"Railway\"]");
    public static final By PREFERENCE_BANK_OPTION = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/menu_title\" and @text=\"Bank & Insurance\"]");
    public static final By ADD_PREFERENCE_BUTTON = By.id("com.affairscloud:id/btn_change_preference");
    public static final By PREFERENCE_CLOSE_ICON = By.id("com.affairscloud:id/iv_close");
    public static final By SECOND_PREFERENCE_CHECKBOX = By.xpath("(//android.widget.CheckBox[@resource-id=\"com.affairscloud:id/checkbox\"])[2]");
    public static final By SAVE_PREFERENCE_BUTTON = By.id("com.affairscloud:id/btn_save_preference");

    // Notification
    public static final By NOTIFICATION_ICON = By.id("com.affairscloud:id/iv_notification");
    public static final By PROMOTION_TAB = By.xpath("//*[@resource-id=\"com.affairscloud:id/tabTitle\" and @text=\"PROMOTION\"]");
    public static final By GENERAL_TAB = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/tabTitle\" and @text=\"GENERAL\"]");
}
