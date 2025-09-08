package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLogin 
{

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.findElement(By.id("email")).sendKeys("himalesh");
		driver.findElement(By.id("pass")).sendKeys("Welcom31");
		driver.findElement(By.name("login")).click();
		
		driver.wait(3000);
		driver.close();
	}

}
