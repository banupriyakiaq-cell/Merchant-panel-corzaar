Feature: Verify the merchant panel

  Scenario Outline: Verify the coupon&promos module
    Given user is on the merchant home page
    And user click the coupon&promos module
    And user click the create coupon button and the popoup window open
    And user enter the code "<PromoCode>"
    And verify the enter the code "<PromoCode>" display
    And user enter the percentage field "<Percentage>"
    And verify the enter the percentage field "<Percentage>" display
    And user enter the headline in "<PromotionHeadline>"
    And verify  enter the headline in "<PromotionHeadline>" display
    And user enter the offer details "<Offer>"
    And verify the enter the offer details "<Offer>" display
    And user select dropdown option the course details "<course>"
    And verify the select dropdown option the course details "<course>" display
    And user enter valid date "<validdate>"
    And verify the enter valid date "<validdate>" display
    And user click the submit button and verify the "<Result>"
    Then verify the coupon create doaster message is appear
    And user click the cancel button the popup window should be closed
    And user click the cancel icon the popup window should be closed
    And user click the copy button
    Then verify the doaster message is appear

    Examples:
      | PromoCode | Percentage | PromotionHeadline | Offer      | course       | validdate  | Result  |
      |           |            |                   |            | mobilewright |            | invalid |
      |           | 45         | NewOffer          | AllStudent | mobilewright | 31-12-2026 | invalid |
      | 12345678  | 45         | NewOffer          | AllStudent | mobilewright | 31-12-2026 | invalid |
      | AZSXDER44 | 45         | NewOffer          | AllStudent | mobilewright | 31-12-2026 | valid   |

  @Searchfield
  Scenario Outline: verify the search field & short option
    Given user enter the data in search field "<search>"
    When verify the data in search field "<search>" displayed correctly
    And  user validate the search result "<Result>"

    Examples:
      | search    | Result  |
      | banu      | invalid |
      | QWERT     | valid   |
      | QWERTYQ12 | valid   |

  @sorting
  Scenario Outline: verify the sorting
    Given user click the short icon for "<column>"
    Then the "<column>" values should be displayed in asending order
    And user click the short icon for "<column>" again
    Then the "<column>" values should be displayed in desending order

    Examples:
      | column       |
      | Code & Offer |
      | Discount     |
      | Status       |
      | Submitted On |
