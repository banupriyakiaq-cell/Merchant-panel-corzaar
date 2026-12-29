package hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import DriverFactory.driverFactory;
import Pages.Loginpage;
import Utilities.ConfiReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

 
public class Hooks {
	 private WebDriver driver;

		@Before
		public void setUp( Scenario scenario) {

			String browser = System.getProperty("browser", ConfiReader.getValue("browser"));

			String url = System.getProperty("APP_URL", ConfiReader.getValue("qaurl"));

			driverFactory.initializeBrowser(browser);
			driverFactory.getDriver().get(url);
			
			//automatic login for login scenarion
			if(scenario.getSourceTagNames().contains("@login")
				||
				scenario.getSourceTagNames().contains("@negativeLogin"))
			{System.out.println("Login SCENARIO-AUTO LOGIN SKIPPED");
			return;
				}
			performValidlogin();
			}

		private void performValidlogin() {
			Loginpage page =new Loginpage(driverFactory.getDriver());
			page.ClikSignin();
			page.clickmerchantoption();
			page.EnterMobileNumber(ConfiReader.getValue("MobileNumber"));
			page.EnterInstituteName(ConfiReader.getValue("FullName"));
			page.ClickSubmitButton();
			page.EnterOtp(ConfiReader.getValue("Otp"));
			page.clickOtpfieldsubmitbutton();
			System.out.println("Common Login Successfully");
			
		}
			
//
//	    @After
//		public void tearDown(Scenario scenario) {
//
//			 driver = driverFactory.getDriver();
//
//			try {
//				if (scenario.isFailed() && driver != null) {
//
//					// Capture screenshot
//					byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
//
////	    				Attach the screenshot to html reprt
//					scenario.attach(screenshot, "image/png", "Failure Screenshot");
//
//		
//				}
//
//			} catch (Exception e) {
//				System.err.println("Failed to capture or attach screenshot: " + e.getMessage());
//			} finally {
//				// Always quit driver after attaching screenshot
//				driverFactory.quitDriver();
//			}
//		}
}
