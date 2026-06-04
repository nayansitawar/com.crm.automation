package Assignment_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GiftCardAdd {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		driver.findElement(By.className("ico-login")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("Email")).sendKeys("nayansitawar@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.id("Password")).sendKeys("Nayan@123");
		Thread.sleep(1000);
		driver.findElement(By.className("login-button")).click();
		Thread.sleep(1000);
		driver.findElement(By.className("product-box-add-to-cart-button")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("nagesh");
		Thread.sleep(1000);
		driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("nageshhambarde@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.id("giftcard_2_Message")).sendKeys("enjoy!!!");
		Thread.sleep(1000);
		WebElement quantity = driver.findElement(By.id("addtocart_2_EnteredQuantity"));
		quantity.clear();
		quantity.sendKeys("2");
		Thread.sleep(1000);
		driver.findElement(By.id("add-to-cart-button-2")).click();
		Thread.sleep(1000);
		driver.findElement(By.className("cart-label")).click();
		Thread.sleep(1000);
		WebElement qtyUpdate = driver.findElement(By.className("qty-input"));
		qtyUpdate.clear();
		qtyUpdate.sendKeys("0");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector(".button-2.update-cart-button")).click();
		Thread.sleep(1000);
		driver.findElement(By.className("ico-logout")).click();
		Thread.sleep(1000);
		driver.close();
	
	}
}
