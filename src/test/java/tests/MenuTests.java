package tests;

import pages.Menu.AboutsUs.aboutUs;
import pages.Menu.AllCourse.allCourse;
import pages.Menu.AppSettings.appSetting;
import pages.Menu.ContactUs.contactUs;
import pages.Menu.InviteFriends.invite;
import pages.Menu.MenuIcon.menubase;
import pages.Menu.MyCourse.myCourse;
import pages.Menu.MyEbooks.myEbooks;
import pages.Menu.MyNotes.MyNotes;
import pages.Menu.MyPoints.myPoints;
import pages.Menu.MyPurchase.myPurchase;
import pages.Menu.Mycoins.myCoin;
import pages.Menu.Profile.ProfileActions;
import base.BaseTest;
import org.testng.annotations.Test;

public class MenuTests extends BaseTest {

    @Test(priority = 3, dependsOnGroups = "login", groups = {"menu", "smoke", "regression", "e2e"},
            description = "Verify menu can be opened")
    public void openMenuTest() throws InterruptedException {
        new menubase(getDriver()).clickMenu();
    }

    @Test(priority = 4, dependsOnMethods = "openMenuTest", groups = {"menu", "profile", "smoke", "regression", "e2e"},
            description = "Verify navigation to profile section")
    public void navigateToProfileTest() throws InterruptedException {
        new ProfileActions(getDriver()).performingProfile();
    }

    @Test(priority = 5, dependsOnMethods = "openMenuTest", groups = {"menu", "courses", "smoke", "regression"},
            description = "Verify navigation to all courses section")
    public void navigateToAllCoursesTest() throws InterruptedException {
        new allCourse(getDriver()).performingAllCourseActions();
    }

    @Test(priority = 6, dependsOnMethods = "openMenuTest", groups = {"menu", "courses", "smoke", "regression"},
            description = "Verify navigation to my courses section")
    public void navigateToMyCourseTest() throws InterruptedException {
        new myCourse(getDriver()).clickingMyCourse();
    }

    @Test(priority = 7, dependsOnMethods = "openMenuTest", groups = {"menu", "ebooks", "smoke", "regression"},
            description = "Verify navigation to my ebooks section")
    public void navigateToMyEbooksTest() throws InterruptedException {
        new myEbooks(getDriver()).navigateToMyEbooks();
    }

    @Test(priority = 8, dependsOnMethods = "openMenuTest", groups = {"menu", "notes", "regression"},
            description = "Verify navigation to my notes section")
    public void navigateToMyNotesTest() throws InterruptedException {
        new MyNotes(getDriver()).navigateToMyNotes();
    }

    @Test(priority = 9, groups = {"menu", "coins", "regression"},
            description = "Verify navigation to my coins section")
    public void navigateToMyCoinTest() throws InterruptedException {
        new myCoin(getDriver()).navigateToMyCoins();
    }

    @Test(priority = 10, groups = {"menu", "points", "regression"},
            description = "Verify navigation to my points section")
    public void navigateToMyPointsTest() throws InterruptedException {
        new myPoints(getDriver()).navigateToMyPoints();
    }

    @Test(priority = 11, groups = {"menu", "purchase", "regression", "e2e"},
            description = "Verify navigation to my purchase section")
    public void navigateToMyPurchaseTest() throws InterruptedException {
        new myPurchase(getDriver()).navigateToMyPurchase();
    }

    @Test(priority = 12, groups = {"menu", "settings", "regression", "e2e"},
            description = "Verify navigation to app settings")
    public void navigateToAppSettingsTest() throws InterruptedException {
        new appSetting(getDriver()).navigateToAppSettings();
    }

    @Test(priority = 13, groups = {"menu", "invite", "regression"},
            description = "Verify navigation to invite friends section")
    public void navigateToInviteFriendsTest() throws InterruptedException {
        new invite(getDriver()).navigateToInviteFriends();
    }

    @Test(priority = 14, groups = {"menu", "about", "regression"},
            description = "Verify navigation to about us section")
    public void navigateToAboutUsTest() throws InterruptedException {
        new aboutUs(getDriver()).navigateToAboutUs();
    }

    @Test(priority = 15, groups = {"menu", "contact", "regression"},
            description = "Verify navigation to contact us section")
    public void navigateToContactUsTest() throws InterruptedException {
        new contactUs(getDriver()).navigateToContactUs();
    }
}
