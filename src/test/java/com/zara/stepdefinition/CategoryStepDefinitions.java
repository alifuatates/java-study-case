package com.zara.stepdefinition;

import com.zara.steps.CategorySteps;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Locale;

public class CategoryStepDefinitions {
    private final CategorySteps category = new CategorySteps();

    @When("User open the category menu")
    public void userOpenTheMenu() {
        category.openCategoryMenu();
    }

    @When("User navigate to {string} category")
    public void navigateToCategory(String selectCategoryValue) {
        String normalizedValue = selectCategoryValue.toUpperCase(Locale.ROOT).trim();
        category.goToCategory(normalizedValue);
    }

    @When("User navigate to {string} sub category")
    public void navigateToSubCategory(String selectSubCategoryValue) {
        String normalizedValue = selectSubCategoryValue.toUpperCase(Locale.ROOT).trim();
        category.goToSubCategory(normalizedValue);
    }

    @And("User enter the first Excel cell keyword into the search box")
    public void enterFirstExcelCell() {
        category.enterFirstExcelKeyword();
    }

    @And("User clear the search box")
    public void clearSearchBox() {
        category.clearSearchBox();
    }

    @And("User enter the second Excel cell keyword and press Enter")
    public void enterSecondExcelAndEnter() {
        category.enterSecondExcelKeywordAndPressEnter();
    }

    @Then("User should see {string} search product result page")
    public void userShouldSeeProductResultPage(String categoryFilterName) {
        String normalizedValue = categoryFilterName.toLowerCase(Locale.ROOT).trim();
        category.isCategoryFilterNameVisible(normalizedValue);

    }
}
