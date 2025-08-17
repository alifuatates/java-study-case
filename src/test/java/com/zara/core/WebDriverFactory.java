package com.zara.core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public final class WebDriverFactory {

    public enum Browser { CHROME, FIREFOX, EDGE }

    public static WebDriver create() {
        String b = String.valueOf(Config.get("browser")).toUpperCase();
        Browser browser = Browser.valueOf(b.isBlank() ? "CHROME" : b);

        switch (browser) {
            case FIREFOX -> {
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions fx = new FirefoxOptions();
                fx.setPageLoadStrategy(PageLoadStrategy.NORMAL);
                return new org.openqa.selenium.firefox.FirefoxDriver(fx);
            }
            case EDGE -> {
                WebDriverManager.edgedriver().setup();
                EdgeOptions ex = new EdgeOptions();
                ex.setPageLoadStrategy(PageLoadStrategy.NORMAL);
                return new org.openqa.selenium.edge.EdgeDriver(ex);
            }
            default -> {
                WebDriverManager.chromedriver().setup();
                ChromeOptions cx = new ChromeOptions();
                cx.setPageLoadStrategy(PageLoadStrategy.NORMAL);
                if ("true".equalsIgnoreCase(Config.get("headless"))) {
                    cx.addArguments("--headless=new");
                }
                return new org.openqa.selenium.chrome.ChromeDriver(cx);
            }
        }
    }
}
