package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleFrame {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/frames/multiple?sublist=2");
		Thread.sleep(4000);
		WebElement firstIframe=driver.findElement(By.xpath("//div[@class='w-1/2']/iframe"));
		driver.switchTo().frame(firstIframe);
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("Admin@gmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Admin@1234");
		driver.findElement(By.xpath("//input[@id='confirm-password']")).sendKeys("Admin@1234");
		driver.findElement(By.xpath("//button[@id='submitButton']")).click();
		driver.switchTo().parentFrame();
		Thread.sleep(2000);
		WebElement secondFrame = driver.findElement(By.xpath("(//div[@class='w-1/2']/iframe)[2]"));
		driver.switchTo().frame(secondFrame);
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("SuperAdmin@gmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("SuperAdmin@1234");
		driver.findElement(By.xpath("//button[@id='submitButton']")).click();
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		driver.close();
	}
}
