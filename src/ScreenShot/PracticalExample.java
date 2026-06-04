package ScreenShot;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import UtilityClass.JavaUtility;

public class PracticalExample {
	public static void main(String[] args) throws Exception {
		String expected_url="https://demowebshop.tricentis.com/";
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("nayansitawar@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Nayan@123");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(1000);
		String actual_url=driver.getCurrentUrl();
		if (expected_url.equals(actual_url)) {
			System.out.println("login is successful and test case is pass");
		}
		else {
			String fileName=JavaUtility.dynamicNameWithDateAndTime("login");
			JavaUtility.takeWebPageScreenShot(driver,".\\ScreenShot\\"+fileName+".png");
			driver.close();
			throw new Exception("login is unsuccessful and testcase is fail");
		}
		driver.close();
	}
}
