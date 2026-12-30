package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Utilities.Elementutils;

public class BatchesAttendencepage {

	private Elementutils utils;
	private WebDriver driver;
	
	private By BatchesAttendaence = By.xpath("//*[@title='Batches & Attendance']");
	private By pagetitle = By.xpath("//*[@class='text-slate-900']");
	private By createbutton = By.xpath("//*[text()='Create Cohort Batch']");
	private By coursedropdown = By.xpath("//*[@name='course']");
	private By coordinatorfield = By.xpath("//*[@placeholder='Enter Coordinator']");
	private By weeklyfield = By.xpath("//*[@id='weeklySchedule']");
	private By batchNamefield =By.xpath("//*[@placeholder='Enter Batch Name']");
	private By startdate = By.xpath("//*[@name='startDate']");
	private By enddate = By.xpath("//*[@name='EndDate']");
	private By seatcapacity = By.xpath("//*[@name='seatCapacity']");
	private By linkfield = By.xpath("//*[@name='classroomLink']");
	private By cancelbutton = By.xpath("//*[@name='cancel']");
	private By cancelicon = By.xpath("//*[@fill='currentColor']");
	private By generatebutton = By.xpath("//*[text()='Generate Sesssion & Schedule']");
	private By roastermatrixbutton = By.xpath("(//*[text()='Roaster Matrix'])[1]");
	private By namefield = By.xpath("//input[@placeholder='Search by name, Student ID or Email']");
	private By studentsdropdown = By.xpath("//*[@name='studentStatus']");
	private By fromdate = By.xpath("//*[@name='fromDate']");
	private By Todate = By.xpath("//*[@name='toDate']");
	private By sessionDropdown = By.xpath("//*[@class='h-10.5 min-w-0 flex-1 bg-transparent px-3 text-sm outline-none']");
	private By studentidhorizontal = By.xpath("(//div[@class='w-full overflow-x-auto rounded-xl border border-slate-200 bg-white '])[1]");
	private By sessionhorizontal = By.xpath("(//div[@class='w-full overflow-x-auto rounded-xl border border-slate-200 bg-white '])[2]");
	private By attendancehorizontal = By.xpath("(//div[@class='w-full overflow-x-auto rounded-xl border border-slate-200 bg-white '])[3]");
	private By Sesionverticalbar =By.xpath("//div[@class='flex-1 min-w-0 h-[150px] max-h-[150px] overflow-x-auto overflow-y-auto']");
	private By attendancevertical = By.xpath("//div[@class='shrink-0 w-[200px] min-w-[200px] h-[150px] max-h-[150px] overflow-y-auto overflow-x-hidden']");
	private By Studentvertical = By.xpath("//div[@class='shrink-0 w-[460px] min-w-[460px] h-[150px] max-h-[150px] overflow-y-auto overflow-x-hidden']");
	private By exportbutton = By.xpath("//*[text()='Export attendance']");
	private By closeicon = By.xpath("//*[@fill='currentColor']");
	private By commonerrors=By.xpath("//p[contains(@class,'text-red')]");
	private By datefielderror = By.xpath("//p[contains(@class,'mt-1 text-xs')]");
	private By linkerrormessage = By.xpath("//*[@class='text-red-600 mt-1 text-sm']");
	
	public BatchesAttendencepage(WebDriver driver) {
		this.utils = new Elementutils(driver);
		this.driver = driver;
	}
	public void clickbatchattendencelink() {
		utils.click(BatchesAttendaence);
	}
	public boolean ispagetitledisplayed() {
		return utils.isDisplayed(pagetitle);
	}
	public void clickcohortbatchbutton() {
		utils.click(createbutton);
	}
	public void selectcourseoption(String UIUXdropdown) {
		utils.selectByVisibleText(coursedropdown, UIUXdropdown);
		}
	public void entercoordinador(String Coordinator) {
		utils.sendKeys(coordinatorfield, Coordinator);
	}
	public void enterweeklydays(String WeeklyShedule) {
		 utils.selectByVisibleText(weeklyfield, WeeklyShedule);
	}
	public void enterBatchname(String BatchName) {
		utils.sendKeys(batchNamefield, BatchName);
	}
	public void enterstartdate(String StartDate) {
		utils.sendKeys(startdate, StartDate);
	}
	public void enterenddate(String EndDate) {
		utils.sendKeys(enddate, EndDate);
	}
	public void enterseatdetails(String Seat) {
		utils.sendKeys(seatcapacity, Seat);
	}
	public void enterlink(String Link) {
		utils.sendKeys(linkfield, Link);
	}
	public void clickgenerateSession() {
		utils.click(generatebutton);
	}
	public void clickcancelbutton() {
		utils.click(cancelbutton);
	}
	public void  clickcancelicon() {
		utils.click(cancelicon);
	}
	public void clickroastermatrixbutton() {
		utils.click(roastermatrixbutton);
	}
	public void entername(String Searchname) {
		utils.sendKeys(namefield, Searchname);
	}
	public void selectstudentdropdown(String AttendenceRecord) {
		utils.sendKeys(studentsdropdown, AttendenceRecord);
	}
	public void enterattendancestartdate(String startdate) {
		utils.sendKeys(fromdate, startdate);
	}
	public void enterattendenceenddate(String enddate) {
		utils.sendKeys(Todate, enddate);
	}
	public void selectsessiondropdown(String session) {
		utils.selectByValue(sessionDropdown, session);
	}
	
