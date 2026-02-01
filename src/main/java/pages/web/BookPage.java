package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BookPage {

    private WebDriver driver;

    private By title = By.cssSelector(".product_main h1");
    private By price = By.cssSelector(".price_color");

    public BookPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.findElement(title).getText();
    }

    public String getPrice() {
        return driver.findElement(price).getText();
    }
}
