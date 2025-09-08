package otherPrograms;

import java.util.Collections;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DisableRunbyAutomatedMessage
{
	public static void main(String[] args) throws InterruptedException 
    {
            ChromeOptions options = new ChromeOptions();
            options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
            options.setExperimentalOption("useAutomationExtension", false);

            ChromeDriver driver=new ChromeDriver(options);
            driver.get("https://www.amazon.in");
            driver.navigate().refresh();
            driver.manage().window().maximize();
            Thread.sleep(3000);
            
            WebElement AWS=driver.findElement(By.xpath("//h5[.='Amazon Web Services']"));
                    
            Point p1=AWS.getLocation();
            int x=                p1.getX();
            int y=                p1.getY();
            System.out.println(x);
            System.out.println(y);

            //step 1
            JavascriptExecutor js=driver;
            /*        js.executeScript("window.scrollBy(0,500)");
                    Thread.sleep(3000);
                    js.executeScript("window.scrollBy(0,-500)");
                    Thread.sleep(3000);
                    js.executeScript("window.scrollBy(0,1000)");
*/
                    
                    
            js.executeScript("window.scrollBy(0,"+y+")");
     
    }
}

}
