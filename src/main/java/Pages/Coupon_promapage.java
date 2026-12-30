package Pages;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import Utilities.Elementutils;

public class Coupon_promapage {

	private Elementutils utils;
	private WebDriver driver;

	private By couponpromolink = By.xpath(" (//a[@data-testid='sidebar-close-menu-link'])[4]");
			 
	private By createcouponbutton = By.xpath("//*[text()='Create Coupon']");
	private By couponcodefield = By.xpath("//*[@name='couponCode']");
	private By discountfield = By.xpath("//*[@name='discountPercentage']");
	private By promotionfield = By.xpath("//*[@name='promotionHeadline']");
	private By Offereligibility = By.xpath("//*[@name='offerDetails']");
	private By coursedropdown = By.xpath("//*[@name='restrictToCourse']");
	private By datefield = By.xpath("//*[@id='validUntil']");
	private By couponcreatetoastermessage = By.xpath(
			" //*[@class='Toastify__toast Toastify__toast-theme--light Toastify__toast--error Toastify__toast--close-on-click Toastify--animate Toastify__bounce-exit--bottom-right']");
	private By copybutton = By.xpath("(//*[@data-testid='coupons-copy-button'])[1]");
	private By submitbutton = By.xpath("//*[text()='Submit for Approval']");
	private By cancelbutton = By.xpath("//*[text()='Cancel']");
	private By cancelicon = By.xpath("//*[@fill='currentColor']");
	private By offershort = By.xpath(" (//*[@class='shrink-0'])[9]");
	private By discountshort = By.xpath(" (//*[@class='shrink-0'])[10]");
	private By statusshort = By.xpath(" (//*[@class='shrink-0'])[11]");
	private By submittedshort = By.xpath(" (//*[@class='shrink-0'])[12]");
	private By offerdirection = By.xpath("(//*[@class='shrink-0'])[9]/ancestor::th");
	private By discountdirection = By.xpath("(//*[@class='shrink-0'])[10]/ancestor::th");
	private By statusdirection = By.xpath("(//*[@class='shrink-0'])[11]/ancestor::th");
	private By submitteddirection = By.xpath("(//*[@class='shrink-0'])[12]/ancestor::th");
	private By searchfielde = By.xpath(" //*[@id='coupons-search-coupons-input']");
	private By errormessage = By.xpath(" //*[@class='text-red-600 mt-1 text-sm']");
	private By copytoastermessage = By.xpath(
			" //*[@class='Toastify__toast Toastify__toast-theme--light Toastify__toast--error Toastify__toast--close-on-click Toastify--animate Toastify__bounce-exit--bottom-right']");
	private By validsearch = By.xpath("//span[@data-testid='coupons-code']");
	private By invalidsearch = By.xpath(" //td[@class='px-5 py-10 text-center text-slate-500']"); 
	
	public Coupon_promapage(WebDriver driver) {
		this.utils = new Elementutils(driver);
		this.driver = driver;
	}

	public void clickcouponpromolink() {
		utils.jsClick(couponpromolink);
	}

	public void clickcreatebutton() {
		utils.click(createcouponbutton);
	}

	public void entercouponcode(String PromoCode) {
		utils.sendKeys(couponcodefield, PromoCode);
	}

	public void enterdiscount(String Percentage) {
		utils.sendKeys(discountfield, Percentage);
	}

	public void enterpromotionfield(String PromotionHeadline) {
		utils.sendKeys(promotionfield, PromotionHeadline);
	}

	public void enteroffereligibility(String Offer) {
		utils.sendKeys(Offereligibility, Offer);
	}
	public void selectcoursedropdown(String course)  {
		utils.selectByVisibleText(coursedropdown, course);
		}
	public void enterdate(String validdate) {
		utils.sendKeys(datefield, validdate);
	}

	public void clicksubmitbutton() {
		utils.click(submitbutton);
	}

	public void clickcancelbutton() {
		utils.click(cancelbutton);
	}

	public void clickcancelicon() {
		utils.click(cancelicon);
	}

	public void clickcopybutton() {
		utils.click(copybutton);
	}

//click the icon
	public void clicksorticon(String column) {
		switch (column) {
		case "Code & Offer":
			utils.click(offershort);
			break;
		case "Discount":
			utils.click(discountshort);
			break;
		case "Status":
			utils.click(statusshort);
			break;
		case "Submitted On":
			utils.click(submittedshort);
			break;
		}
	}

	// click the direction its mean ascending or descending
	public String getSortDirection(String column) {
		By locator = null;
		switch (column) {
		case "Code & Offer":
			locator = offerdirection;
			break;
		case "Discount":
			locator = discountdirection;
			break;
		case "Status":
			locator = statusdirection;
			break;
		case "Submitted On":
			locator = submitteddirection;
			break;
		}
		return utils.getAttribute(locator, "aria-sort");
	}
	
	public  void validatesortdirection(String column,String expectedDirection) {
		String actualDirection = getSortDirection(column);
		Assert.assertEquals(actualDirection,expectedDirection,"Sorting direction not matching");
	}
//search
	public void entersearchfield(String search) {
		utils.sendKeys(searchfielde, search);
	}
	public boolean iserrormessagedisplayed() {
		return utils.isDisplayed(errormessage);
	}

	public boolean iscouponcreatetoastermessagedisplayed() {
		return utils.isDisplayed(couponcreatetoastermessage);
	}

	public boolean iscopytoastermessagedisplayed() {
		return utils.isDisplayed(copytoastermessage);
	}
//verify the entered name is correctly displayed in the input field

	public void validatepromocode(String expectedvalue) {
		String actualvalue = utils.getAttribute(couponcodefield, "value");
		Assert.assertEquals(actualvalue, expectedvalue);
	}

	public void validatePercentage(String expectedvalue) {
		String actualvalue = utils.getAttribute(discountfield, "value");
		Assert.assertEquals(actualvalue, expectedvalue);
	}

	public void validatePromotionHeadline(String expectedvalue) {
		String actualvalue = utils.getAttribute(promotionfield, "value");
		Assert.assertEquals(actualvalue, expectedvalue);
	}

	public void validateOffer(String expectedvalue) {
		String actualvalue = utils.getAttribute(Offereligibility, "value");
		Assert.assertEquals(actualvalue, expectedvalue);
	}
	
	public void validatesearchfield(String expectedvalue) {
		String actualvalue = utils.getAttribute(searchfielde,"value");
		Assert.assertEquals(actualvalue,expectedvalue);
	}

	public void validatedate(String expectedvalue) {
		String actualvalue = utils.getAttribute(datefield, "value");
//		LocalDate date =LocalDate.parse(actualvalue);
//		String formatteddate = date.format(DateTimeFormatter.ofPattern("dd-mm-yyyy"));
		Assert.assertEquals(  actualvalue, expectedvalue);
	}
//selected dropdown option matches the expected option

	public void validatecoursedropdown(String expectedoption) {
		String actualOption =utils.getSelectedOption(coursedropdown);
		Assert.assertEquals(actualOption, expectedoption);
	}
	//Search result validation
	public String validsearch() {
		return utils.getText(validsearch);
				
	}
	public String invalidsearch() {
		return utils.getText(invalidsearch);
	}
	
	public void validsearchresult(String result) {
		if (result.equalsIgnoreCase("valid")) {
			String actual = validsearch();
			Assert.assertFalse(actual.isEmpty(),"coupon details not displayed");
		}else if (result.equalsIgnoreCase("invalid")) {
			String actual = invalidsearch();
			Assert.assertTrue(actual.contains("No coupons match"),"No coupons match message is not displayed");
			
		}
	}
	
}
