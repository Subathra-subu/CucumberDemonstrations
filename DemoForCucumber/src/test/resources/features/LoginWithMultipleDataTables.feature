Feature: Example of DataTable

@InvalidCredentials
Scenario: Login with Invalid credentials
	
	Given user is on HomePage
	When User click login_link
	And user enter userName and password
		|username|password|error_message|
		|     |admin|Please fill out Username and Password.|
		|admin|ad     |Wrong password.|
	