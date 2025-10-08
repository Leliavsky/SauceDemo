package business;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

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

    public void shouldBeVisible() {
        pageTitle.shouldBe(Condition.visible);
    }

    public ProductsPage addFirstProductToCart() {
        addToCartButtons.first().shouldBe(Condition.visible).click();
        return this;
    }

    public ProductsPage openCart() {
        cartIcon.click();
        return this;
    }

    public ProductsPage openMenu() {
        menuButton.click();
        return this;
    }

    public LoginPage clickLogout() {
        logoutLink.click();
        return new LoginPage();
    }

    public void verifyItemNames() throws IOException {
        Set<String> expectedNames = new HashSet<>(Files.readAllLines(Paths.get(EXPECTED_LINKS_FILE_PATH)));

        for (SelenideElement item : itemNames) {
            String itemNameText = item.getText();
            if (!expectedNames.contains(itemNameText)) {
                throw new AssertionError("Unexpected item name text: " + itemNameText);
            }
            expectedNames.remove(itemNameText);
        }

        if (!expectedNames.isEmpty()) {
            throw new AssertionError("Not all expected item names were found.");
        }
    }
}
