package com.training.com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SeleniumDay4 {
	
	static WebDriver driver;
	 
	public static void main(String[] args) {
		
		 logintoapplication() ;
		 Hometab();
		 SwitchTo();
		//Alert();
	// promptAleart();
		 WindowsTab();
		// windowsaction();
		 
		 
		 
		 
	}
		
		public static void logintoapplication()  {
			
			WebDriverManager.chromedriver().setup();
			//WebDriver driver;
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--incognito");
			driver = new ChromeDriver(options);
			
			
			//WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			
			driver.get("https://selenium-prd.firebaseapp.com");
			
			WebElement email = driver.findElement(By.id("email_field"));
			
			
			email.sendKeys("admin123@gmail.com");
			
			WebElement password = driver.findElement(By.id("password_field"));
			Waitforelement(password,5);
			password.sendKeys("admin123");
			
			WebElement login=driver.findElement(By.xpath("//button[text()='Login to Account']"));
			login.click();
			
		}
		public static void Hometab() {
			
			
			WebElement Home=driver.findElement(By.xpath("//a[text()='Home']"));
			
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			Home.click();
}
		public static void SwitchTo() {
			WebElement SwitchTo = driver.findElement(By.xpath("//button[contains( text(),'Switch To')]"));
			Actions actions = new Actions(driver);
			actions.moveToElement(SwitchTo).build().perform();	
		}
		
		public static void Alert() {
			WebElement Alert = driver.findElement(By.xpath("//a[contains(text(),'Alert')]"));
			Alert.click();
			
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
			
			WebElement WindowAlert = driver.findElement(By.xpath("//button[text()='Window Alert']"));
			WindowAlert.click();
			
			driver.switchTo().alert().accept();
			}
		
		public static void promptAleart()  {
		//	WebElement Alert = driver.findElement(By.xpath("//a[contains(text(),'Alert')]"));
			
		//	Alert.click();
			
			WebElement PromptAlert = driver.findElement(By.xpath("//button[text()='Promt Alert']"));
			PromptAlert.click();
			driver.switchTo().alert().sendKeys("kishor the boss");
			driver.switchTo().alert().accept();
		    //driver.switchTo().alert().dismiss();
		 	}
		
		public static void WindowsTab() {
			
			WebElement WindowsTab = driver.findElement(By.xpath("//a[text()='Windows']"));
			Waitforelement(WindowsTab,5);
			WindowsTab.click();
			
			WebElement Tab = driver.findElement(By.xpath("//button[contains(text(),'Tab')]"));
			System.out.println("Before Switching" +driver.getTitle());
			Tab.click();
			
		       for(String handle: driver.getWindowHandles()) {
				System.out.println(handle);
				driver.switchTo().window(handle);
			}	
			
			WebElement googlesearch =driver.findElement(By.id("APjFqb"));
		googlesearch.sendKeys("Selenium");
			
		}
		
		static void windowsaction() {
			
			WebElement WindowsTab = driver.findElement(By.xpath("//a[text()='Windows']"));
			WindowsTab.click();
			
			WebElement clickonTab = driver.findElement(By.xpath("//button[contains(text(),'Window')]"));
			clickonTab.click();
			
       		String parenthandle = driver.getWindowHandle();
       		System.out.println("Out side the loop parent window" +parenthandle);
       		
       		for(String handle: driver.getWindowHandles()) {
				System.out.println(handle);
				driver.switchTo().window(handle);
       		}
			
			System.out.println("Titile of page:" +driver.getTitle());
		  
		   WebElement googlesearch =driver.findElement(By.id("APjFqb"));
		    googlesearch.sendKeys("Selenium");
		
		    driver.switchTo().window(parenthandle);
		    System.out.println("Titile of page:" +driver.getTitle());
		  
			
			
}
		public static void Waitforelement(WebElement element,int time) {
			WebDriverWait wait = new WebDriverWait(driver,time);
			wait.until(ExpectedConditions.visibilityOf(element)); 
		}
	}


