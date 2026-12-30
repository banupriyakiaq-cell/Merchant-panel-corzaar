package Pages;

import java.security.PrivateKey;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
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
	private By downloadbutton	= By.xpath("//input[@id='course-thumbnail']");
	private By Addmodule =By.xpath("//*[text()='Add Module']");
	private By moduleonetitle=By.xpath("//*[@name='modules.0.title']");
	private By moduleduration = By.xpath("//*[@name='modules.0.duration']");
	private By moduledescriptionField = By.xpath("//*[@name='modules.0.description']");
	private By moduletopic =By.xpath("//*[@name='modules.0.topics.0.name']");
	private By moduletwotitle = By.xpath("//*[@name='modules.1.title']");
	private By moduledurationtwo = By.xpath("//*[@name='modules.1.duration']");
	private By moduledescriptiontwo = By.xpath("//*[@name='modules.1.description']");
	private By moduletopictwo = By.xpath("//*[@name='modules.0.topics.0.name']");
	private By publiccoursebutton = By.xpath("//*[@data-testid='create-course-popup-publish-course-button']");
	private By cancelbutton	=By.xpath("//*[text()='Cancel']");
	private By cancelicon= By.xpath("(//*[@class='inline-flex size-[18px] shrink-0 items-center justify-center leading-none [&>svg]:size-full'])[26]");
	private By editicon= By.xpath("(//*[@class='inline-flex size-[18px] shrink-0 items-center justify-center leading-none [&>svg]:size-full'])[6]");
	private By TopicsDeleteicon = By.xpath("( //*[contains(@class,'inline-flex items-center justify-center gap-2 rounded-sm text-xs font-semibold transition-colors disabled:cursor-not-allowed disabled:opacity-55 cursor-pointer bg-destructive')])[3]");
	private By validationmessages =By.xpath("//*[contains(@class,'text-red-600')]");
	private By couredeleteicon =By.xpath(" (//*[@title='Delete Course'])[1]");
	private By confirmDeletepopup = By.xpath("//*[text()='Delete']");
	private By confirmCancelbuttton = By.xpath("//*[text()='Cancel']");
	private By confirmcancelicon = By.xpath("//*[@fill='currentColor']");
	private By deletetostermessage = By.xpath("//*[@class='Toastify__toast Toastify__toast-theme--light Toastify__toast--success Toastify__toast--close-on-click']");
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
	public void Enterdescriptionone(String Module1Duration) {
		utils.sendKeys(moduledescriptionField, Module1Duration);
	}
	public void  Entermoduletopic(String ModuleTopics) {
		utils.sendKeys(moduletopic , ModuleTopics);
	}
  	public void clicktopicdeleteicon() {
		utils.click(TopicsDeleteicon);
	}
	public void entertitletwo(String Module2Title) {
		utils.sendKeys(moduletwotitle, Module2Title);
	}
	public void enterdurationtwo(String Module2Duration) {
		utils.sendKeys(moduledurationtwo, Module2Duration);
	}
	public void entertopictwo(String Module2topic) {
		utils.sendKeys(moduletopictwo, Module2topic);
	}
	public void enetrdescriptiontwo(String Module2Description) {
		utils.sendKeys( moduledescriptiontwo, Module2Description);
	}
	public void clickpubliccoursenutton() {
		utils.click(publiccoursebutton);
	}
	public void clickcancelbutton() {
		utils.click(cancelbutton);
	}
	public void clickcancelicon() {
		utils.click(cancelicon);
	}
	public void clikediticon() {
		utils.click(editicon);
	}
	public void enteramount(String amount) {
		utils.sendKeys(AmountField,amount);
		}
	public void clickCoursedeleteicon() {
		utils.click(couredeleteicon);
	}
	public void clickpopupdeletebutton() {
		utils.click(confirmDeletepopup);
	}
	public void clickpopupcancelbutton() {
		utils.click(confirmCancelbuttton);
	}
	public void clickpopupcancelicon() {
		utils.click(confirmcancelicon);
	}
	public boolean isdeletetosatermessagedisplated() {
		return utils.isDisplayed(deletetostermessage);
	}
	public void uploadimage(String imagepath) {
		utils.uploadFileWithWait(downloadbutton,imagepath);
		
	}
	//selected dropdown option matches the expected option
		//verify the entered name is correctly displayed in the input field
}
