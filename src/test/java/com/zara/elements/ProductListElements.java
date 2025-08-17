package com.zara.elements;

import org.openqa.selenium.By;

public final class ProductListElements {
    private ProductListElements(){}
    public static final By PRODUCT_TILES = By.cssSelector("a[href*='/tr/tr/'] article, a.product-link, a._product");
    public static final By ALL_SEE = By.xpath("//nav[contains(@class,'category-topbar-related-categories')]//a[normalize-space(text())='%s']");
}
