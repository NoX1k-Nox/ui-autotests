package utils;

import io.appium.java_client.android.AndroidDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.URL;

public class DriverFactory {

    public static WebDriver createWebDriver() {
        WebDriverManager.chromedriver().setup();
        return new ChromeDriver();
    }

    public static AndroidDriver createAndroidDriver() {
        try {
            DesiredCapabilities caps = new DesiredCapabilities();
            caps.setCapability("platformName", "Android");
            caps.setCapability("deviceName", "Android Emulator");
            caps.setCapability("automationName", "UiAutomator2");

            caps.setCapability("appPackage", "org.wikipedia");
            caps.setCapability("appActivity", ".main.MainActivity");

            caps.setCapability("autoGrantPermissions", true);
            caps.setCapability("noReset", false);
            caps.setCapability("disableWindowAnimation", true);

            return new AndroidDriver(
                    new URL("http://127.0.0.1:4723/"),
                    caps
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
