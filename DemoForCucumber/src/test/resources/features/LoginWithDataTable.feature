Feature: Example of DataTable

@InvalidCredentials
Scenario: Login with Invalid credentials
	
	Given user is on HomePage
	When User click login_link
	And user enter userName and password
		|djbw|admin|
	When user clicks login_button
	Then user should be able to see an errormessage
		|User does not exist.|
	