package actionsClassMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClassWLMethods 
{

	public static void main(String[] args) throws InterruptedException 
	{
		EdgeDriver driver=new EdgeDriver();
		driver.get("https://www.amazon.in");
		WebElement e1=driver.findElement(By.xpath("//span[text()='Prime']"));
		
		boolean b=e1.isDisplayed();
		
		if(b==true)
		{
			Actions a=new Actions(driver);
			a.moveToElement(e1).perform();
			System.out.println("mouse hover performed");
			Thread.sleep(2000);
		}
		else
		{
			System.out.println("Required element not available");
		}
		driver.close();		

	}

}
