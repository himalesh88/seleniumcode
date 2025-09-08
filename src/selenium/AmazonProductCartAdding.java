package selenium;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class AmazonProductCartAdding 
{
	@Test
	//public static void main(String[] args) throws InterruptedException 
	public void productsearch() throws InterruptedException
	{
		EdgeDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in");
		WebElement searchbar= driver.findElement(By.id("twotabsearchtextbox"));
		searchbar.sendKeys("iphone 16 pro max 256 gb");
		WebElement searchicon= driver.findElement(By.id("nav-search-submit-button"));
		searchicon.click();
		List<WebElement> productlist= driver.findElements(By.xpath("//a[@class='a-link-normal s-line-clamp-2 s-link-style a-text-normal']"));
		Thread.sleep(500);
		productlist.get(1).click();
		Thread.sleep(500);
		
		Set<String> windowlist=driver.getWindowHandles();
		System.out.println(windowlist);
		Iterator<String> it=windowlist.iterator();
		String childwindow=it.next();
		driver.switchTo().window(childwindow);
		Thread.sleep(500);
		
		WebElement cart=driver.findElement(By.xpath("//input[@name='submit.add-to-cart']"));
		cart.click();
		
		WebElement proceedbutton=driver.findElement(By.xpath("//input[name='proceedToRetailCheckout']"));
		
		Thread.sleep(2000);
		driver.quit();

	}

}
