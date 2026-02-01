package utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class PopupsHandler {

    private static final List<By> POSSIBLE_CLOSE_LOCATORS = Arrays.asList(
            By.id("org.wikipedia:id/dialog_close_button"),
            By.xpath("//*[@content-desc='Close']")
    );

    public static void closeAllPopups(AppiumDriver driver) {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(4));

        for (int attempt = 0; attempt < 4; attempt++) {
            boolean closedSomething = false;

            for (By locator : POSSIBLE_CLOSE_LOCATORS) {
                try {
                    shortWait.until(d -> {
                        var elements = driver.findElements(locator);
                        if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                            elements.get(0).click();
                            return true;
                        }
                        return false;
                    });
                    closedSomething = true;
                    Thread.sleep(300);
                } catch (Exception ignored) {
                }
            }

            if (!closedSomething) {
                break;
            }
        }
    }

    public static void tryClosePopups(AppiumDriver driver) {
        closeAllPopups(driver);
    }
}