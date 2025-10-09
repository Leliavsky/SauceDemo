package business;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class CheckoutPage {

    private SelenideElement firstNameInput = $("#first-name");
    private SelenideElement lastNameInput = $("#last-name");
    private SelenideElement postalCodeInput = $("#postal-code");
    private SelenideElement continueButton = $("#continue");
    private SelenideElement finishButton = $("#finish");
    private SelenideElement confirmationMessage = $(".complete-header");

    @Step("Enter checkout information: firstName={firstName}, lastName={lastName}, postalCode={postalCode}")
    public CheckoutPage enterCheckoutInformation(String firstName, String lastName, String postalCode) {
        firstNameInput.setValue(firstName);
        lastNameInput.setValue(lastName);
        postalCodeInput.setValue(postalCode);
        return this;
    }

    @Step("Click continue button")
    public CheckoutPage clickContinue() {
        continueButton.shouldBe(Condition.visible).click();
        return this;
    }

    @Step("Click finish button")
    public CheckoutPage clickFinish() {
        finishButton.shouldBe(Condition.visible).click();
        return this;
    }

    @Step("Verify order confirmation message: {expectedMessage}")
    public CheckoutPage verifyOrderConfirmation(String expectedMessage) {
        confirmationMessage.shouldHave(Condition.text(expectedMessage));
        return this;
    }
}