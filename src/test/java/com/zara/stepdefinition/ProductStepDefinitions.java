package com.zara.stepdefinition;

import com.zara.steps.ProductSteps;
import io.cucumber.java.en.And;

public class ProductStepDefinitions {
    private final ProductSteps product = new ProductSteps();

    @And("User pick a random product and write its info and price to a txt file")
    public void pickRandomAndWrite() {
        product.pickRandomProductOpenAndWriteTxt();
    }
}
