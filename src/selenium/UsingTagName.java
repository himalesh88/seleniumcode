package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingTagName 
{

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		Thread.sleep(2000);
		WebElement e=driver.findElement(By.tagName("textarea"));
		e.sendKeys("lenovo loq");
		Thread.sleep(3000);
		driver.close();
	}

}
