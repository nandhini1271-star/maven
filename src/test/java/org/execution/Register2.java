package org.execution;

import java.io.IOException;

import org.helpclass.BaseClass;
import org.locators.RegMyAccount;
import org.locators.RegUserDetails;
import org.locators.RegisterHomePage;
import org.openqa.selenium.WebElement;

public class Register2  extends BaseClass{
	public static void main(String[] args) throws IOException {
		browserLaunch();
		maxWindow();
		launchUrl("https://demo.automationtesting.in/Register.html");
		RegisterHomePage rp=new RegisterHomePage();
		btnclick(rp.getPracticebtn());
		RegMyAccount ra=new RegMyAccount();
		btnclick(ra.getAccount());
		RegUserDetails ru=new RegUserDetails();
		WebElement usrname = ru.getUsername();
		String usrdata = getExcelData("C:\\Users\\kanagaraj1271\\"
				+ "eclipse-workspace\\MavenRevision\\Excel\\"
				+ "Login.xlsx", "data", 1, 3);
		jspassTheValue(usrdata, usrname);
		jspassTheValue(getExcelData("C:\\Users\\kanagaraj1271\\eclipse-workspace\\"
				+ "MavenRevision\\Excel\\Login.xlsx", "data", 1, 5), ru.getPassword());
		btnclick(ru.getLoginbtn());
		}
	}
