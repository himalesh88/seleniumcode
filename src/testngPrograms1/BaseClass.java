package testngPrograms1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseClass 
{
	WebDriver driver;
	public void launchBrowser(String name)
	{
		if(name.equalsIgnoreCase("Chrome"))
		{
			driver=new ChromeDriver();
		}
		
		if(name.equalsIgnoreCase("Firefox"))
		{
			driver=new FirefoxDriver();
		}
		
		if(name.equalsIgnoreCase("Edge"))
		{
			driver=new EdgeDriver();
		}
		
		driver.get("https://www.google.in");
	}
}
