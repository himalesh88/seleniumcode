package xpaths;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Actions_JSAMHTMLFile 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/himalesh%20nalam/OneDrive/Documents/MyFiles-OneDrive/JavaLearning/learningHTML1.html");
		WebElement e1=driver.findElement(By.xpath("(/html/body/input)[1]"));
		e1.sendKeys("venkat");
		Thread.sleep(500);
		WebElement e2=driver.findElement(By.xpath("(/html/body/input)[2]"));
		e2.sendKeys("naga");
		Thread.sleep(500);
		WebElement e3=driver.findElement(By.xpath("(/html/body/input)[3]"));
		e3.sendKeys("xyz678lo");
		Thread.sleep(500);
		WebElement e4=driver.findElement(By.xpath("(/html/body/form)[1]/input[1]"));
		e1.sendKeys(Keys.CONTROL+"a");
		e1.sendKeys(Keys.CONTROL+"c");
		e4.sendKeys(Keys.CONTROL+"v");
		Thread.sleep(500);
		for(int i=1;i<=3;i++)
		{
			WebElement e6=driver.findElement(By.xpath("((/html/body/form)[2]/input)[" + i + "]"));
			e6.click();
		}
		WebElement e7=driver.findElement(By.xpath("/html/body/input[4]"));
		e7.click();
		driver.close();
	}

}
