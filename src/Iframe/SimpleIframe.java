package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SimpleIframe {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Frames.html");
		Thread.sleep(1000);
		
		// using index of iframe
	//	driver.switchTo().frame(0);
		
		// using id or name value of iframe tag
	//	driver.switchTo().frame("singleframe");
		
		// using webelement which is present in iframe tag
		WebElement iframe = driver.findElement(By.id("singleframe"));
		driver.switchTo().frame(iframe);
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("hello iframe");
		Thread.sleep(2000);
		
		//	switching back to the parent frame
	//	driver.switchTo().parentFrame();
		
		//  switching back to the default frame / window
		driver.switchTo().defaultContent();
		driver.findElement(By.xpath("//a[text()='Home']")).click();
		Thread.sleep(1000);
		driver.close();
	}
}
