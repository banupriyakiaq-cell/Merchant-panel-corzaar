package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByAll;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import Utilities.Elementutils;


public class Overviewpage {

	private Elementutils utils;
	private WebDriver driver;
	
	private By OverviewpageTitle = By.xpath("//*[text()='Growth overview']");
	private By sidebar =By.xpath("//*[@aria-label='Expand sidebar']");
	private By refreshicon = By.xpath("//*[@aria-label='Refresh data']");
	private By ExportButton =By.xpath("//*[@class='flex h-10 cursor-pointer items-center gap-2 rounded-xl border border-slate-200 bg-white px-4 text-sm font-semibold text-slate-700 hover:bg-slate-50']");
	private By daterangedropdown = By.xpath("(//*[@class='h-10 w-full cursor-pointer rounded-xl border border-slate-200 bg-white px-3 text-sm font-semibold text-slate-900 focus:border-[#1F5C40] focus:outline-none'])[1]");
	private By coursedropdown = By.xpath("(//*[@class='h-10 w-full cursor-pointer rounded-xl border border-slate-200 bg-white px-3 text-sm font-semibold text-slate-900 focus:border-[#1F5C40] focus:outline-none'])[2]");
	private By allbatchesdropdown = By.xpath("(//*[@class='h-10 w-full cursor-pointer rounded-xl border border-slate-200 bg-white px-3 text-sm font-semibold text-slate-900 focus:border-[#1F5C40] focus:outline-none'])[3]");
	private By entollementdropdown = By.xpath("(//*[@class='h-10 w-full cursor-pointer rounded-xl border border-slate-200 bg-white px-3 text-sm font-semibold text-slate-900 focus:border-[#1F5C40] focus:outline-none'])[4]");
	private By previouseperiodicon = By.xpath("//*[text()='Compare with previous period']");
	private By daylink = By.xpath("//*[text()='Day']");
	private By weeklink = By.xpath("//*[text()='Week']");
	private By monthlink = By.xpath("//*[text()='Month']");
	private By createpromotionbutton = By.xpath("//*[text()='Create promotion']");
	private By openbatchlink = By.xpath("//*[text()='Open Batches & Schedule']");
	public Overviewpage(WebDriver driver) {
		this.utils = new Elementutils(driver);
		this.driver = driver;
	}
	
	public boolean isoverviewpagetitleDisplayed() {
		return utils.isDisplayed(OverviewpageTitle);
	}
	public void clicksidebar() {
		utils.click(sidebar);
	}
	public void validatesidebarExpandCollapse() {
		WebElement arrow = driver.findElement(sidebar); 
		
		//initial state validation
	Assert.assertEquals(arrow.getAttribute("aria-expanded"),"true");
		// click to collapse
	arrow.click();
	Assert.assertEquals(arrow.getAttribute("aria-expanded"),"false");
	// click to expand
	arrow.click();
	Assert.assertEquals(arrow.getAttribute("aria-expanded"),"true");
	}
	public void clickrefresh() {
		utils.click(refreshicon);
	}
	public void clickExportbutton() {
		utils.click(ExportButton);
	}
	public String getSelectedOption(By dropdown) {
		return new Select(driver.findElement(dropdown))
				.getFirstSelectedOption().getText().trim();
	}
	public String getSelectedDateRange() {
		return getSelectedOption(daterangedropdown);
	}
	public String getSelectedCourse() {
		return getSelectedOption(coursedropdown);
		
	}
	public String getSelectedBatched() {
		return getSelectedOption(allbatchesdropdown);
	}
	public String getSelectedstatus() {
		return getSelectedOption(entollementdropdown);
	}
	public void selectdatedropdown(String DateRange) {
		utils.selectByVisibleText(daterangedropdown, DateRange);
	}
	public void selectcoursedropdown(String Course) {
		utils.selectByVisibleText(coursedropdown, Course);
	}
	public void selectbatchdropdown(String Batch) {
		utils.selectByVisibleText(allbatchesdropdown, Batch);
	}
	public void selectentrollmentdropdown(String Status) {
		utils.selectByVisibleText( entollementdropdown, Status);
	}
	public void clickpreviouseperiod() {
		utils.click(previouseperiodicon);
	}
	public void clickdaylink() {
		utils.click(daylink);
	}
	public void clickweeklink() {
		utils.click(weeklink);
	}
	public void clickmonthlink() {
		utils.click(monthlink);
	}
	public void clickcreatepromotionbutton() {
		utils.click(createpromotionbutton);
	}
	public void clickopenbatcheslink() {
		utils.click(openbatchlink);
		String actual = driver.getCurrentUrl();
		Assert.assertTrue(actual.contains("batches"));
	}
	public void validatedaterange(String expectedoption) {
		String actualOption = utils.getSelectedOption(daterangedropdown);
		Assert.assertEquals(actualOption,expectedoption);
	}
	public void validatecoursedropdoen(String expectedoption) {
		String actualOption = utils.getSelectedOption(coursedropdown);
		Assert.assertEquals(actualOption,expectedoption);
	}
	public void validatebatchdropdown(String expectedoption) {
		String actualOption = utils. getSelectedOption( allbatchesdropdown );
		Assert.assertEquals(actualOption,expectedoption);
	}
	public void validateentrollmentdropdown(String expectedoption) {
		String actualOption = utils. getSelectedOption(entollementdropdown);
		Assert.assertEquals(actualOption,expectedoption);
	}
}