package org.test;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HrmLogin {
	
	WebDriver driver;
	@Given("user launch the hrm page")
	public void setup() {
	   driver = new ChromeDriver();
	   driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	@When("user enter the username {string} in the hrm page username field")
	public void username(String username) {
	  driver.findElement(By.name("username")).sendKeys(username);
	}

	@When("user enter the password {string} in the hrm page password field")
	public void password(String password) {
		driver.findElement(By.name("password")).sendKeys(password);

	}

	@When("user click on the hrm page login button")
	public void button() throws InterruptedException {
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		Thread.sleep(4000);
	}

	@Then("user should navigate to the dashboard page")
	public void dashboard() {
	   Assert.assertTrue(driver.getCurrentUrl().contains("dashboard")); 
	   
	   driver.quit();
	}

	@Then("user should navigate to the error page")
	public void error() {
		Assert.assertTrue(driver.getCurrentUrl().contains("login")); 
		
		   driver.quit();

	}


}
