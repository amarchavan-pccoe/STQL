Feature: Login API Test

  Background:
    * url 'http://localhost:8080/api'

  Scenario: Admin Login Test
    Given path 'login'
    And request { "username": "admin", "password": "1234" }
    When method post
    Then status 200
    And match response.status == 'success'