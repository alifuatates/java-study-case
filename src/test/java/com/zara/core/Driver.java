package com.zara.core;

import org.openqa.selenium.WebDriver;

public final class Driver {
    private static final ThreadLocal<WebDriver> TL = new ThreadLocal<>();

    public static void start() {
        if (TL.get() == null) {
            TL.set(WebDriverFactory.create());
        }
    }

    public static WebDriver get() {
        WebDriver d = TL.get();
        if (d == null) throw new IllegalStateException("Driver has not been started. Did Hooks@Before run?");
        return d;
    }

    public static void stop() {
        WebDriver d = TL.get();
        if (d != null) {
            d.quit();
            TL.remove();
        }
    }
}
