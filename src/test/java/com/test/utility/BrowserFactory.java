package com.test.utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserFactory {

    public static WebDriver startApplication(WebDriver driver, String browserName, String appUrl) {

        if (browserName.equalsIgnoreCase("Chrome")) {

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");

            // 🔥 Selenium Manager gère automatiquement le ChromeDriver
            driver = new ChromeDriver(options);

        } else if (browserName.equalsIgnoreCase("Firefox")) {

            // 🔥 Selenium Manager gère automatiquement le GeckoDriver
            driver = new FirefoxDriver();

        } else {
            throw new RuntimeException("Browser not supported: " + browserName);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(300));
        driver.get(appUrl);

        return driver;
    }

    public static void quitBrowser(WebDriver driver) {
        if (driver != null) {
            driver.quit();
        }
    }
}
