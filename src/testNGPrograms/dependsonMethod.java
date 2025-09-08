package testNGPrograms;

import org.testng.Assert;
import org.testng.annotations.Test;

public class dependsonMethod 
{
	@Test
	public void testcase1()
	{
		Assert.assertTrue(false);
	}
	
	@Test(dependsOnMethods="testcase1")
	public void testcase2()
	{
		
	}
}
