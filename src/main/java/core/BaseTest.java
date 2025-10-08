package core;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public abstract class BaseTest {

    @BeforeMethod
    public void setUp() {
        Configuration.timeout = 5000;
        Configuration.baseUrl = ConfigReader.get("base.url");
        Configuration.reportsFolder = "target/screenshots";
        Selenide.open(Configuration.baseUrl);
        getWebDriver().manage().window().maximize();
    }

    @AfterMethod
    public void tearDown() {
        Selenide.closeWebDriver();
    }
}
