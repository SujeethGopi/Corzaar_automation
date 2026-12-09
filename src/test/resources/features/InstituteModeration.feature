
Feature: Institute Moderation Status Verification

  Scenario: Verify all institute moderation status filters

    Given User open chrome browser
    When user enters Corzaar application URL
    And user enters admin email
    And user enters admin password
    And user clicks Authenticate Super-Admin
    And user enters 2FA code
    And user clicks Authorize Administrative Session
    Then Admin dashboard should be displayed

    Given Super Admin is on the Institutes Moderation page

    When Super Admin selects "All Statuses" from the status filter
    Then only institutes with "All Statuses" status should be displayed

    When Super Admin selects "Approved" from the status filter
    Then only institutes with "Approved" status should be displayed

    When Super Admin selects "Pending" from the status filter
    Then only institutes with "Pending" status should be displayed

    When Super Admin selects "Rejected" from the status filter
    Then only institutes with "Rejected" status should be displayed

    When Super Admin selects "Suspended" from the status filter
    Then only institutes with "Suspended" status should be displayed
