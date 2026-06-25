Feature: User story for login relate Scenarios


  @error
  Scenario: Validate error message in empty input
    Given user is able to access HRMS application
    When user enters valid admin username and empty password
    And user clicks on login button
    Then user is able to see "Required" Error message

  @error
  Scenario: Validate error message in empty input
    Given user is able to access HRMS application
    When user enters empty username and valid password
    And user clicks on login button
    Then user is able to see "Required" Error message

@error
  Scenario: Validate error message with false data
    Given user is able to access HRMS application
    When user enters invalid admin username and password
    And user clicks on login button
    Then user is able to see error message

  @smoke
  Scenario: Valid admin login
    Given user is able to access HRMS application
    When user enters valid admin username and password
    And user clicks on login button
    Then user is able to log in Successfully








