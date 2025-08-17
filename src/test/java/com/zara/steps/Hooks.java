package com.zara.steps;

import com.zara.core.Driver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {
    private static final Logger log = LogManager.getLogger(Hooks.class);

    @Before
    public void beforeScenario() {
        Driver.start();
        log.info("WebDriver started");
    }

    @After
    public void afterScenario(io.cucumber.java.Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] shot = ((TakesScreenshot) Driver.get()).getScreenshotAs(OutputType.BYTES);
            Allure.getLifecycle().addAttachment("Failure Screenshot", "image/png", "png", shot);
        }
        Driver.stop();
        log.info("WebDriver stopped");
    }
}
