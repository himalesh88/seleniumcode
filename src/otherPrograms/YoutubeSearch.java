package otherPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class YoutubeSearch 
{
	WebDriver driver;
	@BeforeTest
	public void youtubesearch(String value)
	{
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--start-maximized");
		ChromeDriver driver=new ChromeDriver(options);
		driver.get("https://www.youtube.com/");
	}
	
	@AfterTest
	public void browserclose()
	{
		driver.quit();
	}
	
	public void proudctsearch(String value)
	{
		WebElement searchBox = driver.findElement(By.name("search_query"));
        searchBox.sendKeys(value);
        
        WebElement serchbutton=driver.findElement(By.xpath("//button[contains(@class, 'ytSearchboxComponentSearchButton')"));
        serchbutton.click();
        
        System.out.println("Searched for:"+value);
	}
	
	@Test
	public void test1()
	{
		proudctsearch("royal enfield himalayan 450");
	}
	
	@Test
	public void test2()
	{
		proudctsearch("ktm duke 390 adventure 2025");
	}
	
	@Test
	public void test3()
	{
		proudctsearch("KTM RC 390");
	}
	
	@Test
	public void test4()
	{
		proudctsearch("kawasaki versys 300");
	}
	
	@Test
	public void test5()
	{
		proudctsearch("Triump 400 T");
	}
	
	@Test
	public void test6()
	{
		proudctsearch("kawasaki versys 300");
	}
	
	@Test
	public void test7()
	{
		proudctsearch("Triump tiger");
	}
	
	@Test
	public void test8()
	{
		proudctsearch("kawasaki Ninja 600");
	}
	
	@Test
	public void test9()
	{
		proudctsearch("kawasaki ninja ZX4R");
	}
	
	@Test
	public void test10()
	{
		proudctsearch("kawasaki ninja 300");
	}
}
