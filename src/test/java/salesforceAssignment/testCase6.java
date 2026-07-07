package salesforceAssignment;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import com.github.dockerjava.api.model.Driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver;

public class testCase6 {
	
	static WebDriver driver;
    static Action action;
	
	public static void main(String[] args) throws InterruptedException  {
		
		about();
		post();
	//Filepost();
	ProfilrPhoto();
	
	}
	
	
	
public static void about() {

		WebDriverManager.chromedriver().setup();
		 driver = new ChromeDriver();
		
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
		
		WebElement profile= driver.findElement(By.xpath("//a[contains(text(),'My Profile')]"));
		profile.click();
		
		WebElement edit= driver.findElement(By.xpath("//img[@title='Edit Profile']"));
		edit.click();
		
		 try {
				Thread.sleep(10000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		 
		 
		 WebElement iframecontact = driver.findElement(By.id("contactInfoContentId"));
		 driver.switchTo().frame(iframecontact);
		 
		WebElement about = driver.findElement(By.xpath("//a[contains(text(),'About')]"));
		about.click();
		
		WebElement lastName= driver.findElement(By.id("lastName"));
		lastName.clear();
		lastName.sendKeys("Gowda");
		
		WebElement save= driver.findElement(By.xpath("//input[@value='Save All']"));
		save.click();
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.switchTo().defaultContent();
		
	}
		
		public static void post() throws InterruptedException{
		
				Thread.sleep(2000);
				WebElement postLink = driver.findElement(By.xpath("//a[@class='publisherattach publisherattachTextPost withArrowAttached']"));
				postLink.click();
				
		//------switch to iFrame
				driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='cke_wysiwyg_frame cke_reset']")));
				
				WebElement textBox = driver.findElement(By.xpath("//body[@role='textbox']"));
				textBox.sendKeys("Thala");
		//------switch out of iFrame		
				driver.switchTo().defaultContent();
				
				WebElement shareButton = driver.findElement(By.id("publishersharebutton"));
				shareButton.click();
				Thread.sleep(2000);
	
}
		
		/*public static void Filepost() throws InterruptedException {
			
			Thread.sleep(2000);
			WebElement file= driver.findElement(By.id("publisherAttachContentPost"));
			file.click();
			
			WebElement upload= driver.findElement(By.id("chatterUploadFileAction"));
			upload.click();
			
			WebElement choosefile= driver.findElement(By.id("chatterFile"));
			 choosefile.sendKeys( "C:\\Kishor.k\\Fresher kishor.docx");
			 Thread.sleep(2000);
			 
			 WebElement share= driver.findElement(By.id("publishersharebutton"));
			 share.click();
			
		}*/
		
		
		public static void ProfilrPhoto() throws InterruptedException {
			
			//mouse over
			 WebElement overphoto= driver.findElement(By.id("uploadLink"));
			 Actions action = new Actions(driver);
			 action.moveToElement(overphoto).build().perform();
			 
			 WebElement upload= driver.findElement(By.id("uploadLink"));
			 upload.click();
			 
			 driver.switchTo().frame(driver.findElement(By.id("uploadPhotoContentId")));
			 Thread.sleep(2000);
			 
			WebElement choosefile =driver.findElement(By.id("j_id0:uploadFileForm:uploadInputFile"));
			choosefile.sendKeys("C:\\Kishor.k\\download.jpeg\\");
			 Thread.sleep(2000);
			 
			 WebElement save =driver.findElement(By.xpath("//input[@class='btn saveButton']"));
			 save.click();
			 
			 WebElement crop =driver.findElement(By.xpath("//div[@class='imgCrop_selArea']"));
			 Actions croph = new Actions(driver);
			 croph.clickAndHold(crop).moveByOffset(0, 90).release().build().perform();
			 Thread.sleep(2000);
			 
			 WebElement finalSave= driver.findElement(By.id("j_id0:j_id7:save"));
			 finalSave.click();
			 
			 driver.switchTo().defaultContent();
			 
			 
			
			
			
		}
		
		
		
		
		
		
		
		
		
		
		
}
