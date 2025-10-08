package core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public abstract class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected PageFactoryManager pageFactoryManager;
    protected final static String baseUrl = "https://www.saucedemo.com/";

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(5), Duration.ofMillis(100));
        pageFactoryManager = PageFactoryManager.getInstance(driver);
        openHomePage();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
            PageFactoryManager.deleteInstance();
        }
    }

    public void openHomePage() {
        driver.get(baseUrl);
    }
}
