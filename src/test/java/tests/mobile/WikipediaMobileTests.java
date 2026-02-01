package tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import pages.mobile.WikiArticlePage;
import pages.mobile.WikiMainPage;
import utils.DriverFactory;
import utils.Gestures;
import utils.PopupsHandler;

import java.time.Duration;


public class WikipediaMobileTests {

    private AndroidDriver driver;
    private WebDriverWait wait;

    @BeforeClass
    public void setup() {
        driver = DriverFactory.createAndroidDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        skipOnboardingIfPresent();
    }

    @AfterClass
    public void teardown() {
        driver.quit();
    }

    @Test(priority = 1)
    public void appShouldOpen() {
        WikiMainPage mainPage = new WikiMainPage(driver);

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("org.wikipedia:id/search_container")
        ));

        Assert.assertTrue(mainPage.isSearchVisible(), "Поле поиска не отображается!");
    }

    @Test(priority = 2)
    public void searchJavaArticle() {
        WikiMainPage mainPage = new WikiMainPage(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@text='Search Wikipedia']")
        ));
        openJavaArticle();

        WikiArticlePage articlePage = new WikiArticlePage(driver);
        PopupsHandler.tryClosePopups(driver);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("org.wikipedia:id/page_contents_container")
        ));

        String actualTitle = articlePage.getTitle();
        Assert.assertFalse(actualTitle.isEmpty(), "Заголовок статьи пустой!");
        Assert.assertTrue(actualTitle.contains("Java"),
                "Заголовок не содержит 'Java'. Получено: '" + actualTitle + "'");
    }

    @Test(priority = 3)
    public void scrollArticleDown() {
        Gestures.swipeUp(driver);
        Gestures.swipeUp(driver);
        Gestures.swipeUp(driver);
    }

    private void openJavaArticle() {
        WikiMainPage mainPage = new WikiMainPage(driver);

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("org.wikipedia:id/search_container")
        ));
        mainPage.clickSearch();
        PopupsHandler.tryClosePopups(driver);

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.id("org.wikipedia:id/search_src_text")
        ));
        mainPage.typeSearch("Java");

        WebElement result = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//android.widget.TextView[@text='Java (programming language)']")
                )
        );
        result.click();
    }

    private void skipOnboardingIfPresent() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {
            if (!driver.findElements(By.id("org.wikipedia:id/fragment_onboarding_skip_button")).isEmpty()) {
                driver.findElement(By.id("org.wikipedia:id/fragment_onboarding_skip_button")).click();
            }

            if (!driver.findElements(By.id("org.wikipedia:id/accept_button")).isEmpty()) {
                driver.findElement(By.id("org.wikipedia:id/accept_button")).click();
            }

            for (int i = 0; i < 3; i++) {
                if (!driver.findElements(By.id("org.wikipedia:id/primaryButton")).isEmpty()) {
                    driver.findElement(By.id("org.wikipedia:id/primaryButton")).click();
                    Thread.sleep(500);
                }
            }

        } catch (Exception e) {
            // ignore
        }
    }
}
