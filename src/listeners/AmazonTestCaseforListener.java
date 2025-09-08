package listeners;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ListenersLogic.class)
public class AmazonTestCaseforListener extends ListenersLogic
{
     @Test
     public void testcase1()
     {
          driver=new EdgeDriver();
          driver.get("https://www.amazon.in/ap/signin?openid.pape.max_auth_age=0&openid.return_to=https%3A%2F%2Fwww.amazon.in%2F%3Fref_%3Dnav_ya_signin&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.assoc_handle=inflex&openid.mode=checkid_setup&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0");
          WebElement usenname=driver.findElement(By.name("email"));
          usenname.sendKeys("stbymkt@Gmail.com");
          WebElement cnt=driver.findElement(By.id("continue"));
          cnt.click();
          WebElement passowrd=driver.findElement(By.name("password"));
          passowrd.sendKeys("1234567ygfrertgfdfgfrfgb");
          WebElement signin=driver.findElement(By.id("signInSubmit"));
          signin.click();
          Assert.assertTrue(false);
     }
}

