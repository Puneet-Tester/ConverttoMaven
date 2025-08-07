package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibrary.BaseLibrary;

public class Loginpage extends BaseLibrary{
	
	public Loginpage() {
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//button[text()='×']")
	private WebElement close;

	public void clickonclose() throws InterruptedException {
		Thread.sleep(2000);
		close.click();
	}
	
	public void getTitle()
	{
		String title = driver.getTitle();
		System.out.println(title);
	}
}


