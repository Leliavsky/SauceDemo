package business;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import lombok.Getter;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class LoginPage {

    private SelenideElement loginForm = $("#login_button_container");
    private SelenideElement emailInput = $(By.xpath("//input[@type='text']"));
    private SelenideElement passwordInput = $(By.xpath("//input[@type='password']"));
    private SelenideElement buttonLogin = $(By.xpath("//input[@type='submit']"));
    @Getter
    private SelenideElement errorMessage = $(By.xpath("//h3[@data-test='error']"));

    @Step("Enter email: {email}")
    public LoginPage enterEmail(String email) {
        emailInput.shouldBe(Condition.visible).setValue(email);  // Змінив на setValue
        return this;
    }

    @Step("Enter password: {password}")
    public LoginPage enterPassword(String password) {
        passwordInput.shouldBe(Condition.visible).setValue(password);  // Змінив на setValue
        return this;
    }

    @Step("Click login button")
    public void clickLogin() {
        buttonLogin.click();
    }

    @Step("Verify login page is visible")
    public void verifyLoginPageIsVisible() {
        loginForm.shouldBe(Condition.visible);
    }
}