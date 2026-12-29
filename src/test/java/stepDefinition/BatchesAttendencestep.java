package stepDefinition;

import org.openqa.selenium.WebDriver;

import DriverFactory.driverFactory;
import Pages.BatchesAttendencepage;
import Pages.Loginpage;
import Utilities.Constants;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BatchesAttendencestep {
WebDriver driver=driverFactory.getDriver();
Loginpage page = new Loginpage(driver);
BatchesAttendencepage ba = new BatchesAttendencepage(driver);
	

	@Given("user is on the Dashboard page")
	public void user_is_on_the_dashboard_page() throws InterruptedException {

	}

	@When("user click the Batches&Attendance link")
	public void user_click_the_batches_attendance_link() {
		ba.clickbatchattendencelink();
	}

	@When("user click the create cohort batch button the window should be visible")
	public void user_click_the_create_cohort_batch_button_the_window_should_be_visible() {
		ba.clickcohortbatchbutton();
	}
	@When("user select the courses details in dropdown option {string}")
	public void user_select_the_courses_details_in_dropdown_option(String UIUXdropdown) {
	     ba.selectcourseoption(UIUXdropdown);
	}

	@When("user enter the courseCoordinator {string} details")
	public void user_enter_the_course_coordinator_details(String Coordinator) {
		ba.entercoordinador(Coordinator);
	}

	 
	@When("user enter the  name {string}")
	public void user_enter_the_name(String BatchName) {
		ba.enterBatchname(BatchName);
 	}
	@When("user enter the date in {string}")
	public void user_enter_the_date_in(String WeeklyShedule) {
		ba.enterweeklydays(WeeklyShedule);

	}

	@When("user enter the startdate {string}")
	public void user_enter_the_startdate(String StartDate) {
		ba.enterstartdate(StartDate);
	}

	@When("user enter the enddate {string}")
	public void user_enter_the_enddate(String  EndDate) {
		ba.enterenddate(EndDate);
	}

	@When("user alcate the seat capacity {string}")
	public void user_alcate_the_seat_capacity(String Seat) {
        ba.enterseatdetails(Seat);
	}

	@When("user enter the classroom Link {string}")
	public void user_enter_the_classroom_link(String  Link) {
		ba.enterlink(Link);
	}

	@When("user click the button generatesession")
	public void user_click_the_button_generatesession() {
		ba.clickgenerateSession();
	}

	@When("verify the popup window validation {string}")
	public void verify_the_popup_window_validation(String string) {
	}

	@When("user click cancel button the window should be closed")
	public void user_click_cancel_button_the_window_should_be_closed() {
		ba.clickcancelbutton();
	}

	@When("user click the cancel icon the window should be closed")
	public void user_click_the_cancel_icon_the_window_should_be_closed() {
		ba.clickcancelicon();
	}
	@Given("user enter serach name {string}")
	public void user_enter_serach_name(String Searchname) {
	    ba.entername(Searchname);
	}
	@When("user select the dropdown {string}")
	public void user_select_the_dropdown(String string) {
	     ba.selectstudentdropdown(string);
	}
	@When("user enter the start date {string}")
	public void user_enter_the_start_date(String startdate) {
	     ba.enterattendancestartdate(startdate);

	}
	@When("user enter the end date {string}")
	public void user_enter_the_end_date(String startdate) {
	     ba.enterattendancestartdate(startdate);
	}
	@When("user select session {string}")
	public void user_select_session(String session) {
	    ba.selectsessiondropdown(session);
	}
	@When("user click export attendance")
	public void user_click_export_attendance() {
		ba.clickexportbutton();
 	}
	@Then("user click close icon")
	public void user_click_close_icon() {
	     ba.clickcloseicon();
	}
}
