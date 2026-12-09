Feature: Audit Trail Management

  Scenario: Verify Audit Trail page and module filters

    Given User open chrome browser
    When user enters Corzaar application URL
    And user enters admin email
    And user enters admin password
    And user clicks Authenticate Super-Admin
    And user enters 2FA code
    And user clicks Authorize Administrative Session
    Then Admin dashboard should be displayed

    When Super Admin clicks Audit Trail
    Then Audit Trail page should be displayed

    When Super Admin selects "All Modules" from the audit module filter
    Then the audit module filter should display "All Modules"

    When Super Admin selects "Certificates" from the audit module filter
    Then the audit module filter should display "Certificates"

    When Super Admin selects "Batches" from the audit module filter
    Then the audit module filter should display "Batches"

    When Super Admin selects "Courses" from the audit module filter
    Then the audit module filter should display "Courses"

    When Super Admin selects "Coupons" from the audit module filter
    Then the audit module filter should display "Coupons"


  Scenario: Verify Audit Trail search functionality

    Given User open chrome browser
    When user enters Corzaar application URL
    And user enters admin email
    And user enters admin password
    And user clicks Authenticate Super-Admin
    And user enters 2FA code
    And user clicks Authorize Administrative Session
    Then Admin dashboard should be displayed

    When Super Admin clicks Audit Trail
    Then Audit Trail page should be displayed

    When Super Admin searches for an action log "Certificates"
    Then the audit search result should display "Certificates"
