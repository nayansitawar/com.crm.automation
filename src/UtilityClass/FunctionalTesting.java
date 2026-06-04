package UtilityClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FunctionalTesting extends Base {
	public static void testCase1() throws InterruptedException {
		preCondition();
		login();
		Thread.sleep(2000);
		driver.findElement(By.name("q")).sendKeys("1464");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
		Thread.sleep(2000);
		logout();
		postCondition();
		System.out.println("testcase1");
	}
	
	public static void testCase2() {
		preCondition();
		login();
		driver.findElement(By.xpath("//ul[@class='top-menu']/li[5]/a")).click();
		WebElement get1 = driver.findElement(By.xpath("//a[text()='3rd Album']/.. /.. /div[3]/div/span"));
		System.out.println(get1.getText());
		
		WebElement get2 = driver.findElement(By.xpath("//a[text()='Music 2']/.. /../div[3]/div/span"));
		System.out.println(get2.getText());
		WebElement get3 = driver.findElement(By.xpath("(//a[text()='Music 2'])[2]/.. /../div[3]/div/span"));
		System.out.println(get3.getText());
		postCondition();
		System.out.println("testcase2");
	}
	
	public static void testCase3() throws InterruptedException {
		preCondition();
		login();
		System.out.println("testcase3");
		logout();
		postCondition();
		Thread.sleep(1000);
	}
	
	public static void testCase4() throws InterruptedException {
		preCondition();
		login();
		System.out.println("testcase4");
		logout();
		postCondition();
		Thread.sleep(1000);
	}
	
	public static void testCase5() throws InterruptedException {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		List<WebElement> click = driver.findElements(By.xpath("//div[@class='header-links']/ul/li/a"));
		for (WebElement web : click) {
			web.click();
			Thread.sleep(2000);
			driver.navigate().back();
			Thread.sleep(2000);
		}
		driver.close();
		System.out.println("testcase5");
	}
}
