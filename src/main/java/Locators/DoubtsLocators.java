package Locators;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/**
 * Centralized Appium/Selenium locators for all Doubts module page objects.
 */
public final class DoubtsLocators {

    private DoubtsLocators() {
    }

    // --- Doubt (Footer Tab) ---
    public static final By DOUBTS_FOOTER_TAB = By.xpath("//android.widget.FrameLayout[@content-desc=\"Doubts\"]");

    // --- CreatingDoubt ---
    public static final By DOUBT_INPUT_FIELD = By.xpath("//android.widget.EditText[@resource-id=\"com.affairscloud:id/et_post\"]");
    public static final By CLOSE_ICON = By.xpath("//android.widget.ImageView[@resource-id=\"com.affairscloud:id/image_alert\"]");
    public static final By SUBJECT_BUTTON = By.id("com.affairscloud:id/btnSubjects");
    public static final By EXAM_BUTTON = By.id("com.affairscloud:id/btnExams");
    public static final By COURSE_SEARCH_FIELD = By.id("com.affairscloud:id/et_course");
    public static final By COURSE_TITLE = By.xpath("//android.widget.RelativeLayout[@resource-id=\"com.affairscloud:id/root_view\"]/child::*[@resource-id=\"com.affairscloud:id/courses_title\"]");
    public static final By CANCEL_BUTTON = By.xpath("//android.widget.Button[@resource-id=\"android:id/button2\"]");
    public static final By CONFIRM_BUTTON = By.xpath("//android.widget.Button[@resource-id=\"android:id/button1\"]");
    public static final By QUESTION_FIELD = By.xpath("//android.widget.EditText[@resource-id=\"com.affairscloud:id/et_question\"]");
    public static final By ADD_IMAGE_BUTTON = By.id("com.affairscloud:id/tvAddImage");
    public static final By GALLERY_OPTION = By.xpath("//android.widget.TextView[@resource-id=\"android:id/text1\" and (@text=\"Choose from gallery\" or @text=\"Gallery\")]");
    public static final By PERMISSION_ALLOW_ALL_BUTTON = By.id("com.android.permissioncontroller:id/permission_allow_all_button");
    public static final By PERMISSION_ALLOW_BUTTON = By.id("com.android.permissioncontroller:id/permission_allow_button");
    public static final By PHOTO_PICKER_FIRST_PHOTO = By.xpath("(//android.view.View[@clickable=\"true\" and .//android.view.View[starts-with(@content-desc, \"Photo\")]])[1]");
    public static final By PHOTO_PICKER_FALLBACK_THUMBNAIL = By.xpath("(//androidx.compose.ui.platform.ComposeView//android.view.View[@clickable=\"true\" and @long-clickable=\"true\"])[1]");
    public static final By CROP_BUTTON = By.xpath("//android.widget.Button[@resource-id=\"com.affairscloud:id/crop_image_menu_crop\"]");
    public static final By DELETE_IMAGE_BUTTON = By.xpath("//android.widget.ImageView[@resource-id=\"com.affairscloud:id/img_delete\"]");
    public static final By NEXT_BUTTON = By.id("com.affairscloud:id/nextButton");
    public static final By RULES_LINK = By.id("com.affairscloud:id/tv_rules");
    public static final By ANY_BACK_BUTTON = By.xpath("//*[@resource-id=\"com.affairscloud:id/img_back_press\" or @resource-id=\"com.affairscloud:id/btn_back\"]");

