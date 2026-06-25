Feature: Adding employees using different ways
  Background:
        When user enters valid admin username and password
        And user clicks on login button
        Then user is able to login successfully
        When user clicks on PIM option
        And user clicks on add employee option

  @test
  Scenario: Adding employee data without ID
    When user enters employee first name and middle name and last name
    And user clicks on save button
    Then user is able to see employee added successfully

  @test
  Scenario: Adding employee using data and ID
    When user enters employee "Isaac" and "ms" and "Jacob" values and ID
    And user clicks on save button
    Then user is able to see employee added successfully

  @test
  Scenario: Failed of Adding employee without last name
    When user enters employee first name and middle name but Cancel last name
    And user clicks on save button
    Then user is able to see error message called required

  @test
  Scenario: Verify The Employee Exist in the Data Base
    When user click on employee list and search by Name
    And user clicks on Search button
    Then user is able to see  the employee added successfully










