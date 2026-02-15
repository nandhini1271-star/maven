package org.locators;

import org.helpclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RoomPojo extends BaseClass{
	public RoomPojo() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "(//a[text()='Book Now'])[1]")
	private WebElement bookNowbtn;
	
	public WebElement getBookNowbtn() {
		return bookNowbtn;
	}

}
