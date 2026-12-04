package components;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pages.BasePage;

import java.util.ArrayList;
import java.util.List;

/**
 * Reusable component for reading and interacting with course cards in list views.
 */
public class CourseCard extends BasePage {

    private static final By COURSE_TITLE = By.xpath("//android.widget.TextView[@resource-id=\"com.affairscloud:id/courses_title\"]");

    public CourseCard(AndroidDriver driver) {
        super(driver);
    }

    public List<String> getVisibleTitles() {
        List<WebElement> elements = driver.findElements(COURSE_TITLE);
        List<String> titles = new ArrayList<>(elements.size());
        for (WebElement element : elements) {
            titles.add(element.getText());
        }
        return titles;
    }
}
