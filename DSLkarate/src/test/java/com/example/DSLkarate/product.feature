Feature: Product API Testing

  Background:
    * url 'http://localhost:8080'

  Scenario: Get a specific product by ID
    Given path '/products/123'
    When method get
    Then status 200
    And match response == { id: 123, name: 'Widget', price: 19.99 }
    And match response.name == '#string'

