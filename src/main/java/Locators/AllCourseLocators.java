package Locators;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/**
 * Element locators for AllCourse modules (Filter, AllCourseTab, SubscribedCourse, NonSubscribedCourse).
 */
public final class AllCourseLocators {

    // --- AllCourseTab & Listing ---
    public static final By ALL_COURSE_TAB = By.id("com.affairscloud:id/tab_all_course");
    public static final By COURSE_TITLE = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/courses_title\"]");
    public static final By COURSE_TITLE_ID = By.id("com.affairscloud:id/courses_title");
    public static final By SUBSCRIBED_COURSE_TITLE = By.xpath(
            "(//android.widget.TextView[@resource-id=\"com.affairscloud:id/tv_subscribed\"])/parent::*//android.widget.TextView[@resource-id=\"com.affairscloud:id/courses_title\"]");
    public static final By NON_SUBSCRIBED_COURSE_TITLE = By.xpath(
            "//android.widget.RelativeLayout[@resource-id=\"com.affairscloud:id/rl_price\"]/parent::*//android.widget.TextView[@resource-id=\"com.affairscloud:id/courses_title\"]");

    // --- Filter ---
    public static final By FILTER_BUTTON = By.id("com.affairscloud:id/iv_filter");
    public static final By APPLY_FILTER_BUTTON = By.id("com.affairscloud:id/applyFilter");
    public static final By RESET_FILTER_BUTTON = By.id("com.affairscloud:id/clear_filter");
    public static final By FILTER_PRICE_TYPE = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/filter_item_tv\" and @text=\"Price Type\"]");
    public static final By FILTER_FEATURED_COURSE = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/filter_item_tv\" and @text=\"Featured Course\"]");
    public static final By FILTER_SUBJECTS = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/filter_item_tv\" and @text=\"Subjects\"]");
    public static final By FILTER_EXAMS = By.xpath("(//android.widget.RelativeLayout[@resource-id=\"com.affairscloud:id/cl_parent\"])[5]");
    public static final By FILTER_TAGS = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/filter_item_tv\" and @text=\"Tags\"]");
    public static final By FILTER_DATES = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/filter_item_tv\" and @text=\"Date\"]");
    public static final By FILTER_FREE_RADIO = By.xpath("//android.widget.CheckBox[@resource-id=\"com.affairscloud:id/rb_filter\" and @text=\"Free\"]");
    public static final By FILTER_PAID_RADIO = By.xpath("//android.widget.CheckBox[@resource-id=\"com.affairscloud:id/rb_filter\" and @text=\"Paid\"]");
    public static final By FILTER_YES_RADIO = By.xpath("//android.widget.CheckBox[@resource-id=\"com.affairscloud:id/rb_filter\" and @text=\"Yes\"]");
    public static final By FILTER_NO_RADIO = By.xpath("//android.widget.CheckBox[@resource-id=\"com.affairscloud:id/rb_filter\" and @text=\"No\"]");
    public static final By FILTER_BANK_PO = By.xpath("//android.widget.CheckBox[@resource-id=\"com.affairscloud:id/cb_filter\" and @text=\"Bank PO\"]");
    public static final By FILTER_BANK_CLERK = By.xpath("//android.widget.CheckBox[@resource-id=\"com.affairscloud:id/cb_filter\" and @text=\"Bank Clerk\"]");
    public static final By FILTER_INSURANCE = By.xpath("//android.widget.CheckBox[@resource-id=\"com.affairscloud:id/cb_filter\" and @text=\"Insurance\"]");
    public static final By FILTER_DAILY_CHECKBOX = By.xpath("//android.widget.CheckBox[@resource-id=\"com.affairscloud:id/cb_filter\" and @text=\"Daily\"]");
    public static final By FILTER_SEARCH_INPUT = By.xpath("//android.widget.EditText[@resource-id=\"com.affairscloud:id/et_search\"]");
    public static final By FILTER_SEARCHED_TAG = By.xpath("//android.view.ViewGroup[@resource-id=\"com.affairscloud:id/cl_multi\"]");
    public static final By FILTER_FROM_DATE = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/frm_date\" and @text=\"Select From Date\"]");
    public static final By FILTER_TO_DATE = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/frm_date\" and @text=\"Select To Date\"]");
    public static final By FILTER_DATE_ONE = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"1\")");
    public static final By FILTER_DATE_TWO = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"2\")");
    public static final By DIALOG_OK_BUTTON = By.xpath("//android.widget.Button[@resource-id=\"android:id/button1\"]");

    // --- PathTab & PathNonSubscribed ---
    public static final By PATH_TITLE = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/tv_title\"]");
    public static final By PATH_TAB = By.xpath("//android.widget.LinearLayout[@content-desc=\"Path\"]");
    public static final By PATH_SUB_ITEM = By.xpath("(//android.widget.TextView[@resource-id=\"com.affairscloud:id/tv_name\"])[1]");
    public static final By PATH_THREE_DOTS = By.xpath("//android.widget.ImageView[@resource-id=\"com.affairscloud:id/ivMoreOption\"]");
    public static final By PATH_EBOOK_ITEM = By.xpath("(//android.widget.FrameLayout[@resource-id=\"com.affairscloud:id/cv_path_frequent\"]/following::*[@text = \"Ebook\"])[1]");
    public static final By PATH_ARTICLE_ITEM = By.xpath("(//android.widget.FrameLayout[@resource-id=\"com.affairscloud:id/cv_path_frequent\"]/following::*[@text = \"Article\"])[1]");
    public static final By PATH_BACK_ARROW = By.xpath("//android.widget.ImageView[@resource-id=\"com.affairscloud:id/ivArrowBack\"]");
    public static final By PATH_SMOOTH_SCROLL = new AppiumBy.ByAndroidUIAutomator(
            "new UiScrollable(new UiSelector().scrollable(true)).setSwipeDeadZonePercentage(0.2).scrollForward(30);");

    // --- ArticleTab ---
    public static final By ARTICLES_TAB = By.xpath("//android.widget.LinearLayout[@content-desc=\"Articles\"]");
    public static final By FIRST_COURSE_ARTICLE = By.xpath(
            "//androidx.recyclerview.widget.RecyclerView[@resource-id=\"com.affairscloud:id/article_list\"]/android.widget.RelativeLayout[1]/child::*[@resource-id=\"com.affairscloud:id/courses_title\"]");
    public static final By ARTICLE_DETAIL_TITLE = By.id("com.affairscloud:id/title");
    public static final By COURSE_ARTICLE_TITLES = By.xpath(
            "//androidx.recyclerview.widget.RecyclerView[@resource-id=\"com.affairscloud:id/article_list\"]/android.widget.RelativeLayout/child::*[@resource-id=\"com.affairscloud:id/courses_title\"]");

    // --- DetailsTab ---
    public static final By DETAILS_TAB = By.xpath("//android.widget.LinearLayout[@content-desc=\"Details\"]");
    public static final By DETAILS_EMAIL_BUTTON = By.xpath("//android.widget.ImageView[@resource-id=\"com.affairscloud:id/iv_email\"]");
    public static final By DETAILS_QUESTION_FIELD = By.xpath("//android.widget.EditText[@resource-id=\"com.affairscloud:id/et_question\"]");
    public static final By DETAILS_SEND_BUTTON = By.xpath("//android.widget.Button[@resource-id=\"com.affairscloud:id/btn_send\"]");
    public static final By DETAILS_CANCEL_BUTTON = By.id("com.affairscloud:id/image_alert");
    public static final By DETAILS_MESSAGE_BUTTON = By.xpath("//android.widget.ImageView[@resource-id=\"com.affairscloud:id/iv_msg\"]");
    public static final By DETAILS_PHONE_BUTTON = By.xpath("//android.widget.ImageView[@resource-id=\"com.affairscloud:id/iv_call\"]");
    public static final By DETAILS_FAQ_PLUS_ICON = By.xpath("(//android.widget.ImageView[@resource-id=\"com.affairscloud:id/iv_plus\"])[1]");

    // --- QuizzesTab ---
    public static final By QUIZZES_TAB = By.xpath("//android.widget.LinearLayout[@content-desc=\"Quizzes\"]");
    public static final By QUIZ_TITLE = By.xpath(
            "(//*[@resource-id=\"com.affairscloud:id/rlPublishedLayout\"])/child::*//android.widget.TextView[@resource-id=\"com.affairscloud:id/tvMockTestTittle\"]");
    public static final By QUIZ_UNATTEMPTED_FILTER = AppiumBy.id("com.affairscloud:id/quizUnAttempt");
    public static final By QUIZ_PAUSED_FILTER = AppiumBy.id("com.affairscloud:id/quizPause");
    public static final By FIRST_COURSE_CARD_TITLE = By.xpath("(//*[@resource-id='com.affairscloud:id/courses_title'])[1]");
    public static final By QUIZ_FIRST_TITLE = By.xpath(
            "(//*[@resource-id='com.affairscloud:id/rlPublishedLayout']//*[@resource-id='com.affairscloud:id/tvMockTestTittle'])[1]");
    public static final By QUIZ_FIRST_ROW = By.xpath("(//*[@resource-id='com.affairscloud:id/rlPublishedLayout'])[1]");
    public static final By QUIZ_INSTRUCTIONS_CLOSE = AppiumBy.id("com.affairscloud:id/iv_close");
    public static final By QUIZ_FIRST_OPTION = By.xpath("(//*[@resource-id='com.affairscloud:id/rl_options'])[1]");
    public static final By QUIZ_PAUSE_BUTTON = AppiumBy.id("com.affairscloud:id/btn_submit");
    public static final By QUIZ_GRID_BUTTON = AppiumBy.id("com.affairscloud:id/iv_solution");
    public static final By QUIZ_LEAVE_CONFIRM = AppiumBy.id("com.affairscloud:id/leave_quiz");
    public static final By QUIZ_DRAWER_SUBMIT = By.xpath("//*[@text='SUBMIT' or @text='Submit']");
    public static final By QUIZ_SUBMIT_OK = AppiumBy.id("com.affairscloud:id/tv_ok");
    public static final By QUIZ_VIEW_SOLUTION = AppiumBy.id("com.affairscloud:id/tvViewSolution");

    public static By quizByTitle(String title) {
        return By.xpath("//*[@resource-id='com.affairscloud:id/tvMockTestTittle' and @text='" + title + "']");
    }

    // --- FreeTab ---
    public static final By FREE_TAB = By.xpath("//android.widget.LinearLayout[@content-desc=\"Free\"]");
    public static final By FREE_ARTICLE = By.xpath(
            "//*[@resource-id=\"com.affairscloud:id/rvFreeContentInPaid\"]/android.widget.RelativeLayout/child::*//android.widget.ImageView[@resource-id=\"com.affairscloud:id/img_article\"][1]");
    public static final By FREE_EBOOK = By.xpath(
            "(//androidx.recyclerview.widget.RecyclerView[@resource-id=\"com.affairscloud:id/rvFreeContentInPaid\"]/android.widget.RelativeLayout/child::*//android.widget.ImageView[@resource-id=\"com.affairscloud:id/img_blur_image\"])[1]");
    public static final By FREE_THREE_DOTS = By.xpath("//android.widget.ImageView[@resource-id=\"com.affairscloud:id/more\"]");

    // --- SubscribeNow ---
    public static final By SUBSCRIBE_NOW_BUTTON = By.xpath("//android.widget.Button[@resource-id=\"com.affairscloud:id/btn_subscrib\"]");
    public static final By SUBSCRIBE_CLOSE_ICON = By.id("com.affairscloud:id/iv_close");
    public static final By COUPON_INPUT = By.id("com.affairscloud:id/et_enterCoupon");
    public static final By COUPON_EDIT_TEXT = By.xpath("//android.widget.EditText[@resource-id=\"com.affairscloud:id/et_enterCoupon\"]");
    public static final By COUPON_APPLY_BUTTON = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/tv_apply\"]");
    public static final By BUY_NOW_BUTTON = By.id("com.affairscloud:id/btn_buy");
    public static final By RAZORPAY_BACK_BUTTON = By.xpath("//android.widget.Button[@text=\"Go back\"]");
    public static final By CONTINUE_PAYMENT_BUTTON = By.xpath("//android.widget.Button[@text=\"Continue to payment\"]");
    public static final By YES_EXIT_BUTTON = By.xpath("//android.widget.Button[@text=\"Yes, exit\"]");
    public static final By PAYMENT_DISMISS_BUTTON = By.xpath("//android.widget.Button[@resource-id=\"com.affairscloud:id/btn_continue\"]");

    private AllCourseLocators() {
    }

    /**
     * Returns the locator for a filter checkbox with the given label text.
     */
    public static By filterCheckboxByText(String text) {
        return By.xpath("//android.widget.CheckBox[@resource-id=\"com.affairscloud:id/cb_filter\" and @text=\"" + text + "\"]");
    }

    /**
     * Returns the locator for a Path sub-tab with the given content description.
     */
    public static By pathTabByDesc(String tabName) {
        return By.xpath(String.format("//android.widget.LinearLayout[@content-desc=\"%s\"]", tabName));
    }

    /**
     * Builds an XPath locator from a raw expression string.
     */
    public static By byXpath(String xpathExpression) {
        return By.xpath(xpathExpression);
    }
}
