Feature: Login functionality

  Scenario Outline: Login with multiple users

    Given User opens login page
    When User enters username "<username>"
    And User enters password "<password>"
    And User clicks login button
    Then User should see "<message>"
    
    Examples:
    | username | password | message |
    | tomsmith | SuperSecretPassword! | You logged into a secure area! |
    | wronguser | wrongPass | Your username is invalid! |