	public void clickexportbutton() {
		utils.click(exportbutton);
	}
	public void clickcloseicon() {
		utils.click(closeicon);
	}
	//
	public void validateAllerrors(){
		List<WebElement> errors=driver.findElements(commonerrors);
		for(WebElement error:errors) {
		Assert.assertTrue(error.isDisplayed()) ;
		System.out.println(error.getText());
		}
		//datefield error validation
	Assert.assertTrue(driver.findElement(datefielderror).isDisplayed());
	System.out.println(driver.findElement(datefielderror).getText());
	//linkfield error validation
	
	Assert.assertTrue(driver.findElement(linkerrormessage).isDisplayed());
	System.out.println(driver.findElement( linkerrormessage).getText());
}
	//selected dropdown option matches the expected option
	
	public void validateuiuxdropdown(String expectedoption) {
		String actualOption = utils.getSelectedOption(coursedropdown);
		Assert.assertEquals(actualOption,expectedoption);
	}
	public void validateweeklydropdown(String expectedoption) {
		String actualOption = utils.getSelectedOption(weeklyfield);
		Assert.assertEquals(actualOption,expectedoption);
	}
	public void validateAttendancedropdown(String expectedoption) {
		String actualOption = utils.getSelectedOption(studentsdropdown);
		System.out.println("Expected Option:"+expectedoption);
		System.out.println("Actual Option:"+actualOption);
		Assert.assertEquals(actualOption,expectedoption);
	}
	public void validateSessiondropdown(String expectedoption) {
		String actualOption = utils.getSelectedOption(sessionDropdown);
		Assert.assertEquals(actualOption,expectedoption);
	}
	//verify the entered name is correctly displayed in the input field
	
	 public void validatecoordinator(String expectedvalue) {
		 String actualvalue = utils.getAttribute(coordinatorfield,"value");
		 Assert.assertEquals(actualvalue,expectedvalue);
	 }
	 public void validateBatchname(String expectedvalue) {
		 String actualvalue = utils.getAttribute(batchNamefield,"value");
		 Assert.assertEquals(actualvalue,expectedvalue);
	 } 
	 public void validatestartdate(String expectedvalue) {
		 String actualvalue = utils.getAttribute(startdate ,"value");
		 Assert.assertEquals(actualvalue,expectedvalue);
	 } 
	 public void validateenddate (String expectedvalue) {
		 String actualvalue = utils.getAttribute( enddate,"value");
		 Assert.assertEquals(actualvalue,expectedvalue);
	 } 
	 public void validateseat(String expectedvalue) {
		 String actualvalue = utils.getAttribute( seatcapacity,"value");
		 Assert.assertEquals(actualvalue,expectedvalue);
	 } 
	 public void validatelink(String expectedvalue) {
		 String actualvalue = utils.getAttribute( linkfield,"value");
		 Assert.assertEquals(actualvalue,expectedvalue);
	 } 
	 public void validatesearchname(String expectedvalue) {
		 String actualvalue = utils.getAttribute( namefield,"value");
		 Assert.assertEquals(actualvalue,expectedvalue);
	 } 
	 public void validatefromdate(String expectedvalue) {
		 String actualvalue = utils.getAttribute( fromdate,"value");
		 Assert.assertEquals(actualvalue,expectedvalue);
	 } 
	 public void validateTodate(String expectedvalue) {
		 String actualvalue = utils.getAttribute( Todate,"value");
		 Assert.assertEquals(actualvalue,expectedvalue);
	 } 
}
