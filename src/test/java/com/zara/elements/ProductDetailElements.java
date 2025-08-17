package com.zara.elements;

import org.openqa.selenium.By;

public final class ProductDetailElements {
    private ProductDetailElements(){}
    public static final By PRODUCT_TITLE = By.cssSelector("h1.product-detail-info__header-name[data-qa-qualifier='product-detail-info-name']");
    public static final By PRODUCT_PRICE = By.cssSelector(".product-detail-info__price .money-amount__main");
    public static final By ADD_TO_CART = By.cssSelector("button[data-qa-action='add-to-cart']");
    public static final By OPEN_CART = By.cssSelector("a[data-qa-id='layout-header-go-to-cart']");
    public static final By VIEW_CART_BTN = By.cssSelector("button[data-qa-action='nav-to-cart']");
    public static final By PRODUCT_SIZE = By.cssSelector("ul.size-selector-sizes li.size-selector-sizes-size--enabled button");
}
