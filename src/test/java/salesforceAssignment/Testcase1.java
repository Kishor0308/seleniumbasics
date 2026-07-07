package salesforceAssignment;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.server.handler.ClickElement;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Testcase1 {
	
		static WebDriver driver;
		
	
	public static void main(String[] args) {
		
	    
	    WebDriverManager.chromedriver().setup();
	    WebDriver driver= new ChromeDriver();
	
	    driver.get("https://login.Salesforce.com/");
		
	    WebElement username= driver.findElement(By.id("username"));
	     username.sendKeys("k.kishore282@agentforce.com");
		
	     WebElement login= driver.findElement(By.id("Login"));
	     login.click();
	     
	     WebElement errorMessage= driver.findElement(By.id("error"));
	     String error=errorMessage.getText();
	     System.out.println(error);
	   
	   
	 
	
		   
		
   
	}
}
