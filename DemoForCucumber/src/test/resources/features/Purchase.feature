Feature: Purchase feature in DemoBlaze

Background: Given that the user in cart page
			When the user click placeorder button
            

@PlaceorderWithAllCredentails
Scenario: Placeorder with valid credentials


And the user enter valid credentials 
And the user click purchase button
Then the Thank you for your purchase! message should be displayed

@PlaceOrderWithSomeCredentials
Scenario: Placeorder with leaving some credentials


And the user enter some credentilas
And the user click purchase button
Then the alert message should be displayed 