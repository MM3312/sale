package application.base;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;


public class BaseTest {
	
	 public WebDriver driver;
	
	 @BeforeClass
	 public void setup() {
		 driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("http://192.168.20.19:8081");
	 }
	 
	 public static void scrollUp(WebDriver driver, int pixels) {
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("window.scrollBy(0, arguments[0]);", -pixels);
	    }
	 
//	 @AfterClass
//	 public void teardown() {
//		 driver.quit();
//	 }
			
}
