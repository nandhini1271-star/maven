package org.locators;

import org.helpclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RoomAvailability extends BaseClass {
	public RoomAvailability() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "(//span[text()=' Check availability '])[1]")
    private WebElement checkavailability;
	
	public WebElement getCheckavailability() {
		return checkavailability;
	}
	@FindBy(xpath = "(//span[text()=' Available dates '])[1]")
	private WebElement AvailabilityDate;
	
	public WebElement getAvailabilityDate() {
		return AvailabilityDate;
	}
	@FindBy(id="upper6finstance")
	private WebElement frameEle;

	public WebElement getFrameEle() {
		return frameEle;
	}
	
	
	
}
