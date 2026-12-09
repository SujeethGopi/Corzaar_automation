Feature: Login functionality

Scenario: Verify login Page
Given User open chrome browser
When user enters Corzaar application URL
And user enters admin email
And user enters admin password
And user clicks Authenticate Super-Admin
And user enters 2FA code
And user clicks Authorize Administrative Session
Then Admin dashboard should be displayed
