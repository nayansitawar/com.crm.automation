package UtilityClass;

import org.openqa.selenium.By;

public class TestCase extends Base{
	public static void main(String[] args) throws InterruptedException {
		preCondition();
		login();
		Thread.sleep(2000);
		driver.findElement(By.name("q")).sendKeys("1464");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
		Thread.sleep(2000);
		logout();
		postCondition();
	}
}
