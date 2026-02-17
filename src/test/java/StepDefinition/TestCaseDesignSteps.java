package StepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;



public class TestCaseDesignSteps {
	public WebDriver driver;
	
	@Given("User should open Chrome browser")
	public void user_should_open_chrome_browser() {
		driver = new EdgeDriver();
	    
	}

	@When("User should enter URL in Browser")
	public void user_should_enter_url_in_browser() {
		driver.get("https://www.saucedemo.com/");
		
		
	}

	@When("User should Navigate Home Page")
	public void user_should_navigate_home_page() {
		driver.manage().window().maximize();
	}

	@When("Enter Username and Password")
	public void enter_username_and_password() {
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		
	    
	}

	@When("Click on login PushButton")
	public void click_on_login_push_button() {
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
	   
	}

	@Then("Message displayed Swag Labs successfully.")
	public void message_displayed_swag_labs_successfully() {
		String actualTitle= driver.getTitle();
		String expectedTitle = "Swag Labs";
		if(actualTitle.equals(expectedTitle)) {
			System.out.println("Successfully Login");
		}else {
			System.out.println("Login Failed");
		}
	    
	}

	@Then("Place hand over on Sauce Labs Backpack item and click")
	public void place_hand_over_on_sauce_labs_backpack_item_and_click() {
		driver.findElement(By.xpath("//div[normalize-space()='Sauce Labs Backpack']")).click();
	}

	@Then("Click on Add to cart PushButton")
	public void click_on_add_to_cart_push_button() {
		driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
		

	}

	@Then("Click on continue shopping PushButton")
	public void click_on_continue_shopping_push_button() {
		driver.findElement(By.xpath("//button[@id='continue-shopping']")).click();
	}

	@Then("User should Place handover on Sauce Labs Bike Light item")
	public void user_should_place_handover_on_sauce_labs_bike_light_item() {
		driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-bike-light']")).click();
	}

	@Then("Click on checkout")
	public void click_on_checkout() {
		driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
		driver.findElement(By.xpath("//button[@id='checkout']")).click();
		
	   
	}

	@Then("User Should Quit Swag Labs Application")
	public void user_should_quit_swag_labs_application() {
		driver.findElement(By.xpath("//button[@id='react-burger-menu-btn']")).click();
		
		driver.findElement(By.xpath("//a[@id='logout_sidebar_link']")).click();
	}

}
