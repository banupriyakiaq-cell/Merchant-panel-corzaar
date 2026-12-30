package stepDefinition;

import org.apache.commons.compress.harmony.pack200.BcBands;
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
	
	@When("verify the selected dropdown option {string}")
	public void verify_the_selected_dropdown_option(String UIUXdropdown) {
	     ba.validateuiuxdropdown(UIUXdropdown);
	}
	
	@When("user enter the courseCoordinator {string} details")
	public void user_enter_the_course_coordinator_details(String Coordinator) {
		ba.entercoordinador(Coordinator);
	}
	
	@When("verify the co ordinator name {string} displayed")
	public void verify_the_co_ordinator_name_displayed(String Coordinator) {
	    ba.validatecoordinator(Coordinator);
	}
	 
	@When("user enter the  name {string}")
	public void user_enter_the_name(String BatchName) {
		ba.enterBatchname(BatchName);
 	}
	@When("verify the name {string} displayed")
	public void verify_the_name_displayed(String BatchName) {
	     ba.validateBatchname(BatchName);
	} 
	
	@When("user  select the date in {string}")
	public void user_select_the_date_in(String WeeklyShedule) {
		ba.enterweeklydays(WeeklyShedule);

	}
	@When("verify select the date in  {string} displayed")
	public void verify_select_the_date_in_displayed(String WeeklyShedule) {
	    //ba.validateweeklydropdown(WeeklyShedule);
	}
	@When("user enter the startdate {string}")
	public void user_enter_the_startdate(String StartDate) {
		ba.enterstartdate(StartDate);
	}
	
	@When("verify the startdate {string} displayed")
	public void verify_the_startdate_displayed(String StartDate) {
ba.validatestartdate(StartDate);

	} 
	
	@When("user enter the enddate {string}")
	public void user_enter_the_enddate(String  EndDate) {
		ba.enterenddate(EndDate);
	}
	
	@When("verify the enddate {string} displayed")
	public void verify_the_enddate_displayed(String string) {
	     ba.validateenddate(string);
	}

	@When("user alcate the seat capacity {string}")
	public void user_alcate_the_seat_capacity(String Seat) {
        ba.enterseatdetails(Seat);
	}
	@When("verify alacate the seat capacity {string} displayed")
	public void verify_alacate_the_seat_capacity_displayed(String Seat) {
	     ba.validateseat(Seat);
	}

	@When("user enter the classroom Link {string}")
	public void user_enter_the_classroom_link(String Link) {
		ba.enterlink(Link);
	}
	
	@When("verify the classroon link {string} displayed")
	public void verify_the_classroon_link_displayed(String Link) {
	     ba.validatelink(Link);
	} 
	
	@When("user click the button generatesession")
	public void user_click_the_button_generatesession() {
		ba.clickgenerateSession();
	}

	@When("verify the popup window validation {string}")
	public void verify_the_popup_window_validation(String string) {
		ba.validateAllerrors();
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
	
	@Given("verify the search name {string} displayed")
	public void verify_the_search_name_displayed(String Searchname) {
	     ba.validatesearchname(Searchname);
	}
	
	@When("user select the dropdown {string}")
	public void user_select_the_dropdown(String AttendenceRecord) {
	     ba.selectstudentdropdown(AttendenceRecord);
	}
	@When("verify the selected dropdown {string} displayed")
	public void verify_the_selected_dropdown_displayed(String AttendenceRecord) {
	     	ba.validateAttendancedropdown(AttendenceRecord);
	}
	
	@When("user enter the start date {string}")
	public void user_enter_the_start_date(String startdate) {
	     ba.enterattendancestartdate(startdate);

	}
	@When("Verify the start date {string} displayed")
	public void verify_the_start_date_displayed(String startdate) {
	     ba.validatefromdate(startdate);
	}

	@When("user enter the end date {string}")
	public void user_enter_the_end_date(String  enddate) {
	     ba.enterattendancestartdate(enddate);
	}
	@When("verify the end date {string} displayed")
	public void verify_the_end_date_displayed(String enddate) {
	     ba.validateenddate(enddate);
	}

	@When("user select session {string}")
	public void user_select_session(String session) {
	    ba.selectsessiondropdown(session);
	}
	
	@When("user select the session dropdown {string} displayed")
	public void user_select_the_session_dropdown_displayed(String session) {
	     ba.validateSessiondropdown(session);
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
