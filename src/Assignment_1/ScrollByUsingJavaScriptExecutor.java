package Assignment_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollByUsingJavaScriptExecutor {
	public static void main(String[] args) {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement facebook = driver.findElement(By.xpath("//a[text()='Facebook']"));
		driver.executeScript("arguments[0].scrollIntoView(false);", facebook);
	}
}
