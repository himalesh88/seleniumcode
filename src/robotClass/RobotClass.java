package robotClass;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RobotClass 
{

	public static void main(String[] args) throws InterruptedException, AWTException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		Thread.sleep(2000);
		WebElement e=driver.findElement(By.linkText("Gmail"));
		Actions a1=new Actions(driver);
		a1.contextClick(e).perform();
		Thread.sleep(2000);
		
		Robot r1=new Robot();
		
		r1.keyPress(KeyEvent.VK_DOWN);
		Thread.sleep(1500);
		r1.keyPress(KeyEvent.VK_DOWN);
		Thread.sleep(1500);
		r1.keyPress(KeyEvent.VK_DOWN);
		Thread.sleep(1500);
		r1.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(2000);
		driver.close();
	}

}
