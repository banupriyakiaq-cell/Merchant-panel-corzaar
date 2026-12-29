package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;

public class Signoutpage {

	private Elementutils utils;
	private WebDriver driver; 
	
	private By switchtolearnerlink = By.xpath("//*[text()='Switch to Learner Storefront']");
	private By clicklogoutlink = By.xpath("//*[@aria-label='Log out']");
	private By Clickcancelbutton = By.xpath("//*[text()='Cancel']");
	private By clicklogoutButton = By.xpath("//*[text()='Logout']");
	public Signoutpage(WebDriver driver) {
		this.utils = new Elementutils(driver);
		this.driver = driver;
	}
	 public  String getcurrenturl() {
		return driver.getCurrentUrl();
	 }
	
	public void clickswitchlearnerlink() {
		utils.click(switchtolearnerlink);
	}
	public void clicklogoutlink() {
		utils.click(clicklogoutlink);
	}
	public void clickcancelbutton() {
		utils.click(Clickcancelbutton);
	}
	public void clicklogoutbutton() {
		utils.click(clicklogoutButton);
	}
}
