package Pages;

import java.util.ArrayList;
import java.util.List;

import javax.print.DocFlavor.BYTE_ARRAY;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Utilities.Elementutils;

public class CertificatesApprovalpage {

	private Elementutils utils;
	private WebDriver driver;
	private By certificatesapprovallink = By.xpath(
			"//*[@class='relative flex items-center gap-3 whitespace-nowrap rounded-xl px-4 py-2.5 transition-colors  bg-emerald-800 text-white!']");
	private By pendingapprovallink = By.xpath("//*[text()='Pending Approval']");
	private By CreateCertificatelink = By.xpath("//*[text()='Create Certificate']");
	private By newtemplatebutton = By.xpath("//*[text()='New Template']");
	private By Templatestudiolink = By.xpath("//*[text()='Templates Studio']");
	private By Templatenamefield = By.xpath("//*[@name='templateName']");
	private By signatoryfield = By.xpath("//*[@name='signatory']");
	private By allcoursebutton = By.xpath("//*[@name='assignedCourse']");
	private By cancelButton = By.xpath("//*[text()='Cancel']");
	private By saveTemplatebutton = By.xpath("//*[text()='Save Template']");
	private By cancelicon = By.xpath("//*[@fill='currentColor']");
	private By accentcolorbar = By.xpath("//*[@name='accentColor']");
	private By assisncoursedropdown = By.xpath("//*[@name='assignedCourse']");
	private By learnernamefield = By.xpath("//*[@id='learnerName']");
	private By learnerid = By.xpath("//*[@id='learnerId']");
	private By coursenamedropdown = By.xpath("//*[@id='courseName']");
	private By DateField = By.xpath("//*[@id='completedAt']");
	private By clearfield = By.xpath("//*[text()='Clear']");
	private By submitbutton = By.xpath("//*[text()='Submit for Approval']");
	private By previewbutton = By.xpath("//*[@aria-label='Preview Playwright Automation']");
	private By previewclosebuttton = By.xpath("//*[text()='Close']");
	private By previewcloseicon = By.xpath("//*[@aria-label='Close preview']");
	private By tempaltestudiocount = By
			.xpath("(//*[@class='rounded-full bg-slate-200 px-2 py-0.5 text-xs text-slate-700'])[2]");
	private By pendingApprovalcount = By
			.xpath("(//*[@class='rounded-full bg-slate-200 px-2 py-0.5 text-xs text-slate-700'])[1]");
	private By createCertificatecount = By
			.xpath("(//*[@class='rounded-full bg-slate-200 px-2 py-0.5 text-xs text-slate-700'])[3]");
	private By pendingdisplayeddetails = By.xpath("//*[@class='px-5 py-10 text-center text-slate-500']");
	private By Templatestudiodisplayeddetails = By.xpath(
			"//*[@class='flex flex-col gap-3 px-4 py-4 sm:px-6 sm:py-5 md:grid md:grid-cols-[3fr_2fr_1.5fr_1fr] md:items-center']");
	private By createTemplatename = By.xpath("//*[@class='px-6 py-10 text-center text-sm text-rose-600']");
	
private By validationmessagecertificate = By.xpath("//*[@class='text-red-600 mt-1 text-sm']");

	public CertificatesApprovalpage(WebDriver driver) {
		this.utils = new Elementutils(driver);
		this.driver = driver;
	}

	public void clickcertificatesapprovallink() {
		utils.click(certificatesapprovallink);
	}

	public void clickpendingapprovallink() {
		utils.click(pendingapprovallink);
	}

	public void clickcertificatelink() {
		utils.click(CreateCertificatelink);
	}

	public void clickTemplatestudiolink() {
		utils.click(Templatestudiolink);
	}

	public void clicknewtemplatebutton() {
		utils.click(newtemplatebutton);
	}

	public void EnterTemplatename(String Name) {
		utils.sendKeys(CreateCertificatelink, Name);

	}

	public void clickaccentcolor() {
		utils.click(accentcolorbar);
	}

	public void Entersignatorytilename(String TitleName) {
		utils.sendKeys(signatoryfield, TitleName);
	}

	public void selectcourse(String Coursename) {
		utils.selectByVisibleText(assisncoursedropdown, Coursename);
	}

	public void clicksavebutton() {
		utils.click(saveTemplatebutton);
	}

	public boolean isverifycteratetemplatedisplayed() {
		return utils.isDisplayed(createTemplatename);
	}

	public void clicktemplatecancel() {
		utils.click(CreateCertificatelink);
	}

	public void clicktemplatecancelicon() {
		utils.click(cancelicon);
	}

	public void clickpreviewbutton() {
		utils.click(previewbutton);
	}

	public void clickpreviewcloseicon() {
		utils.click(previewcloseicon);
	}

	public void clickpreviewclosebutton() {
		utils.click(previewclosebuttton);
	}

	public void enterlearnername(String LearnerName) {
		utils.sendKeys(learnernamefield, LearnerName);
	}

	public void enterlearnerid(String id) {
		utils.sendKeys(learnerid, id);
	}

	public void selectcoursename(String certificateCoursename) {
		utils.selectByVisibleText(coursenamedropdown, certificateCoursename);
	}

	public void entercompleteddate(String Date) {
		utils.sendKeys(DateField, Date);
	}

	public void clicksubmitbutton() {
		utils.click(submitbutton);
	}

	public void clickclearbutton() {
		utils.click(clearfield);

	}
	public List<String> getvalidationmesagecertificates(){
		return utils.getAllText(validationmessagecertificate);
	}
	public boolean isTemplatecountmatching() {
		int tabCount = Integer.parseInt(utils.getText(tempaltestudiocount));
		int displayedcount =driver.findElements(Templatestudiodisplayeddetails).size();
		System.out.println("Template Studio Count:"+tabCount);
		System.out.println("Displayed Template Count:"+displayedcount);
		return tabCount == displayedcount;
	} 
	public String getRequiredFieldMessage() {
		JavascriptExecutor js =(JavascriptExecutor)driver;
		return(String)js.executeScript("return arguments[0].validationmessage;",driver.findElement(learnernamefield));
	}
	//selected dropdown option matches the expected option
	public void validateCoursename(String expectedoption) {
		String actualOption = utils.getText(assisncoursedropdown);
		Assert.assertEquals(actualOption,expectedoption);
	}
	 
	public void validatecertificateCoursename(String expectedoption) {
		String actualOption = utils.getText(coursenamedropdown);
		Assert.assertEquals(actualOption,expectedoption);
	}
	//verify the entered name is correctly displayed in the input field
	public void validatename(String expectedvalue) {
		 String actualvalue = utils.getAttribute( Templatenamefield,"value");
		 Assert.assertEquals(actualvalue,expectedvalue);
	 }
	public void validateTitlename(String expectedvalue) {
		 String actualvalue = utils.getAttribute( signatoryfield,"value");
		 Assert.assertEquals(actualvalue,expectedvalue);
	 }
	public void validatelearnername(String expectedvalue) {
		 String actualvalue = utils.getAttribute( learnernamefield,"value");
		 Assert.assertEquals(actualvalue,expectedvalue);
	 }
	public void validateid(String expectedvalue) {
		 String actualvalue = utils.getAttribute(  learnerid,"value");
		 Assert.assertEquals(actualvalue,expectedvalue);
	 }
	public void validatedate(String expectedvalue) {
		 String actualvalue = utils.getAttribute(  DateField,"value");
		 Assert.assertEquals(actualvalue,expectedvalue);
	 }
	 
}
