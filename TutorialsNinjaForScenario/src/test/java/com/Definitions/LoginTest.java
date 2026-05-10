package com.Definitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginTest{
	
	public WebDriver driver = new ChromeDriver();
	public WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
	
	@Before
	public void setUp() {
		driver.manage().window().maximize();
	}
	
	@Given("the user in on the homePage")
	public void the_user_in_on_the_home_page() {
		driver.get("https://tutorialsninja.com/demo/");
	}
	
	@When("the user click Login link")
	public void the_user_click_login_link() {
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.xpath("//a[text()='Login']")).click();
	    
	}

	@When("the enter username as {string} and {string}")
	public void the_enter_username_as_and(String string, String string2) {
		driver.findElement(By.cssSelector("#input-email")).sendKeys(string);
		driver.findElement(By.cssSelector("#input-password")).sendKeys(string2);
	}

	@When("click login button")
	public void click_login_button() {
	   driver.findElement(By.xpath("//input[@value='Login']")).click();
	   System.out.println(driver.getCurrentUrl());
	}

	@Then("the user can view the appropriate message as {string}")
	public void the_user_can_view_the_appropriate_message_as(String string) {
		 
		String actualMessage;

	        if(string.equals("My Account")) {
	        	
	        	System.out.println(driver.getCurrentUrl());

	            actualMessage =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(),'My Account']"))).getText();
	            
	            System.out.println(driver.getCurrentUrl());
	        }
	        else {

	            actualMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'No match for E-Mail Address')]"))).getText();
	        }

	        Assert.assertTrue(actualMessage.contains(string));
	}
	
	@After
	public void tearDown() {
		driver.quit();
	}

}
