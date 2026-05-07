Feature: Login feature 

Test Login feature using multiple credentials

@LoginCredentials
Scenario Outline:

Login with valid and invalid credentials

Given the user in on the homePage
When the user click Login link
When the enter username as "<userName>" and "<password>"
And click login button
Then the user can view the appropriate message as "<message>"

Examples:
|userName|password|message|
|sha@yahoo.com|1234|My Account|
|	|1234|Warning: No match for E-Mail Address and/or Password.|
|sha@yahoo.com|   |Warning: No match for E-Mail Address and/or Password.|