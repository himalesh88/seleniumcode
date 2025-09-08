package xpaths;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpathGoogle 
{

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		
		WebElement search=driver.findElement(By.xpath("//textarea[@name='q']"));
		
		search.sendKeys("lenovo loq"+Keys.ENTER);
		
		Thread.sleep(2000);
		driver.close();
		

	}

}
