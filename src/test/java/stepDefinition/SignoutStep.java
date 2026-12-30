package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.Loginpage;
import Pages.Signoutpage;
import Utilities.Constants;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SignoutStep {
	WebDriver driver = driverFactory.getDriver();
	Loginpage page = new Loginpage(driver);
	Signoutpage sp = new Signoutpage(driver);

	@Given("user click the switch learner link is navigate to respective page")
	public void user_click_the_switch_learner_link_is_navigate_to_respective_page() throws InterruptedException {
		//page.doLogin(Constants.MOBILE_NUMBER, Constants.FULL_NAME, Constants.OTP);
		sp.clickswitchlearnerlink();
		driver.navigate().back();
	}

	@When("verify the resective page")
	public void verify_the_resective_page() {
		String actualurl = sp.getcurrenturl();
		Assert.assertTrue(actualurl.contains("net"));
	}

	@When("user click the sign button and the popup message should be display")
	public void user_click_the_sign_button_and_the_popup_message_should_be_display() {
		sp.clicklogoutlink();
	}

	@When("user click the signout cancel button")
	public void user_click_the_signout_cancel_button() { 
		sp.clickcancelbutton();
	}

	@Then("user click the logout button is should be navigate respective page")
	public void user_click_the_logout_button_is_should_be_navigate_respective_page() {
		sp.clicklogoutbutton();
	}

	
}
