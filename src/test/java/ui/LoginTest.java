package ui;

import business.LoginPage;
import business.ProductsPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import core.BaseTest;
import core.TestData;
import io.qameta.allure.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@Epic("User Authentication")
@Feature("Login Scenarios")
public class LoginTest extends BaseTest {

    private LoginPage loginPage;
    private ProductsPage productsPage;

    @BeforeMethod
    public void setup() {
        loginPage = Selenide.page(LoginPage.class);
        productsPage = Selenide.page(ProductsPage.class);
    }

    @Step("Perform login attempt with username: {username}, password: {password}, expected error: {expectedError}")
    private void performLogin(String username, String password, String expectedError) {
        loginPage.enterEmail(username)
                .enterPassword(password)
                .clickLogin();

        if (expectedError != null) {
            loginPage.getErrorMessage().shouldBe(Condition.visible)
                    .shouldHave(Condition.text(expectedError));
        } else {
            productsPage.shouldBeVisible();
        }
    }

    @DataProvider(name = "loginScenarios")
    public Object[][] loginData() {
        return new Object[][]{
                {TestData.VALID_USERNAME, TestData.VALID_PASSWORD, null, "Valid login"},
                {TestData.INVALID_USERNAME, TestData.VALID_PASSWORD, TestData.INVALID_CREDENTIALS_ERROR, "Invalid username"},
                {TestData.INVALID_USERNAME, TestData.WRONG_PASSWORD, TestData.INVALID_CREDENTIALS_ERROR, "Invalid password"},
                {TestData.LOCKED_USER, TestData.VALID_PASSWORD, TestData.LOCKED_CREDENTIALS_ERROR, "Locked user"}
        };
    }

    @Test(dataProvider = "loginScenarios", description = "Verify various login scenarios: valid, invalid credentials, locked user")
    @Story("Authentication Flows")
    public void verifyLoginScenarios(String username, String password, String expectedError, String scenarioName) {
        performLogin(username, password, expectedError);
    }
}