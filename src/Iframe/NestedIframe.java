package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedIframe {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Frames.html");
		Thread.sleep(1000);
		driver.findElement(By.linkText("Iframe with in an Iframe")).click();
//		driver.switchTo().frame(1);
//		Thread.sleep(1000);
//		driver.switchTo().frame(0);
		
	    WebElement outerIframe = driver.findElement(By.xpath("//div[@id='Multiple']/iframe")); 
	    driver.switchTo().frame(outerIframe);
		Thread.sleep(1000);
		WebElement innerIframe = driver.findElement(By.xpath("//div[@class='iframe-container']/iframe")); 
		driver.switchTo().frame(innerIframe);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("hello iframe");
		Thread.sleep(1000);
		driver.switchTo().defaultContent();
		driver.findElement(By.xpath("//a[text()='Home']")).click();
		Thread.sleep(1000);
		driver.close();
	}
}
