package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssLocator {
	public static void main(String[] args) throws InterruptedException {
		//open the browser
		ChromeDriver driver= new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//enter into demowebshop page
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
//		driver.findElement(By.id("small-searchterms")).sendKeys("lipstick");
//		Thread.sleep(2000);
		
//		driver.findElement(By.cssSelector("input[type='submit']")).click();
	
		//without syntax
			driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("lipstick");
			Thread.sleep(1000);
			
			driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
			driver.close();
	
	}
}
/*
 * advantages
 * 	1. with any attribute we can locate the element 
 * 	2. forward traversing is possible
 * 	3. 0--   n  n nn  nmmnm
 */ 
