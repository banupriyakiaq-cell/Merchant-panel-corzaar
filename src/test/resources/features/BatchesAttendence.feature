Feature: verify the merchant panel

  Scenario Outline: verify the Batches & Attendance Module
    Given user is on the Batches&Attendance Module page
    When user click the Batches&Attendance link
    And user click the create cohort batch button the window should be open
    And user select the courses details in dropdown option
    And user enter the courseCoordinator "<Coordinator>" details
    And user enter the date in "<WeeklyShedule>"
    And user enter the startdate "<StartDate>"
    And user enter the enddate "<EndDate>"
    And user alcate the seat capacity "<Seat>"
    And user enter the classroom Link "<Link>"
    And user click the generatesession Button
    And verify the popup window validation "<Result>"
    And user click cancel button the window should be closed
    And user click the cancel icon the window should be closed

    Examples:
      | Coordinator | WeeklyShedule | StartDate    | EndDate      | Seat | Link          | Result  |
      |             |               |              |              |      |               |         |
      |             | 4             | 12-12-2026   | 12-03-2027   | 30   | www.kiaq.com  | invalid |
      | Kiaq        |               | 12-12-2026   | 12-03-2027   | 30   | www.kiaq.com  | invalid |
      | Kiaq        | 4             | 12-12-202626 | 12-03-202727 | 30   | www.Kiaq.com  | invalid |
      | Kiaq        | 4             | 12-12-2026   | 12-03-2027   |      | www.kiaq.com  | invalid |
      | @#$##       | #             | 12-12-2026   | 12-03-2027   | 28   | %$%$%%^$%%^%^ | invalid |
      | Kiaq        | @#@@          | 12-12-2026   | 12-03-2027   | 30   | www.kiaq.com  | invalid |
      | Kiaq        | 4             | 12-12-2026   | 12-03-2027   | 30   | www.kiaq.com  | valid   |
