package ui;

import core.AuthBaseTest;
import core.TestData;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTest extends AuthBaseTest {

    @BeforeMethod
    public void setup() {
        addFirstProductToCartAndOpenCart();
    }

    @Test(description = "Verify that cart contains correct number of items")
    public void verifyNumberOfItemsInCart() {
        cartPage.verifyNumberOfItemsInCart(TestData.ITEMS_NUMBER);
    }

    @Test(description = "Verify removing item from cart")
    public void removeItemAndVerifyCartIsEmpty() {
        cartPage.verifyNumberOfItemsInCart(TestData.ITEMS_NUMBER)
                .removeItemFromCart()
                .verifyCartIsEmpty();
    }
}
