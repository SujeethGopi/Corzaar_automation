Feature: Courses Moderation Status Verification

Background:
  Given User open chrome browser
  When user enters Corzaar application URL
  And user enters admin email
  And user enters admin password
  And user clicks Authenticate Super-Admin
  And user enters 2FA code
  And user clicks Authorize Administrative Session
  Then Admin dashboard should be displayed
  Given Super Admin is on the Courses Moderation page
  When Super Admin selects "All Statuses" from the course status filter
  Then the course status filter should display "All Statuses"
  When Super Admin selects "Published" from the course status filter
  Then the course status filter should display "Published"
  When Super Admin selects "Under Review" from the course status filter
  Then the course status filter should display "Under Review"
  When Super Admin selects "Rejected" from the course status filter
  Then the course status filter should display "Rejected"

Scenario: Verify course search functionality
  Given Super Admin is on the Courses Moderation page
  When Super Admin searches for "Product Design Foundations"
  Then The course search result should display "Product Design Foundations"
