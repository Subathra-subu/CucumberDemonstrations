package com.Definitions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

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

public class RegistrationTest {
	
	public WebDriver driver = new ChromeDriver();
	
	public WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	
	@Before
	public void setUp() {
		
		driver.manage().window().maximize();
		
	}
	
	@Given("the user launched the application")
	public void the_user_launched_the_application() {
	    
		driver.get("https://tutorialsninja.com/demo/");
		
	}

	@When("the click register link")
	public void the_click_register_link() {
		
		driver.findElement(By.xpath("//span[@class='caret']")).click();
		driver.findElement(By.xpath("//a[text()='Register']")).click();
	   
	}

	@When("the user enter valid credentials")
	public void the_user_enter_valid_credentials(io.cucumber.datatable.DataTable dataTable) {
	    
		List<String> form = dataTable.asList();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#input-firstname"))).sendKeys(form.get(0));
		driver.findElement(By.cssSelector("#input-lastname")).sendKeys(form.get(1));
		driver.findElement(By.cssSelector("#input-email")).sendKeys(form.get(2));
		driver.findElement(By.cssSelector("#input-telephone")).sendKeys(form.get(3));
		driver.findElement(By.cssSelector("#input-password")).sendKeys(form.get(4));
		driver.findElement(By.cssSelector("#input-confirm")).sendKeys(form.get(5));
		
		

	}

	@When("the user click privacy policy option")
	public void the_user_click_privacy_policy_option() {
		driver.findElement(By.xpath("//input[@name='agree']")).click();
	}

	@When("the user click contine button")
	public void the_user_click_contine_button() {
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
	}

	@Then("your account has been created! message is displayed")
	public void your_account_has_been_created_message_is_displayed() {
	    
		String expected = "Your Account Has Been Created!";
		
		String actual = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Your Account Has Been Created!']"))).getText();
		
		Assert.assertEquals(actual,expected);
	}
	
	@After
	public void tearDown() {
		
		driver.quit();
		
	}

}
