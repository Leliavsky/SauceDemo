package ui;

import core.AuthBaseTest;
import core.TestData;
import io.qameta.allure.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("E-commerce Flow")
@Feature("Cart Management")
public class CartTest extends AuthBaseTest {

    @BeforeMethod
    public void setup() {
        addFirstProductToCartAndOpenCart();
    }

    @Test(description = "Verify that cart contains correct number of items after adding one product")
    @Story("Cart Validation")
    public void verifyNumberOfItemsInCart() {
        cartPage.verifyNumberOfItemsInCart(TestData.ITEMS_NUMBER);
    }

    @Test(description = "Verify removing item from cart and cart becomes empty")
    @Story("Cart Item Removal")
    public void removeItemAndVerifyCartIsEmpty() {
        cartPage.verifyNumberOfItemsInCart(TestData.ITEMS_NUMBER)
                .removeItemFromCart()
                .verifyCartIsEmpty();
    }
}