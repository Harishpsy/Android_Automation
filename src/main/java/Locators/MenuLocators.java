package Locators;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/**
 * Centralized UI locators for Menu modules (MyEbooks, MyNotes sub-modules,
 * AppSettings, Profile, AllCourse, MyPurchase, MyCourse, InviteFriends, and AboutUs).
 */
public final class MenuLocators {

    private MenuLocators() {
    }

    // My Ebooks
    public static final By MY_EBOOKS_MENU_ITEM = AppiumBy.id("com.affairscloud:id/item_my_ebooks");
    public static final By EBOOK_EMPTY_DATA = AppiumBy.id("com.affairscloud:id/tv_empty_data");
    public static final By EBOOK_LIST_TITLES = By.xpath("//android.widget.RelativeLayout[@resource-id=\"com.affairscloud:id/root_rl\"]/*[@resource-id=\"com.affairscloud:id/details_rl\"]/*[@resource-id=\"com.affairscloud:id/tv_sub_courses_title\"]");
    public static final By FIRST_EBOOK_CARD = By.xpath("(//android.widget.RelativeLayout[@resource-id=\"com.affairscloud:id/root_rl\"])[1]");
    public static final By EBOOK_ROOT_ITEM = By.xpath("//android.widget.RelativeLayout[@resource-id=\"com.affairscloud:id/root_rl\"]");
    public static final By FIRST_EBOOK_TITLE_BEFORE = By.xpath("(//android.widget.RelativeLayout[@resource-id=\"com.affairscloud:id/details_rl\"])[1]/*[@resource-id=\"com.affairscloud:id/tv_courses_title\"]");
    public static final By EBOOK_TITLE_AFTER = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/ebook_title\"]");
    public static final By EBOOK_DOWNLOAD_BUTTON = By.xpath("(//android.widget.ImageButton[@content-desc=\"Download\"])[1]");
    public static final By EBOOK_READ_BUTTON = By.id("com.affairscloud:id/btn_read");
    public static final By PDF_VIEW = By.xpath("//android.widget.RelativeLayout[@resource-id=\"com.affairscloud:id/pdfView\"]");
    public static final By PDF_VIEW_ID = AppiumBy.id("com.affairscloud:id/pdfView");
    public static final By PDF_ORIENTATION_BUTTON = AppiumBy.id("com.affairscloud:id/orientation");
    public static final By PDF_MORE_BUTTON = AppiumBy.id("com.affairscloud:id/ivMore");
    public static final By PDF_SHARE_TITLE = AppiumBy.id("com.affairscloud:id/title");
    public static final By ANDROID_CANCEL_BUTTON = AppiumBy.id("android:id/button2");
    public static final By PDF_BACK_ARROW = AppiumBy.id("com.affairscloud:id/ivArrowBack");

    // My Notes - Article Module
    public static final By NOTES_ARTICLE_CARD = By.id("com.affairscloud:id/card_view_article");
    public static final By NOTES_ARTICLE_COURSE_TITLE = By.xpath("//*[@resource-id=\"com.affairscloud:id/card_view_article\"]//child::*[@resource-id=\"com.affairscloud:id/user_details\"][1]");
    public static final By NOTES_ARTICLE_ITEM = By.xpath("(//*[@resource-id=\"com.affairscloud:id/courses_type\"])[1]");
    public static final By NOTES_ARTICLE_TITLE_BEFORE = By.xpath("(//*[@resource-id=\"com.affairscloud:id/iv_article\"])[1]//following::*[@resource-id=\"com.affairscloud:id/courses_title\"]");
    public static final By NOTES_ARTICLE_TITLE_AFTER = By.id("com.affairscloud:id/title");

    // My Notes - Video Module
    public static final By NOTES_VIDEO_CARD = By.id("com.affairscloud:id/card_view_videos");
    public static final By NOTES_VIDEO_PLAY_BUTTON = By.xpath("//*[@resource-id=\"com.affairscloud:id/play\"]");
    public static final By NOTES_VIDEO_COURSE_TITLE = By.xpath("//*[@resource-id=\"com.affairscloud:id/llCourseTittle\"]");

    // My Notes - Quiz Module
    public static final By NOTES_QUIZ_CARD = By.id("com.affairscloud:id/card_view_quiz");
    public static final By NOTES_QUIZ_COURSE_TITLE = By.xpath("//*[@resource-id=\"com.affairscloud:id/card_view_quiz\"]//child::*[@resource-id=\"com.affairscloud:id/user_name\"][1]");
    public static final By NOTES_QUIZ_TITLE_BEFORE = By.xpath("(//*[@resource-id=\"com.affairscloud:id/quiz\"])//following::*[@resource-id=\"com.affairscloud:id/courses_title\"]");
    public static final By NOTES_START_QUIZ_BUTTON = By.xpath("(//*[@resource-id=\"com.affairscloud:id/btn_start_quiz\"])[1]");

    // App Settings
    public static final By APP_SETTINGS_ITEM = By.id("com.affairscloud:id/item_app_setting");
    public static final By NOTIFICATION_TOGGLE = By.xpath("//*[@resource-id=\"com.affairscloud:id/rl_notification\"]//child::*[@resource-id=\"com.affairscloud:id/tg_notification\"]");
    public static final By NOTIFICATION_SOUND_TOGGLE = By.xpath("//*[@resource-id=\"com.affairscloud:id/rl_notification_sound\"]//child::*[@resource-id=\"com.affairscloud:id/tg_notification_sound\"]");
    public static final By TERMS_LINK = By.id("com.affairscloud:id/tv_terms");
    public static final By PRIVACY_LINK = By.id("com.affairscloud:id/tv_privacy");
    public static final By LOGOUT_BUTTON = By.id("com.affairscloud:id/tv_logout");

    // Profile
    public static final By NAV_USER_FIRST_NAME = By.id("com.affairscloud:id/nav_user_first_name");
    public static final By NAV_EMAIL = By.id("com.affairscloud:id/nav_email");
    public static final By PROFILE_EDIT_BUTTON = By.id("com.affairscloud:id/iv_edit");
    public static final By PROFILE_CANCEL_BUTTON = By.id("com.affairscloud:id/btn_cancel");
    public static final By PROFILE_SUBMIT_BUTTON = By.id("com.affairscloud:id/btn_submit");
    public static final By PROFILE_BACK_BUTTON = By.id("com.affairscloud:id/btn_back");
    public static final By PROFILE_FIRST_NAME_INPUT = By.xpath("//android.widget.EditText[@resource-id=\"com.affairscloud:id/et_first_name\"]");
    public static final By PROFILE_LAST_NAME_INPUT = By.xpath("//android.widget.EditText[@resource-id=\"com.affairscloud:id/et_last_name\"]");
    public static final By PROFILE_MOBILE_INPUT = By.xpath("//android.widget.EditText[@resource-id=\"com.affairscloud:id/et_mobile_number\"]");
    public static final By PROFILE_LOCATION_INPUT = By.xpath("//android.widget.AutoCompleteTextView[@resource-id=\"com.affairscloud:id/et_location\"]");
    public static final By PROFILE_STATE_FIELD = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/et_state\"]");

    // All Course & My Course (Side Menu)
    public static final By ALL_COURSES_ITEM = By.id("com.affairscloud:id/item_all_courses");
    public static final By MY_COURSES_ITEM = By.id("com.affairscloud:id/item_my_courses");
    public static final By MENU_PAGE_BACK_BUTTON = By.id("com.affairscloud:id/img_back_press");

    // My Purchase
    public static final By MY_PURCHASE_BUTTON = By.id("com.affairscloud:id/tv_my_purchase");
    public static final By NOTIFICATION_ICON = By.id("com.affairscloud:id/iv_notification");
    public static final By PROMOTION_TAB = By.xpath("//*[@resource-id=\"com.affairscloud:id/tabTitle\" and @text=\"PROMOTION\"]");
    public static final By GENERAL_TAB = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/tabTitle\" and @text=\"GENERAL\"]");

    // Invite Friends & About Us
    public static final By INVITE_FRIENDS_BUTTON = By.id("com.affairscloud:id/tv_invite_friends");
    public static final By ABOUT_US_BUTTON = By.id("com.affairscloud:id/tv_about_us");

    /**
     * Builds a UiScrollable locator to scroll an item containing the given text into view.
     *
     * @param text text substring to scroll into view
     * @return AndroidUIAutomator By locator
     */
    public static By scrollToText(String text) {
        return new AppiumBy.ByAndroidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().textContains(\"" + text + "\"))");
    }
}
