package otherPrograms;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class disableBrowserNotifications 
{
	@Test
	public void amazonloginconfirm() throws InterruptedException, EncryptedDocumentException, IOException
	{
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--disable-notifications","--incognito");
		ChromeDriver driver=new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		WebElement e1=driver.findElement(By.xpath("//span[text()='Hello, sign in']"));		
		Actions a=new Actions(driver);
		a.moveToElement(e1).perform();
		Thread.sleep(1000);		
		WebElement e2=driver.findElement(By.xpath("//span[text()='Sign in']"));
		e2.click();		
		Thread.sleep(1000);		
		WebElement e3=driver.findElement(By.xpath("//input[@name='email']"));
		e3.sendKeys("9154799127");
		WebElement e4=driver.findElement(By.xpath("//span[@id='continue']"));
		e4.click();
		Thread.sleep(1000);
		WebElement e5=driver.findElement(By.xpath("//input[@type='password']"));
		e5.sendKeys("Welcom31");
		WebElement e6=driver.findElement(By.xpath("//input[@id='signInSubmit']"));
		e6.click();
		
		Assert.assertEquals(driver.getTitle(), "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in");
		
		WebElement e7=driver.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']"));		
		a.moveToElement(e7).perform();
		WebElement e8=driver.findElement(By.xpath("//span[text()='Sign Out']"));
		e8.click();
		
		Assert.assertEquals(e3.isDisplayed(), true, "Logout successful");
	}
}
