package org.locators;

import org.helpclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterHomePage extends BaseClass {
	public RegisterHomePage() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//a[text()='Practice Site']")
	private WebElement practicebtn;
	public WebElement getPracticebtn() {
		return practicebtn;
	}
	
	

}
