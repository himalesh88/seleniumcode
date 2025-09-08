package webLinksPrograms;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinksCount 
{

	public static void main(String[] args) 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		List<WebElement> links=driver.findElements(By.tagName("a"));
		int count=links.size();
		System.out.println("Count of links:"+count);
		
		for(int i=0;i<links.size();i++)
		{
			WebElement l=links.get(i);
			String urls=l.getDomAttribute("href");
			System.out.println("Links"+" "+i+":"+urls);
		}
		
		driver.close();
	}

}
