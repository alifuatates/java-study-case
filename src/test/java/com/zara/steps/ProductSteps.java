package com.zara.steps;

import com.zara.core.BasePage;
import com.zara.core.enums.WaitDuration;
import com.zara.elements.ProductDetailElements;
import com.zara.elements.ProductListElements;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;

public class ProductSteps extends BasePage {

    public String pickRandomProductOpenAndWriteTxt() {
        List<WebElement> items = driver.findElements(ProductListElements.PRODUCT_TILES);
        if (items.isEmpty()) throw new RuntimeException("No product found on the list");
        WebElement chosen = items.get(new Random().nextInt(items.size()));
        clickElementWithJs(chosen,WaitDuration.MEDIUM);
        String titleText = getText(ProductDetailElements.PRODUCT_TITLE).trim();
        String priceText = getText(ProductDetailElements.PRODUCT_PRICE).trim();
        com.zara.core.TestData.writeTextFile("output/selected_product.txt", titleText + System.lineSeparator() + priceText);
        return titleText + " - " + priceText;
    }

    public static int parsePrice(String s) {
        String clean = s.replaceAll("[^0-9,]", "")
                .replace(".", "")
                .replace(",", ".");
        if (clean.isBlank()) return 0;
        // örn: "1.690,00 TL" → "1690.00"
        double d = Double.parseDouble(clean);
        return (int) Math.round(d); // 1690 döner
    }

    public int getDetailPrice() {
        String priceText = getText(ProductDetailElements.PRODUCT_PRICE);
        return parsePrice(priceText);
    }

    public void addToCartProductDetail() {
        click(ProductDetailElements.ADD_TO_CART);
    }

    public void selectRandomSize() {
        Logger logger = LogManager.getLogger(getClass());
        List<WebElement> sizes = driver.findElements(ProductDetailElements.PRODUCT_SIZE);

        if (sizes.isEmpty()) {
            logger.info("Size menu options not found in DOM, add product cart. ✅");
            return;
        }

        List<WebElement> visibleSizes = driver.findElements(ProductDetailElements.PRODUCT_SIZE)
                .stream()
                .filter(WebElement::isDisplayed)
                .toList();

        if (visibleSizes.isEmpty()) {
            System.out.println("Size options not visible, skipping.");
            return;
        }

        WebElement randomSize = visibleSizes.get(new Random().nextInt(visibleSizes.size()));
        clickElementWithJs(randomSize, WaitDuration.MEDIUM);
    }
}
