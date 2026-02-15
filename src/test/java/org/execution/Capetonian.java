
package org.execution;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.helpclass.BaseClass;
import org.locators.BookPageHome;
import org.locators.Confiramation2;
import org.locators.ConfirmationPojo;
import org.locators.DataPojo;
import org.locators.DayPojo;
import org.locators.LastPojo;
import org.locators.RoomAvailability;
import org.locators.RoomPojo;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Capetonian extends BaseClass{
	private static final String FinalEle = null;

	public static void main(String[] args) throws InterruptedException, AWTException {
		browserLaunch();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		maxWindow();
		launchUrl("https://capetonian.co.za/");
		RoomPojo r=new RoomPojo();
		WebElement bookele = r.getBookNowbtn();
		btnclick(bookele);
		
		BookPageHome bp=new BookPageHome();
	    WebElement firstdata = bp.getFirstDates();
	    btnclick(firstdata);
	    
	    DataPojo dp=new DataPojo();
	    WebElement arobtn = dp.getArobtn();
	    btnclick(arobtn);
	    List<WebElement> allmonth = dp.getTablemonth();
	    WebElement  m1= allmonth.get(1);
	    List<WebElement> allrow= m1.findElements(By.tagName("tr"));
	    WebElement row3 = allrow.get(2);
	    List<WebElement> alldate = row3.findElements(By.tagName("td"));
	    WebElement data2 = alldate.get(1);
	    btnclick(data2);
	    btnclick(arobtn);
	    List<WebElement> allmonth1 = dp.getTablemonth();
	    WebElement  m2= allmonth1.get(2);
	    List<WebElement> allrow1= m2.findElements(By.tagName("tr"));
	    WebElement row4 = allrow1.get(2);
	    List<WebElement> alldate1 = row4.findElements(By.tagName("td"));
	    WebElement data3 = alldate1.get(4);
	    btnclick(data3);
	    WebElement btn1 = dp.getSeltbtn();
	    javascriptclick(btn1);
	    btnclick(bp.getCheckbtn());
	    
	    RoomAvailability ra=new RoomAvailability();
	    switchTheFrame(ra.getFrameEle());
	    btnclick(ra.getCheckavailability());
	    btnclick(ra.getAvailabilityDate());
	    
	    DayPojo d=new DayPojo();
	    List<WebElement> allmonths = d.getAllmonth();
	    WebElement month = allmonths.get(1);
	    List<WebElement> allrows = month.findElements(By.tagName("tr"));
	    WebElement rows2 = allrows.get(3);
	    List<WebElement> alldatas = rows2.findElements(By.tagName("td"));
	    WebElement data5 = alldatas.get(6);
	    btnclick(data5);
	    WebElement rows3 = allrows.get(4);
	    List<WebElement> datas1 = rows3.findElements(By.tagName("td"));
	    btnclick(datas1.get(0));
	    btnclick(d.getApplybtn());
	    
	    LastPojo lp=new LastPojo();
	    
	    List<WebElement> alloffer = lp.getArobtn();
	    WebElement offer1 = alloffer.get(0);
	    btnclick(offer1);
	    
	    List<WebElement> allbooks = lp.getBookbtn();
	    WebElement book1 = allbooks.get(0);
	    javascriptclick(book1);
	    
	    Thread.sleep(3000);
	    ConfirmationPojo cp=new ConfirmationPojo();
	    
//	    
//	    List<WebElement> allbox = cp.getBoxs();
//	    switchTheFrame(cp.getFrame1());
//	    WebElement box = allbox.get(1);
//	    List<WebElement> cofmbtn = cp.getConfirmationbtn();
//	    WebElement btns = cofmbtn.get(1);
	    
	    WebElement btns = driver.findElement(By.xpath("(//span[text()='Continue to confirmation'])[1]"));
	    Thread.sleep(5000);
	    
	    JavascriptExecutor j=(JavascriptExecutor)driver;
	    j.executeScript("arguments[0].click()", btns);
	    
	 
	    

	    driver.findElement(By.xpath("//button[text()='Reject']")).click();
	    
	    driver.navigate().refresh();
	    
        driver.findElement(By.id("bookerEmail")).sendKeys("smart");
	    
	  //  j.executeScript("arguments[0].setAttribute('value','smart')", btn);
	    Confiramation2 cp2=new Confiramation2();
	    passtheValue(cp2.getName(), "kani k");
	    passtheValue(cp2.getEmail(),"kani1271@gmail.com");
	    
	    WebElement aro = driver.findElement(By.xpath("(//div[text()='+27'])[2]"));
	    j.executeScript("arguments[0].click()", aro);
	    WebElement state = driver.findElement(By.id("iti-2__dropdown-content"));
	    Select s3=new Select(state);
	    s3.selectByVisibleText("India");
//	    driver.findElement(By.id("bookerPhone")).sendKeys("9875640132");
	    
	    
	    
//	    javascriptclick(cp2.getBtn2());
//	    WebElement phonoState = cp2.getPhonoState();
//	    
//	    Select s1=new Select(phonoState);
//	    s1.selectByContainsVisibleText("India");
//	    passtheValue(cp2.getPhono(),"9875640123");
//	    btnclick(cp2.getClickbox());
//	    javascriptclick(cp2.getBookele());
//
//	  

	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    

	    
	    
	    
	    
	    
	    

	   
	   
	   
	}

}
