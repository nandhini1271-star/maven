package org.execution;

import java.io.IOException;
import java.util.List;

import org.helpclass.BaseClass;
import org.locators.RegisterPojo1;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Registerfrom extends BaseClass {
	public static void main(String[] args) throws IOException {
		browserLaunch();
		maxWindow();
		launchUrl("https://demo.automationtesting.in/Register.html");
		RegisterPojo1 rp=new RegisterPojo1();
		List<WebElement> fullname = rp.getFullname();
		WebElement firstname = fullname.get(0);
		String excelData1 = getExcelData("C:\\Users\\kanagaraj1271\\eclipse-workspace\\MavenRevision\\Excel\\"
				+ "Login.xlsx","data", 1, 0);
		jspassTheValue(excelData1, firstname);
		WebElement Lastname = fullname.get(1);
		String excelData2 = getExcelData("C:\\Users\\kanagaraj1271\\eclipse-workspace\\MavenRevision\\Excel\\"
				+ "Login.xlsx", "data", 1, 1);
		jspassTheValue(excelData2, Lastname);
		WebElement add = rp.getAddress();
		String add1 = getExcelData("C:\\Users\\kanagaraj1271\\eclipse-workspace\\MavenRevision\\"
				+ "Excel\\Login.xlsx", "data", 1, 2);
		jspassTheValue(add1, add);
		WebElement email = rp.getEmailele();
		String emailele = getExcelData("C:\\Users\\kanagaraj1271\\eclipse-workspace\\MavenRevision\\"
				+ "Excel\\Login.xlsx", "data", 1, 3);
		jspassTheValue(emailele, email);
		WebElement phono = rp.getPhono();
		String phoele = getExcelData("C:\\Users\\kanagaraj1271\\eclipse-workspace\\MavenRevision\\Excel\\"
				+ "Login.xlsx", "data", 1, 4);
		jspassTheValue(phoele, phono);
		
		btnclick(rp.getGenderbtn().get(0));
		btnclick(rp.getHobbiesbtn().get(2));
		
		WebElement langele = rp.getLang();
		javascriptclick(langele);
		List<WebElement> allLanguage = rp.getAllLang();
		WebElement lang1 = allLanguage.get(4);
		btnclick(lang1);
				
		WebElement skills = rp.getSeltskills();
		Select s=new Select(skills);
		s.selectByContainsVisibleText("Hindi");
		WebElement year = rp.getYear();
		selectTheEle(year, 9);
		WebElement month = rp.getMonth();
		selectTheEle(month, 8);
		WebElement day = rp.getDay();
		selectTheEle(day, 29);
		
		passtheValue(rp.getPassandconfmpass().get(0),getExcelData("C:\\Users\\kanagaraj1271\\eclipse-workspace\\"
				+ "MavenRevision\\Excel\\Login.xlsx", "data", 1, 5));
		passtheValue(rp.getPassandconfmpass().get(1),getExcelData("C:\\Users\\kanagaraj1271\\eclipse-workspace\\"
				+ "MavenRevision\\Excel\\Login.xlsx", "data", 1, 6));
	}

}
