package webLinksPrograms;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddingMissingProtocolforLinks 
{
	public static void main(String[] args) throws InterruptedException, IOException 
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
			
			addprotocolanddomain(urls);
		}		
		driver.close();
	}

	static void addprotocolanddomain(String urls)
	{
		try
		{
			if(urls.startsWith("/"))
			{
				String fixedurl="https://www.google.com"+urls;
				System.out.println("URL appended with domain and protocol: "+fixedurl);
			}
		}
		catch(NullPointerException fixedurl)
		{
			System.out.println("Exception handled");
		}
	}
}
