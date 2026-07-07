package com.training.com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class salesforce {
	
	static WebDriver driver;
	
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
	//	driver.manage().window().maximize();
		
		driver.get("https://login.Salesforce.com/");

		WebElement email = driver.findElement(By.id("username"));
		email.sendKeys("k.kishore282@agentforce.com");
		
		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("Kishor@1999");
		
		WebElement login=driver.findElement(By.id("Login"));
		login.click();
		
		
	}

}
