package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadTextFromWebElement {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		WebElement register = driver.findElement(By.className("ico-register"));
		String reg=register.getText();
		System.out.println(reg);
		Thread.sleep(1000);
		driver.close();
	}
}
