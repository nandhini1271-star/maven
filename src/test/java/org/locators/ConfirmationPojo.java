package org.locators;

import java.util.List;

import org.helpclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ConfirmationPojo extends BaseClass {
	public ConfirmationPojo() {
		PageFactory.initElements(driver, this);
	}
	@CacheLookup
	@FindBy(id="upper6finstance")
	private WebElement frame1;
	

	@FindBy(xpath = "//div[@class='w-full']")
	private List<WebElement> confirmationbtn;
	
	
	@FindBy(xpath = "//div[@class='p-4 flex flex-col gap-4']")
	private List<WebElement> boxs;
	
	

	public List<WebElement> getBoxs() {
		return boxs;
	}

	public WebElement getFrame1() {
		return frame1;
	}

	public List<WebElement> getConfirmationbtn() {
		return confirmationbtn;
	}
	
	
	

}
