package listeners;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListenersLogic implements ITestListener
{
        public static WebDriver driver;

        @Override
        public void onTestSuccess(ITestResult result) 
        {
	        // TODO Auto-generated method stub
	        ITestListener.super.onTestSuccess(result);
	        Reporter.log("Test case is Pass");
	                
	        TakesScreenshot ts=(TakesScreenshot) driver;
	        File source=ts.getScreenshotAs(OutputType.FILE);
	        File destination=new File("E:\\MKTProject\\AutomatioBatch55\\screenshotforab56\\Pass\\pass.png");
	        //make this screenshot unique
	        try 
	        {
	             FileHandler.copy(source, destination);
	        } 
	        catch (IOException e) 
	        {
	             // TODO Auto-generated catch block
	             e.printStackTrace();
	        }
        }

        @Override
        public void onTestFailure(ITestResult result) 
        {
                // TODO Auto-generated method stub
                ITestListener.super.onTestFailure(result);

                Reporter.log("Test case is Failed");
                TakesScreenshot ts=(TakesScreenshot) driver;
                File source=ts.getScreenshotAs(OutputType.FILE);
                File destination=new File("E:\\MKTProject\\AutomatioBatch55\\screenshotforab56\\Fail\\fail.png");
                //make this screenshot unique
                try 
                {
                     FileHandler.copy(source, destination);
                } 
                catch (IOException e) 
                {
                     // TODO Auto-generated catch block
                     e.printStackTrace();
                }
        }
}

