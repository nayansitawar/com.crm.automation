package Assignment_1;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FoodSiteAssignment3 {
	public static void main(String[] args) throws Exception {
		ChromeOptions options= new ChromeOptions();
		options.addArguments("--disable-notifications");
		ChromeDriver driver= new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/nayan/Downloads/MultipleWindow.html");
		driver.findElement(By.xpath("//input[@value='Open Food Sites']")).click();
		Thread.sleep(5000);
		String giallozafferanoUrl="https://www.giallozafferano.com/";
		Set<String> allWindows = driver.getWindowHandles();
		for (String str : allWindows) {
			driver.switchTo().window(str);
			String currentUrl = driver.getCurrentUrl();
			if (currentUrl.equals(giallozafferanoUrl)) {
				//want to perform actions on this
			}
			else {
				driver.close();
			}
			
		}
	}
}
