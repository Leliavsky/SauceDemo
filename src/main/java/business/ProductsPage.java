package business;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.Set;

import static com.codeborne.selenide.Selenide.*;

public class ProductsPage {

    private static final String EXPECTED_LINKS_FILE_PATH = "src/test/resources/expected_names.txt";

    private SelenideElement pageTitle = $("div.inventory_list");
    private SelenideElement cartIcon = $("div.shopping_cart_container");
    private SelenideElement menuButton = $(".bm-burger-button"); // кнопка меню
    private SelenideElement logoutLink = $("#logout_sidebar_link");
    private ElementsCollection addToCartButtons = $$x("//button[contains(@class,'btn_inventory')]");
    private ElementsCollection itemNames = $$("div.inventory_item_name");

    @Step("Verify products page is visible")
    public void shouldBeVisible() {
        pageTitle.shouldBe(Condition.visible);
    }

    @Step("Add first product to cart")
    public ProductsPage addFirstProductToCart() {
        addToCartButtons.first().shouldBe(Condition.visible).click();
        return this;
    }

    @Step("Open cart")
    public ProductsPage openCart() {
        cartIcon.click();
        return this;
    }

    @Step("Open menu")
    public ProductsPage openMenu() {
        menuButton.click();
        return this;
    }

    @Step("Click logout")
    public LoginPage clickLogout() {
        logoutLink.click();
        return page(LoginPage.class);  // Змінив на Selenide.page для pattern
    }

    @Step("Verify all item names match expected list from file")
    public void verifyItemNames() throws IOException {
        Set<String> expectedNames = new HashSet<>(Files.readAllLines(Paths.get(EXPECTED_LINKS_FILE_PATH)));

        for (SelenideElement item : itemNames) {
            String itemNameText = item.getText();
            if (!expectedNames.contains(itemNameText)) {
                throw new AssertionError("Unexpected item name text: " + itemNameText);  // Залишив, бо не Selenide-ассерт, але можна на softAsserts
            }
            expectedNames.remove(itemNameText);
        }

        if (!expectedNames.isEmpty()) {
            throw new AssertionError("Not all expected item names were found: " + expectedNames);
        }
    }
}