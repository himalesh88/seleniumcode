package xpaths;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathMethods 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/himalesh%20nalam/OneDrive/Documents/MyFiles-OneDrive/JavaLearning/learningHTML1.html");
		WebElement e1=driver.findElement(By.xpath("//input[@id='1']"));
				
		boolean b1=e1.isDisplayed();
		System.out.println("username field is available");
		boolean b2=e1.isEnabled();
		System.out.println("username field is enabled to use by user");		
		if(b1==b2)
		{
			e1.sendKeys("himalesh");
		}
		Thread.sleep(2000);		
		WebElement e2=driver.findElement(By.xpath("//input[@id='123']"));	
		//e2.click();
		boolean b3=e2.isDisplayed();
		System.out.println("Search box is available");
		boolean b4=e2.isEnabled();
		System.out.println("Search box is enabled to use by user");		
		boolean b5=e2.isSelected();
		System.out.println(b5);		
		if(b3==b4)
		{
			if(b5==false)
			{
				e2.click();
				System.out.println("Check box selected.");
			}
			else
			{
				System.out.println("Check box already selected.");
			}
		}
		Thread.sleep(2000);		
		driver.close();

	}
}
