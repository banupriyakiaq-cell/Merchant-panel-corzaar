Feature: Course Studio Module
@coursestudio
  Scenario Outline: verify the course studio module
    Given user is on merchant Dashboard page
    When user click the course studio module is navigate to respective page
    And user click the course program button the popup window should be open
    And user enter the course title "<CourseTitle>"
    And user select the category dropdown option
    And user enter the tution fee amount "<Amount>"
    And user select the fix the program "<Duration>" time
    And user select the delivery format option
    And user enter the notes in "<NotesField>"
    And user click the image upload button
    And user click the Add Module button
    And user enter the modules details in "<Module1Title>"
    And user enter the duration "<Module1Duration>"
    And user enter the description box "<Description>"
    And user click the module topic "<ModuleTopics>"
    And user click add topic button and click the delete icon
    And user enter the description "<Module 1 Description>"
    And user enter the modules two details in "<Module2Title>"
    And user enter the duration two "<Module2Duration>"
    And user enter the topic "<Module2topic>"
    And user enter the description two  "<Module2Description>"
    And user click the publish course button
    And user verify the "<Result>" in new course programm
    And user click the cancel button
    And user click the cancel icon
    And user click the edit icon and update the tution fee "<7500>"
    And user click the Delete icon and click the cancel button
    And user clcik the Delete icon and click the cancel icon
    Then user clcik the Delete icon and click confirm Delete button

    Examples:
      | CourseTitle | Amount | Duration | NotesField        | Module1Title | Module1Duration | Description | ModuleTopics | Module1Description | Module2Title | Module2Duration | Module2topic | Module2Description | Result  |
     # |             |        |          |                   |              |                 |             |              |                    |              |                 |              |                    |         |
      #| #$#$#$#     |        | hgth     |                   | $%$%$        | &*&*            | $%$%&**     | (*(&         | 6576               | U***(        | *(*&*)          | @#$#$        | &*&(&(             | invalid |
      #| Java        | -098   | 3MONTH   | Covered all topic | Fountaion1   | 3 week          | Welcome     | java         | Covered loop       | Javascript   | 1 month         | data         | coveres data       | invalid |
      | Java        | 8999   | 3MONTH   | Covered all topic | Fountaion1   | 3 week          | Welcome     | java         | Covered loop       | Javascript   | 1 month         | data         | coveres data       | valid   |
