package baselibrary;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseLibrary {
	
	public static WebDriver driver = null;
	
	public void launchurl()
	{
	
		driver =new ChromeDriver();
		driver.get("https://testingbaba.com/old/");
		driver.manage().window().maximize();
	}

}
