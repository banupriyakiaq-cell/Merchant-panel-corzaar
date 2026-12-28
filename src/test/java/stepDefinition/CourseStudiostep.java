package stepDefinition;

import org.openqa.selenium.WebDriver;

import DriverFactory.driverFactory;
import Pages.CourseStudiopage;
import Pages.Loginpage;
import Utilities.Constants;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CourseStudiostep {
	WebDriver driver= driverFactory.getDriver();
	Loginpage page=new Loginpage(driver);
	CourseStudiopage course=new CourseStudiopage(driver);
	
	@Given("user is on merchant Dashboard page")
	public void user_is_on_merchant_dashboard_page() throws InterruptedException {
	page.doLogin(Constants.MOBILE_NUMBER,Constants.FULL_NAME,Constants.OTP);
	}
	@When("user click the course studio module is navigate to respective page")
	public void user_click_the_course_studio_module_is_navigate_to_respective_page() {
	     
	}
	@When("user click the course program button the popup window should be open")
	public void user_click_the_course_program_button_the_popup_window_should_be_open() {
	     
	}
	@When("user enter the course title {string}")
	public void user_enter_the_course_title(String string) {
	     
	}
	@When("user select the category dropdown option")
	public void user_select_the_category_dropdown_option() {
	     
	}
	@When("user enter the tution fee amount {string}")
	public void user_enter_the_tution_fee_amount(String string) {
	     
	}
	@When("user select the fix the program {string} time")
	public void user_select_the_fix_the_program_time(String string) {
	     
	}
	@When("user select the delivery format option")
	public void user_select_the_delivery_format_option() {
	    
	}
	@When("user enter the notes in {string}")
	public void user_enter_the_notes_in(String string) {
	     
	}
	@When("user click the image upload button")
	public void user_click_the_image_upload_button() {
	    
	}
	@When("user click the Add Module button")
	public void user_click_the_add_module_button() {
	    
	}
	@When("user enter the modules details in {string}")
	public void user_enter_the_modules_details_in(String string) {
	     
	}
	@When("user enter the duration {string}")
	public void user_enter_the_duration(String string) {
	     
	}
	@When("user click the module topic {string}")
	public void user_click_the_module_topic(String string) {
	    
	}
	@When("user click add topic button and click the delete icon")
	public void user_click_add_topic_button_and_click_the_delete_icon() {
	    
	}
	@When("user enter the description {string}")
	public void user_enter_the_description(String string) {
 	}
	@When("user enter the modules two details in {string}")
	public void user_enter_the_modules_two_details_in(String string) {
 	}
	@When("user enter the duration two {string}")
	public void user_enter_the_duration_two(String string) {
 	}
	@When("user enter the description two  {string}")
	public void user_enter_the_description_two(String string) {
 	}
	@When("user click the publish course button")
	public void user_click_the_publish_course_button() {
 	}
	@When("user verify the {string} in new course programm")
	public void user_verify_the_in_new_course_programm(String string) {
	     
	}
	@When("user click the cancel button")
	public void user_click_the_cancel_button() {
 	}
	@When("user click the cancel icon")
	public void user_click_the_cancel_icon() {
 	}
	@When("user click the edit icon and update the tution fee {string}")
	public void user_click_the_edit_icon_and_update_the_tution_fee(String string) {
	     
	}
	@When("user click the Delete icon and click the cancel button")
	public void user_click_the_delete_icon_and_click_the_cancel_button() {
	    
	}
	@When("user clcik the Delete icon and click the cancel icon")
	public void user_clcik_the_delete_icon_and_click_the_cancel_icon() {
	    
	}
	@Then("user clcik the Delete icon and click confirm Delete button")
	public void user_clcik_the_delete_icon_and_click_confirm_delete_button() {
	     
	}

}
