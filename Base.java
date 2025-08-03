//testNG

package TaskLists;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver; // This import needs the library to be present
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.time.Duration;

public class Base {
	static WebDriver driver;
	
	@BeforeSuite
    public void  setupDriver() {
        System.setProperty("webdriver.chrome.driver", "c:\\chromedriver.exe");  
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
	
	@BeforeMethod
	public void goToDaraz() {
		//go to daraz
		driver.get("https://www.daraz.com.bd");
		
	}
	
	public void sendKeys(By by, String value) {
		driver.findElement(by).sendKeys(value);
	}
	
	public void click(By by) {
		driver.findElement(by).click();
	}

	@AfterSuite
	public void driverClose() {
		System.out.println("Hello");
		driver.close();
	}
}