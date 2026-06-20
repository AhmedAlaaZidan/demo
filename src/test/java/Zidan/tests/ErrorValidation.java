package Zidan.tests;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Zidan.testComponents.Retry;

import Zidan.testComponents.BaseTest;

public class ErrorValidation extends BaseTest{
	
	@Test(retryAnalyzer=Retry.class)
	public void LoginWithWrongData() throws FileNotFoundException, IOException
	{
		landingPage.loginApplication("alaa@ahmed.com1","Aa123456++1");
		Assert.assertTrue(landingPage.getErrorMessage().contains("Incorrect email or password"));
	}
}
