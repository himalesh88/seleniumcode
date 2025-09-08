package assertClassPrograms;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertAmazonProductCart 
{
	@Test
	public void amazoncart() throws InterruptedException, EncryptedDocumentException, IOException 
	{
		EdgeDriver driver=new EdgeDriver();
		FileInputStream f=new FileInputStream("C:\\Users\\himalesh nalam\\newautomationworkspace\\SeleniumLearningProject\\DataFetch\\testdata.xlsx");
		Workbook w=WorkbookFactory.create(f);
				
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
		String username=NumberToTextConverter.toText(w.getSheet("login").getRow(2).getCell(1).getNumericCellValue());
		e3.sendKeys(username);
		WebElement e4=driver.findElement(By.xpath("//span[@id='continue']"));
		e4.click();
		Thread.sleep(1000);
		WebElement e5=driver.findElement(By.xpath("//input[@type='password']"));
		String password=w.getSheet("login").getRow(2).getCell(2).getStringCellValue();
		e5.sendKeys(password);
		WebElement e6=driver.findElement(By.xpath("//input[@id='signInSubmit']"));
		e6.click();
		
		Assert.assertEquals(driver.getTitle(), "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in");
		
		WebElement searchbar= driver.findElement(By.id("twotabsearchtextbox"));
		searchbar.sendKeys("iphone 16 pro max 256 gb");
		WebElement searchicon= driver.findElement(By.id("nav-search-submit-button"));
		searchicon.click();
		List<WebElement> productlist= driver.findElements(By.xpath("//a[@class='a-link-normal s-line-clamp-2 s-link-style a-text-normal']"));
		Thread.sleep(500);
		WebElement selectedproduct=productlist.get(0);
		Point p=selectedproduct.getLocation();
		int cord=p.getY();
		
		JavascriptExecutor j=driver;
		Thread.sleep(500);
		
		Set<String> windowlist=driver.getWindowHandles();
		System.out.println(windowlist);
		Iterator<String> it=windowlist.iterator();
		String childwindow=it.next();
		driver.switchTo().window(childwindow);
		Thread.sleep(500);
		
		WebElement cart=driver.findElement(By.xpath("//input[@name='submit.add-to-cart']"));
		cart.click();
		
		WebElement proceedbutton=driver.findElement(By.xpath("//input[name='proceedToRetailCheckout']"));
		Assert.assertEquals(proceedbutton.isEnabled(), true, "Product added to cart");
		Thread.sleep(2000);
		driver.quit();

	}

}
