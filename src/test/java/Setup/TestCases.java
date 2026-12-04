package Setup;

// Import all necessary page object classes
import pages.AllCourse.AllCourseTab.AllCourseActions;
import pages.AllCourse.AllCourseTab.allCourseTab;
import pages.AllCourse.Filter.filter;
import pages.AllCourse.NonSubscribedCourse.NonSubscribedCourseAction.NonSubscribed;
import pages.AllCourse.SubscribedAndNonSubscribed.SubscribedAndNonSubscribed;
import pages.AllCourse.SubscribedCourse.ArticleTab.Article;
import pages.AllCourse.SubscribedCourse.CourseAction.subscribedcoursemodule;
import pages.AllCourse.SubscribedCourse.DetailsTab.Details;
import pages.AllCourse.SubscribedCourse.EbooksTab.Ebook;
import pages.AllCourse.SubscribedCourse.FreeTab.Free;
import pages.AllCourse.SubscribedCourse.PathTab.Path;
import pages.AllCourse.SubscribedCourse.QuizzesTab.Quiz;
import pages.AllCourse.SubscribedCourse.VideoTab.Video;
import pages.Doubts.AllDoubts.AllDoubts;
import pages.Doubts.CreatingDoubt.CreatingDoubt;
import pages.Doubts.Doubt.Doubt;
import pages.Doubts.Filter.DoubtFilter;
import pages.Doubts.Followed.followed;
import pages.Doubts.MyAnswered.MyAnswer;
import pages.Doubts.MyDoubts.myDoubts;
import pages.Doubts.Points.points;
import pages.Homepage.Article.articles;
import pages.Homepage.Ebooks.ebooks;
import pages.Homepage.Notification.notification;
import pages.Homepage.Preference.preference;
import pages.Homepage.PreferenceBanner.PreferenceBanner;
import pages.LoginPage.LoginPage;
import pages.Logout.Logout;
import pages.Menu.AboutsUs.aboutUs;
import pages.Menu.AllCourse.allCourse;
import pages.Menu.AppSettings.appSetting;
import pages.Menu.ContactUs.contactUs;
import pages.Menu.InviteFriends.*;
import pages.Menu.MyCourse.myCourse;
import pages.Menu.MyEbooks.myEbooks;
import pages.Menu.MyNotes.MyNotes;
import pages.Menu.MyPurchase.myPurchase;
import pages.Menu.Profile.ProfileActions;
import pages.Menu.MenuIcon.menubase;
import pages.MyCourse.Course.MyCourses;
import com.aventstack.extentreports.Status;
import org.testng.annotations.Test;

/**
 * Main TestNG test suite orchestrating end-to-end Android automation flows
 * across Login, Menu, Homepage, Courses, Doubts, and Logout.
 */
public class TestCases extends Base {

    // ================= MASTER CONTROL =================
    private static final boolean RUN_ALL_TESTS = true; // Set to false to disable all tests
    private static final boolean RUN_ALL_TESTS_FALSE = true;

    // ================= GROUP CONTROLS =================
    private static final boolean RUN_LOGIN_TESTS = RUN_ALL_TESTS_FALSE;          // Login Tests
    private static final boolean RUN_MENU_TESTS = RUN_ALL_TESTS_FALSE;           // Menu Tests
    private static final boolean RUN_PROFILE_TESTS = RUN_ALL_TESTS_FALSE;        // Profile Tests
    private static final boolean RUN_COURSES_TESTS = RUN_ALL_TESTS_FALSE;        // Courses Tests
    private static final boolean RUN_EBOOKS_TESTS =RUN_ALL_TESTS_FALSE;           // eBooks Tests
    private static final boolean RUN_NOTES_TESTS = RUN_ALL_TESTS;                  // Notes Tests
    private static final boolean RUN_PURCHASE_TESTS = RUN_ALL_TESTS_FALSE;       // Purchase Tests
    private static final boolean RUN_SETTINGS_TESTS = RUN_ALL_TESTS;       // Settings Tests
    private static final boolean RUN_INVITE_TESTS = RUN_ALL_TESTS_FALSE;         // Invite Tests
    private static final boolean RUN_ABOUT_TESTS = RUN_ALL_TESTS_FALSE;          // About Tests
    private static final boolean RUN_CONTACT_TESTS = RUN_ALL_TESTS;        // Contact Tests
    private static final boolean RUN_PREFERENCE_TESTS = RUN_ALL_TESTS;     // Preference Tests
    private static final boolean RUN_NOTIFICATION_TESTS = RUN_ALL_TESTS;   // Notification Tests
    private static final boolean RUN_PREFERENCE_BANNER_TESTS = RUN_ALL_TESTS; // Preference Banner Tests
    private static final boolean RUN_HOMEPAGE_TESTS = RUN_ALL_TESTS;       // Homepage Tests
    private static final boolean RUN_DOUBTS_TESTS = RUN_ALL_TESTS;         // Doubts Tests
    private static final boolean RUN_LOGOUT_TESTS = RUN_ALL_TESTS;         // Logout Tests
    private static final boolean RUN_MYCOURSE_TESTS = RUN_ALL_TESTS;       // MyCourse Tests


