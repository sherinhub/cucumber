Feature: Login
As a user I want to login the orange hrm page

Scenario: As a user i want to login the hrm page with valid username and valid password
Given user launch the hrm page
When user enter the username "Admin" in the hrm page username field
And user enter the password "admin123" in the hrm page password field
And user click on the hrm page login button
Then user should navigate to the dashboard page

Scenario Outline: As a user I want to login the hrm page with invalid credentials
Given user launch the hrm page
When user enter the username "<username>" in the hrm page username field
And user enter the password "<password>" in the hrm page password field
And user click on the hrm page login button
Then user should navigate to the error page

Examples:
|username|password|
|Oranium|oranium123|
|sherin|sherin123|
|farheen|farheen123|
