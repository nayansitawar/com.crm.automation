package Assignment_1;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class FoodSiteAssignment1 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/nayan/Downloads/MultipleWindow.html");
		String parent = driver.getWindowHandle();
		driver.findElement(By.xpath("//input[@value='Open Food Sites']")).click();
		Thread.sleep(5000);
		Set<String> options = driver.getWindowHandles();
		System.out.println(options);
		for (String str : options) {
			driver.switchTo().window(str);
			String actual = driver.getWindowHandle();
			if (!actual.equals(parent)) {
				Thread.sleep(1000); 
				driver.close();
			}
		}
	}
}
