package tests;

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
import pages.MyCourse.Course.MyCourses;
import base.BaseTest;
import org.testng.annotations.Test;

public class CourseTests extends BaseTest {

    @Test(priority = 21, groups = {"courses", "smoke", "regression", "e2e"},
            description = "Verify all course tab functionality")
    public void allCourseTabTest() throws InterruptedException {
        new allCourseTab(getDriver()).clickingAllCoursetab();
    }

    @Test(priority = 22, groups = {"courses", "regression", "e2e"},
            description = "Verify all course actions functionality")
    public void allCourseActionsTest() throws InterruptedException {
        new AllCourseActions(getDriver()).performingAllCourseActions();
    }

    @Test(priority = 23, groups = {"courses", "regression", "e2e"},
            description = "Verify course filter functionality")
    public void filterTest() throws InterruptedException {
        new filter(getDriver()).performFilterAction();
    }

    @Test(priority = 24, groups = {"courses", "regression", "e2e"},
            description = "Verify course subscription functionality")
    public void subscribeAndUnsubscribeTest() throws InterruptedException {
        new SubscribedAndNonSubscribed(getDriver()).performingSubscribeAndUnsubscribeActions();
    }

    @Test(priority = 25, groups = {"courses", "regression"},
            description = "Verify non-subscribed course actions")
    public void nonSubscribedCourseActionsTest() throws InterruptedException {
        new NonSubscribed(getDriver()).performNonSubscribedActions();
    }

    @Test(priority = 26, groups = {"courses", "regression"},
            description = "Verify subscribed course functionality")
    public void subscribedCourseTest() throws InterruptedException {
        new subscribedcoursemodule(getDriver()).performingSubscribedCourseAction();
    }

    @Test(priority = 27, groups = {"courses", "regression", "e2e"},
            description = "Verify course path functionality")
    public void Path() throws InterruptedException {
        new Path(getDriver()).performPathAction();
    }

    @Test(priority = 28, groups = {"courses", "regression", "e2e"},
            description = "Verify course articles functionality")
    public void Article() throws InterruptedException {
        new Article(getDriver()).performArticleActions();
    }

    @Test(priority = 29, groups = {"courses", "regression"},
            description = "Verify course videos functionality")
    public void Videos() throws InterruptedException {
        new Video(getDriver()).performingVideoAction();
    }

    @Test(priority = 30, groups = {"courses", "regression", "e2e"},
            description = "Verify course quizzes functionality")
    public void Quizzes() throws InterruptedException {
        new Quiz(getDriver()).performQuizActions();
    }

    @Test(priority = 30, groups = {"courses", "smoke"},
            description = "Smoke: open quiz, attend and submit, and come back")
    public void smokeQuizTest() throws InterruptedException {
        new Quiz(getDriver()).smokeAttendAndSubmitQuiz();
    }

    @Test(priority = 31, groups = {"courses", "regression"},
            description = "Verify course ebooks functionality")
    public void Ebooks() throws InterruptedException {
        new Ebook(getDriver()).performEbookActions();
    }

    @Test(priority = 32, groups = {"courses", "regression", "e2e"},
            description = "Verify free content functionality")
    public void Free() throws InterruptedException {
        new Free(getDriver()).performFreeActions();
    }

    @Test(priority = 33, groups = {"courses", "regression", "e2e"},
            description = "Verify course details functionality")
    public void Details() throws InterruptedException {
        new Details(getDriver()).performDetailsActions();
    }

    @Test(priority = 34, groups = {"courses", "regression", "e2e"},
            description = "Verify my courses functionality")
    public void MyCourse() throws InterruptedException {
        new MyCourses(getDriver()).performMyCourseAction();
    }
}
