package utils;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import pageObjects.MasterPageObjects;


public class TestContextSetup {

	public WebDriver driver;
	public String landingPageProductName;
	public TestBase testBase;
	public MasterPageObjects masterPageObjects;

	
	public TestContextSetup() throws IOException
	{
		testBase = new TestBase();
		masterPageObjects= new MasterPageObjects(testBase.WebDriverManager());
		

	}
	
}
