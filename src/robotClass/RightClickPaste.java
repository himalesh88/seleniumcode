package robotClass;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickPaste 
{

	public static void main(String[] args) throws InterruptedException, AWTException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.grotechminds.com/registration-form/");
		WebElement e=driver.findElement(By.name("your-name"));
		e.sendKeys("argument");
		e.sendKeys(Keys.CONTROL+"a");
		e.sendKeys(Keys.CONTROL+"c");
		WebElement e2=driver.findElement(By.name("your-email"));		
		Actions a=new Actions(driver);
		a.contextClick(e2).perform();
		Robot r= new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		Thread.sleep(600);
		r.keyPress(KeyEvent.VK_DOWN);
		Thread.sleep(600);
		r.keyPress(KeyEvent.VK_DOWN);
		Thread.sleep(600);
		r.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1500);
		driver.close();
	}

}
