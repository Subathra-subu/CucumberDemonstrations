package com.Definitions;

import java.time.Duration;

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


public class LoginTest {
	
	public WebDriver driver = new ChromeDriver();;
	public WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	
	@Before
	public void setUp() {
		
		
		driver.manage().window().maximize();
		
	}
	  
	
	  @Given("the user launches the application")
	  public void the_user_launches_the_application() {
		  driver.get("https://www.demoblaze.com/");
	  }
	  
	  
	  @When("User click login link")
	  public void user_click_login_link() {
		  driver.findElement(By.id("login2")).click();
	  }

	  @When("user enter username as {string}")
	  public void user_enter_username_as(String userName) {
		  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername"))).sendKeys("admin");
	  }

	  @When("user enter password as {string}")
	  public void user_enter_password_as(String password) {
		  driver.findElement(By.id("loginpassword")).sendKeys("admin");
	  }

	  @When("user clicks login button")
	  public void user_clicks_login_button() {
		  driver.findElement(By.xpath("//button[text()='Log in']")).click();
	  }

	  @Then("user should be able to see logout button")
	  public void user_should_be_able_to_see_logout_button() {
		  
		  WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		  String ExpectedMessage = "Log out";
		  
		  String Actual = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logout2"))).getText();
		  
		  Assert.assertEquals(Actual,ExpectedMessage);
		  System.out.println("Login Successfull");
	  }
	  
	  @When("user enter invalid_password as {string}")
	  public void user_enter_invalid_password_as(String string) {
		  driver.findElement(By.id("loginpassword")).sendKeys("ad");
	  }

	  @Then("the invalid password message should be displayed")
	  public void the_invalid_password_message_should_be_displayed() {
		  
		  wait.until(ExpectedConditions.alertIsPresent());
		  
		  Alert alert = driver.switchTo().alert();
		  
		  String alert_message = alert.getText();
		  
		  Assert.assertTrue(alert_message.equals("Wrong password."));
		  System.out.println(alert.getText());
		  
		  alert.accept();
	  }
	  
	  @When("user enter invalid_username as {string}")
	  public void user_enter_invalid_username_as(String string) {
		  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername"))).sendKeys("ugscbhs");
	  }

	  @Then("the user doesn't exist message should be displayed")
	  public void the_user_doesn_t_exist_message_should_be_displayed() {
		  
		  wait.until(ExpectedConditions.alertIsPresent());
		  
		  Alert alert = driver.switchTo().alert();
		  
		  String alert_message = alert.getText();
		  
		  Assert.assertTrue (alert_message.equals("User does not exist."));
		  System.out.println(alert.getText());
		  
		  alert.accept();
	  }
	  
	  @After
	  public void tearDown() {
		  
		  driver.quit();
		  
	  }
}
