package com.zara.core;

import com.zara.core.enums.WaitDuration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage() {
        this.driver = Driver.get();
        int waitSec = Config.getInt("defaultWait", Config.getInt("explicitWaitSec", 10));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(waitSec));
    }

    protected WebElement $(By by) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    protected void type(By by, String text) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        el.click();
        el.clear();
        el.sendKeys(text);
    }

    public void click(String xpathTemplate, String value) {
        String formattedXpath = String.format(xpathTemplate, value);
        By locator = By.xpath(formattedXpath);
        int timeout = Integer.parseInt(Config.get("timeout.default"));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public void clearText(By locator) {
        WebElement element = $(locator);
        element.click();
        element.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
    }


    public void typeAndEnter(By locator, String text) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
        el.clear();
        el.sendKeys(text, Keys.ENTER);
    }

    public String getText(By locator) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return el.getText().trim();

    }

    protected void click(By by) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(12));

        for (int i = 0; i < 3; i++) {
            try {
                WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(by));
                el = wait.until(ExpectedConditions.refreshed(
                        ExpectedConditions.elementToBeClickable(el)
                ));
                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].scrollIntoView({block:'center'});", el);
                el.click();
                return;
            } catch (StaleElementReferenceException | ElementClickInterceptedException e) {
                if (i == 2) {
                    // son şans: JS click
                    WebElement el = driver.findElement(by);
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
                    return;
                }
                try { Thread.sleep(200); } catch (InterruptedException ignored) {}
            }
        }
    }
    public void clickElementWithJs(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

    }

    public void clickElementWithJs(WebElement element, WaitDuration duration) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        waitUntilStale(element,duration);
    }



    public void scrollIntoViewCenter(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    protected WebElement presentElement(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }


    protected boolean isElementPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    protected boolean isElementVisible(By locator) {
        try {
            WebElement el = driver.findElement(locator);
            return el.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }

    protected boolean isElementVisible(By locator, String... args) {
        try {
            String rawXpath = locator.toString().replace("By.xpath: ", "");
            String formattedXpath = String.format(rawXpath, (Object[]) args);
            WebElement el = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath(formattedXpath))
            );

            return el.isDisplayed();
        } catch (TimeoutException | NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }

    protected void waitUntilStale(WebElement element, WaitDuration duration) {
        new WebDriverWait(driver, Duration.ofSeconds(duration.getSeconds()))
                .until(ExpectedConditions.stalenessOf(element));
    }


    public void sleep(WaitDuration duration) {
        try {
            Thread.sleep(duration.getSeconds() * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}
