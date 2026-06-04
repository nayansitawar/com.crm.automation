package Assignment_1;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class registration {
	public static void main(String[] args) throws InterruptedException {
		//open the browser
		ChromeDriver driver =  new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//go to dws site
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		//find register button
		driver.findElement(By.className("ico-register")).click();
		Thread.sleep(1000);
		//click on gender radio button
		driver.findElement(By.id("gender-male")).click();
		Thread.sleep(1000);
		//fill first name
		driver.findElement(By.id("FirstName")).sendKeys("nayan");
		Thread.sleep(1000);
		//fill last name
		driver.findElement(By.id("LastName")).sendKeys("sitawar");
		Thread.sleep(1000);
		//fill email
		driver.findElement(By.id("Email")).sendKeys("nayansitawar@gmail.com");
		Thread.sleep(1000);
		//enter password
		driver.findElement(By.id("Password")).sendKeys("Nayan@123");
		Thread.sleep(1000);
		//confirm password
		driver.findElement(By.id("ConfirmPassword")).sendKeys("Nayan@123");
		Thread.sleep(1000);
		//click on register
		driver.findElement(By.id("register-button")).click();
		Thread.sleep(5000);
		//close the browser
		driver.close();
	}
}
