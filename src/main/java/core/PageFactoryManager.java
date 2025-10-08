package core;

import business.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class PageFactoryManager {
    private static PageFactoryManager instance;
    private WebDriver driver;

    private PageFactoryManager(WebDriver driver) {
        this.driver = driver;
    }

    public static PageFactoryManager getInstance(WebDriver driver) {
        if (instance == null) {
            instance = new PageFactoryManager(driver);
        }
        return instance;
    }

    public static void deleteInstance() {
        instance = null;
    }

    public HomePage getHomePage() {
        return PageFactory.initElements(driver, HomePage.class);
    }
}
