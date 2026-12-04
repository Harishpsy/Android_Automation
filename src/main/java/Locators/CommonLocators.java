package Locators;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/**
 * Shared element locators used across {@link Setup.BaseActions}.
 */
public final class CommonLocators {

    public static final By MENU_BUTTON = By.id("com.affairscloud:id/menu_btn");
    public static final By MENU_BUTTON_IMAGE = By.xpath("//android.widget.ImageButton[@resource-id='com.affairscloud:id/menu_btn']");
    public static final By BTN_BACK = By.id("com.affairscloud:id/btn_back");
    public static final By IMG_BACK_PRESS = By.xpath("//*[@resource-id=\"com.affairscloud:id/img_back_press\"]");

    public static final By IV_MORE_TAB = By.xpath("(//android.widget.ImageView[@resource-id=\"com.affairscloud:id/ivMore\"])[1]");
    public static final By IV_MORE = By.id("com.affairscloud:id/iv_more");
    public static final By MORE_BTN = By.id("com.affairscloud:id/more_btn");
    public static final By CONTENT_FIRST = By.xpath("(//*[@resource-id=\"com.affairscloud:id/content\"])[1]");

    public static final By SHARE_TEXT = By.xpath("//*[@text=\"Share\"]");
    public static final By REPORT_TEXT = By.xpath("//*[@text=\"Report\"]");
    public static final By REPORT_CHECKBOX_SECOND = By.xpath("(//*[@resource-id=\"com.affairscloud:id/cbReport\"])[2]");
    public static final By EDIT_TEXT = By.className("android.widget.EditText");

    public static final By CANCEL_TEXT = By.xpath("//*[@text=\"Cancel\"]");
    public static final By CLOSE_DESC = By.xpath("//*[@content-desc=\"Close\"]");
    public static final By TV_CANCEL = By.id("com.affairscloud:id/tv_cancel");
    public static final By TV_REPORT = By.id("com.affairscloud:id/tv_report");

    public static final By LIKE_LAYOUT = By.id("com.affairscloud:id/like_layout");
    public static final By COMMENT_LAYOUT = By.id("com.affairscloud:id/comment_layout");
    public static final By IV_SEND = By.id("com.affairscloud:id/iv_send");
    public static final By TV_REPLY_FIRST = By.xpath("(//android.widget.TextView[@resource-id=\"com.affairscloud:id/tv_replay\"])[1]");

    public static final By SCROLL_FORWARD = new AppiumBy.ByAndroidUIAutomator(
            "new UiScrollable(new UiSelector().scrollable(true)).scrollForward();");
    public static final By SCROLL_TO_END = new AppiumBy.ByAndroidUIAutomator(
            "new UiScrollable(new UiSelector().scrollable(true)).scrollToEnd(8)");
    public static final By SCROLL_TO_BEGINNING = new AppiumBy.ByAndroidUIAutomator(
            "new UiScrollable(new UiSelector().scrollable(true)).scrollToBeginning(8)");

    private CommonLocators() {
    }

    /**
     * Builds an XPath locator from a raw expression string.
     */
    public static By byXpath(String xpathExpression) {
        return By.xpath(xpathExpression);
    }
}
