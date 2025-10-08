package business;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.*;

public class CartPage {

    private ElementsCollection cartItems = $$("div.cart_item");
    private String removeButtonSelector = "button.btn_secondary.cart_button";
    private SelenideElement checkoutButton = $(By.xpath("//button[@class='btn btn_action btn_medium checkout_button ']"));

    public CartPage verifyNumberOfItemsInCart(int expectedCount) {
        if (cartItems.size() != expectedCount) {
            throw new AssertionError(
                    "Expected " + expectedCount + " items in cart, but found " + cartItems.size()
            );
        }
        return this;
    }

    public CartPage removeItemFromCart() {
        cartItems.first().$(removeButtonSelector).click();
        return this;
    }

    public void verifyCartIsEmpty() {
        cartItems.shouldBe(CollectionCondition.empty);
    }

    public CheckoutPage clickCheckoutButton() {
        checkoutButton.click();
        return page(CheckoutPage.class);
    }
}
