Feature: Corzaar Application login

  @login
  Scenario Outline: verify the login with valid and invalid details
    Given User is on Home page and click the sign in button
    When User is on login page
    And User enters the "<Mobilenumber>" of mobilenumber
    And User enters the "<FullName>" of fullname
    When User clicks the sign-in button
    Then User will navigate to the dashboard with "<Result>"

    Examples:
      | Mobilenumber | FullName               | Result |
      # |              |                        | Empty   |
      # |              | Apex Institute Manager | Invalid |
      # | 9080479636   |                        | Invalid |
      # | 908047963    | Apex Institute Manager | Invalid |
      | 9080479636   | Apex Institute Manager | Valid  |

  @otp
  Scenario Outline: Verify the Otp with valid and invalid details
    Given User is on Home page and click the sign in button
    When User is on login page
    Given User is on otp page and enter valid "<Mobilenumber>" , "<FullName>"
    And user click on submit button
    And User enter on "<Otp>" field
    And user click the verify button
    When user will navigate the merchant dashboard page "<Result>"

    Examples:
      | Mobilenumber | FullName               | Otp    | Result |
      # | 9080479636   | Apex Institute Manager |        | Empty   |
      # | 9080479636   | Apex Institute Manager | 9898   | Invalid |
      # | 9080479636   | Apex Institute Manager | 123456 | Invalid |
      # | 9080479636   | Apex Institute Manager | FGTRTR | Invalid |
      | 9080479636   | Apex Institute Manager | 482913 | Valid  |
