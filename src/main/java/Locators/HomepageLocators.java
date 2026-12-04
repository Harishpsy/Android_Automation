package Locators;

import org.openqa.selenium.By;

/**
 * Centralized UI locators for Homepage sections (Articles, Ebooks, PreferenceBanner).
 */
public final class HomepageLocators {

    private HomepageLocators() {
    }

    public static final By HOMEPAGE_ARTICLE_ITEM = By.xpath(
            "//android.widget.TextView[contains(@text, 'Article')][1]//following::*[@resource-id='com.affairscloud:id/iv_article'][1]");

    public static final By HOMEPAGE_EBOOK_ITEM = By.xpath(
            "//android.widget.TextView[contains(@text, 'Ebook')][1]//following::*[@resource-id='com.affairscloud:id/iv_article'][1]");

    public static final By PREFERENCE_BANNER_IMAGE = By.xpath(
            "//android.widget.ImageView[@resource-id='com.affairscloud:id/image_cover']");

    public static final By ARTICLE_DETAIL_TITLE = By.id("com.affairscloud:id/title");
    public static final By ARTICLE_DETAIL_WEBVIEW = By.className("android.webkit.WebView");
}
