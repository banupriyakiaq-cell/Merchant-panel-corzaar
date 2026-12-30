Feature: verify the merchant module

  Scenario Outline: verify the certificates&Approval module
    Given user is on merchant dashboard page
    And user click on certificates approval module
    And user click on pending approval link is should be displayed valid details
    And user click on Template studio link is should be displayed valid details
    And user click the new template button
    And user enter the Template "<Name>"
    And verify the enter the template "<Name>" display
    And user select the branding color
    And user enter the signatory name "<TitleName>"
    And verify the signatory name "<TitleName>" display
    And user select the dropdown option "<Coursename>"
    And verify the selected option "<Coursename>" display
    And user click the save template button and validate the "<Result>"
    And user should see the create certificates template
    And user verify the create template details and click the preview button
    And verify the template count and displayed count is matching
    And user click on create certificate link is should displayed valid details
    And user enter the "<LearnerName>"
    And verify the enter the "<LearnerName>" display
    And user enter the learner id "<id>"
    And verify the learner id "<id>" display
    And user select the course name "<certificateCoursename>"
    And verify the select course name "<certificateCoursename>" display
    And user enter the complete "<Date>"
    And verify enter the complete "<Date>" verify
    And user click the submit approval button
    And user verify the valid "<Result>"
    And user click the clear button

    Examples:
      | Name | TitleName | Coursename                | Result  | Learname | id           | certificateCoursename     | Date       | Result  |
      |      |           |                           |         |          |              |                           |            | invalid |
      | @#$# | #$#$#     | mobilewright (Technology) | invalid | $%^&^    | %^%^^r&^     | mobilewright (Technology) | 12-12-2025 | invalid |
      | Anu  | Apple     | mobilewright (Technology) | valid   | Leo      | Abcdef123456 | mobilewright (Technology) | 12-12-2025 | valid   |
