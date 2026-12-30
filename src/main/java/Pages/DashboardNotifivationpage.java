package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import Utilities.Elementutils;

public class DashboardNotifivationpage {

	private Elementutils utils;
	private WebDriver driver;
	
	private By Notificationicon = By.xpath("//*[@data-testid='notification-bell-notifications-button']");
	private By viewalllink =By.xpath("//*[@data-testid='notification-bell-view-all-notifications-button']");
	private By markalllink =By.xpath("//*[@data-testid='notification-bell-mark-all-as-read-button']");
	private By profileicon = By.xpath("//*[@data-testid='profile-menu-initials']");
	private By profilelink = By.xpath("//*[@class='text-gray-500']");
	private By signoutlink = By.xpath(" //*[text()='Sign Out']");
	
	public DashboardNotifivationpage(WebDriver driver) {
		this.utils = new Elementutils(driver);
		this.driver = driver;
	}
	public void clickNotificationicon() {
		utils.click(Notificationicon);
	}
	public void clickviewalllink() {
		utils.click(viewalllink);
		String actualurl = driver.getCurrentUrl();
		Assert.assertEquals(actualurl.contains("notifications"), "url valitaion failed");
	}
	public void clickmarkalllink() {
		utils.click(markalllink);
	}
	public void clickprofileicon() {
		utils.click(profileicon);
	}
	public void clickprofilelink() {
		utils.click(profilelink);
		String actualurl = driver.getCurrentUrl();
		Assert.assertEquals(actualurl.contains("net"), "url valitaion failed");
	} 
	public void clicksignout() {
		utils.click(signoutlink);
	} 
}
