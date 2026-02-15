                                                       package org.locators;

import org.helpclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Confiramation2 extends BaseClass{
	public Confiramation2() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(name = "name")
	private WebElement name;
	
	@FindBy(id="bookerEmail")
	private WebElement email;
	
	@FindBy(id="bookerPhone")
	private WebElement phono;
     
	@FindBy(xpath = "(//div[@class='relative mt-0.5'])[4]")
	private WebElement clickbox;
	
	@FindBy(xpath = "(//span[text()='Confirm with payment'])[1]")
	private WebElement bookele;
	
	@FindBy(xpath = "(//div[@class='iti__country-container'])[2]")
	private WebElement btn2;
	
	@FindBy(id = "iti-2__country-listbox")
	private WebElement phonoState;
	
	
	
	public WebElement getBtn2() {
		return btn2;
	}

	public WebElement getPhonoState() {
		return phonoState;
	}

	public WebElement getBookele() {
		return bookele;
	}
	
	public WebElement getName() {
		return name;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getPhono() {
		return phono;
	}

	public WebElement getClickbox() {
		return clickbox;
	}


}
