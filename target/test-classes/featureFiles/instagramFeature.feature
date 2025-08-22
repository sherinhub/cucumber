Feature: Instagram Login
As a user I want to login the Instagram page

Scenario: Login with both invalid username and password
Given I am on the Instagram login page
When I want to enter the invalid username in the Instagram username field
And I want to enter the invalid password in the Instagram password field
And I want to click the login button in the Instagram page
Then I should see password error message