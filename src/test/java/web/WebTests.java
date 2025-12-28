package web;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.wikitesting.DriverFactory;
import org.wikitesting.pages.web.WebPage;

public class WebTests {

    private WebDriver driver;
    private WebPage wikipediaPage;
    private static final String BASE_URL = "https://ru.wikipedia.org/";

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = DriverFactory.createDriver();
        driver.manage().window().maximize();
        driver.get(BASE_URL);
        wikipediaPage = new WebPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testMainPageLoadAndElementsDisplay() {
        Assert.assertTrue(wikipediaPage.isMainPageContentDisplayed(), "Main page content is not displayed");
    }

    @Test
    public void testSearchFunctionality() {
        String searchQuery = "Россия";
        String expectedArticleTitle = "Россия";

        wikipediaPage.searchFor(searchQuery);

        String heading = wikipediaPage.getFirstHeadingText();

        Assert.assertEquals(heading, expectedArticleTitle, "Expected title: '" + expectedArticleTitle + "', actual: " + heading);
    }

    @Test
    public void testRandomPageNavigation() {
        wikipediaPage.isMainPageContentDisplayed();
        String originalUrl = driver.getCurrentUrl();

        wikipediaPage.clickRandomPageLink();

        Assert.assertNotEquals(driver.getCurrentUrl(), originalUrl, "URL did not change");
    }

    @Test
    public void testSearchInputInteractivity() {
        wikipediaPage.isMainPageContentDisplayed();

        Assert.assertTrue(wikipediaPage.isSearchInputDisplayedAndEnabled(), "Search input is not displayed");
    }
}
