package com.training.com;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SeleniumDay6 {
	
	static WebDriver driver;
	static Actions actions;
	
	public static void main(String[] args) {
		
		loginapplication();
		Hometab();
		 widget();
		 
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
	
	public static void widget() {
		
		WebElement widget=driver.findElement(By.xpath("//button[contains(text(),'Widget')]"));
		widget.click();
		
		WebElement autocomplete =driver.findElement(By.xpath("//a[contains(text(),'AutoComplete')]"));
		autocomplete.click();
		
		WebElement country =driver.findElement(By.id("myInput"));
		 country.sendKeys("U");
		 List<WebElement>countrylist = driver.findElements(By.xpath("//div[@id='myInputautocomplete-list']/div"));
		
		 for(WebElement element:countrylist) {
			 System.out.println(element.getText());
			 if(element.getText().equalsIgnoreCase("United Kingdom"));{
			 element.click();
			 break;
			 
			  }
		 }
}
	
}

