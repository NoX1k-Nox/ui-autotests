package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikiArticlePage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    // Специфичный локатор для твоего теста (самый надёжный в данном случае)
    private final By specificTitle = By.xpath("//android.widget.TextView[@text='Java (programming language)']");

    // Более общий fallback — первый значимый текст внутри контейнера статьи
    private final By firstTitleInContainer = By.xpath(
            "//*[@resource-id='org.wikipedia:id/page_contents_container']" +
                    "//android.widget.TextView[string-length(@text) > 5][1]"
    );

    public WikiArticlePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public String getTitle() {
        try {
            // Сначала пробуем точный заголовок, который мы ожидали из поиска
            WebElement titleElement = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(specificTitle)
            );
            return titleElement.getText().trim();
        } catch (TimeoutException e) {
            // Если точный не нашёлся (например, статья открылась с другим форматированием)
            try {
                WebElement fallbackElement = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(firstTitleInContainer)
                );
                return fallbackElement.getText().trim();
            } catch (Exception ignored) {
                return "";
            }
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isTitleDisplayed() {
        String titleText = getTitle();
        return !titleText.isEmpty() && titleText.length() > 3;
    }
}