package stepDefinition;

import org.openqa.selenium.WebDriver;

import DriverFactory.driverFactory;
import Pages.DashboardNotifivationpage;
import Pages.Loginpage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DashboardNotificationstep {

	WebDriver driver = driverFactory.getDriver();
	Loginpage page = new Loginpage(driver);
	DashboardNotifivationpage dn = new DashboardNotifivationpage(driver);
	@Given("user click the notification icon")
	public void user_click_the_notification_icon() {
	    dn.clickNotificationicon();
	}

	@When("user click the view all notication")
	public void user_click_the_view_all_notication() {
	    dn.clickviewalllink();
	}

	@Then("is navigate to the notification page")
	public void is_navigate_to_the_notification_page() {
	     
	}

	@Given("user click the profile icon")
	public void user_click_the_profile_icon() {
	     dn.clickprofileicon();
	}

	@When("user click the my profile icon and is navigate to respective page")
	public void user_click_the_my_profile_icon_and_is_navigate_to_respective_page() {
	     dn.clickprofilelink();
	}

	@Then("user click signout button")
	public void user_click_signout_button() {
	    dn.clicksignout();
	}


}
