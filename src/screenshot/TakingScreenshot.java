package screenshot;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TakingScreenshot 
{
	public static void main(String[] args) throws IOException
	{
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		WebElement username=driver.findElement(By.name("email"));
		username.sendKeys("kargaljyoti28@gmail.com");		
	
		WebElement password=driver.findElement(By.name("pass"));
		password.sendKeys("Varsha12");
		
	    //WebElement login=driver.findElement(By.name("login"));
		//login.click();
		Date d1=new Date();
	    System.out.println(d1.getTime()+(60*60*1000*24*3));//future date
	     
	    Date d2=new Date(d1.getTime());
	    System.out.println(d2);	     
	     
	     String s1= d2.toString();
	     String year=s1.substring(s1.length()-4);
	     System.out.println(year);
	     String Month=s1.substring(4, 7);
	     String Date=s1.substring(8, 10);
	     String s2=Date.concat(Month).concat(year);
	     System.out.println(s2);


		TakesScreenshot ts=	driver;
		File Source=ts.getScreenshotAs(OutputType.FILE);
		File destination =new File ("C:\\Users\\admin\\eclipse-workspace\\MKT Automation\\JavaByMKT\\Screenshot\\jyoti"+new Screenshot_With_classname().getClass()+s2+".png");
		
		FileHandler.copy(Source, destination);	
}
}



