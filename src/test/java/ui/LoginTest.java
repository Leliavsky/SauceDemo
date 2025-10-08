package ui;

import business.LoginPage;
import business.ProductsPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import core.BaseTest;
import core.TestData;
import core.AllureListener;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(AllureListener.class)
public class LoginTest extends BaseTest {

    private LoginPage loginPage;
    private ProductsPage productsPage;

    @BeforeMethod
    public void setup() {
        loginPage = Selenide.page(LoginPage.class);
        productsPage = Selenide.page(ProductsPage.class);
    }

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

    @Test(description = "Valid login")
    public void validLogin() {
        performLogin(TestData.VALID_USERNAME, TestData.VALID_PASSWORD, null);
    }

    @Test(description = "Invalid login")
    public void invalidLogin() {
        performLogin(TestData.INVALID_USERNAME, TestData.VALID_PASSWORD, TestData.INVALID_CREDENTIALS_ERROR);
    }

    @Test(description = "Invalid password")
    public void invalidPasswordLogin() {
        performLogin(TestData.INVALID_USERNAME, TestData.WRONG_PASSWORD, TestData.INVALID_CREDENTIALS_ERROR);
    }

    @Test(description = "Locked out user login")
    public void lockedOutLogin() {
        performLogin(TestData.LOCKED_USER, TestData.VALID_PASSWORD, TestData.LOCKED_CREDENTIALS_ERROR);
    }
}
