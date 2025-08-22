package org.test;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class instagramLogin {
	
	WebDriver driver;
	
	@Given("I am on the Instagram login page")
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://www.instagram.com/");
	}

	@When("I want to enter the invalid username in the Instagram username field")
	public void username() {
	  driver.findElement(By.name("username")).sendKeys("oranium");
	}

	@When("I want to enter the invalid password in the Instagram password field")
	public void password() {
		  driver.findElement(By.name("password")).sendKeys("oranium123");
	}

	@When("I want to click the login button in the Instagram page")
	public void login() {
		driver.findElement(By.xpath("//button[@type='submit']")).click();

	}

	@Then("I should see password error message")
	public void errorMessage() throws InterruptedException {
		Thread.sleep(10000);
	    WebElement errorMessage = driver.findElement(By.xpath("//div[@class='xkmlbd1 xvs91rp xd4r4e8 x1anpbxc x11gldyt xyorhqc x11hdunq x2b8uid']"));
	    Assert.assertTrue(errorMessage.isDisplayed());
	}
}
