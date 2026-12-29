package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.Loginpage;
import Pages.NotificationPage;
import Utilities.Constants;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Notificationstep {
WebDriver driver=driverFactory.getDriver();
Loginpage page = new Loginpage(driver);
NotificationPage np = new NotificationPage(driver);

@Given("user is on the merchant module")
	public void user_is_on_the_merchant_module() throws InterruptedException {
	//page.doLogin(Constants.MOBILE_NUMBER,Constants.FULL_NAME,Constants.OTP);
 
	}
	@When("user click the notification module")
	public void user_click_the_notification_module() {
	   np.ClickNotificationModule();
	   String Actualurl= np.getcurrenturl();
	   Assert.assertTrue(Actualurl.contains(""));
	}
	@When("user click the unread link and display the filter details")
	public void user_click_the_unread_link_and_display_the_filter_details() {
	   np.ClickUnreadlink();
	}
	@When("user click the read link and display the filter details")
	public void user_click_the_read_link_and_display_the_filter_details() {
	   np.Clickreadlink();
	}
	@When("user click the refund link option")
	public void user_click_the_refund_link_option() {
	   np.ClickRefundslink();
	}
	@When("user click the cashouts link option")
	public void user_click_the_cashouts_link_option() {
	   np.ClickCashoutlink();
	}
	@When("user click the certificates link option")
	public void user_click_the_certificates_link_option() {
	    np.ClickCertificateslink();
	}
	@When("user click the Moderation link option")
	public void user_click_the_moderation_link_option() {
	    np.ClickModerationlink();
	}
	@When("user click the payments link option")
	public void user_click_the_payments_link_option() {
		np.Clickpaymentslink();
	}
	@When("user click the Governance link option")
	public void user_click_the_governance_link_option() {
		np.ClickGovernancelink();
	}
	@When("user click the mark all as read button")
	public void user_click_the_mark_all_as_read_button() {
		np.clickmarkallread();
	}
	@When("verify the tosater message is appear")
	public void verify_the_tosater_message_is_appear() {
	   
	}

}
