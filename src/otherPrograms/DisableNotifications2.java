package otherPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class DisableNotifications2 
{
	@Test
	public void facebooklogin2() throws InterruptedException
	{
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--start-maximized","--incognito"); //"--disable-notifications",
		ChromeDriver driver=new ChromeDriver(options);
		driver.get("https://www.facebook.com");
		driver.findElement(By.id("email")).sendKeys("9154799127");
		driver.findElement(By.id("pass")).sendKeys("Welcom31");
		driver.findElement(By.name("login")).click();
		
		Thread.sleep(3000);
		//driver.close();
	}
}
