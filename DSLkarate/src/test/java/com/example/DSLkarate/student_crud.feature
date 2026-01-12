Feature: Student Management CRUD

  Background:
    * url 'http://localhost:8080/students'

  Scenario: Full CRUD Lifecycle
    # 1. ADD (POST)
    Given request { name: 'John Doe', age: 20 }
    When method post
    Then status 200
    And match response.id == '#number'
    * def studentId = response.id

    # 2. READ (GET)
    Given path studentId
    When method get
    Then status 200
    And match response.name == 'John Doe'

    # 3. UPDATE (PUT)
    Given path studentId
    And request { name: 'John Updated', age: 21 }
    When method put
    Then status 200
    And match response.name == 'John Updated'

    # 4. DELETE
    Given path studentId
    When method delete
    Then status 200

    # 5. VERIFY DELETED
    Given path studentId
    When method get
    Then status 200
    And match response == {}