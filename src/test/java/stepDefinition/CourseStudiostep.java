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
	//page.doLogin(Constants.MOBILE_NUMBER,Constants.FULL_NAME,Constants.OTP);
	}
	@When("user click the course studio module is navigate to respective page")
	public void user_click_the_course_studio_module_is_navigate_to_respective_page() {
	     course.clickcoursestudio();
	}
	@When("user click the course program button the popup window should be open")
	public void user_click_the_course_program_button_the_popup_window_should_be_open() {
	     course.clicknewcourse();
	}
	@When("user enter the course title {string}")
	public void user_enter_the_course_title(String CourseTitle) {
		course.entercoursetitle(CourseTitle);
	     
	}
	@When("user select the category dropdown option")
	public void user_select_the_category_dropdown_option() {
	     course.selectdisplinedropdown();
	}
	@When("user enter the tution fee amount {string}")
	public void user_enter_the_tution_fee_amount(String Amount) {
	     course.enteramount(Amount);
	}
	@When("user select the fix the program {string} time")
	public void user_select_the_fix_the_program_time(String Duration) {
	     course.enterduration(Duration);
	}
	@When("user select the delivery format option")
	public void user_select_the_delivery_format_option() {
	    course.selectDeliveryFormat();
	}
	@When("user enter the notes in {string}")
	public void user_enter_the_notes_in(String NotesField) {
	     course.enterduration(NotesField);
	}
	@When("user click the image upload button")
	public void user_click_the_image_upload_button() {
		String imagepath = System.getProperty("user.dir")+"image\\Error (2).png";
		course.uploadimage(imagepath);
	    
	}
	@When("user click the Add Module button")
	public void user_click_the_add_module_button() {
	    course.clickaddmodulebutton();
	}
	@When("user enter the modules details in {string}")
	public void user_enter_the_modules_details_in(String Module1Title) {
	     course.Entermoduletitle(Module1Title);
	}
	@When("user enter the duration {string}")
	public void user_enter_the_duration(String Module1Duration) {
	     course.enterduration(Module1Duration);
	}
	@When("user click the module topic {string}")
	public void user_click_the_module_topic(String ModuleTopics) {
		 course.Entermoduletopic(ModuleTopics);
	}
	@When("user click add topic button and click the delete icon")
	public void user_click_add_topic_button_and_click_the_delete_icon() {
	    course.clickaddmodulebutton();
	}
	 
	@When("user enter the description {string}")
	public void user_enter_the_description(String Module1Duration) {
		course.Enterdescriptionone(Module1Duration);
 	}
	@When("user enter the modules two details in {string}")
	public void user_enter_the_modules_two_details_in(String Module2Title) {
		course.entertitletwo(Module2Title);
 	}
	@When("user enter the duration two {string}")
	public void user_enter_the_duration_two(String Module2Duration) {
		course.enterdurationtwo(Module2Duration);
 	}
	@When("user enter the topic {string}")
	public void user_enter_the_topic(String Module2topic) {
		course.entertopictwo(Module2topic);
	    
	}
	 
	@When("user enter the description two  {string}")
	public void user_enter_the_description_two(String Module2Description) {
		course.enterdurationtwo(Module2Description);
	}
	@When("user click the publish course button")
	public void user_click_the_publish_course_button() {
		course.clickpubliccoursenutton();
 	}
	@When("user verify the {string} in new course programm")
	public void user_verify_the_in_new_course_programm(String string) {
	     
	}
	@When("user click the cancel button")
	public void user_click_the_cancel_button() {
		course.clicknewcourse();
		course.clickcancelbutton();
 	}
	@When("user click the cancel icon")
	public void user_click_the_cancel_icon() {
		course.clicknewcourse();
		course.clickcancelicon();
 	}
	@When("user click the edit icon and update the tution fee {string}")
	public void user_click_the_edit_icon_and_update_the_tution_fee(String Amount) {
	     course.clikediticon();
	     course.enteramount(Amount);
	     
	}
	@When("user click the Delete icon and click the cancel button")
	public void user_click_the_delete_icon_and_click_the_cancel_button() {
	    course.clickCoursedeleteicon();
	    course.clickpopupcancelbutton();
	}
	@When("user click the Delete icon and click the cancel icon")
	public void user_clcik_the_delete_icon_and_click_the_cancel_icon() {
	    course.clickCoursedeleteicon();
	    course.clickpopupcancelicon();

	}
	@Then("user click the Delete icon and click confirm Delete button")
	public void user_clcik_the_delete_icon_and_click_confirm_delete_button() {
	    course.clickCoursedeleteicon();
	    course. clickpopupdeletebutton();

	}

}
