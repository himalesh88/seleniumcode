package cssSelectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AmazonSearch_CSSSelectors 
{
	WebDriver driver;
	@Test
	public void amazonsearchcssselector() throws InterruptedException
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		//by ID
		WebElement searchbox1=driver.findElement(By.cssSelector("#twotabsearchtextbox"));
		searchbox1.sendKeys("shoe");
		Thread.sleep(2000);
		searchbox1.clear();
		Thread.sleep(2000);
		
		//by classname
		/*WebElement searchbox2=driver.findElement(By.cssSelector(".nav-search-field"));
		searchbox2.sendKeys("iphone");
		Thread.sleep(2000);
		searchbox2.clear();*/
		
		//by tagname and classname
		WebElement searchbox3=driver.findElement(By.cssSelector("div.nav-search-field"));
		searchbox3.sendKeys("nokia");
		Thread.sleep(2000);
		searchbox3.clear();
		
		//by tagname and Attribute[AN and AV]
		WebElement searchbox4=driver.findElement(By.cssSelector("input[name='field-keywords']"));
		searchbox4.sendKeys("nokia");
		Thread.sleep(2000);
		searchbox4.clear();
		
		//tagname and Attribute[AN and AV] and Caret Symbol(^)
		WebElement searchbox5=driver.findElement(By.cssSelector("input[name^='field']"));
		searchbox5.sendKeys("nokia");
		Thread.sleep(2000);
		searchbox5.clear();
		
		//tagname, classname and Attribute
		WebElement searchbox6=driver.findElement(By.cssSelector("input[name^='field']"));
		searchbox6.sendKeys("nokia");
		Thread.sleep(2000);
		searchbox6.clear();
				
		
		driver.quit();
		
	}
}
