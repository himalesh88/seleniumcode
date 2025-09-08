package webLinksPrograms;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintingLinkText 
{

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		Thread.sleep(1000);
		List<WebElement> links=driver.findElements(By.tagName("a"));
		int count=links.size();
		System.out.println("Count of links:"+count);
		
		for(int i=0;i<links.size();i++)
		{
			WebElement l=links.get(i);
			String urls=l.getDomAttribute("href"); //gets urls
			System.out.println("Link"+" "+i+":"+urls);
			
			String linkstext=l.getText();
			System.out.println("Link text for "+" "+i+":"+linkstext);
		}
		
		driver.close();
	}

}
