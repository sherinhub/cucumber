Feature: Facebook Login
As a user I want to login the Facebook page

Scenario: Login with both invalid username and invalid password
Given I am on the Facebook login page
When I want to enter the invalid username in the Facebook username field
And I want to enter the invalid password in the Facebook password field
And I want to click the login button in the Facebook page
Then I want to navigate to the error page