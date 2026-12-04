package tests;

import pages.Doubts.AllDoubts.AllDoubts;
import pages.Doubts.CreatingDoubt.CreatingDoubt;
import pages.Doubts.Doubt.Doubt;
import pages.Doubts.Filter.DoubtFilter;
import pages.Doubts.Followed.followed;
import pages.Doubts.MyAnswered.MyAnswer;
import pages.Doubts.MyDoubts.myDoubts;
import pages.Doubts.Points.points;
import base.BaseTest;
import org.testng.annotations.Test;

public class DoubtsTests extends BaseTest {

    @Test(priority = 35, groups = {"doubts", "smoke", "regression", "e2e"},
            description = "Verify doubts functionality")
    public void doubtsTest() {
        new Doubt(getDriver()).peformDoubtsAction();
    }

    @Test(priority = 36, groups = {"doubts", "regression"},
            description = "Verify creating a doubt")
    public void CreateDoubt() throws InterruptedException {
        new CreatingDoubt(getDriver()).performCreatingDoubtActions();
    }

    @Test(priority = 36, groups = {"doubts", "smoke"},
            description = "Smoke: create a doubt and return")
    public void smokeCreateDoubtTest() {
        new CreatingDoubt(getDriver()).smokeCreateDoubt();
    }

    @Test(priority = 37, groups = {"doubts", "regression"},
            description = "Verify doubt filter functionality")
    public void DoubtFilter() throws InterruptedException {
        new DoubtFilter(getDriver()).performDoubtFilter();
    }

    @Test(priority = 38, groups = {"doubts", "regression"},
            description = "Verify all doubts functionality")
    public void allDoubtsActionTest() throws InterruptedException {
        new AllDoubts(getDriver()).performAllDoubtsActions();
    }

    @Test(priority = 39, groups = {"doubts", "regression"},
            description = "Verify my doubts functionality")
    public void myDoubtsActionsTest() throws InterruptedException {
        new myDoubts(getDriver()).performMyDoubtsActions();
    }

    @Test(priority = 40, groups = {"doubts", "regression"},
            description = "Verify my answers functionality")
    public void myAnswerActionsTest() throws InterruptedException {
        new MyAnswer(getDriver()).performMyAnswerActions();
    }

    @Test(priority = 41, groups = {"doubts", "regression"},
            description = "Verify followed doubts functionality")
    public void followedActionsTest() {
        new followed(getDriver()).performFollowedAction();
    }

    @Test(priority = 42, groups = {"doubts", "regression"},
            description = "Verify points system functionality")
    public void pointsTest() throws InterruptedException {
        new points(getDriver()).performPointsActions();
    }
}
