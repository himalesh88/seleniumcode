package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AmazonProductSearch 
{
	@Test
	public static void amazonproductsearch() throws InterruptedException 
	{
		EdgeDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in");
		WebElement searchbar= driver.findElement(By.id("twotabsearchtextbox"));
		searchbar.sendKeys("iphone 16 pro max 256 gb");
		WebElement searchicon= driver.findElement(By.id("nav-search-submit-button"));
		searchicon.click();
		Thread.sleep(2000);
		
		Assert.assertEquals(driver.getTitle(), "Amazon.in : iphone 16 pro max 256 gb");
		Thread.sleep(2000);
		driver.quit();
	}
	
}
