package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByTagName {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement newsLetter = driver.findElement(By.xpath("(//strong)[4]"));
		System.out.println(newsLetter.getText());
		Thread.sleep(2000);
		driver.close();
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
*/