package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.Coupon_promapage;
import Pages.Loginpage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CouponPromostep {
	
 WebDriver driver=driverFactory.getDriver();
 Loginpage page=new Loginpage(driver);
 Coupon_promapage cp = new Coupon_promapage(driver);
 
	@Given("user is on the merchant home page")
	public void user_is_on_the_merchant_home_page() throws InterruptedException {
	      
	}
	
	@Given("user click the coupon&promos module")
	public void user_click_the_coupon_promos_module() {
	     cp.clickcouponpromolink();
	}
	
	@Given("user click the create coupon button and the popoup window open")
	public void user_click_the_create_coupon_button_and_the_popoup_window_open() {
	    cp.clickcreatebutton();
	}
	
	@Given("user enter the code {string}")
	public void user_enter_the_code(String PromoCode) {
	     cp.entercouponcode(PromoCode);
	}
	
	@Given("verify the enter the code {string} display")
	public void verify_the_enter_the_code_display(String PromoCode) {
	    cp.validatepromocode(PromoCode); 
	}
	@Given("user enter the percentage field {string}")
	public void user_enter_the_percentage_field(String Percentage) {
	     cp.enterdiscount(Percentage);
	}
	
	@Given("verify the enter the percentage field {string} display")
	public void verify_the_enter_the_percentage_field_display(String Percentage) {
	    cp.validatePercentage(Percentage);
	}

	@Given("user enter the headline in {string}")
	public void user_enter_the_hearline_in(String PromotionHeadline) {
	     cp.enterpromotionfield(PromotionHeadline);
	}
	
	@Given("verify  enter the headline in {string} display")
	public void verify_enter_the_headline_in_display(String PromotionHeadline) {
	     cp.validatePromotionHeadline(PromotionHeadline);
	}
	
	@Given("user enter the offer details {string}")
	public void user_enter_the_offer_details(String Offer) {
	    cp.enteroffereligibility(Offer);
	}
	
	@Given("verify the enter the offer details {string} display")
	public void verify_the_enter_the_offer_details_display(String Offer) {
	    cp.validateOffer(Offer);
	}
	@Given("user select dropdown option the course details {string}")
	public void user_select_dropdown_option_the_course_details(String course) {
	     cp.selectcoursedropdown(course);
	}

	@Given("verify the select dropdown option the course details {string} display")
	public void verify_the_select_dropdown_option_the_course_details_display(String course) {
		 cp.validatecoursedropdown(course);
	}
	@Given("user enter valid date {string}")
	public void user_enter_valid_date(String validdate) {
	    cp. enterdate(validdate);
	}

	@Given("verify the enter valid date {string} display")
	public void verify_the_enter_valid_date_display(String validdate) {
		 //cp.validatedate(validdate);
	}
	@Given("user click the submit button and verify the {string}")
	public void user_click_the_submit_button_and_verify_the(String string) {
	    cp.clicksubmitbutton();
	    boolean actual =cp.iserrormessagedisplayed();
	    Assert.assertTrue(actual,"Coupon code required error message in not displayed");
	    
	}
	
	@Given("verify the coupon create doaster message is appear")
	public void verify_the_coupon_create_doaster_message_is_appear() {
	    cp.iscouponcreatetoastermessagedisplayed();
	    cp.clickcancelbutton();
	}
	
	@Given("user click the cancel button the popup window should be closed")
	public void user_click_the_cancel_button_the_popup_window_should_be_closed() {
		cp.clickcreatebutton();
		cp.clickcancelbutton();
	    
	}
	
	@Given("user click the cancel icon the popup window should be closed")
	public void user_click_the_cancel_icon_the_popup_window_should_be_closed() {
		cp.clickcreatebutton();
		cp.clickcancelicon();
	}
	
	@Given("user click the copy button")
	public void user_click_the_copy_button() {
	    cp.clickcopybutton(); 
	}
	
	@Then("verify the doaster message is appear")
	public void verify_the_doaster_message_is_appear() {
	    boolean actual =cp.iscopytoastermessagedisplayed();
	     Assert.assertTrue(actual,"toast message not displayed");
	}
	@Given("user enter the data in search field {string}")
	public void user_enter_the_data_in_search_field(String search) {
		cp.clickcouponpromolink();
		cp.entersearchfield(search);
	}

	@When("verify the data in search field {string} displayed correctly")
	public void verify_the_data_in_search_field_displayed_correctly(String search) {
	     cp.validatesearchfield(search);
	}

	@When("user validate the search result {string}")
	public void user_validate_the_search_result(String Result) {
	    cp. validsearchresult(Result);
	}

	@When("user click the short icon for {string}")
	public void user_click_the_short_icon_for(String  column) {
		cp.clickcouponpromolink();
		cp.clicksorticon(column);
 	}

	@Then("the {string} values should be displayed in asending order")
	public void the_values_should_be_displayed_in_asending_order(String column) {
	    cp.validatesortdirection(column, "ascending");
	}

	@Then("user click the short icon for {string} again")
	public void user_click_the_short_icon_for_again(String column) {
		cp.clicksorticon(column);
	}

	@Then("the {string} values should be displayed in desending order")
	public void the_values_should_be_displayed_in_desending_order(String column) {
	    cp.validatesortdirection(column, "descending");


	}
}
