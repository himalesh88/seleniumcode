package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassName 
{

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		Thread.sleep(1000);
		WebElement e1=driver.findElement(By.className("Pke_EE"));
		e1.sendKeys("ironman wobble head");
		Thread.sleep(1000);
		e1.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		driver.close();
	}

}
