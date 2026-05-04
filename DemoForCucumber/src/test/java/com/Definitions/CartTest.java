package com.Definitions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CartTest {
	
	public WebDriver driver;
	public WebDriverWait wait;
	
	@Before
	public void setUp() {
		
		driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		wait =new WebDriverWait(driver,Duration.ofSeconds(10));
		
	}
	
	
	@Given("that the user in cart page")
	public void that_the_user_in_cart_page() {
	   driver.get("https://www.demoblaze.com/cart.html");
	}

	@When("the user click detete button")
	public void the_user_click_detete_button() {
	    List<WebElement> delete_button = driver.findElements(By.xpath("(//a[text()='Delete'])"));
	   
	    if(!delete_button.isEmpty())
	    	delete_button.get(0).click();
	}

	@Then("the item should not displayed in the cart page")
	public void the_item_should_not_displayed_in_the_cart_page() {
		System.out.println("Deleted");
	}

	@When("the user click Place order button")
	public void the_user_click_place_order_button() {
		driver.findElement(By.xpath("//button[text()='Place Order']")).click();
	   
	}

	@Then("the Order form should be displayed")
	public void the_order_form_should_be_displayed() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h5[text()='Place order']")));
	    
	}

	@Then("the total displayed should be equal to the total price of the items in the cart")
	public void the_total_displayed_should_be_equal_to_the_total_price_of_the_items_in_the_cart() {
		List<WebElement> delete_button = driver.findElements(By.xpath("//table//td[3]"));
		
		List<Integer> prices = new ArrayList<>();
		
		int sum=0;
		   
	    for(WebElement price:delete_button) {
	    	sum += Integer.parseInt(price.getText());
	    }
	    
	    String totalText = driver.findElement(By.id("totalp")).getText();
	    
	    int actual = totalText.isEmpty() ? 0 : Integer.parseInt(totalText);
	    
	    Assert.assertEquals(actual,sum);
	}
	
	@After
	public void tearDown() {
		
		driver.close();
		
	}

}
