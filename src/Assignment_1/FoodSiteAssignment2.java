package Assignment_1;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class FoodSiteAssignment2 {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/nayan/Downloads/MultipleWindow.html");
		driver.findElement(By.xpath("//input[@value='Open Food Sites']")).click();
		Thread.sleep(5000);
		String barbequenationUrl = "https://www.barbequenation.com/";
		Set<String> allWindows = driver.getWindowHandles();
		for (String str : allWindows) {
			driver.switchTo().window(str);
			String currentUrl = driver.getCurrentUrl();
			if (currentUrl.equals(barbequenationUrl)) {
				driver.findElement(By.xpath("//button[@aria-controls='location-dropdown']")).click();
			}
			
		}
	}
}
