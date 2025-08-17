package com.zara.steps;

import com.zara.core.BasePage;
import com.zara.core.TestData;
import com.zara.elements.HomeElements;
import com.zara.elements.ProductListElements;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.util.Assert;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class CategorySteps extends BasePage {

    public void openCategoryMenu() {
        click(HomeElements.MENU_BUTTON);
    }

    public void goToCategory(String selectCategoryValue) {
        click(HomeElements.CATEGORY_TEMPLATE,selectCategoryValue);
    }

    public void goToSubCategory(String selectSubCategoryValue) {
        click(HomeElements.SUBCATEGORY_TEMPLATE,selectSubCategoryValue);
    }

    public void enterFirstExcelKeyword() {
        click(HomeElements.SEARCH_OPEN);
        type(HomeElements.SEARCH_INPUT, TestData.readCell("testdata.xlsx", 0, 0));
    }

    public void clearSearchBox() {
        clearText(HomeElements.SEARCH_INPUT);
    }

    public void enterSecondExcelKeywordAndPressEnter() {
        typeAndEnter(HomeElements.SEARCH_INPUT, TestData.readCell("testdata.xlsx", 0, 1));

    }

    public void isCategoryFilterNameVisible(String categoryFilterName) {
        Logger logger = LogManager.getLogger(getClass());
        boolean visible = isElementVisible(ProductListElements.ALL_SEE, categoryFilterName);

        if (visible) {
            logger.info("Category '{}' is visible ✅", categoryFilterName);
        } else {
            logger.warn("Category '{}' is NOT visible ❌", categoryFilterName);
        }
        Assertions.assertTrue(isElementVisible(ProductListElements.ALL_SEE, categoryFilterName));
    }
}
