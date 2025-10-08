package ui;

import core.AuthBaseTest;
import org.testng.annotations.Test;

public class ProductsTest extends AuthBaseTest {


    @Test(description = "Verify that all product names match the expected list")
    public void verifyProductNamesMatchExpectedList() throws Exception {
        productsPage.verifyItemNames();
    }
}
