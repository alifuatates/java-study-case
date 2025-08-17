Feature: Zara study case

  @test
  Scenario: Search via Excel data and  verify cart operations
    Given User open Zara home page is open and login is performed if provided
    When User open the category menu
    When User navigate to "Erkek" category
    When User navigate to "TÜMÜNÜ GÖR" sub category
    Then User should see "TÜMÜNÜ GÖR" search product result page
    And User enter the first Excel cell keyword into the search box
    And User clear the search box
    And User enter the second Excel cell keyword and press Enter
    And User pick a random product and write its info and price to a txt file
    And User add the product to the cart
    And User open the cart
    Then User the product page price should equal the cart price
    And User increase quantity to 2 and verify
    And User remove the product from the cart and verify it is empty

  @test
  Scenario: Fail Scenario with report view
    Given User open Zara home page is open and login is performed if provided
    When User open the category menu
    When User navigate to "Erkek" category
    When User navigate to "TÜMÜNÜ GÖR" sub category
    Then User should see "FAIL SCENARIO" search product result page