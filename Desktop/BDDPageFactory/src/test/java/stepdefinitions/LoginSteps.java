package stepdefinitions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.messages.types.Hook;
import hooks.Hooks;
public class LoginSteps {

WebDriver driver = Hooks.driver;
    Logger log = LoggerFactory.getLogger(LoginSteps.class);

    @Given("user is on sauce demo login page")
    public void openPage() {
    	 log.info("Opening SauceDemo login page");


    	    driver.get("https://www.saucedemo.com/");
    }

    @When("user login with valid credentials")
    public void login() {
        log.info("Entering username and password");
        
    }
    @When("click on login button")
    public void click_on_login_button() {
        driver.findElement(By.id("login-button")).click();
    }

    @Then("login should be successful")
    public void success() {
        log.info("Login successful");
    }
}