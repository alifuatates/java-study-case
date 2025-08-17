package com.zara.steps;

import com.zara.core.BasePage;
import com.zara.core.Config;
import com.zara.elements.HomeElements;
import com.zara.elements.LoginElements;

public class LoginSteps extends BasePage {

    public void openHome() {
        driver.get(Config.get("baseUrl"));
        try { driver.findElement(HomeElements.COOKIE_ACCEPT).click(); } catch (Exception ignored) {}
    }

    public void loginIfProvided() {
        String userName = Config.get("username");
        String password = Config.get("password");
        if (userName == null || userName.isBlank() || password == null || password.isBlank()) return;
        click(HomeElements.LOGIN_BUTTON);
        type(LoginElements.EMAIL, userName);
        type(LoginElements.PASSWORD, password);
        click(LoginElements.SUBMIT);
    }

    public void openAndLoginIfProvided() {
        openHome();
        loginIfProvided();
    }
}
