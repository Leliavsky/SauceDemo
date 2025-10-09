package ui;

import core.AuthBaseTest;
import core.TestData;
import io.qameta.allure.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("E-commerce Flow")
@Feature("Checkout Process")
public class CheckoutTest extends AuthBaseTest {

    @BeforeMethod
    public void setup() {
        addFirstProductToCartAndOpenCart();
    }

    @Test(description = "Verify full checkout process: add to cart, enter info, confirm order")
    @Story("Order Completion")
    public void verifyCheckoutProcess() {
        cartPage.verifyNumberOfItemsInCart(TestData.ITEMS_NUMBER)
                .clickCheckoutButton();

        checkoutPage.enterCheckoutInformation(TestData.FIRST_NAME, TestData.LAST_NAME, TestData.POSTAL_CODE)
                .clickContinue()
                .clickFinish()
                .verifyOrderConfirmation(TestData.EXPECTED_MESSAGE);
    }
}