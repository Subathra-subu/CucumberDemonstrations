Feature: Login to HRM Application

	@ValidCredentials
	Scenario: Login with valid credentials
	
	Given User is on Home Page
	When User enters userName as "Admin"
	And User enters password as "admin123"
	Then User should be able to login successfully