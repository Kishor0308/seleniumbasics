package com.training.com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SeleniumDragAndDrop {
	
	public static void main(String[] args) {
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
		
		driver.manage().window().maximize();
		
		WebElement iframe = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
		driver.switchTo().frame(iframe)	;
		
		WebElement fromElement= driver.findElement(By.xpath("//img[@alt='The peaks of High Tatras']"));
		WebElement toElement = driver.findElement(By.id("trash"));
		
		Actions actions  =new Actions(driver);
		actions.dragAndDrop(fromElement, toElement).build().perform();
		
		
		
		
		
	}

}
