package com.zara.stepdefinition;

import com.zara.steps.CartSteps;
import com.zara.steps.ProductSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CartStepDefinitions {
    private final CartSteps cart = new CartSteps();
    private final ProductSteps product = new ProductSteps();
    private int detailPrice;
    private int cartPrice;

    @And("User add the product to the cart")
    public void addToCart() {
        detailPrice = product.getDetailPrice();
        product.addToCartProductDetail();
        product.selectRandomSize();
    }

    @Then("User open the cart")
    public void userOpenTheCart() {
        cart.openCart();

    }

    @Then("User the product page price should equal the cart price")
    public void userTheProductPagePriceShouldEqualTheCartPrice() {
        cartPrice = cart.getCartPrice();
        cart.verifyProductPriceValue(detailPrice, cartPrice);
    }

    @And("User increase quantity to {int} and verify")
    public void increaseQty(int quantity) {
        cart.increaseQtyToAndAssert(quantity);
    }

    @And("User remove the product from the cart and verify it is empty")
    public void removeAndAssertEmpty() {
        cart.removeItemAndAssertEmpty();
    }
}
