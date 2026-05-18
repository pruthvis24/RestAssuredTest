Feature: Item Management API

  Scenario Outline: Ability to create an item
    Given a "<itemName>" item is prepared
    And the CPU model is "<cpuModel>"
    And has a price of "<price>"
    When the request to add the item is made
    Then a 200 response code is returned
    And a "<itemName>" is created

    Examples:
      | itemName             | cpuModel      | price   |
      | Apple MacBook Pro 16 | Intel Core i9 | 1849.99 |
      | Dell XPS 15          | Intel i7      | 1499.99 |
      | MacBook Air M3       | Apple M3      | 1999.99 |

  Scenario: Ability to return an item
    Given create an item
    When the request to retrieve the item is made
    Then the item details are returned

  Scenario: Ability to list multiple items
    When the request to list all items is made
    Then multiple items are returned

  Scenario: Ability to delete an item
    Given create an item
    When the request to delete the item is made
    Then the item is deleted successfully

#     Negative scenario
  Scenario: Unauthenticated access failure
    Given create an item
    When the request to retrieve the item is made without authentication
    Then a 403 response code is returned

  Scenario: Retrieving a non-existent item returns not found
    Given an item id "8081819d82fab6019e3a045e4a4c12" does not exist
    When the request to retrieve the item is made
    Then a 404 response code is returned

