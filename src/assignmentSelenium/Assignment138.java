//WAP to launch ChromeBrowser open https://www.google.com/ and maximize the window and then again minimize it.
package assignmentSelenium;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Assignment138 
{
	@Test
	public void google() throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		Thread.sleep(1000);		
		driver.manage().window().minimize();
		Thread.sleep(1000);
		driver.close();		
	}
}
