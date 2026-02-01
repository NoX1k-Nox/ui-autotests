package tests.web;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.web.BookPage;
import pages.web.CategoryPage;
import pages.web.MainPage;
import utils.DriverFactory;
import utils.Waits;

public class BooksWebTests {

    private WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = DriverFactory.createWebDriver();
    }

    @AfterClass
    public void teardown() {
        driver.quit();
    }

    @Test
    public void mainPageShouldOpen() {
        MainPage main = new MainPage(driver);
        main.open();

        Assert.assertTrue(main.getBooksCount() > 0, "Книги не найдены!");
    }

    @Test
    public void travelCategoryShouldOpen() {
        MainPage main = new MainPage(driver);
        main.open();
        main.clickTravelCategory();

        CategoryPage category = new CategoryPage(driver);
        Assert.assertEquals(category.getTitle(), "Travel");
    }

    @Test
    public void bookPageShouldOpen() {
        MainPage main = new MainPage(driver);
        main.open();
        Waits.pause(1000);
        main.clickTravelCategory();
        Waits.pause(1000);

        CategoryPage category = new CategoryPage(driver);
        category.openFirstBook();
        Waits.pause(1500);

        BookPage book = new BookPage(driver);

        Assert.assertFalse(book.getTitle().isEmpty());
        Assert.assertTrue(book.getPrice().contains("£"));
    }
}
