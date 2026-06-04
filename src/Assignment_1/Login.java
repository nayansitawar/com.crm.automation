package Assignment_1;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {
	public static void main(String[] args) throws InterruptedException {
		//open the browser
		ChromeDriver driver = new ChromeDriver();
		//maximize the browser	
		driver.manage().window().maximize();
		//go to dws site
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);	
		//click on login button
		driver.findElement(By.className("ico-login")).click();
		Thread.sleep(1000);
		//fill email
		driver.findElement(By.id("Email")).sendKeys("nayansitawar@gmail.com");
		Thread.sleep(1000);
		//fill password
		driver.findElement(By.id("Password")).sendKeys("Nayan@123");
		Thread.sleep(1000);
		//click on remember me
		driver.findElement(By.id("RememberMe")).click();
		Thread.sleep(1000);
		//click on login button
		driver.findElement(By.className("login-button")).click();
		Thread.sleep(5000);
		//close the browser
		driver.close();
	}
}
