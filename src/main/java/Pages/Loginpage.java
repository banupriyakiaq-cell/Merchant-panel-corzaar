package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;



public class Loginpage {

	private Elementutils utils;
	private WebDriver driver;
	private static long lastOtpRequestTime =0 ;
	

	private By LoginPageTitle = By.xpath(

			"//*[@class='mx-auto max-w-8xl text-balance text-4xl font-black leading-[1.1] tracking-wide text-slate-900 sm:text-5xl lg:text-6xl xl:text-7xl']");
	private By Signin = By.xpath(" //*[text()='Sign In']");
	private By merchantModule = By.xpath(" //*[text()='Merchant']");
	private By MobileField = By.xpath(" //*[@inputmode='numeric']");
	private By NameField = By.xpath("//*[@placeholder='e.g. Apex Institute Manager']");
	private By SubmitButton = By.xpath(" //*[@type='submit']");
	private By InValidMobileNo = By.xpath(" //*[@class='text-red-600 mt-1 text-sm']");
	private By EmptyMobileNo = By.xpath("//*[@class='text-red-600 mt-1 text-sm']");
	private By emptyFullName = By.xpath("//*[@class='text-red-600 mt-1 text-sm']");
	private By otptoasterMessage = By.xpath("//*[text()='OTP sent successfully']");
	private By EmptyOtpMessage = By.xpath("//*[@class='text-red-600 mt-1 text-sm']");
	private By invalidOtpMessageBy = By.xpath(" //*[text()='Invalid OTP code']");
	private By EmptyOtpField = By.xpath("//*[@class='text-red-600 mt-1 text-sm']");
	private By OtpFieldSubmitButton = By.xpath("//*[@type='submit']");
	private By otpField = By.xpath("//*[@name='otp']");
	private By Loginsuccessfully = By.xpath("//*[text()='Login successful! ....']");

	

	public Loginpage(WebDriver driver) {
		this.utils = new Elementutils(driver);
		this.driver = driver;
	}

	public void ClikSignin() {
		utils.click(Signin);
	}

	public void clickmerchantoption() {
		utils.click(merchantModule);
	}

	public void EnterMobileNumber(String Mobilenumber) {
		utils.sendKeys(MobileField, Mobilenumber);
	}

	public void EnterInstituteName(String FullName) {
		utils.sendKeys(NameField, FullName);
	}

	public void ClickSubmitButton() {
		utils.click(SubmitButton);
	}
	public void EnterOtp(String Otp) {
		utils.sendKeys(otpField, Otp);
	}   
	public boolean isInValidMobileNoValidationDisplayed() {
		return utils.isDisplayed(InValidMobileNo);
	}

	public boolean isEmptymblnoValidationDisplayed() {
		return utils.isDisplayed(EmptyMobileNo);
	}

	public boolean isEmptyFullNameValidationDisplayed() {
		return utils.isDisplayed(emptyFullName);
	}

	public boolean isotptostermessageDisplayed() {
		return utils.isDisplayed(otptoasterMessage);
	}

	public boolean isEmptyOtpMessageDisplayed() {
		return utils.isDisplayed(EmptyOtpMessage);
	}

	public boolean isInvalidotpMessageDisplayed() {
		return utils.isDisplayed(invalidOtpMessageBy);
	}

	public void clickOtpfieldsubmitbutton() {
		utils.click(OtpFieldSubmitButton);
	}

	public boolean isloginsuccessfullyDisplayed() {
		return utils.isDisplayed(Loginsuccessfully);
	}

//	public Loginpage doLogin(String Mobilenumber, String FullName, String otp) throws InterruptedException {
//		utils.click(Signin);
//		utils.click(merchantModule);
//		utils.clear(MobileField);
//		utils.sendKeys(MobileField, Mobilenumber);
//		utils.sendKeys(NameField, FullName);
//		//check OTP rate limit 
////		long elapsed = System.currentTimeMillis()-lastOtpRequestTime;
////		if(lastOtpRequestTime !=0 && elapsed <60000) {
////			Thread.sleep(60000);
////		}
//		utils.click(SubmitButton);
//		utils.sendKeys(otpField, otp);
//		utils.click(OtpFieldSubmitButton);
//
//		return new Loginpage(driver);
//
//	}

}
