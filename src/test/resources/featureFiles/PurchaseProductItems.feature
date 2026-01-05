@regression
Feature: Purchase highest price products

  Scenario Outline: Login and add cheapest product to the basket and purchase it
    Given I login to Sauce labs home page with "<username>" and "<password>"
    Then I select highest price product and add to the basket
    And I click on remove button in "Your Cart" page

    Examples:
      | username      | password     |
      | standard_user | secret_sauce |
	