package org.locators;

import org.helpclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SnapdealHomePagePojo extends BaseClass {
	public SnapdealHomePagePojo() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(name = "keyword")
	private WebElement searchbox;
	
	@FindBy(xpath = "//span[@class='searchTextSpan']")
	private WebElement clickbtn;

	public WebElement getSearchbox() {
		return searchbox;
	}

	public WebElement getClickbtn() {
		return clickbtn;
	}
	
}
