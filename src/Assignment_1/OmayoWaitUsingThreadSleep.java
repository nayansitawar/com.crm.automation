package Assignment_1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OmayoWaitUsingThreadSleep {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		Actions act= new Actions(driver);
		WebElement dropButton = driver.findElement(By.className("dropbtn"));
		act.moveToElement(dropButton).perform();
		dropButton.click();
		Thread.sleep(4000);
		WebElement facebook = driver.findElement(By.xpath("//a[text()='Facebook']"));
		act.keyDown(Keys.CONTROL).click(facebook).perform();
		driver.navigate().refresh();
		Thread.sleep(5000);
		driver.findElement(By.id("timerButton")).click();
		Alert alert = driver.switchTo().alert();
		alert.accept();
		driver.quit();
	}
}
