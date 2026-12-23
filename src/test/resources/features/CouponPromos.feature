Feature: Verify the merchant panel

  Scenario Outline: Verify the coupon&promos module
    Given user is on the merchant home page
    And user click the coupon&promos module
    And user click the create coupon button and the popoup window open
    And user enter the code "<PromoCode>"
    And user enter the percentage field "<Percentage>"
    And user enter the hearline in "<PromotionHeadline>"
    And user enter the offer details "<Offer>"
    And user select dropdown option the course details
    And user click the submit button and verify the "<Result>"
    And user click the cancel button the popup window should be closed
    And user click the cancel icon the popup window should be closed
    And user click the copy button
    Then verify the doaster message is appear

    Examples:
      | PromoCode | Percentage | PromotionHeadline | Offer      | Result  |
      |           |            |                   |            |         |
      | @#$@#$#$% | 45         | NewOffer          | AllStudent | invalid |
      | 12345678  | 45         | NewOffer          | AllStudent | invalid |
      | AZSXDER44 | 45         | NewOffer          | AllStudent | valid   |
