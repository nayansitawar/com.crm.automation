package Assignment_1;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CommunityPoll {
	public static void main(String[] args) {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.id("pollanswers-1")).click();
		driver.findElement(By.id("pollanswers-2")).click();
		driver.findElement(By.id("pollanswers-3")).click();
		driver.findElement(By.id("pollanswers-4")).click();
		driver.close();
	}
}
