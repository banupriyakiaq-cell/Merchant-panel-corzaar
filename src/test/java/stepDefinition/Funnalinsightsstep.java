package stepDefinition;

import org.openqa.selenium.WebDriver;

import DriverFactory.driverFactory;
import Pages.Funnalinsightpage;
import Pages.Loginpage;
import Utilities.Constants;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Funnalinsightsstep {
WebDriver driver = driverFactory.getDriver();
Loginpage page = new Loginpage(driver);
Funnalinsightpage fl = new Funnalinsightpage(driver);

	@Given("user is on merchant Panel home page")
	public void user_is_on_merchant_panel_home_page() throws InterruptedException {
		//page.doLogin(Constants.MOBILE_NUMBER,Constants.FULL_NAME,Constants.OTP);

	}

	@When("user click the Funnel Insight module")
	public void user_click_the_funnel_insight_module() {

	}

	@When("user verify the page and display the card details")
	public void user_verify_the_page_and_display_the_card_details() {
		
	}
	

}
