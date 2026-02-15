package org.locators;

import java.util.List;

import org.helpclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LastPojo extends BaseClass {
	public LastPojo() {
		PageFactory.initElements(driver,this);
	}
	@FindBy(id ="upper6finstance")
	private WebElement frame2;
	
	public WebElement getFrame2() {
		return frame2;
	}
	
	@FindBy(xpath = "//span[text()=' Select Offer ']")
	private List<WebElement> Arobtn;
	
	@FindBy(xpath = "//span[@class='w-s-normal text-xs-center']")
	private List<WebElement> Bookbtn;

	public List<WebElement> getArobtn() {
		return Arobtn;
	}

	public List<WebElement> getBookbtn() {
		return Bookbtn;
	}
	
	

}
