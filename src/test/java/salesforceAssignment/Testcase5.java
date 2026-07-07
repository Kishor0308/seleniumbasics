package salesforceAssignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Testcase5 {

	
	public static void main(String[] args) {
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://login.Salesforce.com/");
		
		
		WebElement username= driver.findElement(By.id("username"));
		username.sendKeys("k.kishore282@agentforce.com");
		
		WebElement password= driver.findElement(By.id("password"));
		password.sendKeys("Kishor@1999");
		
		  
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
		
	  List<WebElement>menulist = driver.findElements(By.xpath("//div[@id='userNavMenu']"));
	  for(WebElement element:menulist) {
		  System.out.println(element.getText());
	  }
	}
}
