package com.Definitions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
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

public class ScenarioOutlineLoginTest {
	
	public WebDriver driver = new ChromeDriver();;
	public WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	
	@Before
	public void setUp() {
		driver.manage().window().maximize();
	}
	
	
	@Given("user is on HomePage")
	public void user_is_on_home_page() {
		driver.get("https://www.demoblaze.com/");
	}

	@When("user enter username as {string} and {string}")
	public void user_enter_username_as_and(String string, String string2) {
		 wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername"))).sendKeys(string);
		 driver.findElement(By.id("loginpassword")).sendKeys(string2);
	}

	@Then("user should be able to see an {string}")
	public void user_should_be_able_to_see_an(String string) {
		
		 wait.until(ExpectedConditions.alertIsPresent());
		  
		  Alert alert = driver.switchTo().alert();
		  
		  String alert_message = alert.getText();
		  
		  Assert.assertTrue(alert_message.equals(string));
		  
		  System.out.println(alert.getText());
		  
		  alert.accept();
	  }
	
	@When("User click login_link")
	public void user_click_login_link() {
		 driver.findElement(By.id("login2")).click();
	}

	@When("user clicks login_button")
	public void user_clicks_login_button() {
		driver.findElement(By.xpath("//button[text()='Log in']")).click();
	}
	
	
	
	@When("user enter userName and password")
	public void user_enter_user_name_and_password(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
	    List<List<String>> signUp = dataTable.asLists(String.class);
	    String userName = signUp.get(0).get(0);
	    String password = signUp.get(0).get(1);
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername"))).sendKeys(userName);
		 driver.findElement(By.id("loginpassword")).sendKeys(password);
	}
	
	@Then("user should be able to see an errormessage")
	public void user_should_be_able_to_see_an_errormessage(io.cucumber.datatable.DataTable dataTable) {
		  List<String> error = dataTable.asList(String.class);
		 
		  String error_message = error.get(0);
		  
		  wait.until(ExpectedConditions.alertIsPresent());
		  
		  Alert alert = driver.switchTo().alert();
		  
		  String alert_message = alert.getText();
		  
		  Assert.assertTrue(alert_message.equals(error_message));
		  
		  System.out.println(alert.getText());
		  
		  alert.accept();
	}

	
	@After
	public void tearDown() {
		driver.quit();
	}


}
