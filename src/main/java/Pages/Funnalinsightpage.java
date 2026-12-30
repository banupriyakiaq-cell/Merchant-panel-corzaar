package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Utilities.Elementutils;

public class Funnalinsightpage {

	private Elementutils utils;
	private WebDriver driver;
	 private By Funnalinsightlink=By.xpath("(//*[@data-testid='sidebar-close-menu-link'])[6]");
	 private By coursedropdown = By.xpath("//*[@name='courseId']");
	 private By rangedropdown = By.xpath("//*[@name='range']");
	 private By refreshlink = By.xpath("(//*[@class='inline-flex size-[18px] shrink-0 items-center justify-center leading-none [&>svg]:size-full'])[5]");
	 
	public Funnalinsightpage(WebDriver driver) {
		this.utils = new Elementutils(driver);
		this.driver = driver;
	}
public void clickfunnalinsightlink() {
	utils.click(Funnalinsightlink);
}
public void selectcoursedropdown(String Course ) {
	utils.selectByVisibleText(coursedropdown, Course);
}
public  void validateSelectedCourse(String expectedoption) {
	 //wait for selected course update
	
	String actualoption = utils.getSelectedOption(coursedropdown);
	Assert.assertEquals(actualoption,expectedoption);
}
public void selectrangedropdown(String Range) {
	utils.selectByVisibleText(rangedropdown, Range);
}
public void validaterangedropdown(String expectedoption) {
	String actualOption = utils. getSelectedOption( rangedropdown );
	Assert.assertEquals(actualOption,expectedoption);
}
public void clickrefreshicon() {
	utils.click(refreshlink);
}
}