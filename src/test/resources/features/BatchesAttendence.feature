Feature: verify the merchant panel

  Scenario Outline: verify the Batches & Attendance Module
    Given user is on the Dashboard page
    When user click the Batches&Attendance link
    And user click the create cohort batch button the window should be visible
    And user select the courses details in dropdown option "<UIUXdropdown>"
    And user enter the courseCoordinator "<Coordinator>" details
    And user enter the  name "<BatchName>"
    And user enter the date in "<WeeklyShedule>"
    And user enter the startdate "<StartDate>"
    And user enter the enddate "<EndDate>"
    And user alcate the seat capacity "<Seat>"
    And user enter the classroom Link "<Link>"
    And user click the button generatesession
    And verify the popup window validation "<Result>"
    And user click cancel button the window should be closed
    And user click the cancel icon the window should be closed

    Examples:
      | UIUXdropdown      | Coordinator | BatchName | WeeklyShedule | StartDate    | EndDate      | Seat | Link          | Result  |
      | MERN (Technology) |             |           |               |              |              |      |               | invalid |
      | MERN (Technology) | @#$#        | @$#%$     | @^%@&%        | @8-@#-@#$#   | %^-*&-*(&^   | *&   | UYTYTYTQTWW   | invalid |
      | MERN (Technology) |             | Eve234    | Thursday      | 12-12-2026   | 12-03-2027   | 30   | www.kiaq.com  | invalid |
      | MERN (Technology) | Kiaq        |           | Thursday      | 12-12-2026   | 12-03-2027   | 30   | www.kiaq.com  | invalid |
      | MERN (Technology) | Kiaq        | Eve234    | Thursday      | 12-12-202626 | 12-03-202727 | 30   | www.Kiaq.com  | invalid |
      | MERN (Technology) | Kiaq        | Eve234    |               | 12-12-2026   | 12-03-2027   |      | www.kiaq.com  | invalid |
      | MERN (Technology) | kiaq        | Eve234    | Monday        |              | 12-03-2027   | 28   | %$%$%%^$%%^%^ | invalid |
      | MERN (Technology) | Kiaq        | Eve234    | Monday        | 12-12-2026   |              | 30   | www.kiaq.com  | invalid |
      | MERN (Technology) | Kiaq        | Eve234    | Monday        | 12-12-2026   | 12-03-2027   | 30   | www.kiaq.com  | valid   |

  Scenario Outline: verify the Attendance matrix window
    Given user enter serach name "<Searchname>"
    When user select the dropdown "<AttendenceRecord>"
    And user enter the start date "<startdate>"
    And user enter the end date "<enddate>"
    And user select session "<session>"
    And user click export attendance
    Then user click close icon

    Examples:
      | Searchname | AttendenceRecord | startdate  | enddate    | session         |
      | Anu        | Fully Attended   | 28-12-2026 | 29-12-2026 | All sessions(1) |
