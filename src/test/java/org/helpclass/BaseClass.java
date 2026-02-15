package org.helpclass;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.RowId;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.execution.Runner;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;


public class BaseClass  {
	public static WebDriver driver;
	 public static Actions action;
	 public static Robot robot;
	 public static Alert alert;
	 
	 
	 
	public static void browserLaunch() {
		driver=new ChromeDriver();
		
		
		}
	public static void maxWindow() {
		driver.manage().window().maximize();

	}
	public static void launchUrl(String url) {
		driver.get(url);

	}
	public static void btnclick(WebElement name) {
		name.click();
	}
	public static void browserclose() {
		driver.close();

	}
	public static void EdgeBrowser() {
		driver=new EdgeDriver();

	}
	public static void allBrowserQuit() {
		driver.quit();

	}
	public static void pageTitle() {
	
		String title = driver.getTitle();
		System.out.println(title);
		

	}
	public static void currentPageUrl() {
		driver.getCurrentUrl();

	}
	public static void getTheText(WebElement refname) {
		String text = refname.getText();
		System.out.println(text);
		

	}
	public static void getTheValue(WebElement name) {
		name.getAttribute("value");

	}
	public static void passtheValue(WebElement refname,String insertValue) {
		refname.sendKeys(insertValue);
	}
	public static void windowHandel() {
          String prndId = driver.getWindowHandle();
          

	}
	public static void windowhandels(String prndId) {
		Set<String> allwinId = driver.getWindowHandles();
		for (String eachId : allwinId) {
			if(eachId!=prndId) {
				
				driver.switchTo().window(eachId);
				
			}
			
		}
	}
	
	public static void jspassTheValue(String value,WebElement referancename) {
		JavascriptExecutor js =(JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value','"+value+"')", referancename);

	}
	public static void scrolldown(WebElement ele) {
		JavascriptExecutor js =(JavascriptExecutor)driver;;
		js.executeScript("arguments[0].scrollIntoView()", ele);

	}
	public static void javascriptclick(WebElement refn) {
		JavascriptExecutor js =(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", refn);
}
	public static void DoubleClick(WebElement ele) {
		action=new Actions(driver);
		action.doubleClick(ele).perform();
	}
	  public static void tabclick() throws AWTException {
		robot=new Robot();
		robot.keyPress(KeyEvent.VK_TAB);
		robot.keyRelease(KeyEvent.VK_TAB);
	}
	public static  void copy() throws AWTException {
		robot=new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_C);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_C);
	}
	public static void paste() throws AWTException {
		robot=new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_V);
	}
	public static void launchAlert() {
		 alert = driver.switchTo().alert();
	}
	public static void frameele(WebElement framename) {
		driver.switchTo().frame(framename);

	}
	public static void JavaScript() {
		
		
	}
	public static void AddingData(String excelUrl,String sheetname,int CrteRow,String Entervalue) throws IOException {
		File f=new File(excelUrl);
		FileInputStream fin=new FileInputStream(f);
		Workbook book=new XSSFWorkbook(fin);
		Sheet sh1 = book.getSheet(sheetname);
		
		Row r1 = sh1.createRow(CrteRow);
		for (int i = 0; i <r1.getPhysicalNumberOfCells(); i++) {
	        Cell c1 = r1.createCell(i);
			c1.setCellValue(Entervalue);
		FileOutputStream fo=new FileOutputStream(f);
		book.write(fo);
			
			
		}
	
				
		
	}
	public static void switchTheFrame(WebElement webRefname) {
		driver.switchTo().frame(webRefname);

	}
	public static String getExcelData(String excelurl,String shtname,int rowno,int cellno) throws IOException {
		File f=new File(excelurl);
		FileInputStream fin=new FileInputStream(f);
		Workbook book=new XSSFWorkbook(fin);
		Sheet sh1 = book.getSheet(shtname);
		Row r1 = sh1.getRow(rowno);
		Cell c= r1.getCell(cellno);
		String s1;
		if (c.getCellType()==1) {
			s1 = c.getStringCellValue();
			System.out.println(s1);
			
		} else if (DateUtil.isCellDateFormatted(c)) {
			Date date = c.getDateCellValue();
			SimpleDateFormat sim=new SimpleDateFormat("dd-mm-yyyy");
			s1 = sim.format(date);
			System.out.println(s1);
					
		}
		
		else {
			double d = c.getNumericCellValue();
			long l=(long)d;
			s1 = String.valueOf(l);
			System.out.println(s1);

		}
		return s1;
	}

	 public static void selectTheEle(WebElement refname,int no) {
			Select s=new Select(refname);
			s.selectByIndex(no);

		}
	 
	 public static void Scrollthebar(WebElement webrefname) {
		 JavascriptExecutor js=(JavascriptExecutor)driver;
		 js.executeScript("arguments[0].ScrollIntoView()", webrefname);
		

	}
		
		
		  
		  
		
		
		
		
		
		
		
		
		
		
	}
	 
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

