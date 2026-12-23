Feature: verify the merchant module

  Scenario Outline: verify the certificates&Approval module
    Given user is on merchant dashboard page
    And user click on certificates approval module
    And user click on pending approval link is should be displayed valid details
    And user click on Template studio link is should be displayed valid details
    And user click the new template button
    And user enter the Template "<Name>"
    And user select the branding color
    And user enter the signatory name "<TitleName>"
    And user select the dropdown option
    And user click the save template button and validate the "<Result>"
    And user verify the create template details and click the preview button
    And verify the template count and displayed count is matching
    And user click on create certificate link is should displayed valid details
    And user enter the "<LearnerName>"
    And user select the course name
    And user enter the complete "<Date>" and "<Result>"
    And user click the submit approval button
    And user click the clear button

    Examples:
      | Name | TitleName | Result  | Learname | Date       | Result  |
      |      |           |         |          |            | invalid |
      | @#$# | #$#$#     | invalid | $%^&^    | 12-12-2025 | invalid |
      | Anu  | Apple     | valid   | Leo      | 12-12-2025 | valid   |
