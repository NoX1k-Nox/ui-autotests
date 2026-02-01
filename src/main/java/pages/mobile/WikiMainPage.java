package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WikiMainPage {

    private AndroidDriver driver;

    public WikiMainPage(AndroidDriver driver) {
        this.driver = driver;
    }

    // 🔹 Кнопка поиска (лупа / строка)
    private By searchContainer = By.id("org.wikipedia:id/search_container");

    private By searchInput = By.id("org.wikipedia:id/search_src_text");

    public void clickSearch() {
        driver.findElement(searchContainer).click();
    }

    public void typeSearch(String text) {
        driver.findElement(searchInput).sendKeys(text);
    }

    public boolean isSearchVisible() {
        return driver.findElement(searchContainer).isDisplayed();
    }
}
