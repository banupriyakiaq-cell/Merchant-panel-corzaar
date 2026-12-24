Feature: verify the overview module

  @icons
  Scenario: verify the overview module
    Given User is on the Dashboard page
    When user clicks the sidebar collapse arrow
    And sidebar should be collapsed
    And sidebar icons should be displayed
    And user click on the sidebar expend arrow
    Then sidebar should be expended
    And click refersh button

  Scenario Outline: verify the filter option
    Given user clik the "<DateRange>" dropdown
    Then validate the "<DateRange>" displayed message correctly
    And user click the "<Course>"  course dropdown
    And Validate the course "<Course>" displayed message correctly
    And user click the "<Batch>"  batch dropdown
    And Validate the  batch "<Batch>" displayed message correctly
    And user click the "<Status>" Status dropdown
    Then Validate the Status "<Status>" displayed message correctly

    Examples:
      | DateRange    | Course             | Batch                        | Status           |
      | Last 7 days  | Data Analytics     | DA-1005 · Data Analytics     | All statuses     |
      | Last 30 days | UI/UX Design       | UX-0912 · UI/UX Design       | Paid             |
      | Last 90 days | Python Programming | PY-0403 · Python Programming | Pending payment  |
      | Year to date | Digital Marketing  | DM-0621 · Digital Marketing  | Failed / expired |

  Scenario: Graph validation
    Given user click the Graphical icon previouse period
    When user click the day link
    And user click the week link
    And user click the month link
