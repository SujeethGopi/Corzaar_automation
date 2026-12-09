Feature: Coupons Approval

  Scenario: Verify Coupons Approval filters

    Given User open chrome browser
    When user enters Corzaar application URL
    And user enters admin email
    And user enters admin password
    And user clicks Authenticate Super-Admin
    And user enters 2FA code
    And user clicks Authorize Administrative Session
    Then Admin dashboard should be displayed
    When Super Admin opens the Coupons Approval page
    Then Coupons Approval page should be displayed
   
  When Super Admin selects "All Statuses" from the coupon status filter
  Then the coupon status filter should display "All Statuses"

  When Super Admin selects "Pending" from the coupon status filter
  Then the coupon status filter should display "Pending"

  When Super Admin selects "Approved" from the coupon status filter
  Then the coupon status filter should display "Approved"

  When Super Admin selects "Rejected" from the coupon status filter
  Then the coupon status filter should display "Rejected"
