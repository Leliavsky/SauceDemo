package ui;

import core.AuthBaseTest;
import org.testng.annotations.Test;

public class LogoutTest extends AuthBaseTest {

    @Test(description = "Verify user can logout successfully")
    public void verifyLogout() {
        productsPage.openMenu()
                .clickLogout();

        loginPage.verifyLoginPageIsVisible();
    }
}
