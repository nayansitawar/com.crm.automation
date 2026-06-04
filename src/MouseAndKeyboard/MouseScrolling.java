package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseScrolling {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		
		Actions act= new Actions(driver);
//		scrolling based on targeted element		
	//	WebElement facebook = driver.findElement(By.xpath("//a[text()='Facebook']"));
	//	Thread.sleep(1000);
	//	act.scrollToElement(facebook).perform();
	//	Thread.sleep(1000);
	//	facebook.click();
		
//		scrolling based on x and y axis   
		// x value for horizontal scrolling
		// y value for vertical scrolling
		act.scrollByAmount(0, 1000).perform();
		WebElement facebook = driver.findElement(By.xpath("//a[text()='Facebook']"));
		Thread.sleep(1000);
		facebook.click();
	}
}
