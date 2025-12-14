package stepDefClass;

import baseClass.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pojoClass.POJO;

public class StepDef extends Base {
	
	POJO pj;
	
	@Given("User has Enter the Facebook Login Page")
	public void user_has_enter_the_facebook_login_page() {
	  
	}
	@When("User Enters the Username and Password in Login Page")
	public void user_enters_the_username_and_password_in_login_page() {
	  
		pj=new POJO();
		
		pj.getUserName().sendKeys("Jeni@gmail.com");
		pj.getUserPassword().sendKeys("jenith@123");
		
	}
	@When("User Clicks the Login button")
	public void user_clicks_the_login_button() {
	   pj.getLoginButton().click();
	}
	@Then("User get Logged In Message")
	public void user_get_logged_in_message() {
	
	}
	}
