package stepDefinition;

import org.openqa.selenium.WebDriver;

import DriverFactory.driverFactory;
import Pages.Coupon_promapage;
import Pages.Loginpage;
import Utilities.Constants;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class CouponPromostep {
	
 WebDriver driver=driverFactory.getDriver();
 Loginpage page=new Loginpage(driver);
 Coupon_promapage cp = new Coupon_promapage(driver);
 
	@Given("user is on the merchant home page")
	public void user_is_on_the_merchant_home_page() throws InterruptedException {
	    //page.doLogin(Constants.MOBILE_NUMBER, Constants.FULL_NAME, Constants.OTP);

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
	@Given("user enter the percentage field {string}")
	public void user_enter_the_percentage_field(String Percentage) {
	     cp.enterdiscount(Percentage);
	}
	@Given("user enter the headline in {string}")
	public void user_enter_the_hearline_in(String PromotionHeadline) {
	     
	}
	@Given("user enter the offer details {string}")
	public void user_enter_the_offer_details(String string) {
	    
	}
	@Given("user select dropdown option the course details")
	public void user_select_dropdown_option_the_course_details() {


	}
	@Given("user click the submit button and verify the {string}")
	public void user_click_the_submit_button_and_verify_the(String string) {
	    
	}
	@Given("user click the cancel button the popup window should be closed")
	public void user_click_the_cancel_button_the_popup_window_should_be_closed() {
	    
	}
	@Given("user click the cancel icon the popup window should be closed")
	public void user_click_the_cancel_icon_the_popup_window_should_be_closed() {


	}
	@Given("user click the copy button")
	public void user_click_the_copy_button() {
	     
	}
	@Then("verify the doaster message is appear")
	public void verify_the_doaster_message_is_appear() {
	     
	}
}
