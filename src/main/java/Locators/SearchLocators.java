package Locators;

import org.openqa.selenium.By;

/**
 * Centralized UI locators for the My Course Search screen.
 */
public final class SearchLocators {

    private SearchLocators() {
    }

    public static final By SEARCH_ICON = By.xpath("//android.widget.ImageView[@resource-id=\"com.affairscloud:id/iv_search\"]");
    public static final By SEARCH_INPUT = By.xpath("//android.widget.EditText[@resource-id=\"com.affairscloud:id/title_search\"]");
    public static final By CLEAR_SEARCH_BUTTON = By.id("com.affairscloud:id/clear_search");
    public static final By BACK_BUTTON = By.xpath("//android.widget.ImageView[@resource-id=\"com.affairscloud:id/back_press\"]");
}
