package tests;

import pages.Homepage.Article.articles;
import pages.Homepage.Ebooks.ebooks;
import pages.Homepage.Notification.notification;
import pages.Homepage.Preference.preference;
import pages.Homepage.PreferenceBanner.PreferenceBanner;
import base.BaseTest;
import org.testng.annotations.Test;

public class HomepageTests extends BaseTest {

    @Test(priority = 16, groups = {"preference", "regression"},
            description = "Verify preference settings functionality")
    public void preferenceTest() {
        new preference(getDriver()).navigateToPreference();
    }

    @Test(priority = 17, groups = {"notification", "regression"},
            description = "Verify notification functionality")
    public void notificationTest() {
        new notification(getDriver()).performingNotificationActions();
    }

    @Test(priority = 18, groups = {"preferenceBanner", "smoke", "regression", "e2e"},
            description = "Verify preference banner functionality")
    public void preferenceBannerTest() {
        new PreferenceBanner(getDriver()).performPreferenceBannerAction();
    }

    @Test(priority = 19, groups = {"homepage", "regression", "e2e"},
            description = "Verify homepage ebooks functionality")
    public void homepageEbooksTest() throws InterruptedException {
        new ebooks(getDriver()).performingEbooksActions();
    }

    @Test(priority = 20, groups = {"homepage", "regression", "e2e"},
            description = "Verify homepage articles functionality")
    public void homepageArticleTest() throws InterruptedException {
        new articles(getDriver()).performingArticlesActions();
    }

    @Test(priority = 19, groups = {"homepage", "smoke"},
            description = "Smoke: open homepage article, verify content loads, and come back")
    public void smokeArticleTest() throws InterruptedException {
        new articles(getDriver()).smokeOpenAndVerifyArticle();
    }

    @Test(priority = 20, groups = {"homepage", "smoke"},
            description = "Smoke: open homepage ebook, download, and come back")
    public void smokeEbookDownloadTest() throws InterruptedException {
        new ebooks(getDriver()).smokeDownloadEbook();
    }
}
