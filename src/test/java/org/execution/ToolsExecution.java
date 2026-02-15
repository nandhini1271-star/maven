package org.execution;

import org.helpclass.BaseClass;
import org.locators.ToolSeleniumpage;
import org.locators.ToolsHomePage;
import org.openqa.selenium.WebElement;

public class ToolsExecution extends BaseClass{
	public static void main(String[] args) {
		 browserLaunch();
		 maxWindow();
		 launchUrl("https://toolsqa.com/");
		 ToolsHomePage tp=new ToolsHomePage();
		 btnclick(tp.getSeleniumbtn());
		 ToolSeleniumpage ts=new ToolSeleniumpage();
		 WebElement select = ts.getSelcourse();
		 scrolldown(select);
	     javascriptclick(ts.getTrainingbtn());
		 getTheText(ts.getTextele());
		 
		 
		 
	}

}
