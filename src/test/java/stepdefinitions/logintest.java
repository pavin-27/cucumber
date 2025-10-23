package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class logintest {
	WebDriver driver;
	@Before
	public void sample()
	{
		driver= new ChromeDriver();
	}
	@Given("user is on login page")
	public void user_is_on_login_page() {
	   driver.get("https://www.facebook.com"); // Write code here that turns the phrase above into concrete actions
	   
	}

	@When("user enter username and password")
	public void user_enter_username_and_password() {
	    driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
	    driver.findElement(By.name("pass")).sendKeys("abc123");
	}

	@When("click login button")
	public void click_login_button() {
	   driver.findElement(By.name("login")).click(); // Write code here that turns the phrase above into concrete actions
	}

	@Then("user is navigated to home page")
	public void user_is_navigated_to_home_page() {
	   System.out.println("navigated"); // Write code here that turns the phrase above into concrete actions
	}



}
