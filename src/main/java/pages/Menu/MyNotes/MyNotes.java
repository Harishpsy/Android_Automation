package pages.Menu.MyNotes;

import Locators.MenuExtraLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class MyNotes extends BaseActions {

    private final Video_Module videoModule;
    private final Article_Module articleModule;
    private final Quiz_Module quizModule;

    public MyNotes(AndroidDriver driver) {
        super(driver);
        videoModule = new Video_Module(driver);
        articleModule = new Article_Module(driver);
        quizModule = new Quiz_Module(driver);
    }

    @Test
    public void navigateToMyNotes() throws InterruptedException {
        try {
            if (!isElementPresent(MenuExtraLocators.MY_NOTES_MENU_ITEM)) {
                clickMenu();
            }
            logStep(Status.PASS, "Menu ready for My Notes", captureScreenshot("Clicked Menu Button"));

            clickElement(MenuExtraLocators.MY_NOTES_MENU_ITEM);
            logStep(Status.PASS, "Clicked My Notes in the side menu", captureScreenshot("Clicked My Notes"));

            myNotesActions();
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to navigate to My Notes: " + e.getMessage(),
                    captureScreenshot("Failed Navigate My Notes"));
            throw e;
        }
    }

    public void myNotesActions() throws InterruptedException {
        try {
            WebElement noData = driver.findElement(MenuExtraLocators.MY_NOTES_NO_DATA);

            if (noData.isDisplayed()) {
                logStep(Status.INFO, "No data was present in the list page so navigating back",
                        captureScreenshot("No Data Found"));
                navigateBack();
            }
        } catch (NoSuchElementException e) {
            setVideoModule();
            setArticleModule();
            navigateBack();
        }
    }

    public void setVideoModule() throws InterruptedException {
        try {
            videoModule.performVideoActions();
            logStep(Status.PASS, "Successfully performed video actions",
                    captureScreenshot("Video Actions Completed"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to perform video actions: " + e.getMessage(),
                    captureScreenshot("Failed Video Actions"));
            throw e;
        }
    }

    public void setArticleModule() throws InterruptedException {
        try {
            articleModule.performArticleActions();
            logStep(Status.PASS, "Successfully performed article actions",
                    captureScreenshot("Article Actions Completed"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to perform article actions: " + e.getMessage(),
                    captureScreenshot("Failed Article Actions"));
            throw e;
        }
    }

    public void setQuizModule() throws InterruptedException {
        try {
            quizModule.performQuizActions();
            logStep(Status.PASS, "Successfully performed quiz actions",
                    captureScreenshot("Quiz Actions Completed"));
        } catch (Exception e) {
            logStep(Status.FAIL, "Failed to perform quiz actions: " + e.getMessage(),
                    captureScreenshot("Failed Quiz Actions"));
            throw e;
        }
    }
}
