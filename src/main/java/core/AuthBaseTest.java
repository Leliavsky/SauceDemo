package core;

import business.CartPage;
import business.CheckoutPage;
import business.LoginPage;
import business.ProductsPage;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;
import org.testng.annotations.BeforeMethod;

public class AuthBaseTest extends BaseTest {

    protected ProductsPage productsPage;
    protected CartPage cartPage;
    protected CheckoutPage checkoutPage;
    protected LoginPage loginPage;

    @Step("Initialize page objects and perform login with valid credentials")
    @BeforeMethod
    public void initPages() {
        productsPage = Selenide.page(ProductsPage.class);
        cartPage = Selenide.page(CartPage.class);
        checkoutPage = Selenide.page(CheckoutPage.class);
        loginPage = Selenide.page(LoginPage.class);

        loginPage.enterEmail(TestData.VALID_USERNAME)
                .enterPassword(TestData.VALID_PASSWORD)
                .clickLogin();
    }

    @Step("Add first product to cart and open cart page")
    protected void addFirstProductToCartAndOpenCart() {
        productsPage.addFirstProductToCart()
                .openCart();
    }
}