    // --- DoubtFilter ---
    public static final By FILTER_BUTTON = By.xpath("//android.widget.ImageView[@resource-id=\"com.affairscloud:id/iv_filter\"]");
    public static final By FILTER_SUBJECT_RADIO = By.xpath("//android.widget.RadioButton[@resource-id=\"com.affairscloud:id/rbSubject\"]");
    public static final By FILTER_EXAM_RADIO = By.xpath("//android.widget.RadioButton[@resource-id=\"com.affairscloud:id/rbExam\"]");
    public static final By FILTER_ALL_RADIO = By.xpath("//android.widget.RadioButton[@resource-id=\"com.affairscloud:id/rbAll\"]");
    public static final By FILTER_COURSE_BUTTON = By.xpath("//android.widget.RelativeLayout[@resource-id=\"com.affairscloud:id/root_view\"]/child::*//android.widget.TextView[@resource-id=\"com.affairscloud:id/courses_title\" and @text=\"Mock Test testing Exam Course\"]");
    public static final By FILTER_SEARCH_FIELD = By.xpath("//android.widget.EditText[@resource-id=\"com.affairscloud:id/etSearchText\"]");
    public static final By FILTER_CANCEL_COURSE = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/tvCourseTitle\"]");
    public static final By FILTER_CLOSE_BUTTON = By.xpath("//android.widget.ImageView[@resource-id=\"com.affairscloud:id/ivCloseBtn\"]");

    // --- AllDoubts ---
    public static final By FIRST_ANSWER_INPUT = By.xpath("(//android.widget.EditText[@resource-id=\"com.affairscloud:id/et_answer\"])[1]");
    public static final By ANSWER_INPUT = By.xpath("//android.widget.EditText[@resource-id=\"com.affairscloud:id/et_answer\"]");
    public static final By REPLY_COMMENT_INPUT = By.xpath("//android.widget.EditText[@resource-id=\"com.affairscloud:id/tv_write_comment\"]");
    public static final By CAMERA_BUTTON = By.xpath("//android.widget.ImageView[@resource-id=\"com.affairscloud:id/iv_camera\"]");
    public static final By SEND_ANSWER_BUTTON = By.xpath("//android.widget.ImageView[@resource-id=\"com.affairscloud:id/img_send\"]");
    public static final By SEND_REPLY_BUTTON = By.xpath("//android.widget.ImageView[@resource-id=\"com.affairscloud:id/iv_send\"]");
    public static final By POST_DESCRIPTION = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/txt_post_description\"]");
    public static final By FIRST_LIKE_BUTTON = By.xpath("(//*[@resource-id=\"com.affairscloud:id/iv_likes\"])[1]");
    public static final By FIRST_REPLY_BUTTON = By.xpath("(//*[@resource-id=\"com.affairscloud:id/txt_reply\"])[1]");
    public static final By LIKE_SCROLL_TARGET = AppiumBy.androidUIAutomator(
            "new UiScrollable(new UiSelector().scrollable(true).instance(0)).scrollIntoView(new UiSelector().resourceId(\"com.affairscloud:id/iv_likes\").instance(0))");
    public static final By REPLY_SCROLL_TARGET = AppiumBy.androidUIAutomator(
            "new UiScrollable(new UiSelector().scrollable(true).instance(0)).scrollIntoView(new UiSelector().resourceId(\"com.affairscloud:id/txt_reply\").instance(0))");
    public static final By SHARE_BUTTON = By.xpath("//android.widget.ImageView[@resource-id=\"com.affairscloud:id/img_share\"]");
    public static final By FIRST_FOLLOW_BUTTON = By.xpath("(//android.widget.ImageView[@resource-id=\"com.affairscloud:id/iv_follow\"])[1]");
    public static final By FIRST_MORE_BUTTON = By.xpath("(//android.widget.ImageButton[@resource-id=\"com.affairscloud:id/more_btn\"])[1]");

    // --- Shared Tabs / Lists (MyDoubts, MyAnswer, Followed, Points) ---
    public static final By MY_DOUBTS_TAB = By.xpath("//android.widget.LinearLayout[@content-desc=\"My Doubts\"]");
    public static final By MY_ANSWERED_TAB = By.xpath("//android.widget.LinearLayout[@content-desc=\"My Answered\"]");
    public static final By FOLLOWED_TAB = By.xpath("//android.widget.LinearLayout[@content-desc=\"Followed\"]");
    public static final By POINTS_TAB = By.xpath("//android.widget.LinearLayout[@content-desc=\"Points\"]");
    public static final By NO_POST_CONTAINER = By.xpath("//android.widget.RelativeLayout[@resource-id=\"com.affairscloud:id/rl_mypost\"]");
    public static final By DOUBT_USER_NAME = By.xpath("//android.widget.RelativeLayout[@resource-id=\"com.affairscloud:id/user_details\"]/child::*//android.widget.TextView[@resource-id=\"com.affairscloud:id/txt_user_name\"]");
    public static final By POINTS_BACK_BUTTON = By.xpath("//android.widget.ImageButton[@resource-id=\"com.affairscloud:id/img_back_press\"]");
    public static final By POST_TABS_CONTAINER = By.xpath("//android.widget.HorizontalScrollView[@resource-id=\"com.affairscloud:id/post_tabs\"]/android.widget.LinearLayout");
}
