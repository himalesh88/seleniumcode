package otherPrograms;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class LoginInformation extends DriverCLass
{
	public static EdgeDriver driver=new EdgeDriver();
	protected static void amazonlogin() throws InterruptedException, EncryptedDocumentException, IOException
	{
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
	}
	
	protected static void amazonlogout() throws InterruptedException, EncryptedDocumentException, IOException
	{
		FileInputStream f=new FileInputStream("C:\\Users\\himalesh nalam\\newautomationworkspace\\SeleniumLearningProject\\DataFetch\\testdata.xlsx");
		Workbook w=WorkbookFactory.create(f);
		Sheet s=w.getSheet("login");
		
		WebElement e7=driver.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']"));
		Actions a=new Actions(driver);
		a.moveToElement(e7).perform();
		WebElement e8=driver.findElement(By.xpath("//span[text()='Sign Out']"));
		e8.click();
		Thread.sleep(2000);
		}

}
