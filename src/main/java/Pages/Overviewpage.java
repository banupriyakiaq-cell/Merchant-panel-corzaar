package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.pagefactory.ByAll;

import Utilities.Elementutils;


public class Overviewpage {

	private Elementutils utils;
	private WebDriver driver;
	
	private By OverviewpageTitle = By.xpath("//*[text()='Growth overview']");
	private By sidebar =By.xpath("//*[@aria-label='Expand sidebar']");
	private By refreshicon = By.xpath("//*[@aria-label='Refresh data']");
	private By ExportButton =By.xpath("//*[@class='flex h-10 cursor-pointer items-center gap-2 rounded-xl border border-slate-200 bg-white px-4 text-sm font-semibold text-slate-700 hover:bg-slate-50']");
	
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
	public void clickrefresh() {
		utils.click(refreshicon);
	}
	public void clickExportbutton() {
		utils.click(ExportButton);
	}
	
}