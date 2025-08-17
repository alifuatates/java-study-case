package com.zara.elements;

import org.openqa.selenium.By;

public final class HomeElements {
    private HomeElements(){}

    //By
    public static final By COOKIE_ACCEPT = By.cssSelector("button[aria-label*='Kabul' i], button[aria-label*='Accept' i], button#onetrust-accept-btn-handler");
    public static final By LOGIN_BUTTON = By.cssSelector("a[data-qa-id='layout-header-user-logon']");
    public static final By MENU_BUTTON = By.cssSelector("button[data-qa-id='layout-header-toggle-menu']");
    public static final By SEARCH_OPEN = By.xpath("//a[@data-qa-id='header-search-text-link']");
    public static final By SEARCH_INPUT = By.id("search-home-form-combo-input");

    //String
    public static final String CATEGORY_TEMPLATE = "//span[@class='layout-categories-category-name' and contains(., '%s')]";
    public static final String SUBCATEGORY_TEMPLATE = "//span[@class='layout-categories-category-name' and contains(., '%s')]";
}
