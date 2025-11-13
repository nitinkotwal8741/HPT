package utils;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestBase {
	 public WebDriver driver;

	    public WebDriver WebDriverManager() throws IOException {
	        if (driver == null) {
	            WebDriverManager.chromedriver().setup();
	            driver = new ChromeDriver();

	            // Add timeout and window setup
	            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	            driver.manage().window().maximize();

	            // Navigate to URL
	            driver.get("https://dev.hamiltonpt.com/");
	        }
	        return driver;
	    }
	
	
	
}

