package org.locators;

import java.util.List;

import org.helpclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DataPojo extends BaseClass{
	public DataPojo() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//div[@class='mixpicker__month']")
	private List<WebElement> month;

	public List<WebElement> getMonth() {
		return month;
	}
	
	@FindBy(xpath = "//table[@class='mixpicker__table_month']")
	private List<WebElement> tablemonth;
	
	public List<WebElement> getTablemonth() {
		return tablemonth;
	}
	@FindBy(xpath = "//td[@class='mixpicker__day']")
	private List<WebElement> tablerow;

	public List<WebElement> getTablerow() {
		return tablerow;
	}
	@FindBy(xpath = "//a[@class='mixpicker__btn mixpicker__next']")
	private WebElement arobtn;

	public WebElement getArobtn() {
		return arobtn;
	}
	@FindBy(xpath = "//a[text()='Select']")
	private WebElement seltbtn;

	public WebElement getSeltbtn() {
		return seltbtn;
	}

	
	
	
}
