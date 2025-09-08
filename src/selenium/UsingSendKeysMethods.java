package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingSendKeysMethods 
{

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/himalesh%20nalam/OneDrive/Documents/MyFiles-OneDrive/JavaLearning/learningHTML1.html");
		Thread.sleep(1000);
		WebElement e=driver.findElement(By.xpath("(/html/body/input)[1]"));
		e.sendKeys("venkat");
		e.sendKeys(Keys.CONTROL+"a");
		e.sendKeys(Keys.CONTROL+"c");
		//Thread.sleep(1000);
		WebElement e2=driver.findElement(By.xpath("(/html/body/input)[2]"));
		e2.sendKeys(Keys.CONTROL+"v");
		Thread.sleep(1000);
		driver.close();
	}

}
