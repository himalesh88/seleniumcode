package otherPrograms;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestion 
{

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		WebElement e=driver.findElement(By.name("q"));
		e.sendKeys("Hyderabad");
		Thread.sleep(2000);
		List<WebElement> searchlist= driver.findElements(By.xpath("//div[@class]/ul/li"));
		int size=searchlist.size();
		System.out.println("Number of auto suggestions shown: "+size);
		searchlist.get(1).click();
		Thread.sleep(2000);
		driver.close();

	}

}
