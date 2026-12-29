package Pages;

import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;

public class Funnalinsightpage {

	private Elementutils utils;
	private WebDriver driver;
	
	public Funnalinsightpage(WebDriver driver) {
		this.utils = new Elementutils(driver);
		this.driver = driver;
	}

}
