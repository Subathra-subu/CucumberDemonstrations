package com.Definitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login {
	
	@Given("User is on Home Page")
	public void user_is_on_home_page() {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("User on home page");
	}

	@When("User enters userName as {string}")
	public void user_enters_user_name_as(String string) {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("User enter user name");
	}

	@When("User enters password as {string}")
	public void user_enters_password_as(String string) {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("User enter password");
	}

	@Then("User should be able to login successfully")
	public void user_should_be_able_to_login_successfully() {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("User successfully logged in");
	}

}
