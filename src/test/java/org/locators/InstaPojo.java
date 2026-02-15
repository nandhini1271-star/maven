package org.locators;

import org.helpclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InstaPojo extends BaseClass {
	public InstaPojo() {
		PageFactory.initElements(driver , this);
	}
	@FindBy(name="username")
	private WebElement username;
	
	@FindBy(name = "password")
    private WebElement password;

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}
	
	
}