    // ================= TEST GROUPS =================
    private static final String LOGIN_GROUP = "login";                      // Login Group
    private static final String MENU_GROUP = "menu";                        // Menu Group
    private static final String PROFILE_GROUP = "profile";                  // Profile Group
    private static final String COURSES_GROUP = "courses";                  // Courses Group
    private static final String EBOOKS_GROUP = "ebooks";                    // eBooks Group
    private static final String NOTES_GROUP = "notes";                      // Notes Group
    private static final String PURCHASE_GROUP = "purchase";                // Purchase Group
    private static final String SETTINGS_GROUP = "settings";                // Settings Group
    private static final String INVITE_GROUP = "invite";                    // Invite Group
    private static final String ABOUT_GROUP = "about";                      // About Group
    private static final String CONTACT_GROUP = "contact";                  // Contact Group
    private static final String PREFERENCE_GROUP = "preference";            // Preference Group
    private static final String NOTIFICATION_GROUP = "notification";        // Notification Group
    private static final String PREFERENCE_BANNER_GROUP = "preferenceBanner"; // Preference Banner Group
    private static final String HOMEPAGE_GROUP = "homepage";                // Homepage Group
    private static final String DOUBTS_GROUP = "doubts";                    // Doubts Group
    private static final String LOGOUT_GROUP = "logout";                    // Logout Group
    private static final String SMOKE_GROUP = "smoke";                      // Smoke Suite
    private static final String REGRESSION_GROUP = "regression";            // Regression Suite
    private static final String E2E_GROUP = "e2e";                          // End-to-End Suite

    /**
     * Captures a pass screenshot only when {@link Base#isScreenshotOnPass()} is enabled.
     */
    private String passScreenshot(String name) {
        return isScreenshotOnPass() ? captureScreenshot(name) : null;
    }

