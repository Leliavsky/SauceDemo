package business;

import com.codeborne.selenide.SelenideElement;
import lombok.Getter;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage {

    private SelenideElement loginForm = $("#login_button_container");
    private SelenideElement emailInput = $(By.xpath("//input[@type='text']"));
    private SelenideElement passwordInput = $(By.xpath("//input[@type='password']"));
    private SelenideElement buttonLogin = $(By.xpath("//input[@type='submit']"));
    @Getter
    private SelenideElement errorMessage = $(By.xpath("//h3[@data-test='error']"));

    public LoginPage enterEmail(String email) {
        emailInput.shouldBe(visible).sendKeys(email);
        return this;
    }

    public LoginPage enterPassword(String password) {
        passwordInput.shouldBe(visible).sendKeys(password);
        return this;
    }

    public void clickLogin() {
        buttonLogin.click();
    }

    public void verifyLoginPageIsVisible() {
        loginForm.shouldBe(visible);
    }
}
