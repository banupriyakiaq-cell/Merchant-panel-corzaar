package stepDefinition;

import org.openqa.selenium.WebDriver;

import DriverFactory.driverFactory;
import Pages.Funnalinsightpage;
import Pages.Loginpage;
import Utilities.Constants;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Funnalinsightsstep {
WebDriver driver = driverFactory.getDriver();
Loginpage page = new Loginpage(driver);
Funnalinsightpage fl = new Funnalinsightpage(driver);

@Given("user click the Funnel Insight module")
public void user_click_the_funnel_insight_module() {
     fl.clickfunnalinsightlink();
}
@When("user click the refresh button")
public void user_click_the_refresh_button() {
     fl.clickrefreshicon();
}
@When("user select the coursedropdown {string}")
public void user_select_the_coursedropdown(String Course) {
    fl.selectcoursedropdown(Course);
}
@When("user verify the selected option {string} displayed")
public void user_verify_the_selected_option_displayed(String Course) {
	fl.validateSelectedCourse(Course);
}
@When("user select the range dropdown {string}")
public void user_select_the_range_dropdown(String Range) {
    fl.selectrangedropdown(Range);
}
@When("user verify the selected range option {string} displayed")
public void user_verify_the_selected_range_option_displayed(String Range) {
    fl.validaterangedropdown(Range);
}

@When("verify the dashboard updated details is displayed correctly")
public void verify_the_dashboard_updated_details_is_displayed_correctly() {
    
}

}
