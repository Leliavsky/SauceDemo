package ui;

import core.AuthBaseTest;
import io.qameta.allure.*;
import org.testng.annotations.Test;

@Epic("User Authentication")
@Feature("Session Management")
public class LogoutTest extends AuthBaseTest {

    @Test(description = "Verify user can open menu, click logout and return to login page")
    @Story("Logout Functionality")
    public void verifyLogout() {
        productsPage
                .openMenu()
                .clickLogout();

        loginPage.verifyLoginPageIsVisible();
    }
}