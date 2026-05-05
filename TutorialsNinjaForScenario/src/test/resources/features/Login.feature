Feature: Login feature 

Test Login feature using multiple credentials

@ValidCredentials
Scenario:
Login with valid credentials

Given the user launched the application
When the user click Login link
When the enter username as <userName> and <password>
And click login button
Then the user