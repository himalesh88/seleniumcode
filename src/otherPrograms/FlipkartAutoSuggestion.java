package otherPrograms;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class FlipkartAutoSuggestion 
{
	@Test
	public void flipkartsuggestion() throws InterruptedException
	{
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--start-maximized");
		ChromeDriver driver=new ChromeDriver(options);
		driver.get("https://www.flipkart.com");
		WebElement e1=driver.findElement(By.name("q"));
		e1.sendKeys("iphone 15 256 gb black");
		List<WebElement> productlist=driver.findElements(By.xpath("//ul[@class='_3D0G9a']"));
		Thread.sleep(1000);
		productlist.get(2).click();
	}
}
