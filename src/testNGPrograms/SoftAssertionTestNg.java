package testNGPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionTestNg 
{
	@Test
	public void softassert()
	{
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		SoftAssert s1=new SoftAssert();
		driver.get("https://www.amazon.in");
		driver.navigate().refresh();
		s1.assertEquals(driver.getTitle(), "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in");
		//WebElement e1=	driver.findElement(By.id("twotabsearchtextbox"));
		WebElement e1=	driver.findElement(By.xpath("(//input)[5]"));
		e1.sendKeys("Shoe"+Keys.ENTER);	
		s1.assertEquals(driver.findElements(By.xpath("//a[@class='a-link-normal s-no-outline']")).size()>50, true);		
		s1.assertAll(); //If we are not using this assertAll, the above mentioned assertions wont work.

	}
}
