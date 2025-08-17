package com.zara.steps;

import com.zara.core.BasePage;
import com.zara.core.enums.WaitDuration;
import com.zara.elements.CartElements;
import com.zara.elements.ProductDetailElements;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.util.Assert;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static com.zara.steps.ProductSteps.parsePrice;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CartSteps extends BasePage {

    public void openCart() {
        sleep(WaitDuration.MEDIUM);
    if (isElementVisible(ProductDetailElements.VIEW_CART_BTN)) {
            click(ProductDetailElements.VIEW_CART_BTN);
        } else {
            click(ProductDetailElements.OPEN_CART);
        }
    }

    public int getCartPrice() {
        String cartPrice = getText(CartElements.CART_ITEM_PRICE);
        return parsePrice(cartPrice);
    }

    public void increaseQtyToAndAssert(int targetQty) {
        Logger logger = LogManager.getLogger(getClass());

        int currentQty = Integer.parseInt(
                presentElement(CartElements.INPUT_QTY).getAttribute("value")
        );

        logger.info("Current product quantity: {}", currentQty);
        logger.info("Target product quantity: {}", targetQty);

        while (currentQty < targetQty) {
            click(CartElements.BTN_INCREASE);
            currentQty = Integer.parseInt(
                    presentElement(CartElements.INPUT_QTY).getAttribute("value")
            );
            logger.debug("Updated product quantity: {}", currentQty);
        }

        assertEquals(
                targetQty,
                currentQty,
                String.format("Expected quantity (%d) does not match actual quantity (%d)", targetQty, currentQty)
        );

        logger.info("Quantity successfully set to {} ✅", currentQty);
    }


    public void removeItemAndAssertEmpty() {
        Logger logger = LogManager.getLogger(getClass());

        logger.info("Attempting to remove item from cart...");
        click(CartElements.REMOVE_ITEM);
        sleep(WaitDuration.MEDIUM);

        boolean emptyMsg = isElementPresent(CartElements.EMPTY_CART_TEXT);
        boolean noItems = !isElementPresent(CartElements.CART_ITEM_PRICE);

        logger.debug("Empty cart message visible: {}", emptyMsg);
        logger.debug("No cart items detected: {}", noItems);

        if (!(emptyMsg || noItems)) {
            logger.error("Cart is not empty after removing item!");
            throw new AssertionError("Cart does not look empty after removal!");
        }

        logger.info("Cart is empty ✅");
    }

    public void verifyProductPriceValue(Integer detailPrice, Integer cartPrice){
        Logger logger = LogManager.getLogger(getClass());
        assertEquals(detailPrice, cartPrice, "Product detail price and cart price are not equal");
        logger.info("✅ Product detail price {} TL and cart price {} TL are equal", detailPrice, cartPrice);

    }

}
