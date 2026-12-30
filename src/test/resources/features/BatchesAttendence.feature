Feature: verify the merchant panel

  Scenario Outline: verify the Batches & Attendance Module
    Given user is on the Dashboard page
    When user click the Batches&Attendance link
    And user click the create cohort batch button the window should be visible
    And user select the courses details in dropdown option "<UIUXdropdown>"
    And verify the selected dropdown option "<UIUXdropdown>"
    And user enter the courseCoordinator "<Coordinator>" details
    And verify the co ordinator name "<Coordinator>" displayed
    And user enter the  name "<BatchName>"
    And verify the name "<BatchName>" displayed
    And user  select the date in "<WeeklyShedule>"
    And verify select the date in  "<WeeklyShedule>" displayed
    And user enter the startdate "<StartDate>"
    And verify the startdate "<StartDate>" displayed
    And user enter the enddate "<EndDate>"
    And verify the enddate "<EndDate>" displayed
    And user alcate the seat capacity "<Seat>"
    And verify alacate the seat capacity "<Seat>" displayed
    And user enter the classroom Link "<Link>"
    And verify the classroon link "<Link>" displayed
    And user click the button generatesession
    And verify the popup window validation "<Result>"
    And user click cancel button the window should be closed
    And user click the cancel icon the window should be closed

    Examples:
      | UIUXdropdown                      | Coordinator | BatchName | WeeklyShedule | StartDate    | EndDate      | Seat | Link          | Result  |
      | MERN (Technology)                 |             |           |               |              |              |      |               | invalid |
      | mobilewright (Technology)         | @#$#        | @$#%$     | @^%@&%        | 12-12-2026   | 12-12-2027   | *&   | UYTYTYTQTWW   | invalid |
      | java (Technology)                 |             | Eve234    | Thursday      | 12-12-2026   | 12-03-2027   | 30   | www.kiaq.com  | invalid |
      | c++ (Business)                    | Kiaq        |           | Thursday      | 12-12-2026   | 12-03-2027   | 30   | www.kiaq.com  | invalid |
      | SQL (Technology)                  | Kiaq        | Eve234    | Thursday      | 12-12-202626 | 12-03-202727 | 30   | www.Kiaq.com  | invalid |
      | MERN (Technology)                 | Kiaq        | Eve234    |               | 12-12-2026   | 12-03-2027   |      | www.kiaq.com  | invalid |
      | java (Technology)                 | kiaq        | Eve234    | Monday        |              | 12-03-2027   | 28   | %$%$%%^$%%^%^ | invalid |
      | MERN (TechnologySQL (Technology)) | Kiaq        | Eve234    | Monday        | 12-12-2026   |              | 30   | www.kiaq.com  | invalid |
      | MERN (Technology)                 | Kiaq        | Eve234    | Monday        | 12-12-2026   | 12-03-2027   | 30   | www.kiaq.com  | valid   |

  Scenario Outline: verify the Attendance matrix window
    Given user enter serach name "<Searchname>"
    And verify the search name "<Searchname>" displayed
    When user select the dropdown "<AttendenceRecord>"
    And verify the selected dropdown "<AttendenceRecord>" displayed
    And user enter the start date "<startdate>"
    And Verify the start date "<startdate>" displayed
    And user enter the end date "<enddate>"
    And verify the end date "<enddate>" displayed
    And user select session "<session>"
    And user select the session dropdown "<session>" displayed
    And user click export attendance
    Then user click close icon

    Examples:
      | Searchname      | AttendenceRecord   | startdate  | enddate    | session         |
      | Anu             | Fully Attended     | 28-12-2026 | 29-12-2026 | All sessions(1) |
      | Kiruthika Muthu | Partially Attended | 28-10-2026 | 29-12-2026 | All sessions(1) |
