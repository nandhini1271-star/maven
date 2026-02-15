package org.locators;

import org.helpclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegMyAccount extends BaseClass{
	public RegMyAccount() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//a[text()='My Account']")
	private WebElement account;
	
	public WebElement getAccount() {
		return account;
	}
	
	

}
