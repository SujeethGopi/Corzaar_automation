Feature: Merchant Payouts

  Scenario: Verify Merchant Payouts page
    Given User open chrome browser
    When user enters Corzaar application URL
    And user enters admin email
    And user enters admin password
    And user clicks Authenticate Super-Admin
    And user enters 2FA code
    And user clicks Authorize Administrative Session
    Then Admin dashboard should be displayed
    When Super Admin clicks Merchant Payouts
    Then Merchant Payouts page should be displayed
    When Super Admin clicks Record Settlement
    Then Record Institute Settlement form should be displayed
    When Super Admin selects a Merchant Institute
