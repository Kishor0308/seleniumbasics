package com.training.com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SleniumDay5 {
	
	static WebDriver driver;
	static Actions actions;
	
	
	
	public static void main(String[] args) {
		
		
		loginapplication();
		mouseover();
		IntercationTab();
		// ToolTip();
		 
	}
		
		

		static void  loginapplication() {
			
		WebDriverManager.chromedriver().setup();
		//WebDriver driver = new ChromeDriver();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		driver = new ChromeDriver(options);
		
		driver.manage().window().maximize();
		
		driver.get("https://selenium-prd.firebaseapp.com");
		
		WebElement email = driver.findElement(By.id("email_field"));
		
		
		email.sendKeys("admin123@gmail.com");
		
		WebElement password = driver.findElement(By.id("password_field"));
		password.sendKeys("admin123");
		
		WebElement login=driver.findElement(By.xpath("//button[text()='Login to Account']"));
		login.click();
		
		}
		
		public static void  mouseover() {		
		
		WebElement Home=driver.findElement(By.xpath("//a[text()='Home']"));
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Home.click();
		}
		//WebElement calculator = driver.findElement(By.xpath("//a[contains(text(),'Calculator')]"));
		//Actions actions = new Actions(driver);
		//actions.moveToElement(calculator).build().perform();
		


		public static void  IntercationTab() {
		
	    WebElement Interaction = driver.findElement(By.xpath("//button[contains(text(),'Intractions')]"));
		Actions actions = new Actions(driver);
		actions.moveToElement(Interaction).build().perform();
		
	    WebElement doubleClick = driver.findElement(By.xpath("//a[contains(text(),'Double Click')]"));
		doubleClick.click();
		
		WebElement btndoubleClick = driver.findElement(By.xpath("//button[contains(text(),'Double Click')]"));
		actions = new Actions(driver);
		actions.doubleClick(btndoubleClick).build().perform();
		
		
}
		
		private static void ToolTip() {
		
			WebElement tooltip = driver.findElement(By.xpath("//a[contains(text(),'Tool Tip')]"));
			tooltip.click();
			
			WebElement right = driver.findElement(By.className("tooltipr"));
			actions = new Actions(driver);
			actions.moveToElement(right).build().perform();
			
			WebElement Tooltipright = driver.findElement(By.className("tooltiptextr"));
			String strRighttooltip = Tooltipright.getText();
			
			System.out.println(strRighttooltip);
			
			
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
}