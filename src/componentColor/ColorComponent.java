package componentColor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ColorComponent 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		WebElement e=driver.findElement(By.xpath("//button[@name='login']"));
		String color=e.getCssValue("background-color");
		System.out.println("Login button background color: "+color);
		Thread.sleep(2000);
		driver.close();
	}

}
