package com.zara.elements;

import org.openqa.selenium.By;

public final class LoginElements {
    private LoginElements(){}
    public static final By EMAIL = By.cssSelector("input[type='email']");
    public static final By PASSWORD = By.cssSelector("input[type='password']");
    public static final By SUBMIT = By.cssSelector("button[data-qa-id='logon-form-submit']");
}
