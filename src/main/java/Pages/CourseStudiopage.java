package Pages;

import java.security.PrivateKey;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Utilities.Elementutils;


public class CourseStudiopage {
	
	private Elementutils utils;
	private WebDriver driver;
	private By coursestudio = By.xpath("(//*[text()='Course Studio'])[1]");
	private By newcoursebutton = By.xpath("//*[text()='New Course Program']");
	private By coursetitlefield = By.xpath("//*[@name='title']");
	private By Categorydropdown = By.xpath("//*[@name='category']");
	private By AmountField = By.xpath("//*[@name='tuitionFee']");
	private By DurationField = By.xpath("//*[@name='duration']");
	private By addTopics = By.xpath("//*[text()='Add Topics']");
	private By deletemodule = By.xpath("//*[@aria-label='Remove topic 2']");
	private By DeliveryFormatDropdown = By.xpath("//*[@name='deliveryFormat']");
	private By courseoverviewfield = By.xpath("//*[@name='overview']");
	private By downloadbutton	= By.xpath("//label[@for='course-thumbnail']");
	private By Addmodule =By.xpath("//*[text()='Add Module']");
	private By moduleonetitle=By.xpath("//*[@name='modules.0.title']");
	private By moduleduration = By.xpath("//*[@name='modules.0.duration']");
	private By moduledescriptionField = By.xpath("//*[@name='modules.0.description']");
	private By moduletopic =By.xpath("//*[@name='modules.0.topics.0.name']");
	private By moduletwotitle = By.xpath("//*[@name='modules.1.title']");
	private By moduledurationtwo = By.xpath("//*[@name='modules.1.duration']");
	private By moduledescriptiontwo = By.xpath("//*[@name='modules.1.description']");
	private By moduletopictwo = By.xpath("//*[@name='modules.0.topics.0.name']");
	private By cancelbutton	=By.xpath("//*[text()='Cancel']");
	private By cancelicon= By.xpath("(//*[@class='inline-flex size-[18px] shrink-0 items-center justify-center leading-none [&>svg]:size-full'])[26]");
	private By editicon= By.xpath("(//*[@class='inline-flex size-[18px] shrink-0 items-center justify-center leading-none [&>svg]:size-full'])[6]");
	private By Deleteicon = By.xpath("(//*[@class='inline-flex size-[18px] shrink-0 items-center justify-center leading-none [&>svg]:size-full'])[9]");
	private By validationmessages =By.xpath("//*[contains(@class,'text-red-600')]");
	public CourseStudiopage(WebDriver driver) {
		this.utils = new Elementutils(driver);
		this.driver = driver;
	}
	
	public void clickcoursestudio() {
		utils.click(coursestudio);
	}
	public void  clicknewcourse() {
		utils.click(newcoursebutton);
	}
	
	public List<WebElement> getvalidationMessage(){
		return driver.findElements(validationmessages);
	}
	
	public void entercoursetitle(String CourseTitle) {
		utils.sendKeys(coursetitlefield,  CourseTitle);
	}
	public void selectdisplinedropdown() {
		utils.selectByValue(Categorydropdown,"Technology");
	}
	public void entertutionfee(String Amount) {
		utils.sendKeys(AmountField, Amount);
	}
	public void enterduration(String Duration) {
		utils.sendKeys(DurationField, Duration);
	}
	public void selectDeliveryFormat() {
		utils.selectByValue(DeliveryFormatDropdown, null);
	}
	public void entercourseviewfield(String NotesField) {
		utils.sendKeys(courseoverviewfield, NotesField);
	}
	public void clickimagedownloadbutton() {
		utils.click(downloadbutton);
	}
	public void clickaddmodulebutton() {
		utils.click(Addmodule);
	}
	public void Entermoduletitle(String Module1Title) {
		utils.sendKeys(moduleonetitle,Module1Title  );
	}
	public void EnterDurationone(String Module1Duration) {
		utils.sendKeys(moduleduration, Module1Duration);
	}
	public void Enterdescriptionone(String Description) {
		utils.sendKeys(moduledescriptionField, Description);
	}
	public void  Entermoduletopic(String ModuleTopics) {
		utils.sendKeys(moduletopic , ModuleTopics);
	}
	public void clickdeleteicon() {
		utils.click(Deleteicon);
	}
	
}
