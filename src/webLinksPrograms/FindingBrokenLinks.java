package webLinksPrograms;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindingBrokenLinks 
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
			
			verifylinks(urls);
		}		
		driver.close();
	}

		static void verifylinks(String urls) throws IOException
	{
		try
		{
			URL u=new URL(urls);
			HttpURLConnection c=(HttpURLConnection)  u.openConnection();
			
			if(c.getResponseCode()==200)
			{
				System.out.println("Valid link with response code as "+c.getResponseCode()+" and response message as "+c.getResponseMessage());
			}
			else
			{
				System.out.println("Invalid link with response code as "+c.getResponseCode()+" and response message as "+c.getResponseMessage());
			}
		}
		catch(MalformedURLException c)
		{
			System.out.println("Exception is being handled for null values returned in the links");
		}
	}
}
