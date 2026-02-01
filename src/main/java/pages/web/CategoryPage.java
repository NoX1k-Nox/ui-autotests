package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CategoryPage {

    private WebDriver driver;

    private By title = By.cssSelector(".page-header h1");
    private By firstBook = By.cssSelector(".product_pod h3 a");

    public CategoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.findElement(title).getText();
    }

    public void openFirstBook() {
        driver.findElement(firstBook).click();
    }
}
