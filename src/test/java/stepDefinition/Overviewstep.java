package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.Loginpage;
import Pages.Overviewpage;
import Utilities.Constants;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Overviewstep {
	WebDriver driver = driverFactory.getDriver();
	Loginpage page = new Loginpage(driver);
	Overviewpage overviewpage = new Overviewpage(driver);

	@Given("User is on the Dashboard page")
	public void user_is_on_the_dashboard_page() throws InterruptedException {
		//page.doLogin(Constants.MOBILE_NUMBER, Constants.FULL_NAME, Constants.OTP);
	}

	@When("user validate the sidebar expand and collapse")
	public void user_validate_the_sidebar_expand_and_collapse() {
		overviewpage.clicksidebar();
		overviewpage.validatesidebarExpandCollapse();
	}

	@Then("click refersh button")
	public void click_refersh_button() {
		overviewpage.clickrefresh();
	}

	@Given("user clik the {string} dropdown")
	public void user_clik_the_dropdown(String DateRange) {
		overviewpage.selectdatedropdown(DateRange);
	}

	@Then("validate the {string} displayed message correctly")
	public void validate_the_displayed_message_correctly(String DateRange) {
		 overviewpage.validatedaterange(DateRange);
	}

	@Then("user click the {string}  course dropdown")
	public void user_click_the_course_dropdown(String Course) {
		overviewpage.selectcoursedropdown(Course);
	}

	@Then("Validate the course {string} displayed message correctly")
	public void validate_the_course_displayed_message_correctly(String Course) {
		 overviewpage. validatecoursedropdoen(Course);
	}

	@Then("user click the {string}  batch dropdown")
	public void user_click_the_batch_dropdown(String Batch) {
		overviewpage.selectbatchdropdown(Batch);
	}

	@Then("Validate the  batch {string} displayed message correctly")
	public void validate_the_batch_displayed_message_correctly(String Batch) {
		 overviewpage.validatebatchdropdown(Batch);

	}

	@Then("user click the {string} Status dropdown")
	public void user_click_the_status_dropdown(String Status) {
		overviewpage.selectentrollmentdropdown(Status);
	}

	@Then("Validate the Status {string} displayed message correctly")
	public void validate_the_status_displayed_message_correctly(String Status) {
		  overviewpage. validateentrollmentdropdown(Status) ;
		 
	}

 
	@Given("user click the Graphical icon previouse period")
	public void user_click_the_graphical_icon_previouse_period() {
		
		overviewpage.clickpreviouseperiod();
	}

	@When("user click the day link")
	public void user_click_the_day_link() {
		overviewpage.clickdaylink();
	}

	@When("user click the week link")
	public void user_click_the_week_link() {
		overviewpage.clickweeklink();
	}

	@When("user click the month link")
	public void user_click_the_month_link() {
		overviewpage.clickmonthlink();
	}
	@When("user click the create promotion button")
	public void user_click_the_create_promotion_button() {
		overviewpage.clickcreatepromotionbutton();
	}

	@When("user click Batches schedule")
	public void user_click_batches_schedule() {
		overviewpage.clickopenbatcheslink();
	}
}
