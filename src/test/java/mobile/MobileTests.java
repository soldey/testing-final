package mobile;

import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.wikitesting.DriverFactory;
import org.wikitesting.pages.mobile.AppiumPage;
import org.wikitesting.pages.mobile.wiki.OnboardingPage;

public class MobileTests {

    private AndroidDriver driver;
    private AppiumPage appPage;
    private OnboardingPage onboardingPage;

    @BeforeMethod
    public void setup() throws Exception {
        driver = DriverFactory.createAndroidDriver(
                "org.wikipedia.alpha",
                "org.wikipedia.main.MainActivity",
                "http://127.0.0.1:4723"
        );
        appPage = new AppiumPage(driver);
        onboardingPage = new OnboardingPage(driver);
        onboardingPage.skipIfPresent();
        Thread.sleep(3000);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(priority = 1)
    public void testMainScreenSearchIsDisplayed() {
        boolean isDisplayed = appPage.isSearchContainerDisplayed();
        System.out.println("Поле поиска отображается: " + isDisplayed);
        Assert.assertTrue(isDisplayed);
    }

    @Test(priority = 2)
    public void testSearchAndNavigateBack() throws InterruptedException {
        appPage.searchForArticle("Selenium");
        Thread.sleep(3000);

        String title = appPage.getArticleTitle();
        System.out.println("Открыта статья: " + title);

        appPage.navigateBack();
        Thread.sleep(2000);

        boolean isDisplayed = appPage.isSearchContainerDisplayed();
        Assert.assertTrue(isDisplayed, "После возврата должно быть видно поле поиска");
    }
}
