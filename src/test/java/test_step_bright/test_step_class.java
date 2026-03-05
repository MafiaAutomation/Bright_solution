package test_step_bright;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class test_step_class {

	@Given("Launch URL")
	public void launch_url() {
	    
		// System setup code
				System.setProperty("WebDriver.Chrome.driver", "C:\\Users\\Mafia Rahman\\OneDrive\\Documents\\My QA Class-Final\\3rd and 4th-jointCLASS-JAVA-API-SELENIUM\\driver\\chrome_proxy.exe");
				
				// Security allow setup code
				ChromeOptions chrome = new ChromeOptions();
				chrome.addArguments("--remote-allow-origins=*");
				
				// Create Object of the WebDriver
				WebDriver driver = new ChromeDriver();
				
				// Launch URL
				driver.get("https://www.facebook.com/");
				//driver.findElement(By.id("email")).sendKeys("sharifullah123");
				//driver.findElement(By.id("pass")).sendKeys("abcd123");
				//driver.findElement(By.name("login")).click();
				
				// Apply waits
				driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
				driver.manage().window().maximize();

			}
	

	@When("^Click login$")
	public void click_login() {
		WebDriver driver = new ChromeDriver();
		driver.findElement(By.name("login")).click();
		
	}

	@Then("^Enter Username$")
	public void enter_username()  {
		WebDriver driver = new ChromeDriver();
		driver.findElement(By.id("email")).sendKeys("sharifullah123");
	
	}

	@Then("^Enter Password$")
	public void enter_password() {
		//System.setProperty("WebDriver.Chrome.driver", "C:\\Users\\Mafia Rahman\\OneDrive\\Documents\\My QA Class-Final\\3rd and 4th-jointCLASS-JAVA-API-SELENIUM\\driver\\chrome_proxy.exe");
		WebDriver driver = new ChromeDriver();
		driver.findElement(By.id("pass")).sendKeys("abcd123");
		
	}

	@Then("^Verify User can login$")
	public void verify_user_can_login(){
		//WebDriver driver = new ChromeDriver();
		//driver.findElement(By.name("login")).click();
		
	}
}
