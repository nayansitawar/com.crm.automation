package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedWithMultipleFrame {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/frames/nestedWithMultiple?sublist=3");
		Thread.sleep(2000);
		
		WebElement frame1 = driver.findElement(By.xpath("//div[@class='px-8 pt-8 rounded-xl ']/iframe"));
		driver.switchTo().frame(frame1);
		Thread.sleep(2000);
		
		WebElement frame2 = driver.findElement(By.xpath("(//div[@class='form_container'])[2]/iframe"));
		driver.switchTo().frame(frame2);
		Thread.sleep(2000);
		
		WebElement emailFrame = driver.findElement(By.xpath("//div[@class='form-group']/iframe"));
		driver.switchTo().frame(emailFrame);
		Thread.sleep(2000);
		driver.findElement(By.id("email")).sendKeys("Admin@gmail.com");
		
		Thread.sleep(2000);
		driver.switchTo().parentFrame();
		WebElement passwordFrame = driver.findElement(By.xpath("(//div[@class='form-group'])[2]/iframe"));
		driver.switchTo().frame(passwordFrame);
		driver.findElement(By.id("password")).sendKeys("Admin@1234");
		
		Thread.sleep(2000);
		driver.switchTo().parentFrame();
		WebElement confirmPassFrame = driver.findElement(By.xpath("(//div[@class='form-group'])[3]/iframe"));
		driver.switchTo().frame(confirmPassFrame);
		driver.findElement(By.id("confirm")).sendKeys("Admin@1234");
		
		Thread.sleep(2000);
		driver.switchTo().parentFrame();
		WebElement submitFrame = driver.findElement(By.xpath("(//div[@class='form-group'])[4]/iframe"));
		driver.switchTo().frame(submitFrame);
		driver.findElement(By.id("submitButton")).click();
		
		Thread.sleep(2000);
		driver.close();
	}
}
