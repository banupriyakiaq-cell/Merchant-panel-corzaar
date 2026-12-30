Feature: Verify the Merchant panel

  Scenario Outline: verify the Funnel Insight
    Given user click the Funnel Insight module
    When user click the refresh button
    And user select the coursedropdown "<Course>"
    And user verify the selected option "<Course>" displayed
    And user select the range dropdown "<Range>"
    And user verify the selected range option "<Range>" displayed
    And verify the dashboard updated details is displayed correctly

    Examples:
      | Course       | Range        |
      | c++          | Last 7 days  |
      | java         | Last 30 days |
      | mobilewright | Last 60 days |
      | SQL          | Last 90 days |
