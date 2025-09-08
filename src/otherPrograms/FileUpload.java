package otherPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload 
{

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://grotechminds.com/registration-form/");
		driver.manage().window().maximize();
		WebElement e1=driver.findElement(By.name("profile-upload"));
		boolean b=e1.isDisplayed();
		
		if(b==true)
		{
			System.out.println("Element found");
			e1.sendKeys("C:\\Users\\himalesh nalam\\OneDrive\\Documents\\MyFiles-OneDrive\\JavaLearning\\ProgramSupportFiles\\test.txt");
			Thread.sleep(3000);
		}
		else
		{
			System.out.println("Element not found");
		}
		
		driver.close();

	}

}
