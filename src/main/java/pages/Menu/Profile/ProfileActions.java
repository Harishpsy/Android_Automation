package pages.Menu.Profile;

import Locators.MenuLocators;
import Setup.BaseActions;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Handles Profile viewing, editing, submission, and verification in the side menu.
 */
public class ProfileActions extends BaseActions {

    private static Map<String, String> userDetailsBefore;

    /**
     * Initializes ProfileActions with the given AndroidDriver.
     *
     * @param driver the active AndroidDriver instance
     */
    public ProfileActions(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Runs the profile edit and user details verification flow.
     *
     * @throws InterruptedException if interrupted while clicking menu
     */
    public void performingProfile() throws InterruptedException {
        usernameedit();
        userDetails();
    }

    /**
     * Reads and logs the logged-in user's name and email from the navigation drawer.
     *
     * @return null
     */
    @Test(enabled = true)
    public Object userDetails() {
        String userName = getText(MenuLocators.NAV_USER_FIRST_NAME);
        String mailId = getText(MenuLocators.NAV_EMAIL);

        logStep(Status.INFO, "Login User Name: " + userName + ", Mail Id: " + mailId, null);
        logStep(Status.PASS, "Successfully Completed the Edit Profile", null);
        return null;
    }

    /**
     * Edits profile fields, verifies cancel and submit flows, and checks persisted values.
     *
     * @throws InterruptedException if interrupted while clicking menu
     */
    @Test(enabled = true)
    public void usernameedit() throws InterruptedException {
        editProfile();
        userprofiledetails();

        clickElement(MenuLocators.PROFILE_CANCEL_BUTTON);
        logStep(Status.PASS, "Successfully Clicked the Cancel Button",
                captureScreenshot("Successfully Clicked the Cancel Button"));

        editProfile();
        userprofiledetails();
        captureUserDetailsBefore();

        clickElement(MenuLocators.PROFILE_SUBMIT_BUTTON);
        logStep(Status.PASS, "Successfully Clicked the Submit Button",
                captureScreenshot("Successfully Clicked the Submit Button"));

        clickMenu();
        logStep(Status.PASS, "Successfully Clicked Menu", captureScreenshot("Successfully Clicked Menu"));

        editProfile();
        logStep(Status.PASS, "Successfully Clicked Edit Profile Again",
                captureScreenshot("Successfully Clicked Edit Profile Again"));

        verifyUserDetailsAfter();

        clickElement(MenuLocators.PROFILE_BACK_BUTTON);
        logStep(Status.PASS, "Successfully Clicked The Application Back Arrow",
                captureScreenshot("Successfully Clicked The Application Back Arrow"));
    }

    /**
     * Opens the Edit Profile screen.
     */
    @Test(enabled = true)
    public void editProfile() {
        clickElement(MenuLocators.PROFILE_EDIT_BUTTON);
        logStep(Status.PASS, "Successfully Clicked Edit Profile",
                captureScreenshot("Successfully Clicked Edit Profile"));
    }

    /**
     * Populates random profile details and selects state.
     */
    @Test(enabled = true)
    public void userprofiledetails() {
        enterText(MenuLocators.PROFILE_FIRST_NAME_INPUT, generateRandomFirstName());
        enterText(MenuLocators.PROFILE_LAST_NAME_INPUT, generateRandomLastName());
        enterText(MenuLocators.PROFILE_MOBILE_INPUT, generateRandomMobileNumber());
        enterText(MenuLocators.PROFILE_LOCATION_INPUT, generateRandomPincode());

        clickElement(MenuLocators.PROFILE_STATE_FIELD);
        logStep(Status.PASS, "Successfully Clicked State Field",
                captureScreenshot("Successfully Clicked State Field"));

        scrollToElement("Not Preparing for PSC");
    }

    /**
     * Captures user profile fields prior to submission.
     */
    @Test
    public void captureUserDetailsBefore() {
        captureUserDetails("before");
    }

    /**
     * Captures user profile fields after submission and compares them with prior values.
     */
    @Test(dependsOnMethods = "captureUserDetailsBefore")
    public void verifyUserDetailsAfter() {
        captureUserDetails("after");
    }

    private void captureUserDetails(String when) {
        Map<String, String> userDetails = new HashMap<>();
        userDetails.put("First Name", getText(MenuLocators.PROFILE_FIRST_NAME_INPUT));
        userDetails.put("Last Name", getText(MenuLocators.PROFILE_LAST_NAME_INPUT));
        userDetails.put("Mobile Number", getText(MenuLocators.PROFILE_MOBILE_INPUT));
        userDetails.put("Pincode", getText(MenuLocators.PROFILE_LOCATION_INPUT));

        logStep(Status.INFO, "User Details " + when + " submit: " + userDetails, null);

        if ("before".equals(when)) {
            userDetailsBefore = new HashMap<>(userDetails);
        } else {
            verifyUserDetails(userDetails);
        }
    }

    private void enterText(By locator, String text) {
        WebElement textfield = wait.until(ExpectedConditions.elementToBeClickable(locator));
        textfield.clear();
        textfield.sendKeys(text);
        driver.hideKeyboard();
        logStep(Status.INFO, "Successfully entered " + text, null);
    }

    private void scrollToElement(String text) {
        try {
            WebElement scroll = driver.findElement(MenuLocators.scrollToText(text));
            scroll.click();
        } catch (NoSuchElementException e) {
            logStep(Status.WARNING, "Scroll target not available in profile: " + e.getMessage(), null);
        }
    }

    private String generateRandomFirstName() {
        String[] firstNames = {"Hema", "Hemavathi", "Priya", "Aarthi", "Divya", "Sneha", "Riya", "Meera"};
        return firstNames[new Random().nextInt(firstNames.length)];
    }

    private String generateRandomLastName() {
        String[] lastNames = {"CC", "AC", "Kumar", "Sharma", "Rao", "Patel"};
        return lastNames[new Random().nextInt(lastNames.length)];
    }

    private String generateRandomMobileNumber() {
        String[] mobileNumbers = {"8148296804", "9876543210", "9123456789", "8569741230", "7012345678", "8807633861"};
        return mobileNumbers[new Random().nextInt(mobileNumbers.length)];
    }

    private String generateRandomPincode() {
        String[] pinCodes = {"605008", "560064", "560065", "560063"};
        return pinCodes[new Random().nextInt(pinCodes.length)];
    }

    private void verifyUserDetails(Map<String, String> userDetailsAfter) {
        if (userDetailsBefore.equals(userDetailsAfter)) {
            logStep(Status.PASS, "User details match before and after submission",
                    captureScreenshot("User details match"));
        } else {
            logStep(Status.FAIL, "User details do NOT match", captureScreenshot("User details mismatch"));
            for (String key : userDetailsBefore.keySet()) {
                if (!userDetailsBefore.get(key).equals(userDetailsAfter.get(key))) {
                    logStep(Status.INFO, key + " mismatch: Before [" + userDetailsBefore.get(key)
                            + "], After [" + userDetailsAfter.get(key) + "]", null);
                }
            }
        }
    }
}
