package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelectors 
{

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		WebElement e=driver.findElement(By.cssSelector("#APjFqb")); //by id value
		e.sendKeys("css by id value");
		Thread.sleep(1500);
		e.clear();
		WebElement e2=driver.findElement(By.cssSelector(".gLFyf")); //by class name
		e2.sendKeys("css by class name");
		Thread.sleep(1500);
		e.clear();
		WebElement e3=driver.findElement(By.cssSelector("textarea.gLFyf")); //by tag name and class name
		e3.sendKeys("css by tag name and class name");
		Thread.sleep(1500);
		e.clear();
		WebElement e4=driver.findElement(By.cssSelector("textarea[name=q]")); //Tag Name, Attribute Name and Attribute value
		e4.sendKeys("css by Tag Name, Attribute Name and Attribute value");
		Thread.sleep(1500);
		e.clear();
		WebElement e5=driver.findElement(By.cssSelector("textarea.gLFyf[name=q]")); //Tag Name, Class Name, Attribute Name and Attribute value
		e5.sendKeys("css by Tag Name, Class Name, Attribute Name and Attribute value");
		Thread.sleep(1500);
		e.clear();
		
		
		WebElement e6=driver.findElement(By.cssSelector("input[id^=]")); //symbol^, it is used to take partial value
		e6.sendKeys("css by symbol");
		Thread.sleep(1500);
		e.clear();
		
		driver.close();
	}

}
