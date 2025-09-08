package testngPrograms1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class BrowserCalling 
{
	WebDriver driver;
    @Parameters("browser")
    @Test
    public void browserlaunch(String nameofbrowser)
    {
            if(nameofbrowser.equals("chrome"))
            {
                    driver=new ChromeDriver();
            }
            if(nameofbrowser.equals("firefox"))
            {
                    driver=new FirefoxDriver();

            }
            if(nameofbrowser.equals("edge"))
            {
                    driver=new EdgeDriver();
            }
            driver.manage().window().maximize();
            driver.get("https://www.google.com");
            driver.findElement(By.name("q")).sendKeys("Modi");

    }
}
