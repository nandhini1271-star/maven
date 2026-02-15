package org.execution;

import org.helpclass.BaseClass;
import org.locators.InstaPojo;

public class InstagrameRunner extends BaseClass {
	public static void main(String[] args) {
		browserLaunch();
		maxWindow();
		launchUrl(" https://www.instagram.com/");
	    InstaPojo ip=new InstaPojo();
	    passtheValue(ip.getUsername(), "maven");
	    passtheValue(ip.getPassword(),"589634");
		
	}

}
