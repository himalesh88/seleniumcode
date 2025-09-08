package testNGPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class TC1_AmazonLogin 
{
	@Test
	public void valid_credentials() throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		WebElement e1=driver.findElement(By.xpath("//span[text()='Hello, sign in']"));		
		Actions a=new Actions(driver);
		a.moveToElement(e1).perform();
		Thread.sleep(1000);		
		WebElement e2=driver.findElement(By.xpath("//span[text()='Sign in']"));
		e2.click();		
		Thread.sleep(1500);
		
		WebElement e3=driver.findElement(By.xpath("//input[@name='email']"));
		e3.sendKeys("himalesh.play@gmail.com");
		
		driver.close();
		
	}
}
