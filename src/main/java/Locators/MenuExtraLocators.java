package Locators;

import org.openqa.selenium.By;

/**
 * Locators for MyNotes, myCoin, myPoints, and contactUs menu flows.
 */
public final class MenuExtraLocators {

    private MenuExtraLocators() {
    }

    // Shared side drawer
    public static final By NAV_VIEW = By.id("com.affairscloud:id/nav_view");

    // MyNotes
    public static final By MY_NOTES_MENU_ITEM = By.id("com.affairscloud:id/item_my_notes");
    public static final By MY_NOTES_NO_DATA = By.xpath("//*[@resource-id=\"com.affairscloud:id/no_data\"]");

    // myCoin
    public static final By MY_COINS_MENU_ITEM = By.id("com.affairscloud:id/tv_coin");
    public static final By COINS_EARNING_LAYOUT = By.xpath("//android.widget.RelativeLayout[@resource-id=\"com.affairscloud:id/rl_coinsearning\"]");
    public static final By COINS_SPENT_LAYOUT = By.xpath("//android.widget.RelativeLayout[@resource-id=\"com.affairscloud:id/rl_coinsspend\"]");
    public static final By EXPLORE_PRODUCTS_TEXT = By.xpath("//android.widget.TextView[@text=\"EXPLORE PRODUCTS\"]");
    public static final By VIEW_FAQS_TEXT = By.xpath("//android.widget.TextView[@text=\"VIEW FAQs\"]");

    // myPoints
    public static final By MY_POINTS_MENU_ITEM = By.id("com.affairscloud:id/tv_point");
    public static final By VIEW_EARNED_POINTS = By.id("com.affairscloud:id/tv_view_earn_points");
    public static final By POINTS_BACK_BUTTON = By.id("com.affairscloud:id/iv_back");
    public static final By POINTS_DATE_TEXT = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/tv_date\"]");

    // contactUs
    public static final By CONTACT_US_MENU_ITEM = By.id("com.affairscloud:id/tv_contact_us");
    public static final By CONTACT_US_INPUT = By.id("com.affairscloud:id/et_contactus");
    public static final By CONTACT_US_SUBMIT_BUTTON = By.id("com.affairscloud:id/btn_submit_ct");
}