    // ================= TEST METHODS =================
    @Test(priority = 2, groups = {LOGIN_GROUP, SMOKE_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_LOGIN_TESTS)
    public void loginTest() {
        test = startTest("Login Test", "Verify login with Google authentication");
        new LoginPage(getDriver()).loginWithGoogle();
        logStep(Status.PASS, "Login completed successfully", passScreenshot("Login Completed Successfully"));
    }

    @Test(priority = 3, dependsOnMethods = "loginTest", groups = {MENU_GROUP, SMOKE_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_MENU_TESTS)
    public void openMenuTest() throws InterruptedException {
        test = startTest("Open Menu Test", "Verify menu can be opened");
        new menubase(getDriver()).clickMenu();
        logStep(Status.PASS, "Menu opened successfully", passScreenshot("Menu Completed successfully"));
    }

    @Test(priority = 4, dependsOnMethods = "openMenuTest", groups = {MENU_GROUP, PROFILE_GROUP, SMOKE_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_PROFILE_TESTS && RUN_MENU_TESTS )
    public void navigateToProfileTest() throws InterruptedException {
        test = startTest("Profile Navigation Test", "Verify navigation to profile section");
        new ProfileActions(getDriver()).performingProfile();
        logStep(Status.PASS, "Profile section accessed successfully", passScreenshot("Profile section accessed successfully"));
    }

    @Test(priority = 5, dependsOnMethods = "openMenuTest", groups = {MENU_GROUP, COURSES_GROUP, SMOKE_GROUP, REGRESSION_GROUP}, enabled = RUN_COURSES_TESTS && RUN_MENU_TESTS)
    public void navigateToAllCoursesTest() throws InterruptedException {
        test = startTest("All Courses Navigation Test", "Verify navigation to all courses section");
        new allCourse(getDriver()).performingAllCourseActions();
        logStep(Status.PASS, "All courses section accessed successfully", passScreenshot("All courses section accessed successfully"));

    }

    @Test(priority = 6, dependsOnMethods = "openMenuTest", groups = {MENU_GROUP, COURSES_GROUP, SMOKE_GROUP, REGRESSION_GROUP}, enabled = RUN_COURSES_TESTS && RUN_MENU_TESTS)
    public void navigateToMyCourseTest() throws InterruptedException {
        test = startTest("My Courses Navigation Test", "Verify navigation to my courses section");
        new myCourse(getDriver()).clickingMyCourse();
        logStep(Status.PASS, "My courses section accessed successfully", passScreenshot("My courses section accessed successfully"));
    }

    @Test(priority = 7, dependsOnMethods = "openMenuTest", groups = {MENU_GROUP, EBOOKS_GROUP, SMOKE_GROUP, REGRESSION_GROUP}, enabled = RUN_EBOOKS_TESTS && RUN_MENU_TESTS)
    public void navigateToMyEbooksTest() throws InterruptedException {
        test = startTest("My Ebooks Navigation Test", "Verify navigation to my ebooks section");
        new myEbooks(getDriver()).navigateToMyEbooks();
        logStep(Status.PASS, "My ebooks section accessed successfully", passScreenshot("My ebooks section accessed successfully"));

    }

    @Test(priority = 8, dependsOnMethods = "openMenuTest", groups = {MENU_GROUP, NOTES_GROUP, REGRESSION_GROUP}, enabled = RUN_NOTES_TESTS && RUN_MENU_TESTS)
    public void navigateToMyNotesTest() throws InterruptedException {
        test = startTest("My Notes Navigation Test", "Verify navigation to my notes section");
        new MyNotes(getDriver()).navigateToMyNotes();
        logStep(Status.PASS, "My notes section accessed successfully", passScreenshot("My notes section accessed successfully"));
    }

    @Test(priority = 11, groups = {MENU_GROUP, PURCHASE_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_PURCHASE_TESTS && RUN_MENU_TESTS)
    public void navigateToMyPurchaseTest() throws InterruptedException {
        test = startTest("My Purchase Navigation Test", "Verify navigation to my purchase section");
        new myPurchase(getDriver()).navigateToMyPurchase();
        logStep(Status.PASS, "My purchases section accessed successfully", passScreenshot("My purchases section accessed successfully"));
    }

    @Test(priority = 12, groups = {MENU_GROUP, SETTINGS_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_SETTINGS_TESTS && RUN_MENU_TESTS)
    public void navigateToAppSettingsTest() throws InterruptedException {
        test = startTest("App Settings Navigation Test", "Verify navigation to app settings");
        new appSetting(getDriver()).navigateToAppSettings();
        logStep(Status.PASS, "App settings accessed successfully", passScreenshot("App settings accessed successfully"));
    }

    @Test(priority = 13, groups = {MENU_GROUP, INVITE_GROUP, REGRESSION_GROUP}, enabled = RUN_INVITE_TESTS && RUN_MENU_TESTS)
    public void navigateToInviteFriendsTest() throws InterruptedException {
        test = startTest("Invite Friends Navigation Test", "Verify navigation to invite friends section");
        logStep(Status.INFO, "Navigating to invite friends", null);
        new invite(getDriver()).navigateToInviteFriends();
        logStep(Status.PASS, "Invite friends section accessed successfully", passScreenshot("Invite friends section accessed successfully"));
    }

    @Test(priority = 14, groups = {MENU_GROUP, ABOUT_GROUP, REGRESSION_GROUP}, enabled = RUN_ABOUT_TESTS && RUN_MENU_TESTS)
    public void navigateToAboutUsTest() throws InterruptedException {
        test = startTest("About Us Navigation Test", "Verify navigation to about us section");
        new aboutUs(getDriver()).navigateToAboutUs();
        logStep(Status.PASS, "About us section accessed successfully", passScreenshot("About us section accessed successfully"));
    }

    @Test(priority = 15, groups = {MENU_GROUP, CONTACT_GROUP, REGRESSION_GROUP}, enabled = RUN_CONTACT_TESTS && RUN_MENU_TESTS)
    public void navigateToContactUsTest() throws InterruptedException {
        test = startTest("Contact Us Navigation Test", "Verify navigation to contact us section");
        new contactUs(getDriver()).navigateToContactUs();
        logStep(Status.PASS, "Contact us section accessed successfully", passScreenshot("Contact us section accessed successfully"));
    }

    @Test(priority = 16, groups = {PREFERENCE_GROUP, REGRESSION_GROUP}, enabled = RUN_PREFERENCE_TESTS)
    public void preferenceTest() {
        test = startTest("Preference Test", "Verify preference settings functionality");
        new preference(getDriver()).navigateToPreference();
        logStep(Status.PASS, "Preference settings tested successfully", passScreenshot("Preference settings tested successfully"));
    }

    @Test(priority = 17, groups = {NOTIFICATION_GROUP, REGRESSION_GROUP}, enabled = RUN_NOTIFICATION_TESTS)
    public void notificationTest() {
        test = startTest("Notification Test", "Verify notification functionality");
        new notification(getDriver()).performingNotificationActions();
        logStep(Status.PASS, "Notifications tested successfully", passScreenshot("Notifications tested successfully"));
    }

    @Test(priority = 18, groups = {PREFERENCE_BANNER_GROUP, SMOKE_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_PREFERENCE_BANNER_TESTS)
    public void preferenceBannerTest() {
        test = startTest("Preference Banner Test", "Verify preference banner functionality");
        new PreferenceBanner(getDriver()).performPreferenceBannerAction();
        logStep(Status.PASS, "Preference banner tested successfully", passScreenshot("Preference banner tested successfully"));
    }

    @Test(priority = 19, groups = {HOMEPAGE_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_HOMEPAGE_TESTS)
    public void homepageEbooksTest() throws InterruptedException {
        test = startTest("Homepage Ebooks Test", "Verify homepage ebooks functionality");
        new ebooks(getDriver()).performingEbooksActions();
        logStep(Status.PASS, "Homepage ebooks tested successfully", passScreenshot("Homepage ebooks tested successfully"));
    }

    @Test(priority = 20, groups = {HOMEPAGE_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_HOMEPAGE_TESTS)
    public void homepageArticleTest() throws InterruptedException {
        test = startTest("Homepage Articles Test", "Verify homepage articles functionality");
        new articles(getDriver()).performingArticlesActions();
        logStep(Status.PASS, "Homepage articles tested successfully", passScreenshot("Homepage articles tested successfully"));
    }

    @Test(priority = 21, groups = {COURSES_GROUP, SMOKE_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_COURSES_TESTS)
    public void allCourseTabTest() throws InterruptedException {
        test = startTest("All Course Tab Test", "Verify all course tab functionality");
        new allCourseTab(getDriver()).clickingAllCoursetab();
        logStep(Status.PASS, "All course tab tested successfully", passScreenshot("All course tab tested successfully"));
    }

    @Test(priority = 22, groups = {COURSES_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_COURSES_TESTS)
    public void allCourseActionsTest() throws InterruptedException {
        test = startTest("All Course Actions Test", "Verify all course actions functionality");
        new AllCourseActions(getDriver()).performingAllCourseActions();
        logStep(Status.PASS, "All course actions tested successfully", passScreenshot("All course actions tested successfully"));
    }

    @Test(priority = 23, groups = {COURSES_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_COURSES_TESTS)
    public void filterTest() throws InterruptedException {
        test = startTest("Course Filter Test", "Verify course filter functionality");
        new filter(getDriver()).performFilterAction();
        logStep(Status.PASS, "Course filters tested successfully", passScreenshot("Course filters tested successfully"));
    }

    @Test(priority = 24, groups = {COURSES_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_COURSES_TESTS)
    public void subscribeAndUnsubscribeTest() throws InterruptedException {
        test = startTest("Subscribe/Unsubscribe Test", "Verify course subscription functionality");
        new SubscribedAndNonSubscribed(getDriver()).performingSubscribeAndUnsubscribeActions();
        logStep(Status.PASS, "Subscription functionality tested successfully", passScreenshot("Subscription functionality tested successfully"));
    }

    @Test(priority = 25, groups = {COURSES_GROUP, REGRESSION_GROUP}, enabled = RUN_COURSES_TESTS)
    public void nonSubscribedCourseActionsTest() throws InterruptedException {
        test = startTest("Non-Subscribed Course Test", "Verify non-subscribed course actions");
        new NonSubscribed(getDriver()).performNonSubscribedActions();
        logStep(Status.PASS, "Non-subscribed course actions tested successfully", passScreenshot("Non-subscribed course actions tested successfully"));
    }

    @Test(priority = 26, groups = {COURSES_GROUP, REGRESSION_GROUP}, enabled = RUN_COURSES_TESTS)
    public void subscribedCourseTest() throws InterruptedException {
        test = startTest("Subscribed Course Test", "Verify subscribed course functionality");
        new subscribedcoursemodule(getDriver()).performingSubscribedCourseAction();
        logStep(Status.PASS, "Subscribed course actions tested successfully", passScreenshot("Subscribed course actions tested successfully"));
    }

    @Test(priority = 27, groups = {COURSES_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_COURSES_TESTS)
    public void Path() throws InterruptedException {
        test = startTest("Course Path Test", "Verify course path functionality");
        Path path = new Path(getDriver());
        path.performPathAction();
        logStep(Status.PASS, "Course path tested successfully", passScreenshot("Course path tested successfully"));
    }

    @Test(priority = 28, groups = {COURSES_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_COURSES_TESTS)
    public void Article() throws InterruptedException {
        test = startTest("Course Articles Test", "Verify course articles functionality");
        Article article = new Article(getDriver());
        article.performArticleActions();
        logStep(Status.PASS, "Course articles tested successfully", passScreenshot("Course articles tested successfully"));
    }

    @Test(priority = 29, groups = {COURSES_GROUP, REGRESSION_GROUP}, enabled = RUN_COURSES_TESTS)
    public void Videos() throws InterruptedException {
        test = startTest("Course Videos Test", "Verify course videos functionality");
        Video video = new Video(getDriver());
        video.performingVideoAction();
        logStep(Status.PASS, "Course videos tested successfully", passScreenshot("Course videos tested successfully"));
    }

    @Test(priority = 30, groups = {COURSES_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_COURSES_TESTS)
    public void Quizzes() throws InterruptedException {
        test = startTest("Course Quizzes Test", "Verify course quizzes functionality");
        Quiz quiz = new Quiz(getDriver());
        quiz.performQuizActions();
        logStep(Status.PASS, "Course quizzes tested successfully", passScreenshot("Course quizzes tested successfully"));
    }

    @Test(priority = 31, groups = {COURSES_GROUP, REGRESSION_GROUP}, enabled = RUN_COURSES_TESTS)
    public void Ebooks() throws InterruptedException {
        test = startTest("Course Ebooks Test", "Verify course ebooks functionality");
        Ebook ebook = new Ebook(getDriver());
        ebook.performEbookActions();
        logStep(Status.PASS, "Course ebooks tested successfully", passScreenshot("Course ebooks tested successfully"));
    }

    @Test(priority = 32, groups = {COURSES_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_COURSES_TESTS)
    public void Free() throws InterruptedException {
        test = startTest("Free Content Test", "Verify free content functionality");
        Free free = new Free(getDriver());
        free.performFreeActions();
        logStep(Status.PASS, "Free content tested successfully", passScreenshot("Free content tested successfully"));
    }

    @Test(priority = 33, groups = {COURSES_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_COURSES_TESTS)
    public void Details() throws InterruptedException {
        test = startTest("Course Details Test", "Verify course details functionality");
        Details details = new Details(getDriver());
        details.performDetailsActions();
        logStep(Status.PASS, "Course details tested successfully", passScreenshot("Course details tested successfully"));
    }

    @Test(priority = 34, groups = {COURSES_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_MYCOURSE_TESTS)
    public void MyCourse() throws InterruptedException {
        test = startTest("My Courses Test", "Verify my courses functionality");
        new MyCourses(getDriver()).performMyCourseAction();
        logStep(Status.PASS, "My courses tested successfully", passScreenshot("My courses tested successfully"));
    }

    @Test(priority = 35, groups = {DOUBTS_GROUP, SMOKE_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_DOUBTS_TESTS)
    public void doubtsTest() {
        test = startTest("Doubts Test", "Verify doubts functionality");
        new Doubt(getDriver()).peformDoubtsAction();
        logStep(Status.PASS, "Doubts feature tested successfully", passScreenshot("Doubts feature tested successfully"));
    }

    @Test(priority = 36, groups = {DOUBTS_GROUP, REGRESSION_GROUP}, enabled = RUN_DOUBTS_TESTS)
    public void CreateDoubt() throws InterruptedException {
        test = startTest("Create Doubt Test", "Verify creating a doubt");
        new CreatingDoubt(getDriver()).performCreatingDoubtActions();
        logStep(Status.PASS, "Doubt created successfully", passScreenshot("Doubt created successfully"));
    }

    @Test(priority = 37, groups = {DOUBTS_GROUP, REGRESSION_GROUP}, enabled = RUN_DOUBTS_TESTS)
    public void DoubtFilter() throws InterruptedException {
        test = startTest("Doubt Filter Test", "Verify doubt filter functionality");
        new DoubtFilter(getDriver()).performDoubtFilter();
        logStep(Status.PASS, "Doubt filter tested successfully", passScreenshot("Doubt filter tested successfully"));
    }

    @Test(priority = 38, groups = {DOUBTS_GROUP, REGRESSION_GROUP}, enabled = RUN_DOUBTS_TESTS)
    public void allDoubtsActionTest() throws InterruptedException {
        test = startTest("All Doubts Test", "Verify all doubts functionality");
        new AllDoubts(getDriver()).performAllDoubtsActions();
        logStep(Status.PASS, "All doubts tested successfully", passScreenshot("All doubts tested successfully"));
    }

    @Test(priority = 39, groups = {DOUBTS_GROUP, REGRESSION_GROUP}, enabled = RUN_DOUBTS_TESTS)
    public void myDoubtsActionsTest() throws InterruptedException {
        test = startTest("My Doubts Test", "Verify my doubts functionality");
        new myDoubts(getDriver()).performMyDoubtsActions();
        logStep(Status.PASS, "My doubts tested successfully", passScreenshot("My doubts tested successfully"));
    }

    @Test(priority = 40, groups = {DOUBTS_GROUP, REGRESSION_GROUP}, enabled = RUN_DOUBTS_TESTS)
    public void myAnswerActionsTest() throws InterruptedException {
        test = startTest("My Answers Test", "Verify my answers functionality");
        new MyAnswer(getDriver()).performMyAnswerActions();
        logStep(Status.PASS, "My answers tested successfully", passScreenshot("My answers tested successfully"));
    }

    @Test(priority = 41, groups = {DOUBTS_GROUP, REGRESSION_GROUP}, enabled = RUN_DOUBTS_TESTS)
    public void followedActionsTest() {
        test = startTest("Followed Doubts Test", "Verify followed doubts functionality");
        new followed(getDriver()).performFollowedAction();
        logStep(Status.PASS, "Followed doubts tested successfully", passScreenshot("Followed doubts tested successfully"));
    }

    @Test(priority = 42, groups = {DOUBTS_GROUP, REGRESSION_GROUP}, enabled = RUN_DOUBTS_TESTS)
    public void pointsTest() throws InterruptedException {
        test = startTest("Points System Test", "Verify points system functionality");
        logStep(Status.INFO, "Testing points system", null);
        new points(getDriver()).performPointsActions();
        logStep(Status.PASS, "Points system tested successfully", passScreenshot("Points system tested successfully"));
    }

    @Test(priority = 43, groups = {LOGOUT_GROUP, SMOKE_GROUP, REGRESSION_GROUP, E2E_GROUP}, enabled = RUN_LOGOUT_TESTS)
    public void logoutTest() throws InterruptedException {
        test = startTest("Logout Test", "Verify logout functionality");
        new Logout(getDriver()).performLogoutActions();
        logStep(Status.PASS, "Logout tested successfully", passScreenshot("Logout tested successfully"));
    }
}
