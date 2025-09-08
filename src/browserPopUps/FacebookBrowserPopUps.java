package browserPopUps;

import java.io.FileInputStream;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class FacebookBrowserPopUps
{
	public static void main(String[] args) throws InterruptedException 
	{
		//FileInputStream file=new FileInputStream("");
		
		EdgeOptions option=new EdgeOptions();
		option.addArguments("--disable-notifications");
		option.addArguments("--inprivate");
		
		EdgeDriver driver=new EdgeDriver(option);
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		driver.findElement(By.id("email")).sendKeys("6281439183");
		driver.findElement(By.id("pass")).sendKeys("Login@143");
		driver.findElement(By.name("login")).click();
		Thread.sleep(6000);
		//driver.navigate().refresh();
		driver.close();
	}

}
