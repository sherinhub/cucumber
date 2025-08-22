package org.test;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class FBLogin {
	
	WebDriver driver;
	
	@Given("I am on the Facebook login page")
	public void i_am_on_the_facebook_login_page() {
		
	driver = new ChromeDriver();
	driver.get("https://www.facebook.com/");}
		
	@When("I want to enter the invalid username in the Facebook username field")
	public void i_want_to_enter_the_invalid_username_in_the_facebook_username_field() {
	
	driver.findElement(By.name("email")).sendKeys("oranium1234");}
			
	@When("I want to enter the invalid password in the Facebook password field")
	public void i_want_to_enter_the_invalid_password_in_the_facebook_password_field() {
	  
	driver.findElement(By.name("pass")).sendKeys("oranium");	}
			
	@When("I want to click the login button in the Facebook page")
	public void i_want_to_click_the_login_button_in_the_facebook_page() {
	 
	driver.findElement(By.name("login")).click();	}
			
	@Then("I want to navigate to the error page")
	public void i_want_to_navigate_to_the_error_page() {
	   
	Assert.assertTrue(driver.getCurrentUrl().contains("login"));	

		
	}



		
	
}