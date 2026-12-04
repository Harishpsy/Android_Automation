package Locators;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/**
 * Centralized UI locators for the Subscribed Course E-Books tab.
 */
public final class EbookTabLocators {

    private EbookTabLocators() {
    }

    public static final By EBOOKS_TAB = By.xpath("//android.widget.LinearLayout[@content-desc=\"E-Books\"]");
    public static final By EBOOKS_TAB_FALLBACK = By.xpath(
            "//*[contains(@content-desc, \"E-Book\") or contains(@text, \"E-Book\") or contains(@content-desc, \"Ebook\") or contains(@text, \"Ebook\")]");
    public static final By EBOOK_TITLES = By.xpath(
            "//androidx.recyclerview.widget.RecyclerView[@resource-id=\"com.affairscloud:id/ebooks_list\"]/android.widget.RelativeLayout/child::*[@resource-id=\"com.affairscloud:id/txt_courses_title\"]");
    public static final By FIRST_EBOOK_TITLE = By.xpath(
            "(//androidx.recyclerview.widget.RecyclerView[@resource-id=\"com.affairscloud:id/ebooks_list\"]/android.widget.RelativeLayout)[1]/child::*[@resource-id=\"com.affairscloud:id/txt_courses_title\"]");
    public static final By EBOOK_DETAIL_TITLE = By.id("com.affairscloud:id/title");
    public static final By COURSE_DETAIL_TABS_SCROLLVIEW = By.xpath(
            "//android.widget.HorizontalScrollView[@resource-id='com.affairscloud:id/courses_detail_tabs']");
    public static final By SCROLL_FORWARD = new AppiumBy.ByAndroidUIAutomator(
            "new UiScrollable(new UiSelector().scrollable(true)).scrollForward();");
}
