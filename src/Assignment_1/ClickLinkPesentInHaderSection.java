package Assignment_1;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickLinkPesentInHaderSection {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.className("ico-register")).click();
		Thread.sleep(1000);
		driver.navigate().back();
		
		driver.findElement(By.className("ico-login")).click();
		Thread.sleep(1000);
		driver.navigate().back();
		
		driver.findElement(By.className("cart-label")).click();
		Thread.sleep(1000);
		driver.navigate().back();
		
		driver.findElement(By.className("ico-wishlist")).click();
		Thread.sleep(1000);
		driver.navigate().back();
		
		driver.close();
		
	}
}
