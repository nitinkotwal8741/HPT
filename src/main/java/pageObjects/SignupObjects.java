package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class SignupObjects {

public WebDriver driver;
	
	public SignupObjects(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this); // Initializes WebElements
    }
	
	 @FindBy(xpath = "//*[text()='Create an account ']")
	    WebElement Create_an_account;
	 
	 @FindBy(xpath = "//*[@placeholder='Enter First Name']")
	    WebElement EnterFirstName;
	 
	 @FindBy(xpath = "//*[@placeholder='Enter Middle Name']")
	    WebElement EnterMiddleName;
	 
	 @FindBy(xpath = "//*[@placeholder='Enter Last Name']")
	    WebElement EnterLastName;
	 
	 @FindBy(xpath = "//*[@value='Male']")
	    WebElement Gender;
	 
	 @FindBy(xpath = "//*[@placeholder='Enter Email']")
	    WebElement Email;
	 
	 @FindBy(xpath = "//*[@placeholder='Enter Phone #']")
	    WebElement Phone_Number;
	 
	 @FindBy(xpath = "//*[@placeholder='Enter Password']")
	    WebElement Enter_Password;
	 
	 @FindBy(xpath = "//*[@placeholder='Enter Confirm Password']")
	    WebElement Enter_Confirm_Password;
	 
	 @FindBy(xpath = "//*[@id='cdk-step-content-0-0']/form/div[2]/button")
	    WebElement Next;
	 
	 @FindBy(xpath = "//input[@formcontrolname='dob']")
	    WebElement DateInput;
	 
	 @FindBy(xpath = "//select[@aria-label='Select year']")
	    WebElement selectYear;
	 
	 @FindBy(xpath = "//select[@aria-label='Select month']")
	    WebElement selectMonth;
	 
	 @FindBy(xpath = "//div[@class='btn-light ng-star-inserted' and text()='10']")
	    WebElement selectDay;
	 
	 @FindBy(xpath = "//*[@placeholder='Street Address']")
	    WebElement Street_Address;
	 
	 @FindBy(xpath = "//*[@placeholder='Apartment #']")
	    WebElement Apartment;
	 
	 @FindBy(xpath = "//*[@placeholder='Enter Postal Code']")
	    WebElement PostalCode;
	 
	 @FindBy(id="state")
	 WebElement stateDropdown;
	 
	 @FindBy(xpath = "//*[@type='checkbox']")
	    WebElement checkbox;
	
	 @FindBy(xpath = "//*[text()='Finish Registration']")
	    WebElement FinishRegistration;
	
	
	
	 
	
	
	 
	 
	 
	
	
	 
	    
	 
	    public void clickCreatePatientAccount() {
	    	WebElement element = driver.findElement(By.xpath("//*[text()='Create an account ']"));
	    	((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

	    	List<WebElement> elements = driver.findElements(By.xpath("//*[text()='Enter details to create an account ']"));

	    	if (elements.size() > 0 && elements.get(0).isDisplayed()) {
	    	    System.out.println("✅ Element is visible on screen");
	    	    System.out.println("User is on Signup page");
	    	} else {
	    	    System.out.println("❌ Element not visible or not present");
	    	}
	    	
	    	// Get the current URL
	    	String currentUrl = driver.getCurrentUrl();

	    	// Assertion: URL should contain 'appointments'
	    	Assert.assertTrue(currentUrl.contains("signup"), 
	    	    "❌ URL does not contain 'appointments'. Actual URL: " + currentUrl);

	    	System.out.println("✅ User successfully navigated to the Signup page.");
	    	
	  	    }
	    
	    
	    public void enterFirstName(String fname)
	    {
	    	EnterFirstName.sendKeys(fname);
	    }
	    
	    public void enterMiddleName(String mname)
	    {
	    	EnterMiddleName.sendKeys(mname);
	    }
	    
	    public void enterLastName(String lname)
	    {
	    	EnterLastName.sendKeys(lname);
	    }
	    
	    
	    
	    public void DateofBirthSelection()
    	{
	    
	    	//WebElement element = driver.findElement(By.xpath("//*[text()='Create an account ']"));
	    	((JavascriptExecutor) driver).executeScript("arguments[0].click();", DateInput);
	    	
    		// Select year
    		Select yearSelect = new Select(selectYear);
    		yearSelect.selectByVisibleText("1995");

    		// Select Month
    		Select monthSelect = new Select(selectMonth);
    		monthSelect.selectByVisibleText("Jun");

    		// Select day
    		
    		selectDay.click();

    	}
	    
	    public void selectGender()
	    {
	    	Gender.click();
	    }
	    
	    public void enterEmail(String email)
	    {
	    	Email.sendKeys(email);
	    }
	    
	    public void enterPass()
	    {
	    	Enter_Password.sendKeys("Qwerty@123");
	    }
	    
	    public void confirmPass()
	    {
	    	Enter_Confirm_Password.sendKeys("Qwerty@123");
	    	
	    
	    }
	    
	    public void movetoAdditionalInfo()
	    {
	    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    	// Click and type city
	    	WebElement cityInput1 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='cdk-step-content-0-0']/form/div[2]/button")));
	    	cityInput1.click();
	    }
	    
	    public void EnterPhoneNumber(String phone) 
	    {
	    	Phone_Number.sendKeys(phone);
	    }
	    
	    public void EnterAddressline1(String street) 
	    {
	    	Street_Address.sendKeys(street);
	    }
	    
	    public void EnterAddressline2(String street2) 
	    {
	    	Apartment.sendKeys(street2);
	    }
	    
	    
	    public void selectState()
	    {
	    	 	    	Select selectState = new Select(stateDropdown);
	    	selectState.selectByVisibleText("California");

	    }
	    
	    public void selectCity()
	    {
	    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    	// Click and type city
	    	WebElement cityInput = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@formcontrolname='city']")));
	    	cityInput.click();
	    	cityInput.sendKeys("Los Angeles");

	    	// Wait for suggestion and select it
	    	WebElement suggestion = wait.until(ExpectedConditions.visibilityOfElementLocated(
	    	        By.xpath("//mat-option//span[contains(text(),'Los Angeles')]")));
	    	suggestion.click();

	    	

	    }
	    
	    public void EnterPostalCode(String postal) 
	    {
	    	PostalCode.sendKeys(postal);
	    	Next.click();
	    }
	    
	    public void AcceptTAC() 
	    {
	    	checkbox.click();
	    	FinishRegistration.click();
	    }
	    
	    
	    
	    
	    
	    public void isSingupSuccessfully()
	    {
	    	

	    	// Get the current URL
	    	String currentUrl = driver.getCurrentUrl();

	    	// Assertion: URL should contain 'appointments'
	    	Assert.assertTrue(currentUrl.contains("appointments"), 
	    	    "❌ URL does not contain 'appointments'. Actual URL: " + currentUrl);

	    	System.out.println("✅ User successfully navigated to the Appointments page.");

	    }
	    
	
}
