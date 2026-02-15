package org.locators;

import java.util.List;

import org.helpclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BookPageHome extends BaseClass {
	public BookPageHome() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(id = "wis2-checkin")
	private WebElement firstDates;
	
	@FindBy(id = "wis2-checkout")
	private WebElement scuntDatas;

	public WebElement getFirstDates() {
		return firstDates;
	}

	public WebElement getScuntDatas() {
		return scuntDatas;
	}
	@FindBy(xpath = "//a[text()='Check availability']")
	private WebElement checkbtn;

	public WebElement getCheckbtn() {
		return checkbtn;
	}
	

	
	
	
	
}
