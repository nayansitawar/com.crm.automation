package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IndependentAndDependentXpath {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/digital-downloads");
		Thread.sleep(2000);
		// sibling traversing
		
//		WebElement get = driver.findElement(By.xpath("//a[text()='3rd Album']/.. /following-sibling::div[3]/div/span"));
		
		// parent traverisng
		WebElement get = driver.findElement(By.xpath("//a[text()='3rd Album']/.. /.. /div[3]/div/span"));

		WebElement get1 = driver.findElement(By.xpath("//a[text()='Music 2']/.. /../div[3]/div/span"));

		WebElement get2 = driver.findElement(By.xpath("(//a[text()='Music 2'])[2]/.. /../div[3]/div/span"));
		System.out.println(get.getText());
		System.out.println(get1.getText());
		
		System.out.println(get2.getText());
		Thread.sleep(2000);
		driver.quit();
	}
}
/*
*	independent and dependent xPath
*	1) find independent element
*	2) traverse to the dependent element
*	
*
*	Parent traversing 
*	syntax-> /..
*
*	sibling traversing
*	syntax-> upward   -> /preceding-sibling::TagName
*			 downward -> /following-sibling::TagName
*
*	why we have to go for dependent and independent xpath?
*		to handle text of an webelement we go for dependent and independent xpath
*			dynamic means text which can change in future
*
*	
*/