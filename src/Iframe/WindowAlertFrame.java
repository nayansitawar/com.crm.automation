package Iframe;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowAlertFrame {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/frames/frameAlert?sublist=4");
		WebElement product = driver.findElement(By.xpath("//div[@class='px-8 pt-8 rounded-xl']/iframe"));
		driver.switchTo().frame(product);
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[@class='buy-btn'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Pay Now']")).click();
		Thread.sleep(2000);
		Alert alert = driver.switchTo().alert();
		alert.accept();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[@class='buy-btn'])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Pay Now']")).click();
		Thread.sleep(2000);
		alert.accept();

	}
}
