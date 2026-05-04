Feature: Login to DemoBlaze Application

Background: 
			Given the user launches the application
			When User click login link

	@ValidCredentials
	Scenario: Login with valid credentials
	
	
	When user enter username as "admin"
	And user enter password as "admin"
	When user clicks login button
	Then user should be able to see logout button
	
	@InvalidUserName
	Scenario: Login with invaliduserName
	
	When user enter invalid_username as "dhjfeh"
	And user enter password as "admin"
	When user clicks login button
	Then the user doesn't exist message should be displayed
	
	@InavlidPassword
	Scenario:Login with invalid password
	
	When user enter username as "admin"
	And user enter invalid_password as "ad"
	When  user clicks login button
	Then the invalid password message should be displayed
	
	 