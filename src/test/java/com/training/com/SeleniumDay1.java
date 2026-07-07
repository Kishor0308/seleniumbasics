package com.training.com;


import java.awt.Desktop.Action;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SeleniumDay1 {

	public static void main(String[] args) {
		
		//setuping the driver manager
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver;
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		driver = new ChromeDriver(options);
		
		
		//WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://selenium-prd.firebaseapp.com");
		
		WebElement email = driver.findElement(By.id("email_field"));
		email.sendKeys("admin123@gmail.com");
		
		WebElement password = driver.findElement(By.id("password_field"));
		password.sendKeys("admin123");
		
		WebElement login=driver.findElement(By.xpath("//button[text()='Login to Account']"));
		login.click();
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		WebElement Home=driver.findElement(By.xpath("//a[text()='Home']"));
		Home.click();
		
		WebElement name=driver.findElement(By.id("name"));
		name.sendKeys("keerthana");
		
		WebElement FatherName=driver.findElement(By.id("lname"));
		FatherName.sendKeys("gowda");
		
		WebElement FemaleRadio=driver.findElement(By.xpath("//input[@value='female']"));
		FemaleRadio.click();
		
		WebElement Citydropdown=driver.findElement(By.id("City"));
		Select city = new Select(Citydropdown);
		city.selectByVisibleText("GOA");
		
		WebElement Coursedropdown=driver.findElement(By.name("course"));
		Select Course= new Select(Coursedropdown);
		Course.selectByValue("btech");
		
		WebElement districtdropdown=driver.findElement(By.name("district"));
		Select district= new Select(districtdropdown);
		district.selectByIndex(3);
		
		WebElement Calculator= driver.findElement(By.xpath("//a[contains(text(),'Calculator')]"));
	    Actions actions = new Actions(driver);
	    actions.moveToElement(Calculator).build().perform();
	    
	    
		
		
		
		
		
		
		
		
		
		
		 
		
			
				
		
				
		
		
	}
}
