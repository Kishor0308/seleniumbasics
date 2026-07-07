package salesforceAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Testcase4and4b {
	
	public static void main(String[] args) {
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://login.Salesforce.com/");
		
		// 4a Testcase
		
	/*	WebElement forget = driver.findElement(By.id("forgot_password_link"));
		forget.click();
		
	     WebElement username = driver.findElement(By.id("un")) ;
	     username.sendKeys("k.kishore282@agentforce.com");
	     
	     WebElement cont = driver.findElement(By.id("continue"));
	     cont.click();*/
		
		
		//4b Testcase 
	     
		 WebElement username= driver.findElement(By.id("username"));
	     username.sendKeys("k.kishore181@agentforce.com");
	     
	     WebElement password= driver.findElement(By.id("password"));
	     password.sendKeys("Kishor.@1999");
			
		WebElement login= driver.findElement(By.id("Login"));
		login.click();
	     

	     WebElement errorMessage= driver.findElement(By.id("error"));
	     String error=errorMessage.getText();
	     System.out.println(error);
	
	
	
	}
	
	
	
	
	

}
