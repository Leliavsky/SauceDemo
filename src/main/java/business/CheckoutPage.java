package business;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class CheckoutPage {

    private SelenideElement firstNameInput = $("#first-name");
    private SelenideElement lastNameInput = $("#last-name");
    private SelenideElement postalCodeInput = $("#postal-code");
    private SelenideElement continueButton = $("#continue");
    private SelenideElement finishButton = $("#finish");
    private SelenideElement confirmationMessage = $(".complete-header");

    public CheckoutPage enterCheckoutInformation(String firstName, String lastName, String postalCode) {
        firstNameInput.setValue(firstName);
        lastNameInput.setValue(lastName);
        postalCodeInput.setValue(postalCode);
        return this;
    }

    public CheckoutPage clickContinue() {
        continueButton.shouldBe(Condition.visible).click();
        return this;
    }

    public CheckoutPage clickFinish() {
        finishButton.shouldBe(Condition.visible).click();
        return this;
    }

    public CheckoutPage verifyOrderConfirmation(String expectedMessage) {
        confirmationMessage.shouldHave(Condition.text(expectedMessage));
        return this;
    }
}
