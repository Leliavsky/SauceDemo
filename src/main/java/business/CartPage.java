package business;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.*;

public class CartPage {

    private ElementsCollection cartItems = $$("div.cart_item");
    private String removeButtonSelector = "button.btn_secondary.cart_button";
    private SelenideElement checkoutButton = $(By.xpath("//button[@class='btn btn_action btn_medium checkout_button ']"));

    @Step("Verify number of items in cart is {expectedCount}")
    public CartPage verifyNumberOfItemsInCart(int expectedCount) {
        cartItems.shouldBe(CollectionCondition.size(expectedCount));
        return this;
    }

    @Step("Remove first item from cart")
    public CartPage removeItemFromCart() {
        cartItems.first().$(removeButtonSelector).click();
        return this;
    }

    @Step("Verify cart is empty")
    public CartPage verifyCartIsEmpty() {
        cartItems.shouldBe(CollectionCondition.empty);
        return this;
    }

    @Step("Click checkout button")
    public CheckoutPage clickCheckoutButton() {
        checkoutButton.click();
        return page(CheckoutPage.class);
    }
}