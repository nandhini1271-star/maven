package org.locators;

import org.helpclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ToolsHomePage extends BaseClass{
	public ToolsHomePage() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "(//a[text()='Selenium Training'])[1]")
	private WebElement seleniumbtn;
	
	
	public WebElement getSeleniumbtn() {
		return seleniumbtn;
	}
	
	
	

}
