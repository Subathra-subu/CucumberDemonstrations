Feature: Register with valid credentials

Feature to register tutorialsninja website with valid credentials


@ValidLogin
Scenario:
Register with valid credentials


Given the user launched the application
When the click register link
And  the user enter valid credentials
|Charu|
|mathi|
|charu@yahoo.com|
|9995432100|
|1234|
|1234|
And the user click privacy policy option
When the user click contine button
Then your account has been created! message is displayed
 

