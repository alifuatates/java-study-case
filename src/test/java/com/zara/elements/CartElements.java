package com.zara.elements;

import org.openqa.selenium.By;

public final class CartElements {
    private CartElements(){}
    public static final By CART_ITEM_PRICE = By.cssSelector(".shop-cart-item-pricing__container .money-amount__main");
    public static final By BTN_INCREASE = By.cssSelector(".zds-quantity-selector__increase");
    public static final By BTN_DECREASE = By.cssSelector(".zds-quantity-selector__decrease");
    public static final By INPUT_QTY    = By.cssSelector(".zds-quantity-selector__units");
    public static final By REMOVE_ITEM = By.cssSelector("button[data-qa-action='remove-order-item']");
    public static final By EMPTY_CART_TEXT = By.xpath("//div[@class='zds-empty-state__title']/span");
}
