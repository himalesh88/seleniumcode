package handlingDropdowns;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropdownValues 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		WebElement logo=driver.findElement(By.xpath("//a[@id='nav-logo-sprites']"));		
		boolean b=logo.isDisplayed();		
		if(b==false)
		{
			driver.navigate().refresh();
			System.out.println("Page refresh performed incase of captcha");
			Thread.sleep(2000);
		}		
		else
		{
			System.out.println("Proceeding with dropdown selection");
			WebElement dropdown=driver.findElement(By.xpath("//select[@name='url']"));
			boolean b1=dropdown.isEnabled();
			if(b1==true)
			{
				Select s=new Select(dropdown);
				s.selectByVisibleText("Amazon Devices");
				Thread.sleep(1000);
				dropdown.sendKeys(Keys.ENTER);
			}
			else
			{
				System.out.println("Dropdown not available");
			}
		}
		Thread.sleep(2000);
		driver.close();

	}

}
