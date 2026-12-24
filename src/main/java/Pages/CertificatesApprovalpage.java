package Pages;

import javax.print.DocFlavor.BYTE_ARRAY;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;

public class CertificatesApprovalpage {

	private Elementutils utils;
	private WebDriver driver;
	 private By certificatesapprovallink = By.xpath("//*[@class='relative flex items-center gap-3 whitespace-nowrap rounded-xl px-4 py-2.5 transition-colors  bg-emerald-800 text-white!']");
	 private By pendingapprovallink = By.xpath("//*[text()='Pending Approval']");
	 private By CreateCertificatelink = By.xpath("//*[text()='Create Certificate']");
	 private By newtemplatebutton = By.xpath("//*[text()='New Template']");
	 private By Templatenamefield = By.xpath("//*[@name='templateName']");
	 private By signatoryfield = By.xpath("//*[@name='signatory']");
	 private By allcoursebutton = By.xpath("//*[@name='assignedCourse']");
	 private By cancelButton = By.xpath("//*[text()='Cancel']");
	 private By saveTemplatebutton = By.xpath("//*[text()='Save Template']");
	 private By cancelicon = By.xpath("//*[@fill='currentColor']");
	 private By accentcolorbar = By.xpath("//*[@name='accentColor']");
	 private By learnernamefield = By.xpath("//*[@id='learnerName']");
	 private By learnerid = By.xpath("//*[@id='learnerId']");
	 private By coursenamedropdown = By.xpath("//*[@id='courseName']");
	 private By DateField = By.xpath("//*[@id='completedAt']");
	 private By clearfield = By.xpath("//*[text()='Clear']");
	 private By submitbutton = By.xpath("//*[text()='Submit for Approval']");
	 
	 

}
