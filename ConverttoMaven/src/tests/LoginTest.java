package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.BaseLibrary;

import pages.Loginpage;

public class LoginTest extends BaseLibrary  {
Loginpage ob;
	
	@BeforeTest
	public void launchUrl() {
		launchurl();
		
		ob= new Loginpage();
	}
	
	
	@Test
	public void clickonclose() throws InterruptedException {
		
		ob.clickonclose();
		
	}
	
	@Test
	public void gettitle() {
		
		
		ob.getTitle();
	}

}


