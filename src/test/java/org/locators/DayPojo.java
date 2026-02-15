package org.locators;

import java.util.List;

import org.helpclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DayPojo extends BaseClass{
	public DayPojo() {
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath = "//div[@class='datepicker__month']")
	private List<WebElement> allmonth;
	
	@FindBy(xpath = "//tr[@class='datepicker__week']")
	private List<WebElement> allrows;

	public List<WebElement> getAllmonth() {
		return allmonth;
	}

	public List<WebElement> getAllrows() {
		return allrows;
	}
	@FindBy(xpath = "//div[text()='Apply']")
	private WebElement applybtn;

	public WebElement getApplybtn() {
		return applybtn;
	}
	
	

}
