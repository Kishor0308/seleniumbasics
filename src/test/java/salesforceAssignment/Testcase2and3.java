package salesforceAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

     
public class Testcase2and3 {
    	  
    	  
    	  static WebDriver driver;
	
	public static void main(String[] args) {

	
	
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		
	/*	WebDriverManager.chromedriver().setup();
		//WebDriver driver = new ChromeDriver();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		driver = new ChromeDriver(options);*/
		
		driver.get("https://login.Salesforce.com/");
		
		WebElement username= driver.findElement(By.id("username"));
		username.sendKeys("k.kishore282@agentforce.com");
		
		WebElement password= driver.findElement(By.id("password"));
		password.sendKeys("Kishor@1999");
		
	 WebElement remember= driver.findElement(By.id("rememberUn"));
	 remember.click();
		
	   WebElement login= driver.findElement(By.id("Login"));
		login.click();
		  
		  try {
			Thread.sleep(20000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	  
    WebElement verify = driver.findElement(By.id("save"));
    verify.click();
    
    try {
		Thread.sleep(10000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
       
    WebElement dropdown = driver.findElement(By.id("userNavLabel"));
	dropdown.click();
	
	try {
		Thread.sleep(2000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
        
    WebElement logout = driver.findElement(By.xpath("//a[contains(text(),'Logout')]"));
	logout.click();
		
			
			
		}

}
