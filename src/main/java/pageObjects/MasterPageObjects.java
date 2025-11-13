package pageObjects;

import org.openqa.selenium.WebDriver;


public class MasterPageObjects
{
	
	public WebDriver driver;
	public SignupObjects signupobject;
	public MasterPageObjects(WebDriver driver)
	{
		this.driver = driver;
	}
	
	
	public SignupObjects signupPageobject()
	{	
		signupobject= new SignupObjects(driver);
	 return signupobject;
	}

}
