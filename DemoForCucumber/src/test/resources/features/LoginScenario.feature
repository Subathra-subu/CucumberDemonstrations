Feature: Example of Scenario outline

@InvalidCredentials
Scenario Outline: Login with Invalid credentials
	
	Given user is on HomePage
	When User click login_link
	And user enter username as "<userName>" and "<password>"
	When user clicks login_button
	Then user should be able to see an "<errorMessage>"
	
	Examples:
			|userName	|password	|errorMessage	|
			|sdhvcs		|admin		|User does not exist.|
			|admin		|ad			|Wrong password.|
			|admin		|			|Please fill out Username and Password.|