package stepDefinition;

import java.awt.print.Pageable;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.Loginpage;
import Utilities.FakerUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	WebDriver driver= driverFactory.getDriver();
Loginpage page=new Loginpage(driver);

@Given("User is on Home page and click the sign in button")
public void user_is_on_home_page_and_click_the_sign_in_button() {
			page.ClikSignin();
}

@Given("User is on login page")
public void user_is_on_login_page() {
	page.clickmerchantoption();
}
@When("User enters the {string} of mobilenumber")
public void user_enters_the_of_mobilenumber(String Mobilenumber) throws InterruptedException {
	String mobile =FakerUtils.getPhoneNumber();
	page.EnterMobileNumber(Mobilenumber);

}
@When("User enters the {string} of fullname")
public void user_enters_the_of_fullname(String FullName) throws InterruptedException {
	String name =FakerUtils.getName();
	page.EnterInstituteName(FullName);

}
 
@When("User clicks the sign-in button")
public void user_clicks_the_sign_in_button() {
	page.ClickSubmitButton();
}

@Then("User will navigate to the dashboard with {string}")
public void user_will_navigate_to_the_dashboard_with(String Result) {
	switch (Result) {
	case "Empty": 
		Assert.assertTrue(page.isEmptymblnoValidationDisplayed(),"Error Message is not Displayed");
	break;
	case "Invalid":
	Assert.assertTrue(page.isInValidMobileNoValidationDisplayed(),"Error Message is not Displayed");
	break;
	case "Valid":
		Assert.assertTrue(page.isotptostermessageDisplayed(),"Not navigate to otp page");
		}
	}
//otp
@Given("User is on otp page and enter valid {string} , {string}")
public void user_is_on_otp_page_and_enter_valid(String Mobilenumber, String FullName) {
	page.ClikSignin();
	page.clickmerchantoption();
	page.EnterMobileNumber(Mobilenumber);
	page.EnterInstituteName(FullName);
    
}
@Given("user click on submit button")
public void user_click_on_submit_button() throws InterruptedException {
	page.ClickSubmitButton();
	Thread.sleep(60000);

}

@And("User enter on {string} field")
public void user_enter_on_field(String Otp) throws InterruptedException {
     page.EnterOtp(Otp);
}
@And("user click the verify button")
public void user_click_the_verify_button() {
    page.clickOtpfieldsubmitbutton();
}
@When("user will navigate the merchant dashboard page {string}")
public void user_will_navigate_the_merchant_dashboard_page(String Result) {
     switch (Result) {
	case "Empty": 
		Assert.assertTrue(page.isEmptyOtpMessageDisplayed());
	break;
	case "Invalid":
		Assert.assertTrue(page.isInvalidotpMessageDisplayed());
	break;
	case "Valid":
		Assert.assertTrue(page.isotptostermessageDisplayed());
	}
	
	}
}





