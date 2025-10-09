package ui;

import core.AuthBaseTest;
import io.qameta.allure.*;
import org.testng.annotations.Test;

@Epic("E-commerce Flow")
@Feature("Product Catalog")
public class ProductsTest extends AuthBaseTest {

    @Test(description = "Verify that all product names on the page match the expected list from resources")
    @Story("Product List Validation")
    public void verifyProductNamesMatchExpectedList() throws Exception {
        productsPage.verifyItemNames();
    }
}