package Locators;

import org.openqa.selenium.By;

/**
 * Centralized locators for NonSubscribed, subscribedcoursemodule, MyCourses, and Video page objects.
 */
public final class CourseFlowLocators {

    private CourseFlowLocators() {
    }

    // NonSubscribed
    public static final String NON_SUBSCRIBED_COURSE_XPATH =
            "//android.widget.RelativeLayout[@resource-id=\"com.affairscloud:id/rl_price\"]/parent::*//android.widget.TextView[@resource-id=\"com.affairscloud:id/courses_title\"]";
    public static final By FIRST_NON_SUBSCRIBED_COURSE =
            By.xpath("(" + NON_SUBSCRIBED_COURSE_XPATH + ")[1]");
    public static final By BACK_ARROW_BUTTON =
            By.xpath("//android.widget.ImageView[@resource-id=\"com.affairscloud:id/ivArrowBack\"]");

    // SubscribedCourseModule
    public static final By FIRST_SUBSCRIBED_COURSE = By.xpath(
            "(//android.widget.TextView[@resource-id=\"com.affairscloud:id/tv_subscribed\"]/parent::*//android.widget.TextView[@resource-id=\"com.affairscloud:id/courses_title\"])[1]");
    public static final By FIRST_SUBJECT_COURSE = By.xpath(
            "(//androidx.recyclerview.widget.RecyclerView[@resource-id=\"com.affairscloud:id/subject_list\"]//android.widget.TextView[@resource-id=\"com.affairscloud:id/courses_title\"])[1]");
    public static final By COURSE_DETAIL_TABS = By.id("com.affairscloud:id/courses_detail_tabs");

    public static By subscribedCourseByTextContains(String text) {
        return By.xpath(
                "//androidx.recyclerview.widget.RecyclerView[@resource-id=\"com.affairscloud:id/subject_list\"]//android.widget.TextView[@resource-id=\"com.affairscloud:id/courses_title\" and contains(@text, \""
                        + text + "\")]");
    }

    // MyCourses
    public static final By MY_COURSES_TAB = By.xpath("//android.widget.FrameLayout[@content-desc=\"My Courses\"]");
    public static final By FIRST_MY_COURSE = By.xpath(
            "(//android.widget.RelativeLayout[@resource-id=\"com.affairscloud:id/root_view\"]//android.widget.TextView[@resource-id=\"com.affairscloud:id/courses_title\"])[1]");

    public static By myCourseByTextContains(String text) {
        return By.xpath(
                "//android.widget.RelativeLayout[@resource-id=\"com.affairscloud:id/root_view\"]//android.widget.TextView[@resource-id=\"com.affairscloud:id/courses_title\" and contains(@text, \""
                        + text + "\")]");
    }

    // Video
    public static final By VIDEO_TAB = By.xpath("//android.widget.LinearLayout[@content-desc=\"Videos\"]");
    public static final By FIRST_VIDEO_ITEM = By.xpath(
            "//androidx.recyclerview.widget.RecyclerView[@resource-id=\"com.affairscloud:id/videos_list\"]/android.widget.RelativeLayout[1]");
    public static final By VIDEO_TITLES = By.xpath(
            "//*[@resource-id=\"com.affairscloud:id/videos_list\"]/android.widget.RelativeLayout/child::*[@resource-id=\"com.affairscloud:id/txt_courses_title\"]");
    public static final By COURSE_DETAIL_TABS_SCROLLVIEW = By.xpath(
            "//android.widget.HorizontalScrollView[@resource-id='com.affairscloud:id/courses_detail_tabs']");
}
