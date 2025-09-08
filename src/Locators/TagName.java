package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagName 
{

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		Thread.sleep(1000);
		driver.findElement(By.tagName("textarea")).sendKeys("2025 tata altroz review");
		Thread.sleep(1000);
		driver.close();
	}

}
