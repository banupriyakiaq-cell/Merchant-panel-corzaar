 package Pages;

import java.security.PublicKey;

import javax.print.DocFlavor.BYTE_ARRAY;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import DriverFactory.driverFactory;
import Utilities.Elementutils;


public class NotificationPage {
	private Elementutils utils;
	private WebDriver driver;
	 
	
	private By Notificationmodule = By.xpath("(//*[text()='Notifications'])[1]");
	private By notificationPageTitle =By.xpath("(//*[text()='Notifications'])[2]");
	private By allcount =By.xpath(" //*[@class='text-emerald-100']");
	private By unreadlink=By.xpath("//*[text()='Unread']");
	private By unreadcount = By.xpath(" //*[@class='text-emerald-100']");
	private By displayedreadcount = By.xpath(" //*[@data-testid='notifications-item']");
	private By markreadlink = By.xpath(" //*[@data-testid='notifications-mark-as-read-button']");
	private By readlink =By.xpath("//*[@class='flex items-center gap-2 rounded-lg px-4 py-1.5 transition-colors bg-emerald-900 text-white']");
	private By Refundslink =By.xpath("(//*[@class='rounded-full border px-4 py-1.5 transition-colors border-slate-200 bg-white text-slate-700 hover:bg-slate-50'])[2]");
	private By cashoutslink =By.xpath("(//*[@class='rounded-full border px-4 py-1.5 transition-colors border-slate-200 bg-white text-slate-700 hover:bg-slate-50'])[3]");
	private By certificatelink=By.xpath("(//*[@class='rounded-full border px-4 py-1.5 transition-colors border-slate-200 bg-white text-slate-700 hover:bg-slate-50'])[4]");
	private By payments =By.xpath("(//*[@class='rounded-full border px-4 py-1.5 transition-colors border-slate-200 bg-white text-slate-700 hover:bg-slate-50'])[5]");
	private By goverancelink =By.xpath("(//*[@class='rounded-full border px-4 py-1.5 transition-colors border-slate-200 bg-white text-slate-700 hover:bg-slate-50'])[6]");
	private By moderationlink  =By.xpath(" //*[text()='Moderation']");
	private By markallreadbutton =By.xpath(" //*[@data-testid='notification-bell-mark-all-as-read-button']");
	private By markalltostermessage =By.xpath("//*[text()='All notifications marked as read']");
	private By coursebutton =By.xpath("(//*[text()='View course'])[1]");
	private By couponbutton = By.xpath("(//*[text()='View coupon'])[1]");   
	
	public NotificationPage(WebDriver driver) {
		this.utils = new Elementutils(driver);
		this.driver = driver;
	} 
	public String getcurrenturl() {
		return driver.getCurrentUrl();
	}
	public void ClickNotificationModule() {
		utils.click(Notificationmodule);
	}
	public boolean isNoificationpagetitleDisplayed() {
		return utils.isDisplayed(notificationPageTitle);
	}
	public void ClickUnreadlink() {
		utils.click(unreadlink);
	}
	public void clickmarkallreadlink() {
		utils.click(markreadlink);
	}
	public void Clickreadlink() {
		utils.click(readlink);
	}
	public void ClickRefundslink() {
		utils.click(Refundslink);
		}
	public void ClickCashoutlink() {
		utils.click(cashoutslink);
	}
	public void ClickCertificateslink() {
		utils.click(certificatelink);
	}
	public void ClickModerationlink() {
		utils.click(moderationlink);
	}
	public void Clickpaymentslink() {
		utils.click(payments);
	}
	public void ClickGovernancelink() {
		utils.click(goverancelink);
	}
	public void Clickcoursecouponbutton() {
		utils.click(coursebutton);
	}
	public void ClickCouponbutton() {
		utils.click(couponbutton);
	}
	public void clickmarkallread() {
		utils.click(markallreadbutton);
	}
	public boolean istostermessagedisplayed() {
		return utils.isDisplayed(markalltostermessage);
	}
	}
