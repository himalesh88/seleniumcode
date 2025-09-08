package handlingDropdowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropDown2 
{

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://grotechminds.com/registration/");
		WebElement e1=driver.findElement(By.xpath("//select[@name='Skills']"));		
		Select s=new Select(e1);		
		s.selectByVisibleText("Automation Testing");
		Thread.sleep(500);
		WebElement year=driver.findElement(By.xpath("//select[@id='DOB']"));
		Select s1=new Select(year);
		s1.selectByVisibleText("1990");
		Thread.sleep(500);
		WebElement month=driver.findElement(By.xpath("//select[@id='month']"));
		Select s2=new Select(month);
		s2.selectByValue("Mar");
		Thread.sleep(500);
		WebElement day=driver.findElement(By.xpath("//select[@id='day']"));
		Select s3=new Select(day);
		s3.selectByValue("16");
		Thread.sleep(500);
		WebElement country=driver.findElement(By.xpath("//select[@id='Country']"));
		Select s4=new Select(country);
		s4.selectByValue("India");
		Thread.sleep(2000);
		driver.close();

	}

}
