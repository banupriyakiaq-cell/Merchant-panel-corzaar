package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;

public class BatchesAttendencepage {

	private Elementutils utils;
	private WebDriver driver;
	
	private By BatchesAttendaence = By.xpath("//*[@title='Batches & Attendance']");
	private By pagetitle = By.xpath("//*[@class='text-slate-900']");
	private By createbutton = By.xpath("//*[text()='Create Cohort Batch']");
	private By coursedropdown = By.xpath("//*[@name='course']");
	private By coordinatorfield = By.xpath("//*[@placeholder='Enter Coordinator']");
	private By weeklyfield = By.xpath("//*[@placeholder='Select Days']");
	private By  batchNamefield =By.xpath("//*[@placeholder='Enter Batch Name']");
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
	
	public BatchesAttendencepage(WebDriver driver) {
		this.utils = new Elementutils(driver);
		this.driver = driver;
	}
	
}
