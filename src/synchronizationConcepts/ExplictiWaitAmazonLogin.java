package synchronizationConcepts;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ExplictiWaitAmazonLogin
{
	WebDriver driver;
	@Test
	public void amazonloginconfirm() throws InterruptedException, EncryptedDocumentException, IOException
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		driver.navigate().refresh();
		
		//explicit wait
		WebDriverWait expwait=new WebDriverWait(driver, Duration.ofSeconds(10));
		expwait.until(ExpectedConditions.titleIs("Himalesh"));
		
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
							
	}
}
