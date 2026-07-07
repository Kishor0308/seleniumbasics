package com.training.com;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SeleniumDay2 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.get("file:///C:/Softwares/Selenium.html");
		driver.findElement(By.xpath("/html/body/input[1]")).sendKeys("Text");
		driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("Password");
		
		
		
	}
}
