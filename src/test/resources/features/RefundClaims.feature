Feature: Refund Claims Management

Scenario: Verify Refund Claims page
    Given User open chrome browser
    When user enters Corzaar application URL
    And user enters admin email
    And user enters admin password
    And user clicks Authenticate Super-Admin
    And user enters 2FA code
    And user clicks Authorize Administrative Session
    Then Admin dashboard should be displayed
    When Super Admin clicks Refund Claims
    Then Refund Claims page heading should be displayed
    And Total Claims should be zero
    And no refund claim records should be displayed
