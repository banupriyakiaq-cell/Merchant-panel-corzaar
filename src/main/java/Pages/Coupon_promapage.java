package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.google.inject.spi.Elements;

import Utilities.Elementutils;

public class Coupon_promapage {

private Elementutils utils;
private WebDriver driver;

private By couponpromolink = By.xpath("//*[@class='relative flex items-center gap-3 whitespace-nowrap rounded-xl px-4 py-2.5 transition-colors  bg-emerald-800 text-white!']");
private By createcouponbutton = By.xpath("//*[text()='Create Coupon']");
private By couponcodefield =By.xpath("//*[@name='couponCode']");
private By discountfield = By.xpath("//*[@name='discountPercentage']");
private By promotionfield = By.xpath("//*[@name='promotionHeadline']");
private By submitbutton = By.xpath("//*[text()='Submit for Approval']");
private By cancelbutton = By.xpath("//*[text()='Cancel']");
private By cancelicon = By.xpath("//*[@fill='currentColor']");

public Coupon_promapage(WebDriver driver) {
	this.utils= new Elementutils(driver);
	this.driver=driver;
}
public void clickcouponpromolink() {
	utils.click(couponpromolink);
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
//public void enterpromotionfield(String )
public void clicksubmitbutton() {
	utils.click(submitbutton);
}
public void clickcancelbutton() {
	utils.click(cancelbutton);
}
public void clickcancelicon() {
	utils.click(cancelicon);
}
}
