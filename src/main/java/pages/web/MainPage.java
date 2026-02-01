package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage {

    private WebDriver driver;

    private By bookItems = By.cssSelector(".product_pod");
    private By travelCategory = By.linkText("Travel");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://books.toscrape.com/");
    }

    public int getBooksCount() {
        return driver.findElements(bookItems).size();
    }

    public void clickTravelCategory() {
        driver.findElement(travelCategory).click();
    }
}
