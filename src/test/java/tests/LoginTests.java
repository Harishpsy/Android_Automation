package tests;

import pages.LoginPage.LoginPage;
import pages.Logout.Logout;
import base.BaseTest;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test(priority = 2, groups = {"login", "smoke", "regression", "e2e"},
            description = "Verify login with Google authentication")
    public void loginTest() {
        new LoginPage(getDriver()).loginWithGoogle();
    }

    @Test(priority = 43, groups = {"logout", "smoke", "regression", "e2e"},
            description = "Verify logout functionality")
    public void logoutTest() throws InterruptedException {
        new Logout(getDriver()).performLogoutActions();
    }
}
