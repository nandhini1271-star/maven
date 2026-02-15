package org.execution;

import org.helpclass.BaseClass;
import org.locators.SnapdealHomePagePojo;
import org.openqa.selenium.WebElement;

public class Runner extends BaseClass {
	public static void main(String[] args) throws InterruptedException  {
		browserLaunch();
		maxWindow();
		launchUrl("https://www.snapdeal.com/");
		
		SnapdealHomePagePojo s=new SnapdealHomePagePojo();
//		WebElement passele = s.getSearchbox();	
		passtheValue(s.getSearchbox(),"vivo phone");
		
//		getTheValue(passele);
//		WebElement clickele = s.getClickbtn();
		btnclick(s.getClickbtn());
		Thread.sleep(2000);
		
		
		
		
	
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
