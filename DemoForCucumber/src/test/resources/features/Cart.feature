Feature: Cart feature in demoblaze

Background: 
Given that the user in cart page

@DeleteItemsInCart
Scenario: Delete item in Cart

When the user click detete button
Then the item should not displayed in the cart page

@CheckPlaceOrderButton
Scenario: Check placeorder button works correctly

When the user click Place order button
Then the Order form should be displayed

@CheckTheTotal
Scenario: Check whether the displayed total amount is correct

Then the total displayed should be equal to the total price of the items in the cart



