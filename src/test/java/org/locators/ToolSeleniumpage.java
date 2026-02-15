package org.locators;

import org.helpclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ToolSeleniumpage extends BaseClass{
	public ToolSeleniumpage() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//div[text()='Selenium Course FAQs']")
	private WebElement selcourse;
	
	@FindBy(xpath = "(//div[@class='faqs__expand'])[5]")
	private WebElement trainingbtn;
	
	@FindBy(xpath = "(//div[@class='faqs__answer'])[5]")
	private WebElement textele;
	
	

	public WebElement getTextele() {
		return textele;
	}

	public WebElement getSelcourse() {
		return selcourse;
	}

	public WebElement getTrainingbtn() {
		return trainingbtn;
	}
	
	

}
