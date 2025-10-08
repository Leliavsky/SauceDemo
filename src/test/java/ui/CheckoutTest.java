package ui;

import core.AuthBaseTest;
import core.TestData;
import org.testng.annotations.Test;

public class CheckoutTest extends AuthBaseTest {

    @Test(description = "Verify checkout process works correctly")
    public void verifyCheckoutProcess() {
        addFirstProductToCartAndOpenCart();

        cartPage.verifyNumberOfItemsInCart(TestData.ITEMS_NUMBER)
                .clickCheckoutButton();

        checkoutPage.enterCheckoutInformation(TestData.FIRST_NAME, TestData.LAST_NAME, TestData.POSTAL_CODE)
                .clickContinue()
                .clickFinish()
                .verifyOrderConfirmation(TestData.EXPECTED_MESSAGE);
    }
}
