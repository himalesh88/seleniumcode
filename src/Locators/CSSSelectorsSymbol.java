package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelectorsSymbol 
{

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		WebElement e=driver.findElement(By.cssSelector("input[id^='twotab']")); //by symbol^
		e.sendKeys("css by symbol^");
		Thread.sleep(1500);
		driver.close();
	}

}
