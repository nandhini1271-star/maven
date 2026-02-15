package org.locators;

import java.util.List;

import org.helpclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPojo1 extends BaseClass {
	public RegisterPojo1() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//input[@type='text']")
	private List<WebElement> fullname;
	
	@FindBy(xpath = "//div[@class='col-md-8 col-xs-8 col-sm-8']")
	private WebElement address;
	
	@FindBy(xpath = "//input[@type='email']")
	private WebElement emailele;
	
	@FindBy(xpath = "//input[@type='tel']")
	private WebElement phono;
	
	@FindBy(xpath = "//input[@type='password']")
	private List<WebElement> passandconfmpass;
	
	@FindBy(id = "msdd")
	private WebElement lang;
	
	@FindBy(xpath = "//li[@class='ng-scope']")
	private List<WebElement> allLang;
	
	

	public List<WebElement> getAllLang() {
		return allLang;
	}

	public WebElement getLang() {
		return lang;
	}

	public List<WebElement> getFullname() {
		return fullname;
	}

	public WebElement getAddress() {
		return address;
	}

	public WebElement getEmailele() {
		return emailele;
	}

	public WebElement getPhono() {
		return phono;
	}

	public List<WebElement> getPassandconfmpass() {
		return passandconfmpass;
	}
	
	@FindBy(xpath = "//input[@type='radio']")
	private List<WebElement> genderbtn;
	
	@FindBy(xpath = "//input[@type='checkbox']")
	private List<WebElement> hobbiesbtn;

	public List<WebElement> getGenderbtn() {
		return genderbtn;
	}

	public List<WebElement> getHobbiesbtn() {
		return hobbiesbtn;
	}
	
	@FindBy(id = "Skills")
	private WebElement seltskills;
	
	@FindBy(id="countries")
	private WebElement seltcountry;

	public WebElement getSeltskills() {
		return seltskills;
	}

	public WebElement getSeltcountry() {
		return seltcountry;
	}
    @FindBy(id = "yearbox")
    private WebElement year;
    
    @FindBy(xpath = "//select[@placeholder=\"Month\"]")
    private WebElement month;
    
    @FindBy(id = "daybox")
    private WebElement day;

	public WebElement getYear() {
		return year;
	}

	public WebElement getMonth() {
		return month;
	}

	public WebElement getDay() {
		return day;
	}
    
    
	
     
	
	
	

	
	


}
