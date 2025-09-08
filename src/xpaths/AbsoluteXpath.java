package xpaths;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbsoluteXpath 
{

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/himalesh%20nalam/OneDrive/Documents/MyFiles-OneDrive/JavaLearning/learningHTML1.html");
		WebElement e1=driver.findElement(By.xpath("(/html/body/input)[1]"));
		e1.sendKeys("Himalesh");
		Thread.sleep(1000);
		WebElement e2=driver.findElement(By.xpath("((/html/body/form)[2]/input)[1]")); //check box select
		e2.click();
		Thread.sleep(2000);
		WebElement e3=driver.findElement(By.xpath("/html/body/a")); //link click
		e3.click();
		Thread.sleep(1000);
		driver.close();
	}

}
