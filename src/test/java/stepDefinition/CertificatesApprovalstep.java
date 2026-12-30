package stepDefinition;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.CertificatesApprovalpage;
import Pages.Loginpage;
import Utilities.Constants;
import io.cucumber.java.en.Given;

public class CertificatesApprovalstep {
	WebDriver driver = driverFactory.getDriver();
	Loginpage page = new Loginpage(driver);
	CertificatesApprovalpage ca = new CertificatesApprovalpage(driver);

	@Given("user is on merchant dashboard page")
	public void user_is_on_merchant_dashboard_page() {
		// page.doLogin(Constants.MOBILE_NUMBER, Constants.FULL_NAME, Constants.OTP);
	}

	@Given("user click on certificates approval module")
	public void user_click_on_certificates_approval_module() {
		// ca.clickcertificatesapprovallink();
	}

	@Given("user click on pending approval link is should be displayed valid details")
	public void user_click_on_pending_approval_link_is_should_be_displayed_valid_details() {
		//ca.clickpendingapprovallink();
	}

	@Given("user click on Template studio link is should be displayed valid details")
	public void user_click_on_template_studio_link_is_should_be_displayed_valid_details() {
		//ca.clickTemplatestudiolink();
	}

	@Given("user click the new template button")
	public void user_click_the_new_template_button() {
		//ca.clicknewtemplatebutton();
	}

	@Given("user enter the Template {string}")
	public void user_enter_the_template(String Name) {
		//ca.EnterTemplatename(Name);
	}
	@Given("verify the enter the template {string} display")
	public void verify_the_enter_the_templatev_display(String string) {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Given("user select the branding color")
	public void user_select_the_branding_color() {
		//ca.clickaccentcolor();
	}

	@Given("user enter the signatory name {string}")
	public void user_enter_the_signatory_name(String LearnerName) {
		// ca.enterlearnername(LearnerName);
	}
	@Given("verify the signatory name {string} display")
	public void verify_the_signatory_name_display(String LearnerName) {
	     
	}
	@Given("user select the dropdown option {string}")
	public void user_select_the_dropdown_option(String Coursename) {
		  ca.selectcourse(Coursename);
	}
	@Given("verify the selected option {string} display")
	public void verify_the_selected_option_display(String Coursename) {
	     
	}
	@Given("user click the save template button and validate the {string}")
	public void user_click_the_save_template_button_and_validate_the(String expectedResult) {
		ca.clicksavebutton();
		if (expectedResult.equalsIgnoreCase("invalid")) {
			List<String> actualmessages = ca.getvalidationmesagecertificates();
			Assert.assertFalse(actualmessages.isEmpty(), "Expected validation message are not displayed");
		} else if (expectedResult.equalsIgnoreCase("valid")) {
			Assert.assertTrue(ca.isverifycteratetemplatedisplayed(), "Template not created");
		}
	}

	@Given("user should see the create certificates template")
	public void user_should_see_the_create_certificates_template() {
		// Assert.assertTrue(ca.isverifycteratetemplatedisplayed());
	}

	@Given("user verify the create template details and click the preview button")
	public void user_verify_the_create_template_details_and_click_the_preview_button() {

		ca.clickpreviewbutton();
	}

	@Given("verify the template count and displayed count is matching")
	public void verify_the_template_count_and_displayed_count_is_matching() {
		Assert.assertTrue(ca.isTemplatecountmatching(), "Count are not matching");
	}

	@Given("user click on create certificate link is should displayed valid details")
	public void user_click_on_create_certificate_link_is_should_displayed_valid_details() {
		ca.clickcertificatesapprovallink();
	}

	@Given("user enter the {string}")
	public void user_enter_the(String Learname) {
		ca.enterlearnername(Learname);
	}
	@Given("verify the enter the {string} display")
	public void verify_the_enter_the_display(String Learname) {
	     
	}
	@Given("user enter the learner id {string}")
	public void user_enter_the_learner_id(String id) {
		ca.enterlearnerid(id);
	}
	@Given("verify the learner id {string} display")
	public void verify_the_learner_id_display(String id) {
	     
	}
	@Given("user select the course name {string}")
	public void user_select_the_course_name(String certificateCoursename) {
		ca.selectcoursename(certificateCoursename);
	}
	@Given("verify the select course name {string} display")
	public void verify_the_select_course_name_display(String certificateCoursename) {
	    
	}
	@Given("user enter the complete {string} ")
	public void user_enter_the_complete_and(String Date) {
		ca.entercompleteddate(Date);
	}
	@Given("verify enter the complete {string} verify")
	public void verify_enter_the_complete_verify(String Date) {
	     
	}
	@Given("user click the submit approval button")
	public void user_click_the_submit_approval_button() {
		ca.clicksubmitbutton();
	}

	@Given("user verify the valid {string}")
	public void user_verify_the_valid(String expectedresult) {
		if (!expectedresult.equalsIgnoreCase("valid")) {
			String actualmessage = ca.getRequiredFieldMessage();
			System.out.println("Expected:" + expectedresult);
			System.out.println("Actual:" + actualmessage);
			Assert.assertEquals(actualmessage, expectedresult);
		}

	}

	@Given("user click the clear button")
	public void user_click_the_clear_button() {
		ca.clickcertificatelink();
		ca.clickclearbutton();
	}

}
